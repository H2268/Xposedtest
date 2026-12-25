package com.qq.xposedtest.coloros;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorOsHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/qq/xposedtest/coloros/ColorOsHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorOsHook implements IXposedHookLoadPackage {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        String str = lpparam.packageName;
        if (str != null) {
            switch (str.hashCode()) {
                case -1196977654:
                    if (str.equals("com.oplus.ota")) {
                        OtaHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
                case -1186720938:
                    if (str.equals("com.heytap.market")) {
                        SystemAdCleanHook.INSTANCE.installMarket(lpparam);
                        break;
                    }
                    break;
                case -861391249:
                    if (str.equals("android")) {
                        AndroidFrameworkHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
                case -819462320:
                    if (str.equals("com.oplus.notificationmanager")) {
                        SystemAppsHook.INSTANCE.installNotificationManager(lpparam);
                        break;
                    }
                    break;
                case 154133778:
                    if (str.equals("com.coloros.weather2")) {
                        SystemAdCleanHook.INSTANCE.installWeather(lpparam);
                        break;
                    }
                    break;
                case 307729811:
                    if (str.equals("com.oplus.wirelesssettings")) {
                        SystemAppsHook.INSTANCE.installWirelessSettings(lpparam);
                        break;
                    }
                    break;
                case 394871662:
                    if (str.equals("com.android.packageinstaller")) {
                        PackageInstallerHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
                case 703863186:
                    if (str.equals("com.coloros.calendar")) {
                        SystemAdCleanHook.INSTANCE.installCalendar(lpparam);
                        break;
                    }
                    break;
                case 1156888975:
                    if (str.equals("com.android.settings")) {
                        SettingsHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
                case 1249988848:
                    if (str.equals("com.heytap.quicksearchbox")) {
                        SystemAdCleanHook.INSTANCE.installQuickSearch(lpparam);
                        break;
                    }
                    break;
                case 1423017949:
                    if (str.equals("com.coloros.filemanager")) {
                        FileManagerHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
                case 1471303777:
                    if (str.equals("com.oplus.securitypermission")) {
                        SystemAppsHook.INSTANCE.installSecurityPermission(lpparam);
                        break;
                    }
                    break;
                case 1698344559:
                    if (str.equals("com.android.systemui")) {
                        SystemUiHook.INSTANCE.install(lpparam);
                        break;
                    }
                    break;
            }
        }
    }
}
