package com.qq.xposedtest;

import android.content.pm.ApplicationInfo;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindClass;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.result.ClassData;

/* JADX INFO: compiled from: TwitterAdHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002¨\u0006\u0015"}, d2 = {"Lcom/qq/xposedtest/TwitterAdHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookListConstructors", "cl", "Ljava/lang/ClassLoader;", "className", "", "label", "hookTweetFragmentPreroll", "detectAdReason", "item", "", "extractEntryId", "dump", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TwitterAdHook implements IXposedHookLoadPackage {
    private static final String TAG = "TwitterAdHook";
    private static final String TARGET_PKG = "com.twitter.android";
    private static final AtomicInteger removedCount = new AtomicInteger(0);
    private static final AtomicInteger removedPrerollCount = new AtomicInteger(0);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Throwable th;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (!Intrinsics.areEqual(lpparam.packageName, "com.twitter.android") || !Intrinsics.areEqual(lpparam.processName, "com.twitter.android")) {
            return;
        }
        ApplicationInfo applicationInfo = lpparam.appInfo;
        String apkPath = applicationInfo != null ? applicationInfo.sourceDir : null;
        String str = apkPath;
        if (str == null || str.length() == 0) {
            Log.e("TwitterAdHook", "sourceDir is empty, skip");
            return;
        }
        long startMs = System.currentTimeMillis();
        try {
            System.loadLibrary("dexkit");
            Set<String> addEntriesClasses = new LinkedHashSet();
            Set<String> addToModuleClasses = new LinkedHashSet();
            Set<String> tweetFragmentClasses = new LinkedHashSet();
            try {
                try {
                    DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(apkPath);
                    try {
                        DexKitBridge dexKitBridge = dexKitBridgeCreate;
                        FindClass findClass = new FindClass();
                        ClassMatcher classMatcher = new ClassMatcher();
                        classMatcher.usingStrings("OnTimelineAddEntries(entries=");
                        findClass.matcher(classMatcher);
                        Iterable iterableFindClass = dexKitBridge.findClass(findClass);
                        Iterator<ClassData> it = iterableFindClass.iterator();
                        while (it.hasNext()) {
                            try {
                                Iterable iterable = iterableFindClass;
                                addEntriesClasses.add(((ClassData) it.next()).getName());
                                iterableFindClass = iterable;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(dexKitBridgeCreate, th);
                                    throw th3;
                                }
                            }
                        }
                        FindClass findClass2 = new FindClass();
                        ClassMatcher classMatcher2 = new ClassMatcher();
                        try {
                            classMatcher2.usingStrings("OnTimelineAddToModule(module_entry_id=");
                            findClass2.matcher(classMatcher2);
                            Iterable iterableFindClass2 = dexKitBridge.findClass(findClass2);
                            Iterator<ClassData> it2 = iterableFindClass2.iterator();
                            while (it2.hasNext()) {
                                addToModuleClasses.add(((ClassData) it2.next()).getName());
                            }
                            FindClass findClass3 = new FindClass();
                            ClassMatcher classMatcher3 = new ClassMatcher();
                            classMatcher3.usingStrings("TimelineTweetFragment(tweet_results=");
                            findClass3.matcher(classMatcher3);
                            Iterable iterableFindClass3 = dexKitBridge.findClass(findClass3);
                            Iterator<ClassData> it3 = iterableFindClass3.iterator();
                            while (it3.hasNext()) {
                                tweetFragmentClasses.add(((ClassData) it3.next()).getName());
                            }
                            TwitterTranslateHook twitterTranslateHook = TwitterTranslateHook.INSTANCE;
                            ClassLoader classLoader = lpparam.classLoader;
                            Intrinsics.checkNotNullExpressionValue(classLoader, "classLoader");
                            twitterTranslateHook.install(dexKitBridge, classLoader);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(dexKitBridgeCreate, null);
                            long cost = System.currentTimeMillis() - startMs;
                            Log.i("TwitterAdHook", "DexKit scan done in " + cost + "ms: AddEntries=" + addEntriesClasses + ", AddToModule=" + addToModuleClasses + ", TweetFragment=" + tweetFragmentClasses);
                            ClassLoader cl = lpparam.classLoader;
                            for (String str2 : addEntriesClasses) {
                                Intrinsics.checkNotNull(cl);
                                hookListConstructors(cl, str2, "AddEntries");
                            }
                            for (String str3 : addToModuleClasses) {
                                Intrinsics.checkNotNull(cl);
                                hookListConstructors(cl, str3, "AddToModule");
                            }
                            for (String str4 : tweetFragmentClasses) {
                                Intrinsics.checkNotNull(cl);
                                hookTweetFragmentPreroll(cl, str4);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                    } catch (Throwable ignored) {}
                } catch (Throwable th6) {
                    Throwable t = th6;
                    Log.e("TwitterAdHook", "DexKit scan failed", t);
                }
            } catch (Throwable th7) {
                Throwable t = th7;
                Log.e("TwitterAdHook", "DexKit scan failed", t);
            }
        } catch (Throwable t) {
            Log.e("TwitterAdHook", "Failed to load dexkit native lib", t);
        }
    }

    private final void hookListConstructors(ClassLoader cl, String className, final String label) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final TwitterAdHook twitterAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("TwitterAdHook", "Hooked " + label + " constructors: " + className + " (count=" + XposedBridge.hookAllConstructors(cl.loadClass(className), new XC_MethodHook() { // from class: com.qq.xposedtest.TwitterAdHook$hookListConstructors$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    if (args == null) {
                        return;
                    }
                    int length = args.length;
                    for (int i = 0; i < length; i++) {
                        Object arg = args[i];
                        if ((arg instanceof List) && !((Collection) arg).isEmpty()) {
                            int dropped = 0;
                            ArrayList filtered = new ArrayList(((List) arg).size());
                            for (Object item : (List) arg) {
                                String reason = TwitterAdHook.this.detectAdReason(item);
                                if (reason != null) {
                                    dropped++;
                                    int total = TwitterAdHook.removedCount.incrementAndGet();
                                    Log.i("TwitterAdHook", "[" + label + "] Removed ad #" + total + " (" + reason + ")");
                                } else {
                                    filtered.add(item);
                                }
                            }
                            if (dropped > 0) {
                                args[i] = filtered;
                            }
                        }
                    }
                }
            }).size() + ")")));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.e("TwitterAdHook", "Failed to hook " + label + ": " + className, thM3562exceptionOrNullimpl);
        }
    }

    private final void hookTweetFragmentPreroll(ClassLoader cl, String className) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            TwitterAdHook twitterAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("TwitterAdHook", "Hooked TweetFragment constructors: " + className + " (count=" + XposedBridge.hookAllConstructors(cl.loadClass(className), new XC_MethodHook() { // from class: com.qq.xposedtest.TwitterAdHook$hookTweetFragmentPreroll$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl2 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    if (args == null) {
                        return;
                    }
                    int length = args.length;
                    for (int i = 0; i < length; i++) {
                        Object arg = args[i];
                        if (arg != null) {
                            try {
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(arg.toString());
                            } catch (Throwable th) {
                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                objM3559constructorimpl2 = null;
                            }
                            String s = (String) objM3559constructorimpl2;
                            if (s != null && (com.qq.xposedtest.KtShim.Strings.startsWith$default(s, "Preroll_metadata(", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(s, "PrerollMetadata(", false, 2, (Object) null))) {
                                args[i] = null;
                                int total = TwitterAdHook.removedPrerollCount.incrementAndGet();
                                Log.i("TwitterAdHook", "[TweetFragment] Cleared video preroll ad #" + total);
                            }
                        }
                    }
                }
            }).size() + ")")));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.e("TwitterAdHook", "Failed to hook TweetFragment: " + className, thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String detectAdReason(Object item) {
        Object objM3559constructorimpl = null;
        if (item == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            TwitterAdHook twitterAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(item.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        String dump = (String) objM3559constructorimpl;
        if (dump == null) {
            return null;
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) dump, (CharSequence) "promoted_metadata=Promoted_metadata(", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) dump, (CharSequence) "timelinePromotedMetadataFragment=", false, 2, (Object) null)) {
            return "promoted_metadata | " + extractEntryId(dump);
        }
        String entryId = extractEntryId(dump);
        if (entryId != null) {
            String lower = entryId.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(lower, "promoted-", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(lower, "promotedtweet", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(lower, "promoted_", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lower, (CharSequence) "-promoted-", false, 2, (Object) null)) {
                return "entry_id=" + entryId;
            }
        }
        return null;
    }

    private final String extractEntryId(String dump) {
        String[] strArr = {"entry_id=", "entryId="};
        for (int i = 0; i < 2; i++) {
            String key = strArr[i];
            int idx = com.qq.xposedtest.KtShim.Strings.indexOf$default((CharSequence) dump, key, 0, false, 6, (Object) null);
            if (idx >= 0) {
                int start = idx + key.length();
                int end = com.qq.xposedtest.KtShim.Strings.indexOfAny$default((CharSequence) dump, new char[]{',', ')', ' '}, start, false, 4, (Object) null);
                if (end == -1) {
                    end = Math.min(dump.length(), start + 64);
                }
                String strSubstring = dump.substring(start, end);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }
}
