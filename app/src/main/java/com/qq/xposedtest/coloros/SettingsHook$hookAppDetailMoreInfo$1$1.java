package com.qq.xposedtest.coloros;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/coloros/SettingsHook$hookAppDetailMoreInfo$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsHook$hookAppDetailMoreInfo$1$1 extends XC_MethodHook {
    SettingsHook$hookAppDetailMoreInfo$1$1() {
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        Object obj;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Object objM3559constructorimpl4 = null;
        Intrinsics.checkNotNullParameter(param, "param");
        if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "settings_app_detail_info", false, 2, null)) {
            Object[] args = param.args;
            Intrinsics.checkNotNullExpressionValue(args, "args");
            int length = args.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = args[i];
                if (obj instanceof PackageInfo) {
                    break;
                } else {
                    i++;
                }
            }
            PackageInfo pi = obj instanceof PackageInfo ? (PackageInfo) obj : null;
            if (pi == null) {
                return;
            }
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.getObjectField(param.thisObject, "mHeader"));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            if (objM3559constructorimpl == null) {
                return;
            }
            Object headerPref = objM3559constructorimpl;
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Object objCallMethod = XposedHelpers.callMethod(headerPref, "getContext", new Object[0]);
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof Context ? (Context) objCallMethod : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            final Context ctx = (Context) objM3559constructorimpl2;
            if (ctx == null) {
                return;
            }
            Resources res = ctx.getResources();
            int summaryId = res.getIdentifier("entity_header_summary", "id", ctx.getPackageName());
            if (summaryId == 0) {
                return;
            }
            try {
                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Object objCallMethod2 = XposedHelpers.callMethod(headerPref, "findViewById", new Object[]{Integer.valueOf(summaryId)});
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod2 instanceof TextView ? (TextView) objCallMethod2 : null);
            } catch (Throwable th3) {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                objM3559constructorimpl3 = null;
            }
            TextView summaryTv = (TextView) objM3559constructorimpl3;
            if (summaryTv == null) {
                return;
            }
            final String packageName = pi.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            long verCode = Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode;
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
            String firstTime = pi.firstInstallTime > 0 ? fmt.format(new Date(pi.firstInstallTime)) : "-";
            String updateTime = pi.lastUpdateTime > 0 ? fmt.format(new Date(pi.lastUpdateTime)) : "-";
            try {
                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Build.VERSION.SDK_INT >= 30 ? ctx.getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName() : ctx.getPackageManager().getInstallerPackageName(packageName));
            } catch (Throwable th4) {
                Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
            }
            String str = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4) ? null : objM3559constructorimpl4);
            if (str == null) {
                str = "";
            }
            String str2 = str;
            if (str2.length() == 0) {
                str2 = "未知/本地";
            }
            String installer = str2;
            StringBuilder sb = new StringBuilder();
            sb.append("包名：").append(packageName);
            StringBuilder sbAppend = sb.append("\n版本：");
            String str3 = pi.versionName;
            sbAppend.append(str3 != null ? str3 : "").append(" (").append(verCode).append(")");
            sb.append("\n安装：").append(firstTime);
            if (!Intrinsics.areEqual(updateTime, firstTime)) {
                sb.append(" · 更新：").append(updateTime);
            }
            sb.append("\n来源：").append(installer);
            ApplicationInfo applicationInfo = pi.applicationInfo;
            if (applicationInfo != null) {
                sb.append(" · SDK ").append(applicationInfo.minSdkVersion).append("/").append(applicationInfo.targetSdkVersion);
            }
            summaryTv.setVisibility(0);
            summaryTv.setSingleLine(false);
            summaryTv.setMaxLines(6);
            summaryTv.setText(sb.toString());
            summaryTv.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qq.xposedtest.coloros.SettingsHook$hookAppDetailMoreInfo$1$1$$ExternalSyntheticLambda0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return SettingsHook$hookAppDetailMoreInfo$1$1.afterHookedMethod$lambda$7(ctx, packageName, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean afterHookedMethod$lambda$7(Context $ctx, String $pkg, View it) {
        Object systemService = $ctx.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("pkg", $pkg));
        }
        Toast.makeText($ctx, "已复制包名：" + $pkg, 0).show();
        return true;
    }
}
