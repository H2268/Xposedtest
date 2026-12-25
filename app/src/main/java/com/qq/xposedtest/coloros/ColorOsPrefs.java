package com.qq.xposedtest.coloros;

import com.qq.xposedtest.RemotePrefs;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorOsPrefs.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u00019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u000206R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u00102¨\u0006:"}, d2 = {"Lcom/qq/xposedtest/coloros/ColorOsPrefs;", "", "<init>", "()V", "MODULE_PACKAGE", "", "FILE", "PKG_SKIP_SCAN", "PKG_NO_ADS", "PKG_MORE_INFO", "PKG_AUTO_DELETE_APK", "SYSUI_CLOCK_SECONDS", "SYSUI_HIDE_DEV_MODE", "SYSUI_NO_HIGH_VOL", "SYSUI_NO_USB_DIALOG", "SYSUI_CHARGE_WATTAGE", "SYSUI_CLEAR_ONGOING_NOTIF", "FW_DISABLE_FLAG_SECURE", "FW_NO_72H_PWD", "FW_NO_ADB_CONFIRM", "FW_NO_CLIPBOARD_TOAST", "FW_ALLOW_DOWNGRADE", "FW_REDIRECT_BROWSER", "APP_NOTIF_UNLOCK", "APP_PERM_ALWAYS_ALLOW", "APP_WIFI_GATEWAY", "OTA_LOCAL_INSTALL", "OTA_NO_LOCAL_VERIFY", "OTA_NO_AUTO_DOWNLOAD", "OTA_NO_SUCCESS_NOTIFY", "SETTINGS_DISABLE_SYS_APP", "SETTINGS_APP_DETAIL_INFO", "FILE_NO_NAME_LIMIT", "AD_WEATHER_CLEAN", "AD_WEATHER_NO_BROWSER", "AD_CALENDAR_CLEAN", "AD_MARKET_CLEAN", "AD_SEARCH_CLEAN", "GLOBAL_ANTI_SHAKE_AD", "POWER_SAVE_XHS_BILI", "XUNLEI_NO_ADS", "XUNLEI_CAST_UNLOCK", "ITEMS", "", "Lcom/qq/xposedtest/coloros/ColorOsPrefs$ToggleItem;", "getITEMS", "()Ljava/util/List;", "remotePrefs", "Lcom/qq/xposedtest/RemotePrefs;", "getRemotePrefs", "()Lcom/qq/xposedtest/RemotePrefs;", "remotePrefs$delegate", "Lkotlin/Lazy;", "enabled", "", "key", "defaultValue", "ToggleItem", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorOsPrefs {
    public static final String AD_CALENDAR_CLEAN = "ad_calendar_clean";
    public static final String AD_MARKET_CLEAN = "ad_market_clean";
    public static final String AD_SEARCH_CLEAN = "ad_search_clean";
    public static final String AD_WEATHER_CLEAN = "ad_weather_clean";
    public static final String AD_WEATHER_NO_BROWSER = "ad_weather_no_browser";
    public static final String APP_NOTIF_UNLOCK = "app_notif_unlock";
    public static final String APP_PERM_ALWAYS_ALLOW = "app_perm_always_allow";
    public static final String APP_WIFI_GATEWAY = "app_wifi_gateway";
    public static final String FILE = "coloros_enhance";
    public static final String FILE_NO_NAME_LIMIT = "file_no_name_limit";
    public static final String FW_ALLOW_DOWNGRADE = "fw_allow_downgrade";
    public static final String FW_DISABLE_FLAG_SECURE = "fw_disable_flag_secure";
    public static final String FW_NO_72H_PWD = "fw_no_72h_pwd";
    public static final String FW_NO_ADB_CONFIRM = "fw_no_adb_confirm";
    public static final String FW_NO_CLIPBOARD_TOAST = "fw_no_clipboard_toast";
    public static final String FW_REDIRECT_BROWSER = "fw_redirect_browser";
    public static final String GLOBAL_ANTI_SHAKE_AD = "global_anti_shake_ad";
    private static final List<ToggleItem> ITEMS;
    public static final String MODULE_PACKAGE = "com.qq.xposedtest";
    public static final String OTA_LOCAL_INSTALL = "ota_local_install";
    public static final String OTA_NO_AUTO_DOWNLOAD = "ota_no_auto_download";
    public static final String OTA_NO_LOCAL_VERIFY = "ota_no_local_verify";
    public static final String OTA_NO_SUCCESS_NOTIFY = "ota_no_success_notify";
    public static final String PKG_AUTO_DELETE_APK = "pkg_auto_delete_apk";
    public static final String PKG_MORE_INFO = "pkg_more_info";
    public static final String PKG_NO_ADS = "pkg_no_ads";
    public static final String PKG_SKIP_SCAN = "pkg_skip_scan";
    public static final String POWER_SAVE_XHS_BILI = "power_save_xhs_bili";
    public static final String SETTINGS_APP_DETAIL_INFO = "settings_app_detail_info";
    public static final String SETTINGS_DISABLE_SYS_APP = "settings_disable_sys_app";
    public static final String SYSUI_CHARGE_WATTAGE = "sysui_charge_wattage";
    public static final String SYSUI_CLEAR_ONGOING_NOTIF = "sysui_clear_ongoing_notif";
    public static final String SYSUI_CLOCK_SECONDS = "sysui_clock_seconds";
    public static final String SYSUI_HIDE_DEV_MODE = "sysui_hide_dev_mode";
    public static final String SYSUI_NO_HIGH_VOL = "sysui_no_high_vol";
    public static final String SYSUI_NO_USB_DIALOG = "sysui_no_usb_dialog";
    public static final String XUNLEI_CAST_UNLOCK = "xunlei_cast_unlock";
    public static final String XUNLEI_NO_ADS = "xunlei_no_ads";
    public static final ColorOsPrefs INSTANCE = new ColorOsPrefs();

    /* JADX INFO: renamed from: remotePrefs$delegate, reason: from kotlin metadata */
    private static final Lazy remotePrefs = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.coloros.ColorOsPrefs$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ColorOsPrefs.remotePrefs_delegate$lambda$0();
        }
    });

    private ColorOsPrefs() {
    }

    /* JADX INFO: compiled from: ColorOsPrefs.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/qq/xposedtest/coloros/ColorOsPrefs$ToggleItem;", "", "group", "", "key", "title", "desc", "defaultValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getGroup", "()Ljava/lang/String;", "getKey", "getTitle", "getDesc", "getDefaultValue", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ToggleItem {
        private final boolean defaultValue;
        private final String desc;
        private final String group;
        private final String key;
        private final String title;

        public static /* synthetic */ ToggleItem copy$default(ToggleItem toggleItem, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toggleItem.group;
            }
            if ((i & 2) != 0) {
                str2 = toggleItem.key;
            }
            if ((i & 4) != 0) {
                str3 = toggleItem.title;
            }
            if ((i & 8) != 0) {
                str4 = toggleItem.desc;
            }
            if ((i & 16) != 0) {
                z = toggleItem.defaultValue;
            }
            boolean z2 = z;
            String str5 = str3;
            return toggleItem.copy(str, str2, str5, str4, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.group;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String component3() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String component4() {
            return this.desc;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean component5() {
            return this.defaultValue;
        }

        public final ToggleItem copy(String group, String key, String title, String desc, boolean defaultValue) {
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new ToggleItem(group, key, title, desc, defaultValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToggleItem)) {
                return false;
            }
            ToggleItem toggleItem = (ToggleItem) other;
            return Intrinsics.areEqual(this.group, toggleItem.group) && Intrinsics.areEqual(this.key, toggleItem.key) && Intrinsics.areEqual(this.title, toggleItem.title) && Intrinsics.areEqual(this.desc, toggleItem.desc) && this.defaultValue == toggleItem.defaultValue;
        }

        public int hashCode() {
            return (((((((this.group.hashCode() * 31) + this.key.hashCode()) * 31) + this.title.hashCode()) * 31) + this.desc.hashCode()) * 31) + Boolean.hashCode(this.defaultValue);
        }

        public String toString() {
            return "ToggleItem(group=" + this.group + ", key=" + this.key + ", title=" + this.title + ", desc=" + this.desc + ", defaultValue=" + this.defaultValue + ")";
        }

        public ToggleItem(String group, String key, String title, String desc, boolean defaultValue) {
            Intrinsics.checkNotNullParameter(group, "group");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.group = group;
            this.key = key;
            this.title = title;
            this.desc = desc;
            this.defaultValue = defaultValue;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ToggleItem(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) == 0 ? z : true);
        }

        public final String getGroup() {
            return this.group;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final boolean getDefaultValue() {
            return this.defaultValue;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        ITEMS = CollectionsKt.listOf(new ToggleItem[]{new ToggleItem("软件包安装程序", "pkg_skip_scan", "跳过安装安全扫描与风险提醒", "跳过应用安装器重定向（个人信息收集提醒）与恶意行为风险扫描，直达原生安装页", false, 16, null), new ToggleItem("软件包安装程序", "pkg_no_ads", "去除安装页推荐广告", "隐藏安装完成页与应用商店推荐卡片", false, 16, null), new ToggleItem("软件包安装程序", "pkg_more_info", "显示详细 APK 包信息", "展示包名、versionCode 与已装版本对比，长按可复制包名", false, 16, null), new ToggleItem("软件包安装程序", "pkg_auto_delete_apk", "安装完成后自动删除安装包", "通过系统安装器安装成功后自动删除外部存储中的原 APK 文件（默认关闭，按需开启）", false), new ToggleItem("系统界面 (SystemUI)", "sysui_clock_seconds", "状态栏与控制中心显示秒", "利用系统原生秒数引擎常驻显示 HH:mm:ss", false, 16, null), new ToggleItem("系统界面 (SystemUI)", "sysui_hide_dev_mode", "隐藏状态栏开发者模式提示", "关闭状态栏顶部的开发者选项提醒条", false, 16, null), new ToggleItem("系统界面 (SystemUI)", "sysui_no_high_vol", "去除耳机高音量警告弹窗", "调高音量时不弹安全警告且不触发亮屏震动", false, 16, null), new ToggleItem("系统界面 (SystemUI)", "sysui_no_usb_dialog", "去除 USB 连接方式弹窗", "插线时不自动弹出传输方式选择框（下拉通知栏仍可切）", false, 16, null), new ToggleItem("系统界面 (SystemUI)", "sysui_charge_wattage", "锁屏强制显示充电功率", "当底层有原始瓦数数据时在锁屏动画上强制显示 W 数", false, 16, defaultConstructorMarker), new ToggleItem("系统界面 (SystemUI)", "sysui_clear_ongoing_notif", "允许清除第三方常驻通知", "通知栏可直接滑动清除第三方 App 的顽固常驻通知，保留系统核心通知", false, 16, null), new ToggleItem("系统框架 (android)", "fw_disable_flag_secure", "解除禁止截屏 / 录屏", "绕过 FLAG_SECURE 限制，银行/隐私界面可正常截屏录屏", false, 16, null), new ToggleItem("系统框架 (android)", "fw_no_72h_pwd", "去除 72 小时密码验证", "不再每隔 72 小时强制要求输入锁屏密码", false, 16, null), new ToggleItem("系统框架 (android)", "fw_no_adb_confirm", "去除 ADB 安装确认弹窗", "通过 ADB/无线调试安装应用时直接放行，无需手动确认", false, 16, null), new ToggleItem("系统框架 (android)", "fw_no_clipboard_toast", "去除剪贴板粘贴提示 Toast", "静默屏蔽“xxx 粘贴了剪贴板”悬浮提示，不干扰复制粘贴操作（需重启生效）", false, 16, null), new ToggleItem("系统框架 (android)", "fw_allow_downgrade", "允许应用降级安装", "跳过系统包管理器的版本号降级校验，可直接覆盖安装旧版本 APK（需重启生效）", false, 16, null), new ToggleItem("系统框架 (android)", "fw_redirect_browser", "拦截强制跳转自带浏览器", "外部应用强拉系统浏览器打开网页时，自动清除包名限制交由默认浏览器（如 Via）打开（需重启生效）", false, 16, null), new ToggleItem("系统应用增强", "app_notif_unlock", "解除通知管理关闭限制", "通知管理中允许关闭系统应用及受保护渠道的通知", false, 16, null), new ToggleItem("系统应用增强", "app_perm_always_allow", "应用跳转弹窗显示「始终允许」", "跨应用跳转确认弹窗恢复「始终允许」复选框", false, 16, defaultConstructorMarker), new ToggleItem("系统应用增强", "app_wifi_gateway", "Wi-Fi 详情显示网关地址", "在已连接 Wi-Fi 的 IP 地址下方追加显示 IPv4 网关", false, 16, null), new ToggleItem("软件更新 (com.oplus.ota)", "ota_local_install", "一键启用本地安装入口", "无需开开发者模式，软件更新右上角常驻显示「本地安装」", false, 16, null), new ToggleItem("软件更新 (com.oplus.ota)", "ota_no_local_verify", "去除本地升级包校验", "本地安装全量包时跳过证书校验", false, 16, null), new ToggleItem("软件更新 (com.oplus.ota)", "ota_no_auto_download", "禁止后台自动下载更新", "拦截 OTA 后台静默自动下载任务", false, 16, null), new ToggleItem("软件更新 (com.oplus.ota)", "ota_no_success_notify", "去除升级成功通知", "系统更新完成后不再弹出升级成功提醒", false, 16, null), new ToggleItem("设置与文件管理", "settings_disable_sys_app", "允许停用系统应用", "解除系统应用停用与强行停止按钮的灰色锁定", false, 16, null), new ToggleItem("设置与文件管理", "settings_app_detail_info", "应用详情显示包名与安装信息", "展示包名、版本码、安装/更新时间、来源与 SDK，长按可复制包名", false, 16, null), new ToggleItem("设置与文件管理", "file_no_name_limit", "文件管理解除文件名长度限制", "压缩、重命名、标签与保存文件时放宽字数限制至 255", false, 16, null), new ToggleItem("自带应用去广告", "ad_weather_clean", "天气去除开屏与内置广告", "关闭天气 App 广告集成开关", false, 16, defaultConstructorMarker), new ToggleItem("自带应用去广告", "ad_weather_no_browser", "天气禁止跳转浏览器", "拦截天气页面误触跳转到外部浏览器", false, 16, null), new ToggleItem("自带应用去广告", "ad_calendar_clean", "日历去除信息流与推荐卡片", "隐藏黄历/节假日/星座页信息流网页与推荐横幅", false, 16, null), new ToggleItem("自带应用去广告", "ad_market_clean", "软件商店去除开屏与推荐卡片", "清空商店开屏广告并隐藏推荐应用卡片", false, 16, null), new ToggleItem("自带应用去广告", "ad_search_clean", "全局搜索去除应用推荐卡片", "隐藏热门应用推荐与未安装应用建议模块", false, 16, null), new ToggleItem("通用体验净化", "global_anti_shake_ad", "全局屏蔽摇一摇 / 扭一扭开屏广告", "拦截广告 SDK 及冷启动前 6 秒内的摇一摇传感器注册，保留自动旋转屏幕", false, 16, null), new ToggleItem("通用体验净化", "power_save_xhs_bili", "小红书 & B 站轻量后台省电", "退后台 3 秒自动暂停运动传感器，拦截后台 Wi-Fi 扫描与持续定位轮询，不影响音频播放", false, 16, null), new ToggleItem("迅雷增强 (com.xunlei.downloadprovider)", "xunlei_no_ads", "迅雷去广告", "屏蔽迅雷下载页、详情页 Banner 与插屏广告", false, 16, null), new ToggleItem("迅雷增强 (com.xunlei.downloadprovider)", "xunlei_cast_unlock", "迅雷解除投屏白名单限制", "绕过播放本地剧投屏时的白名单拦截", false, 16, null)});
    }

    public final List<ToggleItem> getITEMS() {
        return ITEMS;
    }

    private final RemotePrefs getRemotePrefs() {
        return (RemotePrefs) remotePrefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemotePrefs remotePrefs_delegate$lambda$0() {
        return RemotePrefs.INSTANCE.of("coloros_enhance");
    }

    public static /* synthetic */ boolean enabled$default(ColorOsPrefs colorOsPrefs, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return colorOsPrefs.enabled(str, z);
    }

    public final boolean enabled(String key, boolean defaultValue) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(getRemotePrefs().getBoolean(key, defaultValue)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolValueOf = Boolean.valueOf(defaultValue);
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = boolValueOf;
        }
        return ((Boolean) objM3559constructorimpl).booleanValue();
    }
}
