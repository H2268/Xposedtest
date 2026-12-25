package com.qq.xposedtest.wechat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class GeminiCompat {
    public static final String DEFAULT_BASE_URL = "https://generativelanguage.googleapis.com/v1beta";
    private static final ObjectMapper MAPPER = OpenAiCompat.MAPPER;
    private static final MediaType JSON = OpenAiCompat.JSON;
    private static final OkHttpClient HTTP = OpenAiCompat.HTTP;

    private GeminiCompat() {
    }

    private static String trimBase(String base) {
        String b = (base == null || base.trim().isEmpty()) ? "https://generativelanguage.googleapis.com/v1beta" : base.trim();
        return b.endsWith("/") ? b.substring(0, b.length() - 1) : b;
    }

    private static String cleanModel(String model) {
        String m = model == null ? "" : model.trim();
        return m.startsWith("models/") ? m.substring("models/".length()) : m;
    }

    public static OpenAiCompat.Out completeJson(String base, String key, String model, String system, String user, long maxTokens, ObjectNode responseSchema) throws IOException {
        return completeJson(base, key, model, system, user, maxTokens, responseSchema, "medium");
    }

    public static OpenAiCompat.Out completeJson(String base, String key, String model, String system, String user, long maxTokens, ObjectNode responseSchema, String thinkingEffort) throws IOException {
        String str = model;
        List<ObjectNode> thinkingCandidates = thinkingConfigs(str, thinkingEffort);
        if (responseSchema != null) {
            for (ObjectNode tc : thinkingCandidates) {
                try {
                    return generate(base, key, str, system, user, maxTokens, true, responseSchema, tc);
                } catch (OpenAiCompat.ApiException e) {
                    if (e.code != 400) {
                        throw e;
                    }
                    str = model;
                }
            }
        }
        for (ObjectNode tc2 : thinkingCandidates) {
            try {
                return generate(base, key, model, system, user, maxTokens, true, null, tc2);
            } catch (OpenAiCompat.ApiException e2) {
                if (e2.code != 400) {
                    throw e2;
                }
            }
        }
        return generate(base, key, model, system, user, maxTokens, false, null, null);
    }

    public static OpenAiCompat.Out completeText(String base, String key, String model, String system, String user, long maxTokens, String thinkingEffort) throws IOException {
        String str = model;
        List<ObjectNode> thinkingCandidates = thinkingConfigs(str, thinkingEffort);
        for (ObjectNode tc : thinkingCandidates) {
            try {
                return generate(base, key, str, system, user, maxTokens, false, null, tc);
            } catch (OpenAiCompat.ApiException e) {
                if (e.code != 400) {
                    throw e;
                }
                str = model;
            }
        }
        return generate(base, key, model, system, user, maxTokens, false, null, null);
    }

    private static OpenAiCompat.Out generate(String base, String key, String model, String system, String user, long maxTokens, boolean jsonMode, ObjectNode responseSchema, ObjectNode thinkingConfig) throws IOException {
        ObjectNode body = MAPPER.createObjectNode();
        if (system != null && !system.isEmpty()) {
            body.putObject("systemInstruction").putArray("parts").addObject().put("text", system);
        }
        ArrayNode contents = body.putArray("contents");
        contents.addObject().put("role", "user").putArray("parts").addObject().put("text", user);
        ObjectNode genCfg = body.putObject("generationConfig");
        genCfg.put("maxOutputTokens", maxTokens);
        if (thinkingConfig != null) {
            genCfg.set("thinkingConfig", thinkingConfig);
        }
        if (jsonMode) {
            genCfg.put("responseMimeType", "application/json");
            if (responseSchema != null) {
                genCfg.set("responseSchema", responseSchema);
            }
        }
        OpenAiCompat.Out out = postGenerate(base, key, model, body, HTTP);
        String strExtractJson = out.text;
        if (jsonMode) {
            strExtractJson = OpenAiCompat.extractJson(strExtractJson);
        }
        String text = strExtractJson;
        return new OpenAiCompat.Out(text, out.in, out.out, out.reasoning, out.truncated);
    }

    public static OpenAiCompat.Out describeImage(String base, String key, String model, String prompt, String jpegB64, long maxTokens) throws IOException {
        List<ObjectNode> thinkingCandidates = thinkingConfigs(model, "minimal");
        OpenAiCompat.ApiException e = null;
        Iterator<ObjectNode> it = thinkingCandidates.iterator();
        do {
            OpenAiCompat.ApiException last400 = e;
            if (it.hasNext()) {
                ObjectNode tc = it.next();
                try {
                    return describeImageOnce(base, key, model, prompt, jpegB64, maxTokens, tc);
                } catch (OpenAiCompat.ApiException e2) {
                    e = e2;
                }
            } else {
                if (last400 != null) {
                    throw last400;
                }
                throw new IOException("看图请求失败");
            }
        } while (e.code == 400);
        throw e;
    }

    private static OpenAiCompat.Out describeImageOnce(String base, String key, String model, String prompt, String jpegB64, long maxTokens, ObjectNode thinkingConfig) throws IOException {
        ObjectNode body = MAPPER.createObjectNode();
        ArrayNode parts = body.putArray("contents").addObject().put("role", "user").putArray("parts");
        ObjectNode inline = parts.addObject().putObject("inlineData");
        inline.put("mimeType", "image/jpeg");
        inline.put("data", jpegB64);
        parts.addObject().put("text", prompt);
        ObjectNode genCfg = body.putObject("generationConfig");
        genCfg.put("maxOutputTokens", Math.max(maxTokens, 2048L));
        if (thinkingConfig != null) {
            genCfg.set("thinkingConfig", thinkingConfig);
        }
        OpenAiCompat.Out out = postGenerate(base, key, model, body, OpenAiCompat.VISION_HTTP);
        return new OpenAiCompat.Out(out.text.trim(), out.in, out.out, out.reasoning, out.truncated);
    }

    static List<ObjectNode> thinkingConfigs(String model, String effort) {
        List<ObjectNode> out = new ArrayList<>();
        String m = cleanModel(model).toLowerCase(Locale.ROOT);
        String lvl = effort == null ? "medium" : effort.trim().toLowerCase(Locale.ROOT);
        if (m.startsWith("gemini-1.") || m.startsWith("gemini-2.0")) {
            out.add(null);
            return out;
        }
        if (m.startsWith("gemini-2.5")) {
            int budget;
            switch (lvl) {
                case "minimal":
                    budget = 0;
                    break;
                case "low":
                    budget = 512;
                    break;
                case "high":
                    budget = 4096;
                    break;
                default:
                    budget = 1536;
                    break;
            }
            out.add(MAPPER.createObjectNode().put("thinkingBudget", budget));
            if (budget == 0) {
                out.add(MAPPER.createObjectNode().put("thinkingBudget", 128));
            }
            out.add(null);
            return out;
        }
        String level;
        switch (lvl) {
            case "minimal":
                level = "minimal";
                break;
            case "low":
                level = "low";
                break;
            case "high":
                level = "high";
                break;
            default:
                level = "medium";
                break;
        }
        out.add(MAPPER.createObjectNode().put("thinkingLevel", level));
        if ("minimal".equals(level)) {
            out.add(MAPPER.createObjectNode().put("thinkingLevel", "low"));
        }
        out.add(null);
        return out;
    }

    private static OpenAiCompat.Out postGenerate(String base, String key, String model, ObjectNode body) throws IOException {
        return postGenerate(base, key, model, body, HTTP);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0155  */
    private static OpenAiCompat.Out postGenerate(String base, String key, String model, ObjectNode body, OkHttpClient http) throws IOException {
        long out;
        String url = trimBase(base) + "/models/" + cleanModel(model) + ":generateContent";
        Request req = new Request.Builder().url(url).header("x-goog-api-key", key).post(RequestBody.create(MAPPER.writeValueAsString(body), JSON)).build();
        try (Response resp = http.newCall(req).execute()) {
            String text = resp.body() != null ? resp.body().string() : "";
            if (!resp.isSuccessful()) {
                throw new OpenAiCompat.ApiException(resp.code(), errorMessage(text));
            }
            JsonNode root = MAPPER.readTree(text);
            JsonNode candidates = root.path("candidates");
            if (!candidates.isArray() || candidates.size() == 0) {
                String block = root.path("promptFeedback").path("blockReason").asText("");
                throw new IOException(block.isEmpty() ? "Gemini 未返回候选结果" : "模型拒绝生成（" + block + "）");
            }
            JsonNode cand = candidates.path(0);
            String finish = cand.path("finishReason").asText("");
            if ("SAFETY".equals(finish) || "RECITATION".equals(finish) || "PROHIBITED_CONTENT".equals(finish) || "BLOCKLIST".equals(finish)) {
                throw new IOException("模型拒绝生成（" + finish + "）");
            }
            StringBuilder sb = new StringBuilder();
            for (JsonNode p : cand.path("content").path("parts")) {
                if (!p.path("thought").asBoolean(false)) {
                    String t = p.path("text").asText("");
                    if (!t.isEmpty()) {
                        sb.append(t);
                    }
                }
            }
            JsonNode u = root.path("usageMetadata");
            long in = u.path("promptTokenCount").asLong(0L);
            long thoughts = u.path("thoughtsTokenCount").asLong(0L);
            long candTokens = u.path("candidatesTokenCount").asLong(0L);
            long out2 = candTokens + thoughts;
            if (out2 == 0) {
                long total = u.path("totalTokenCount").asLong(0L);
                out = total > in ? total - in : out2;
            } else {
                out = out2;
            }
            return new OpenAiCompat.Out(sb.toString(), in, out, thoughts, "MAX_TOKENS".equals(finish));
        }
    }

    public static List<String> listModels(String base, String key) throws IOException {
        Set<String> set = new LinkedHashSet<>();
        String baseUrl = trimBase(base) + "/models";
        String pageToken = null;
        for (int page = 0; page < 5; page++) {
            HttpUrl parsed = HttpUrl.parse(baseUrl);
            if (parsed == null) {
                throw new IOException("无效的接口地址：" + baseUrl);
            }
            HttpUrl.Builder ub = parsed.newBuilder().addQueryParameter("pageSize", "100");
            if (pageToken != null && !pageToken.isEmpty()) {
                ub.addQueryParameter("pageToken", pageToken);
            }
            Request req = new Request.Builder().url(ub.build()).header("x-goog-api-key", key).get().build();
            Response resp = HTTP.newCall(req).execute();
            try {
                String text = resp.body() != null ? resp.body().string() : "";
                if (!resp.isSuccessful()) {
                    throw new OpenAiCompat.ApiException(resp.code(), errorMessage(text));
                }
                JsonNode root = MAPPER.readTree(text);
                for (JsonNode m : root.path("models")) {
                    if (supportsGenerateContent(m.path("supportedGenerationMethods"))) {
                        String id = cleanModel(m.path("name").asText(""));
                        if (!id.isEmpty()) {
                            String lower = id.toLowerCase();
                            String text2 = text;
                            if (!lower.contains("gemini") || lower.contains("embedding") || lower.contains("tts")) {
                                text = text2;
                            } else {
                                set.add(id);
                                text = text2;
                            }
                        }
                    }
                }
                pageToken = root.path("nextPageToken").asText("");
                if (!pageToken.isEmpty()) {
                    if (resp != null) {
                        resp.close();
                    }
                } else {
                    if (resp == null) {
                        break;
                    }
                    resp.close();
                    break;
                }
            } catch (Throwable th) {
                if (resp == null) {
                    throw th;
                }
                try {
                    resp.close();

                } catch (Throwable th2) {

                    th.addSuppressed(th2);

                }

                throw th;
            }
        }
        List<String> out = new ArrayList<>(set);
        Collections.sort(out);
        return out;
    }

    private static boolean supportsGenerateContent(JsonNode methods) {
        if (!methods.isArray()) {
            return false;
        }
        for (JsonNode m : methods) {
            if ("generateContent".equals(m.asText(""))) {
                return true;
            }
        }
        return false;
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
}
