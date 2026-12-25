package com.qq.xposedtest;

import android.text.TextUtils;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.zip.GZIPInputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class MyHttpServer extends NanoHTTPD {
    XC_LoadPackage.LoadPackageParam lpparam;

    public MyHttpServer(int port, XC_LoadPackage.LoadPackageParam lpparam) {
        super(port);
        this.lpparam = lpparam;
    }

    public MyHttpServer(String hostname, int port) {
        super(hostname, port);
    }

    @Override // fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession session) {
        System.out.println("hxd 收到请求");
        return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "text/plain", getVideoModel(session));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    private String getVideoModel(NanoHTTPD.IHTTPSession session) {
        Map<String, String> params = session.getParms();
        String type = params.getOrDefault("type", "2");
        if (type == null) {
            return "type == null";
        }
        String url = null;
        try {
            switch (type) {
                case "1":
                    url = getSingleVideoUrl(session);
                    break;
                case "2":
                    url = getVideoSeriesUrl(session);
                    break;
            }
            if (TextUtils.isEmpty(url)) {
                return "url == null";
            }
            String result = sendRequest(url, getHeader(url)).get();
            if (type.equals("2")) {
                VideoData videoData = VideoData.parse(result);
                List<VideoData.Video> videolist = videoData.getVideoList();
                for (VideoData.Video video : videolist) {
                    System.out.println("hxd vidIndex：" + video.getVidIndex());
                    System.out.println("hxd vid：" + video.getVid());
                }
            }
            return result;
        } catch (Exception exception) {
            return exception.toString();
        }
    }

    private String getSingleVideoUrl(NanoHTTPD.IHTTPSession session) {
        String videoId = session.getParms().get("vid");
        return String.format("https://api5-normal-sinfonlinec.fqnovel.com/reading/bookapi/video_tab/video_model/v?from_video_id&video_platform=3&use_os_player=false&need_all_video_definition=false&source=0&video_id_type=0&video_id=%s&iid=1625516390758283&device_id=4195383527878814&ac=wifi&channel=xiaomi_8662_64&aid=8662&app_name=novelread&version_code=62732&version_name=6.2.7.32&device_platform=android&os=android&ssmix=a&device_type=Redmi+K20+Pro&device_brand=Xiaomi&language=zh&os_api=30&os_version=11&manifest_version_code=62732&resolution=1080*2296&dpi=440&update_version_code=62732&_rticket=1718332420434&pv_player=62732&&need_personal_recommend=1&player_so_load=1&is_android_pad_screen=0&host_abi=arm64-v8a&dragon_device_type=phone&rom_version=miui_V125_21.11.24&compliance_status=0&cdid=714c0dbc-b076-4f43-b7b0-a8fabd114f56", videoId);
    }

    private String getVideoSeriesUrl(NanoHTTPD.IHTTPSession session) {
        String videoId = session.getParms().get("video_series_id");
        return String.format("https://api5-normal-sinfonlinec.fqnovel.com/reading/bookapi/video_tab/video_detail/v?from_video_id&video_series_id=7331954341806361662&source=4&vs_id_type=1&iid=1625516390758283&device_id=4195383527878814&ac=wifi&channel=xiaomi_8662_64&aid=8662&app_name=novelread&version_code=62732&version_name=6.2.7.32&device_platform=android&os=android&ssmix=a&device_type=Redmi+K20+Pro&device_brand=Xiaomi&language=zh&os_api=30&os_version=11&manifest_version_code=62732&resolution=1080*2296&dpi=440&update_version_code=62732&_rticket=1718336089056&pv_player=62732&&need_personal_recommend=1&player_so_load=1&is_android_pad_screen=0&host_abi=arm64-v8a&dragon_device_type=phone&rom_version=miui_V125_21.11.24&compliance_status=0&cdid=714c0dbc-b076-4f43-b7b0-a8fabd114f56", videoId);
    }

    private Map<String, String> getHeader(String url) throws Exception {
        Class<?> clazz = Class.forName("com.bytedance.frameworks.baselib.network.http.NetworkParams", false, this.lpparam.classLoader);
        clazz.getDeclaredMethod("tryAddSecurityFactor", String.class, Map.class).setAccessible(true);
        Map<String, List<String>> header = new HashMap<>();
        header.put("accept", Arrays.asList("application/json; charset=utf-8", "application/x-protobuf"));
        header.put("accept-encoding", Collections.singletonList("gzip"));
        header.put("passport-sdk-version", Collections.singletonList("50340"));
        header.put("sdk-version", Collections.singletonList("2"));
        header.put("user-agent", Collections.singletonList("com.phoenix.read/62732 (Linux; U; Android 11; zh_CN; Redmi K20 Pro; Build/RKQ1.200826.002;tt-ok/3.12.13.1)"));
        String time = String.valueOf(System.currentTimeMillis());
        header.put("x-reading-request", Collections.singletonList(time + "-" + Math.abs(new Random().nextInt())));
        header.put("x-ss-req-ticket", Collections.singletonList(time));
        header.put("x-vc-bdturing-sdk-version", Collections.singletonList("3.7.2.cn"));
        header.put("x-xs-from-web", Collections.singletonList("0"));
        Map<String, String> result = (Map) clazz.getDeclaredMethod("tryAddSecurityFactor", String.class, Map.class).invoke(null, url, header);
        for (Map.Entry<String, List<String>> entry : header.entrySet()) {
            result.put(entry.getKey(), entry.getValue().get(0));
        }
        return result;
    }

    private CompletableFuture<String> sendRequest(String url, Map<String, String> headersMap) {
        final CompletableFuture<String> future = new CompletableFuture<>();
        Headers headers = Headers.of(headersMap);
        Request request = new Request.Builder().url(url).headers(headers).build();
        new OkHttpClient().newCall(request).enqueue(new Callback() { // from class: com.qq.xposedtest.MyHttpServer.1
            @Override // okhttp3.Callback
            public void onResponse(Call call, okhttp3.Response response) throws IOException {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        String contentEncoding = response.header("Content-Encoding");
                        byte[] responseBodyBytes = response.body().bytes();
                        if ("gzip".equalsIgnoreCase(contentEncoding)) {
                            try {
                                GZIPInputStream gzipInputStream = new GZIPInputStream(new ByteArrayInputStream(responseBodyBytes));
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byte[] buffer = new byte[1024];
                                        while (true) {
                                            int len = gzipInputStream.read(buffer);
                                            if (len != -1) {
                                                byteArrayOutputStream.write(buffer, 0, len);
                                            } else {
                                                future.complete(byteArrayOutputStream.toString(StandardCharsets.UTF_8.name()));
                                                byteArrayOutputStream.close();
                                                gzipInputStream.close();
                                                return;
                                            }
                                            try {
                                                gzipInputStream.close();
                                            } catch (Throwable thSup) { throw new RuntimeException(thSup); }
                                        }
                                    } catch (Throwable th2) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                        }
                                        throw th2;
                                    }
                                } catch (Throwable th4) {
                                    gzipInputStream.close();
                                    throw th4;
                                }
                            } catch (IOException e) {
                                System.out.println("hxd Failed to decompress gzip response: " + e);
                                future.completeExceptionally(e);
                                return;
                            }
                        }
                        String responseBody = new String(responseBodyBytes, StandardCharsets.UTF_8);
                        System.out.println("hxd Response1: " + responseBody);
                        future.complete(responseBody);
                        return;
                    }
                    System.out.println("hxd Response body is null");
                    future.complete(null);
                    return;
                }
                System.out.println("hxd Request failed: " + response.code());
                future.completeExceptionally(new IOException("Request failed: " + response.code()));
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                System.out.println("hxd Request onFailure: " + e);
                future.completeExceptionally(e);
            }
        });
        return future;
    }

    private String getXSsReqTicket(String url) {
        String url2 = tryFilterDupQuery(url);
        try {
            Class<?> clazz = Class.forName("com.bytedance.ttnet.utils.c", false, this.lpparam.classLoader);
            clazz.getDeclaredMethod("a", String.class);
            clazz.getDeclaredMethod("a", String.class).setAccessible(true);
            Object instance = clazz.newInstance();
            String result = (String) clazz.getDeclaredMethod("a", String.class).invoke(instance, url2);
            System.out.println("hxd getXSsReqTicket Result: " + result);
            System.out.println("hxd System.currentTimeMillis():" + System.currentTimeMillis());
            return result;
        } catch (Exception e) {
            System.out.println("hxd getXSsReqTicket:" + e);
            return url2;
        }
    }

    private String tryFilterDupQuery(String url) {
        try {
            String result = (String) XposedHelpers.callMethod(XposedHelpers.newInstance(XposedHelpers.findClass("com.bytedance.ttnet.retrofit.SsInterceptor", this.lpparam.classLoader), new Object[0]), "tryFilterDupQuery", new Object[]{url});
            System.out.println("hxd tryFilterDupQuery Result: " + result);
            return result;
        } catch (Exception e) {
            System.out.println("hxd tryFilterDupQuery:" + e);
            return url;
        }
    }
}
