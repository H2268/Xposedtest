package com.qq.xposedtest;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class AutoReplyPrefs {
    public static final String ADVISOR_ENABLED = "advisor_enabled";
    public static final String API_KEY = "api_key";
    public static final String CUSTOM_BASE_URL = "custom_base_url";
    public static final String DEFAULT_INFORMED = "已告知（加入白名单即视为已告知）";
    public static final String DEFAULT_MODEL = "claude-opus-5-5";
    public static final String EFFORT = "effort";
    public static final String ENABLED = "enabled";
    public static final String ENHANCE_APPBRAND_NO_AD = "enhance_appbrand_no_ad";
    public static final String ENHANCE_AUTO_PC_LOGIN = "enhance_auto_pc_login";
    public static final String ENHANCE_AUTO_VOICE_TEXT = "enhance_auto_voice_text";
    public static final String ENHANCE_BIZ_TL_NO_AD = "enhance_biz_tl_no_ad";
    public static final String ENHANCE_BLOCK_PAT = "enhance_block_pat";
    public static final String ENHANCE_BLOCK_TINKER = "enhance_block_tinker";
    public static final String ENHANCE_BLOCK_UPDATE = "enhance_block_update";
    public static final String ENHANCE_EMOJI_SAVE = "enhance_emoji_save";
    public static final String ENHANCE_HIDE_TYPING = "enhance_hide_typing";
    public static final String ENHANCE_MP_NO_AD = "enhance_mp_no_ad";
    public static final String ENHANCE_ORIGINAL_IMG = "enhance_original_img";
    public static final String ENHANCE_PS_FINDER_PRELOAD = "enhance_ps_finder_preload";
    public static final String ENHANCE_PS_MONITOR = "enhance_ps_monitor";
    public static final String ENHANCE_PS_PRELOAD = "enhance_ps_preload";
    public static final String ENHANCE_PS_SENSOR = "enhance_ps_sensor";
    public static final String ENHANCE_SHOW_MSG_TIME = "enhance_show_msg_time";
    public static final String ENHANCE_SKIP_LINK_INTERCEPT = "enhance_skip_link_intercept";
    public static final String ENHANCE_SNS_NO_FOLD = "enhance_sns_no_fold";
    public static final String ENHANCE_UNLIMIT_SELECT = "enhance_unlimit_select";
    public static final String ENHANCE_VOICE_ENHANCE = "enhance_voice_enhance";
    public static final String ENHANCE_VOICE_SPEED_VAL = "enhance_voice_speed_val";
    public static final String FILE = "wechat_autoreply";
    public static final String GEMINI_BASE_URL = "gemini_base_url";
    public static final String MAX_PER_HOUR = "max_per_hour";
    public static final String MEMORY_AUTO = "memory_auto";
    public static final String MODEL = "model";
    public static final String MODULE_PACKAGE = "com.qq.xposedtest";
    public static final String NEVER = "never";
    public static final String PROVIDER = "provider";
    public static final String QUIET_END = "quiet_end";
    public static final String QUIET_SECONDS = "quiet_seconds";
    public static final String QUIET_START = "quiet_start";
    public static final String STYLE_NOTE = "style_note";
    public static final String USE_ADVISOR = "advisor";
    public static final String USE_MEMORY = "memory";
    public static final String USE_REPLY = "reply";
    public static final String VISION_ENABLED = "vision_enabled";
    public static final String VOICE_TEXT = "voice_text";
    public static final String WHITELIST = "whitelist";
    public static final String[] PROVIDER_IDS = {"anthropic", "gemini", "zhipu", "deepseek", "qwen", "doubao", "custom"};
    public static final String[] PROVIDER_LABELS = {"Claude（Anthropic）", "Gemini（Google）", "智谱 GLM", "DeepSeek", "通义千问（阿里云百炼）", "豆包（火山引擎）", "自定义（OpenAI 兼容接口）"};
    public static final String[] PROVIDER_BASE_URLS = {"", "https://generativelanguage.googleapis.com/v1beta", "https://open.bigmodel.cn/api/paas/v4", "https://api.deepseek.com/v1", "https://dashscope.aliyuncs.com/compatible-mode/v1", "https://ark.cn-beijing.volces.com/api/v3", ""};
    public static final String[][] PROVIDER_DEFAULT_MODELS = {new String[]{"claude-opus-5-5", "claude-sonnet-5-5", "claude-haiku-5-5", "claude-fable-5-1"}, new String[]{"gemini-2.5-flash", "gemini-2.5-flash-lite", "gemini-2.5-pro", "gemini-2.0-flash"}, new String[]{"glm-4-flash", "glm-4-plus", "glm-4-air"}, new String[]{"deepseek-chat", "deepseek-reasoner"}, new String[]{"qwen-plus", "qwen-turbo", "qwen-max"}, new String[0], new String[0]};
    public static final String[][] VISION_MODELS = {new String[0], new String[]{"gemini-2.5-flash", "gemini-2.5-flash-lite", "gemini-2.0-flash", "gemini-2.5-pro"}, new String[]{"glm-4.6v-flash", "glm-4v-flash", "glm-4.1v-thinking-flash", "glm-4.6v"}, new String[0], new String[]{"qwen-vl-plus", "qwen-vl-max", "qwen3-vl-plus"}, new String[0], new String[0]};
    private static final Pattern VISION_NAME = Pattern.compile("(?i)(\\d(\\.\\d)?v(\\b|-|$)|(^|[-_.])vl([-_.]|\\d|$)|vision|omni|glm-\\d+(\\.\\d+)?v)");
    public static final String[] MODEL_IDS = {"claude-opus-5-5", "claude-sonnet-5-5", "claude-haiku-5-5", "claude-fable-5-1"};
    public static final String[] MODEL_LABELS = {"Claude Opus 5.5（默认，聪明、速度适中）", "Claude Sonnet 5.5（更快，便宜一半）", "Claude Haiku 5.5（最快最便宜，质量一般）", "Claude Fable 5.1（最强，最贵最慢）"};
    public static final String[] EFFORT_IDS = {"minimal", "low", "medium", "high"};
    public static final String[] EFFORT_LABELS = {"最低", "低", "中", "高"};

    private AutoReplyPrefs() {
    }

    public static String effortKey(String use) {
        if ("memory".equals(use)) {
            return "effort_memory";
        }
        if ("advisor".equals(use)) {
            return "effort_advisor";
        }
        return "effort";
    }

    public static String defaultEffort(String use) {
        return "advisor".equals(use) ? "medium" : "low";
    }

    public static String effort(SharedPreferences sp, String use) {
        String v = sp.getString(effortKey(use), "");
        return (v == null || v.isEmpty()) ? defaultEffort(use) : v;
    }

    public static int effortIndex(String effort) {
        if (effort != null) {
            for (int i = 0; i < EFFORT_IDS.length; i++) {
                if (EFFORT_IDS[i].equalsIgnoreCase(effort)) {
                    return i;
                }
            }
        }
        return 1;
    }

    public static int providerIndex(String id) {
        for (int i = 0; i < PROVIDER_IDS.length; i++) {
            if (PROVIDER_IDS[i].equals(id)) {
                return i;
            }
        }
        return 0;
    }

    public static boolean isVisionModel(String id) {
        if (id == null) {
            return false;
        }
        String lower = id.toLowerCase(Locale.ROOT);
        if (!lower.startsWith("gemini-") || lower.contains("tts") || lower.contains("embedding")) {
            return VISION_NAME.matcher(id).find();
        }
        return true;
    }

    public static List<String> visionChoices(SharedPreferences sp, String provider) {
        LinkedHashSet<String> out = new LinkedHashSet<>();
        if (provider.equals("anthropic")) {
            return new ArrayList(out);
        }
        String cur = sp.getString("model_vis_" + provider, "");
        if (!cur.isEmpty()) {
            out.add(cur);
        }
        out.addAll(Arrays.asList(VISION_MODELS[providerIndex(provider)]));
        for (String m : sp.getString("models_" + provider, "").split("\n")) {
            if (isVisionModel(m.trim())) {
                out.add(m.trim());
            }
        }
        return new ArrayList(out);
    }

    public static String[] visionLlm(SharedPreferences sp) {
        String[] base = llm(sp, "reply");
        int i = providerIndex(base[0]);
        String model = sp.getString("model_vis_" + base[0], "");
        if (model.isEmpty() && VISION_MODELS[i].length > 0) {
            model = VISION_MODELS[i][0];
        }
        if (base[0].equals("anthropic")) {
            model = "";
        }
        return new String[]{base[0], base[1], base[2], model};
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static String modelKey(String use, String provider) {
        switch (use) {
            case "memory":
                return "model_mem_" + provider;
            case "advisor":
                return "model_adv_" + provider;
            default:
                return "model_" + provider;
        }
    }

    public static String[] llm(SharedPreferences sp) {
        return llm(sp, "reply");
    }

    public static String[] llm(SharedPreferences sp, String use) {
        String base;
        String provider = sp.getString("provider", "anthropic");
        int i = providerIndex(provider);
        String key = sp.getString("key_" + provider, "");
        String model = sp.getString("model_" + provider, "");
        if (provider.equals("anthropic")) {
            if (key.isEmpty()) {
                key = sp.getString("api_key", "");
            }
            if (model.isEmpty()) {
                model = sp.getString("model", "claude-opus-5-5");
            }
        }
        if (model.isEmpty() && PROVIDER_DEFAULT_MODELS[i].length > 0) {
            model = PROVIDER_DEFAULT_MODELS[i][0];
        }
        if (!use.equals("reply")) {
            String own = sp.getString(modelKey(use, provider), "");
            if (!own.isEmpty()) {
                model = own;
            }
        }
        if (provider.equals("custom")) {
            base = sp.getString("custom_base_url", "");
        } else if (provider.equals("gemini")) {
            String customGemini = sp.getString("gemini_base_url", "");
            base = customGemini.isEmpty() ? PROVIDER_BASE_URLS[i] : customGemini;
        } else {
            base = PROVIDER_BASE_URLS[i];
        }
        return new String[]{provider, base, key, model};
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    public static List<String[]> parseWhitelist(String text) {
        String note = "";
        String str = "";
        String strTrim;
        List<String[]> out = new ArrayList<>();
        for (String line : text.split("\n")) {
            String l = line.trim();
            if (!l.isEmpty() && !l.startsWith("#")) {
                String[] p = l.replace((char) 65372, '|').split("\\|", 3);
                String key = p[0].trim();
                if (!key.isEmpty()) {
                    if (p.length >= 3) {
                        str = p[2];
                    } else {
                        if (p.length == 2) {
                            str = p[1];
                        } else {
                            note = "";
                        }
                        if (note.isEmpty()) {
                            note = "已告知（加入白名单即视为已告知）";
                        }
                        if (p.length >= 3) {
                            String[] strArr = new String[3];
                            strArr[0] = key;
                            if (p[1].trim().isEmpty()) {
                                strTrim = key;
                            } else {
                                strTrim = p[1].trim();
                            }
                            strArr[1] = strTrim;
                            strArr[2] = note;
                            out.add(strArr);
                        } else {
                            out.add(new String[]{key, key, note});
                        }
                    }
                    note = str.trim();
                    if (note.isEmpty()) {
                        note = "已告知（加入白名单即视为已告知）";
                    }
                    if (p.length >= 3) {
                        String[] strArr2 = new String[3];
                        strArr2[0] = key;
                        if (p[1].trim().isEmpty()) {
                            strTrim = key;
                        } else {
                            strTrim = p[1].trim();
                        }
                        strArr2[1] = strTrim;
                        strArr2[2] = note;
                        out.add(strArr2);
                    } else {
                        out.add(new String[]{key, key, note});
                    }
                }
            }
        }
        return out;
    }

    public static Set<String> parseNever(String text) {
        Set<String> out = new HashSet<>();
        for (String line : text.split("\n")) {
            String l = line.trim();
            if (!l.isEmpty() && !l.startsWith("#")) {
                out.add(l.replace((char) 65372, '|').split("\\|")[0].trim());
            }
        }
        return out;
    }
}
