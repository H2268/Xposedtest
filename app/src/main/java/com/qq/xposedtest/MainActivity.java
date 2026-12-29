package com.qq.xposedtest;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.qq.xposedtest.coloros.AntiFraudCleanupHelper;
import com.qq.xposedtest.coloros.ColorOsSettings;
import com.qq.xposedtest.coloros.OnePlusRedOneHelper;
import com.qq.xposedtest.coloros.SystemBloatCleanupHelper;
import com.qq.xposedtest.coloros.WirelessAdbHelper;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Base64;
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
public class MainActivity extends AppCompatActivity {
    private static final OkHttpClient SHARED_HTTP = new OkHttpClient();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        getWindow().addFlags(128);
        AutoReplySettings.bind(this);
        OplusOtaLinkHelper.bind(this);
        ColorOsSettings.bind(this);
        WirelessAdbHelper.bind(this);
        OnePlusRedOneHelper.bind(this);
        AntiFraudCleanupHelper.bind(this);
        SystemBloatCleanupHelper.bind(this);
        setupNavigation();
    }

    private void setupNavigation() {
        View root = findViewById(R.id.ar_root);
        final View pageWx = findViewById(R.id.page_wx_enhance);
        final View pageReply = findViewById(R.id.page_ai_reply);
        final View pageModels = findViewById(R.id.page_ai_models);
        final View pageTools = findViewById(R.id.page_system_tools);
        final View saveBar = findViewById(R.id.ar_save_bar);
        final TextView headerTitle = (TextView) findViewById(R.id.header_title);
        final TextView headerSubtitle = (TextView) findViewById(R.id.header_subtitle);
        final BottomNavigationView bottomNav = (BottomNavigationView) findViewById(R.id.bottom_nav);
        ViewCompat.setOnApplyWindowInsetsListener(root, new OnApplyWindowInsetsListener() { // from class: com.qq.xposedtest.MainActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return MainActivity.lambda$setupNavigation$0(bottomNav, view, windowInsetsCompat);
            }
        });
        final View[] pages = {pageWx, pageReply, pageModels, pageTools};
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.qq.xposedtest.MainActivity$$ExternalSyntheticLambda1
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return MainActivity.lambda$setupNavigation$1(pageWx, pageReply, pageModels, pageTools, pages, headerTitle, headerSubtitle, saveBar, menuItem);
            }
        });
    }

    static /* synthetic */ WindowInsetsCompat lambda$setupNavigation$0(BottomNavigationView bottomNav, View v, WindowInsetsCompat insets) {
        Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
        boolean imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        v.setPadding(sysBars.left, sysBars.top, sysBars.right, imeVisible ? ime.bottom : 0);
        bottomNav.setVisibility(imeVisible ? 8 : 0);
        bottomNav.setPadding(0, 0, 0, imeVisible ? 0 : sysBars.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    static /* synthetic */ boolean lambda$setupNavigation$1(View pageWx, View pageReply, View pageModels, View pageTools, View[] pages, TextView headerTitle, TextView headerSubtitle, View saveBar, MenuItem item) {
        View target;
        String title;
        String subtitle;
        boolean showSave;
        int id = item.getItemId();
        if (id == R.id.nav_wx_enhance) {
            target = pageWx;
            title = "微信增强";
            subtitle = "去广告、原图、语音与聊天体验增强";
            showSave = false;
        } else if (id == R.id.nav_ai_reply) {
            target = pageReply;
            title = "自动回复 & 参谋";
            subtitle = "核心开关、白名单与说话节奏管理";
            showSave = true;
        } else if (id == R.id.nav_ai_models) {
            target = pageModels;
            title = "模型配置";
            subtitle = "服务商密钥、对话与多模态看图模型";
            showSave = true;
        } else {
            target = pageTools;
            title = "系统工具";
            subtitle = "无线调试、ColorOS 17 系统增强与升级助手";
            showSave = false;
        }
        int length = pages.length;
        int i = 0;
        while (true) {
            int i2 = 8;
            if (i >= length) {
                break;
            }
            View p = pages[i];
            if (p == target) {
                i2 = 0;
            }
            p.setVisibility(i2);
            i++;
        }
        headerTitle.setText(title);
        headerSubtitle.setText(subtitle);
        saveBar.setVisibility(showSave ? 0 : 8);
        return true;
    }

    public static void startRequestVideoId(ClassLoader classLoader, long offset, Context context) {
        try {
            Thread.sleep(5000L);
        } catch (InterruptedException e) {
            System.out.println("hxd e:" + e);
        }
        try {
            executeAdbCommand(context);
        } catch (IOException e2) {
        }
        long currentTimeMillis = System.currentTimeMillis();
        String url = "https://api5-normal-sinfonlinec.fqnovel.com/reading/bookapi/bookmall/cell/change/v?client_template=2&sub_genre=0&unlimited_selector_change_type=1&change_type=0&related_book_id=0&screen_width_px=1080&inner_algo=0&category_id=0&tab_type=8&ecom_category_id=0&idol_tag_id=0&genre=0&image_shrink_datas_str=W3siaW1hZ2VfdHlwZSI6MiwiaW1hZ2Vfd2lkdGgiOjM2MCwic2hyaW5rX3R5cGUiOjJ9XQ%3D%3D%0A&limit=0&tag_id=0&ecom_refresh_type=0&inner_category_id=0&pad_column_cover=0&cell_id=6952850996422770718&sub_tag_id=0&rank_sub_info_id=0&cell_sub_id=0&offset=0&version_tag=video_feed_refactor&page_entry_time=0&cold_start_session=0&genre_type=0&session_id=20241126100303C6DCCA26A55F87788B62&ecom_impression_start_time=0&ecom_sort_by=0&search_tab_type=0&pad_column_detail=0&page=0&author_id=0&book_comment_id=0&plan_id=7231099321918160954&client_req_type=2&ug_task_params=%7B%22operation_type%22%3A2%2C%22is_new_day%22%3Afalse%2C%22redpack_continue_show_days%22%3A0%2C%22open_card_continue_not_click_days%22%3A0%2C%22is_first_launch%22%3Afalse%2C%22redpack_launch_show_count%22%3A0%2C%22open_card_daily_show_count%22%3A0%2C%22last_cold_start_diff_days%22%3A0%7D&klink_egdi=AALGdynbChesyJJqk7tq-RbYJlFulfm8FbENCM-KvpkO94YPbXKW68-H&iid=4361093763578899&device_id=4195383527878814&ac=wifi&channel=xiaomi_8662_64&aid=8662&app_name=novelread&version_code=64932&version_name=6.4.9.32&device_platform=android&os=android&ssmix=a&device_type=Redmi+K20+Pro&device_brand=Xiaomi&language=zh&os_api=30&os_version=11&manifest_version_code=64932&resolution=1080*2296&dpi=440&update_version_code=64932&_rticket=1732586586921&pv_player=64932&gender=2&need_personal_recommend=1&player_so_load=1&is_android_pad_screen=0&host_abi=arm64-v8a&dragon_device_type=phone&rom_version=miui_V125_21.11.24&compliance_status=0&cdid=714c0dbc-b076-4f43-b7b0-a8fabd114f56".replaceAll("&_rticket=\\d+", "&_rticket=" + currentTimeMillis).replaceAll("&offset=\\d+", "&offset=" + offset);
        try {
            sendRequest(url, getHeader(url, classLoader), context);
        } catch (Exception e3) {
            System.out.println("hxd Request failed:" + e3);
            throw new RuntimeException(e3);
        }
    }

    private static Map<String, String> getHeader(String url, ClassLoader classLoader) throws Exception {
        Class<?> clazz = Class.forName("com.bytedance.frameworks.baselib.network.http.NetworkParams", false, classLoader);
        clazz.getDeclaredMethod("tryAddSecurityFactor", String.class, Map.class);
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

    public static void executeAdbCommand(Context context) throws IOException {
        ProcessBuilder builder = new ProcessBuilder((List<String>) Arrays.asList("adb shell am start -n com.phoenix.read/com.dragon.read.pages.splash.SplashActivity"));
        Process process = builder.start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        while (true) {
            String line = reader.readLine();
            if (line != null) {
                System.out.println(line);
            } else {
                return;
            }
        }
    }

    private static CompletableFuture<String> sendRequest(String url, Map<String, String> headersMap, final Context context) {
        final CompletableFuture<String> future = new CompletableFuture<>();
        Headers headers = Headers.of(headersMap);
        Request request = new Request.Builder().url(url).headers(headers).build();
        SHARED_HTTP.newCall(request).enqueue(new Callback() { // from class: com.qq.xposedtest.MainActivity.1
            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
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
                                                String responseBody = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                                                MainActivity.parseDate(responseBody, context);
                                                future.complete(responseBody);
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
                        String responseBody2 = new String(responseBodyBytes, StandardCharsets.UTF_8);
                        System.out.println("hxd Response1: " + responseBody2);
                        future.complete(responseBody2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void parseDate(String response, Context context) {
        List<VideoDataItem> videoDataItems = JsonParser.parseVideoData(response);
        File dir = context.getFilesDir();
        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();
        File file = new File(dir, "video_data_" + currentHour + ".txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                System.out.println("hxd:" + e);
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                try {
                    BufferedWriter writer = new BufferedWriter(outputStreamWriter);
                    try {
                        for (VideoDataItem item : videoDataItems) {
                            writer.write(encodeToBase64(item.toString()));
                            writer.newLine();
                        }
                        writer.flush();
                        writer.close();
                        outputStreamWriter.close();
                        fileOutputStream.close();
                    } catch (Throwable th) {
                        try {
                            writer.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        outputStreamWriter.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static String encodeToBase64(String input) {
        return Base64.getEncoder().encodeToString(input.getBytes());
    }

    public static String encodeToUrlSafeBase64(String input) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(input.getBytes());
    }
}
