package com.qq.xposedtest.coloros;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.XC_MethodHook;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageInstallerHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/coloros/PackageInstallerHook$hookMoreApkInfo$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PackageInstallerHook$hookMoreApkInfo$1$1 extends XC_MethodHook {
    final /* synthetic */ PackageInstallerHook $this_runCatching;

    PackageInstallerHook$hookMoreApkInfo$1$1(PackageInstallerHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        final Context ctx;
        Object objM3559constructorimpl = null;
        PackageInfo packageInfo;
        String str;
        String str2;
        long finalVerCode;
        Object objM3559constructorimpl2 = null;
        String apkPath;
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.thisObject;
        View view = obj instanceof View ? (View) obj : null;
        if (view == null) {
            return;
        }
        View view2 = view;
        Object apkInfo = param.args[0];
        if (apkInfo == null) {
            return;
        }
        String apkPath2 = this.$this_runCatching.findStringField(apkInfo, "g");
        String str3 = apkPath2;
        if (!(str3 == null || str3.length() == 0)) {
            PackageInstallerHook.lastApkPath = apkPath2;
        }
        if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_more_info", false, 2, null) && (ctx = view2.getContext()) != null) {
            String pkgName = this.$this_runCatching.findStringField(apkInfo, "j");
            String verName = this.$this_runCatching.findStringField(apkInfo, "i");
            long verCode = this.$this_runCatching.findLongOrIntField(apkInfo, "k");
            String str4 = apkPath2;
            if (!(str4 == null || str4.length() == 0)) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ctx.getPackageManager().getPackageArchiveInfo(apkPath2, 0));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = null;
                }
                packageInfo = (PackageInfo) objM3559constructorimpl;
            } else {
                packageInfo = null;
            }
            PackageInfo archiveInfo = packageInfo;
            if (archiveInfo == null || (str = archiveInfo.packageName) == null) {
                if (pkgName == null) {
                    return;
                } else {
                    str = pkgName;
                }
            }
            final String finalPkg = str;
            if (archiveInfo == null || (str2 = archiveInfo.versionName) == null) {
                str2 = verName == null ? "" : verName;
            }
            String finalVerName = str2;
            if (archiveInfo != null) {
                finalVerCode = Build.VERSION.SDK_INT >= 28 ? archiveInfo.getLongVersionCode() : archiveInfo.versionCode;
            } else {
                finalVerCode = verCode;
            }
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ctx.getPackageManager().getPackageInfo(finalPkg, 0));
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            PackageInfo installedInfo = (PackageInfo) objM3559constructorimpl2;
            int verId = ctx.getResources().getIdentifier("app_version", "id", ctx.getPackageName());
            TextView verTv = verId != 0 ? (TextView) view2.findViewById(verId) : null;
            if (verTv != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("包名：").append(finalPkg);
                if ((finalVerName.length() > 0) || finalVerCode > 0) {
                    apkPath = finalVerName;
                    sb.append("\n版本：").append(apkPath);
                    if (finalVerCode > 0) {
                        sb.append(" (").append(finalVerCode).append(")");
                    }
                } else {
                    apkPath = finalVerName;
                }
                if (installedInfo != null) {
                    long oldCode = Build.VERSION.SDK_INT >= 28 ? installedInfo.getLongVersionCode() : installedInfo.versionCode;
                    StringBuilder sbAppend = sb.append("\n已装：");
                    String finalVerName2 = installedInfo.versionName;
                    if (finalVerName2 == null) {
                        finalVerName2 = "";
                    }
                    sbAppend.append(finalVerName2).append(" (").append(oldCode).append(")");
                }
                if (archiveInfo != null && (applicationInfo = archiveInfo.applicationInfo) != null) {
                    sb.append("  SDK: ").append(applicationInfo.minSdkVersion).append("/").append(applicationInfo.targetSdkVersion);
                }
                verTv.setSingleLine(false);
                verTv.setMaxLines(4);
                verTv.setText(sb.toString());
                verTv.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookMoreApkInfo$1$1$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        return PackageInstallerHook$hookMoreApkInfo$1$1.afterHookedMethod$lambda$4(ctx, finalPkg, view3);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean afterHookedMethod$lambda$4(Context $ctx, String $finalPkg, View it) {
        Object systemService = $ctx.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("pkg", $finalPkg));
        }
        Toast.makeText($ctx, "已复制包名：" + $finalPkg, 0).show();
        return true;
    }
}
