package com.qq.xposedtest.wechat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class OpenAiCompat {
    static final ObjectMapper MAPPER = new ObjectMapper();
    static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    static final OkHttpClient HTTP = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(180, TimeUnit.SECONDS).build();
    static final OkHttpClient VISION_HTTP = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(25, TimeUnit.SECONDS).build();

    private OpenAiCompat() {
    }

    public static final class Out {
        public final long in;
        public final long out;
        public final long reasoning;
        public final String text;
        public final boolean truncated;

        Out(String text, long in, long out, long reasoning, boolean truncated) {
            this.text = text;
            this.in = in;
            this.out = out;
            this.reasoning = reasoning;
            this.truncated = truncated;
        }
    }

    public static final class ApiException extends IOException {
        public final int code;

        ApiException(int code, String msg) {
            super(code + ": " + msg);
            this.code = code;
        }
    }

    private static String trimBase(String base) {
        return base.endsWith("/") ? base.substring(0, base.length() - 1) : base;
    }

    public static Out completeJson(String base, String key, String model, String system, String user, long maxTokens) throws IOException {
        try {
            return chat(base, key, model, system, user, maxTokens, true);
        } catch (ApiException e) {
            if (e.code != 400) {
                throw e;
            }
            return chat(base, key, model, system, user, maxTokens, false);
        }
    }

    public static Out completeText(String base, String key, String model, String system, String user, long maxTokens) throws IOException {
        return chat(base, key, model, system, user, maxTokens, false);
    }

    private static Out chat(String base, String key, String model, String system, String user, long maxTokens, boolean jsonMode) throws IOException {
        ObjectNode body = MAPPER.createObjectNode();
        body.put("model", model);
        body.put("max_tokens", maxTokens);
        ArrayNode msgs = body.putArray("messages");
        msgs.addObject().put("role", "system").put("content", system);
        msgs.addObject().put("role", "user").put("content", user);
        if (jsonMode) {
            body.putObject("response_format").put("type", "json_object");
        }
        Request req = new Request.Builder().url(trimBase(base) + "/chat/completions").header("Authorization", "Bearer " + key).post(RequestBody.create(MAPPER.writeValueAsString(body), JSON)).build();
        try (Response resp = HTTP.newCall(req).execute()) {
            String text = resp.body() != null ? resp.body().string() : "";
            if (!resp.isSuccessful()) {
                throw new ApiException(resp.code(), errorMessage(text));
            }
            JsonNode root = MAPPER.readTree(text);
            JsonNode choice = root.path("choices").path(0);
            JsonNode u = root.path("usage");
            long reasoning = u.path("completion_tokens_details").path("reasoning_tokens").asLong(0L);
            String raw = choice.path("message").path("content").asText("");
            return new Out(jsonMode ? extractJson(raw) : raw, u.path("prompt_tokens").asLong(0L), u.path("completion_tokens").asLong(0L), reasoning, "length".equals(choice.path("finish_reason").asText()));
        }
    }

    public static Out describeImage(String base, String key, String model, String prompt, String jpegB64, long maxTokens) throws IOException {
        try {
            return vision(base, key, model, prompt, "data:image/jpeg;base64," + jpegB64, maxTokens);
        } catch (ApiException e) {
            if (e.code != 400) {
                throw e;
            }
            return vision(base, key, model, prompt, jpegB64, maxTokens);
        }
    }

    private static Out vision(String base, String key, String model, String prompt, String url, long maxTokens) throws IOException {
        ObjectNode body = MAPPER.createObjectNode();
        body.put("model", model);
        body.put("max_tokens", maxTokens);
        ArrayNode content = body.putArray("messages").addObject().put("role", "user").putArray("content");
        content.addObject().put("type", "image_url").putObject("image_url").put("url", url);
        content.addObject().put("type", "text").put("text", prompt);
        Request req = new Request.Builder().url(trimBase(base) + "/chat/completions").header("Authorization", "Bearer " + key).post(RequestBody.create(MAPPER.writeValueAsString(body), JSON)).build();
        try (Response resp = HTTP.newCall(req).execute()) {
            String text = resp.body() != null ? resp.body().string() : "";
            if (!resp.isSuccessful()) {
                throw new ApiException(resp.code(), errorMessage(text));
            }
            JsonNode root = MAPPER.readTree(text);
            JsonNode choice = root.path("choices").path(0);
            JsonNode u = root.path("usage");
            return new Out(choice.path("message").path("content").asText("").trim(), u.path("prompt_tokens").asLong(0L), u.path("completion_tokens").asLong(0L), u.path("completion_tokens_details").path("reasoning_tokens").asLong(0L), "length".equals(choice.path("finish_reason").asText()));
        }
    }

    public static List<String> listModels(String base, String key) throws IOException {
        Request req = new Request.Builder().url(trimBase(base) + "/models").header("Authorization", "Bearer " + key).get().build();
        Response resp = HTTP.newCall(req).execute();
        try {
            String text = resp.body() != null ? resp.body().string() : "";
            if (!resp.isSuccessful()) {
                throw new ApiException(resp.code(), errorMessage(text));
            }
            List<String> out = new ArrayList<>();
            for (JsonNode m : MAPPER.readTree(text).path("data")) {
                String id = m.path("id").asText("");
                if (!id.isEmpty()) {
                    out.add(id);
                }
            }
            Collections.sort(out);
            if (resp != null) {
                resp.close();
            }
            return out;
        } catch (Throwable th) {
            if (resp != null) {
                try {
                    resp.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static String errorMessage(String body) {
        try {
            JsonNode n = MAPPER.readTree(body);
            String m = n.path("error").path("message").asText("");
            if (m.isEmpty()) {
                m = n.path("message").asText("");
            }
            if (!m.isEmpty()) {
                return m;
            }
        } catch (Exception e) {
        }
        return body.length() > 200 ? body.substring(0, 200) : body;
    }

    static String extractJson(String s) {
        int a = s.indexOf(123);
        int b = s.lastIndexOf(125);
        return (a < 0 || b <= a) ? s : s.substring(a, b + 1);
    }
}
