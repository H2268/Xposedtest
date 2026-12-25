package com.qq.xposedtest;

import android.content.pm.ApplicationInfo;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindClass;
import org.luckypray.dexkit.query.FindMethod;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.query.matchers.FieldMatcher;
import org.luckypray.dexkit.query.matchers.FieldsMatcher;
import org.luckypray.dexkit.query.matchers.MethodMatcher;
import org.luckypray.dexkit.result.ClassData;
import org.luckypray.dexkit.result.MethodData;
import org.luckypray.dexkit.result.MethodDataList;

/* JADX INFO: compiled from: XhsFeedAdHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002J$\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0014\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0002J\u001e\u0010\"\u001a\u0004\u0018\u00010#2\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010%\u001a\u00020\u000bH\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0018\u0010)\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/qq/xposedtest/XhsFeedAdHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "noteItemBeanClass", "Ljava/lang/Class;", "adsInfoClass", "noteFeedClass", "searchNoteItemClass", "searchAdEntityClasses", "", "", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookSplashHomeFeedAds", "cl", "Ljava/lang/ClassLoader;", "hookFollowFeedBiserial", "hookSearchAdOperator", "containsNoteItemBean", "", "list", "", "filterNoteItemList", "", "source", "detectNoteAdReason", "item", "filterVideoFeedList", "detectVideoFeedAdReason", "detectSearchAdReason", "logSuspiciousKeptNote", "findFieldCached", "Ljava/lang/reflect/Field;", "clazz", "fieldName", "getObjectFieldSafe", "obj", "getStringFieldSafe", "getBooleanFieldSafe", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XhsFeedAdHook implements IXposedHookLoadPackage {
    private static final String CLS_ADS_HOME_FEED_IMPL = "com.xingin.advert.spi.AdsHomeFeedManagerServiceImpl";
    private static final String CLS_ADS_INFO = "com.xingin.entities.ad.AdsInfo";
    private static final String CLS_FOLLOW_BISERIAL_RESP = "com.xingin.xhs.homepage.followfeed.page.feed.data.entities.FollowFeedBiserialResponse";
    private static final String CLS_NOTE_FEED = "com.xingin.entities.notedetail.NoteFeed";
    private static final String CLS_NOTE_ITEM_BEAN = "com.xingin.entities.NoteItemBean";
    private static final String CLS_SEARCH_AD_OPERATOR = "com.xingin.alioth.dataengine.searchnote.dataoperator.AdTrackDataOperator";
    private static final String CLS_SEARCH_NOTE_ITEM = "com.xingin.alioth.entities.SearchNoteItem";
    private static final boolean DEBUG_LOG = false;
    private static final boolean FILTER_AD = true;
    private static final boolean FILTER_GOODS_AND_COOPERATE = true;
    private static final boolean FILTER_LIVE = true;
    private static final boolean FILTER_SURVEY_AND_PROMO = true;
    private static final String TAG = "XhsFeedAdHook";
    private static final String TARGET_PKG = "com.xingin.xhs";
    private volatile Class<?> adsInfoClass;
    private volatile Class<?> noteFeedClass;
    private volatile Class<?> noteItemBeanClass;
    private volatile Set<String> searchAdEntityClasses = SetsKt.emptySet();
    private volatile Class<?> searchNoteItemClass;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> AD_MODEL_TYPES = SetsKt.setOf(new String[]{"advertisement", "ads", "banner", "ads_brand_max", "brand_max", "ad"});
    private static final Set<String> LIVE_MODEL_TYPES = SetsKt.setOf(new String[]{"live", "live_v2", "live_operation", "live_goods_rank", "live_trailer"});
    private static final Set<String> GOODS_MODEL_TYPES = SetsKt.setOf(new String[]{"goods", "goods_card", "shop", "commerce"});
    private static final Set<String> SURVEY_AND_PROMO_MODEL_TYPES = SetsKt.setOf(new String[]{"questionnaire", "questionnaire_survey", "questionnaire_v2", "interest_selection", "event", "webview"});
    private static final AtomicInteger totalRemoved = new AtomicInteger(0);
    private static final ConcurrentHashMap<String, Field> fieldCache = new ConcurrentHashMap<>();
    private static final Object missingFieldMarker = new Object();
    private static final ConcurrentHashMap<String, Object> fieldLookupMiss = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: XhsFeedAdHook.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/qq/xposedtest/XhsFeedAdHook$Companion;", "", "<init>", "()V", "TAG", "", "TARGET_PKG", "CLS_NOTE_ITEM_BEAN", "CLS_ADS_INFO", "CLS_NOTE_FEED", "CLS_ADS_HOME_FEED_IMPL", "CLS_FOLLOW_BISERIAL_RESP", "CLS_SEARCH_AD_OPERATOR", "CLS_SEARCH_NOTE_ITEM", "AD_MODEL_TYPES", "", "LIVE_MODEL_TYPES", "GOODS_MODEL_TYPES", "SURVEY_AND_PROMO_MODEL_TYPES", "FILTER_AD", "", "FILTER_LIVE", "FILTER_GOODS_AND_COOPERATE", "FILTER_SURVEY_AND_PROMO", "totalRemoved", "Ljava/util/concurrent/atomic/AtomicInteger;", "fieldCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/reflect/Field;", "missingFieldMarker", "fieldLookupMiss", "DEBUG_LOG", "logInfo", "", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logInfo(String msg) {
            Log.i("XhsFeedAdHook", msg);
            XposedBridge.log("[XhsFeedAdHook] " + msg);
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Object objM3559constructorimpl4 = null;
        Throwable th;
        Set set;
        Object objM3559constructorimpl5 = null;
        Set set2;
        Set<String> set3;
        Object objM3559constructorimpl6 = null;
        Set set4;
        Object objM3559constructorimpl7 = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (!Intrinsics.areEqual(lpparam.packageName, "com.xingin.xhs") || !Intrinsics.areEqual(lpparam.processName, "com.xingin.xhs")) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.xingin.entities.NoteItemBean"));
        } catch (Throwable th2) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        this.noteItemBeanClass = (Class) objM3559constructorimpl;
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook2 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.xingin.entities.ad.AdsInfo"));
        } catch (Throwable th3) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        this.adsInfoClass = (Class) objM3559constructorimpl2;
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook3 = this;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.xingin.entities.notedetail.NoteFeed"));
        } catch (Throwable th4) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
            objM3559constructorimpl3 = null;
        }
        this.noteFeedClass = (Class) objM3559constructorimpl3;
        try {
            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook4 = this;
            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.xingin.alioth.entities.SearchNoteItem"));
        } catch (Throwable th5) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
            objM3559constructorimpl4 = null;
        }
        this.searchNoteItemClass = (Class) objM3559constructorimpl4;
        INSTANCE.logInfo("Injected into com.xingin.xhs (NoteItemBean=" + (this.noteItemBeanClass != null) + ", AdsInfo=" + (this.adsInfoClass != null) + ", NoteFeed=" + (this.noteFeedClass != null) + ", ad=true, live=true, goodsCoop=true, survey=true)");
        Intrinsics.checkNotNull(cl);
        hookSplashHomeFeedAds(cl);
        hookFollowFeedBiserial(cl);
        hookSearchAdOperator(cl);
        XhsEnhanceHook.INSTANCE.installDirectHooks(cl);
        ApplicationInfo applicationInfo = lpparam.appInfo;
        String apkPath = applicationInfo != null ? applicationInfo.sourceDir : null;
        String str = apkPath;
        if (str == null || str.length() == 0) {
            Log.e("XhsFeedAdHook", "sourceDir is empty, skip DexKit scan");
            return;
        }
        long startMs = System.currentTimeMillis();
        try {
            System.loadLibrary("dexkit");
            try {
                try {
                    DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(apkPath);
                    try {
                        DexKitBridge dexKitBridge = dexKitBridgeCreate;
                        FindMethod findMethod = new FindMethod();
                        MethodMatcher methodMatcher = new MethodMatcher();
                        methodMatcher.usingStrings("home feed response body is null");
                        findMethod.matcher(methodMatcher);
                        MethodDataList methodDataListFindMethod = dexKitBridge.findMethod(findMethod);
                        FindMethod findMethod2 = new FindMethod();
                        MethodMatcher methodMatcher2 = new MethodMatcher();
                        try {
                            methodMatcher2.usingStrings("flashnews_card filtered, id=");
                            findMethod2.matcher(methodMatcher2);
                            MethodDataList methodDataListFindMethod2 = dexKitBridge.findMethod(findMethod2);
                            FindMethod findMethod3 = new FindMethod();
                            MethodMatcher methodMatcher3 = new MethodMatcher();
                            methodMatcher3.usingStrings("jsonObjectMapToNoteDetail modelType：");
                            findMethod3.matcher(methodMatcher3);
                            MethodDataList methodDataListFindMethod3 = dexKitBridge.findMethod(findMethod3);
                            FindClass findClass = new FindClass();
                            findClass.searchPackages("com.xingin.alioth.entities");
                            ClassMatcher classMatcher = new ClassMatcher();
                            FieldsMatcher fieldsMatcher = new FieldsMatcher();
                            FieldMatcher fieldMatcher = new FieldMatcher();
                            try {
                                fieldMatcher.name("adsId", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                fieldsMatcher.add(fieldMatcher);
                                FieldMatcher fieldMatcher2 = new FieldMatcher();
                                fieldMatcher2.name("adsRecommend", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                fieldsMatcher.add(fieldMatcher2);
                                classMatcher.fields(fieldsMatcher);
                                findClass.matcher(classMatcher);
                                Iterable iterableFindClass = dexKitBridge.findClass(findClass);
                                Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableFindClass, 10));
                                Iterator<ClassData> it = iterableFindClass.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((ClassData) it.next()).getName());
                                }
                                Set<String> set5 = CollectionsKt.toSet((List) arrayList);
                                this.searchAdEntityClasses = set5;
                                long jCurrentTimeMillis = System.currentTimeMillis() - startMs;
                                Companion companion9 = INSTANCE;
                                MethodDataList methodDataList = methodDataListFindMethod;
                                int i = 0;
                                Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodDataList, 10));
                                Iterable<MethodData> iterable = methodDataList;
                                for (MethodData methodData : iterable) {
                                    arrayList2.add(methodData.getDeclaredClassName() + "." + methodData.getName());
                                }
                                List arrayList3 = (List) arrayList2;
                                MethodDataList methodDataList2 = methodDataListFindMethod2;
                                int i2 = 0;
                                Collection arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodDataList2, 10));
                                Iterable<MethodData> iterable2 = methodDataList2;
                                for (MethodData methodData2 : iterable2) {
                                    arrayList4.add(methodData2.getDeclaredClassName() + "." + methodData2.getName());
                                }
                                List arrayList5 = (List) arrayList4;
                                MethodDataList methodDataList3 = methodDataListFindMethod3;
                                int i3 = 0;
                                Collection arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodDataList3, 10));
                                Iterable<MethodData> iterable3 = methodDataList3;
                                for (MethodData methodData3 : iterable3) {
                                    arrayList6.add(methodData3.getDeclaredClassName() + "." + methodData3.getName());
                                }
                                companion9.logInfo("DexKit scan done in " + jCurrentTimeMillis + "ms: homeFeedMap=" + arrayList3 + ", exploreConvert=" + arrayList5 + ", videoFeedMap=" + ((List) arrayList6) + ", searchAdClasses=" + set5);
                                Set linkedHashSet = new LinkedHashSet();
                                Iterator it2 = methodDataListFindMethod.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    MethodData methodData4 = (MethodData) next;
                                    String str2 = methodData4.getDeclaredClassName() + "#" + methodData4.getName();
                                    if (linkedHashSet.add(str2)) {
                                        try {
                                            Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            final XhsFeedAdHook xhsFeedAdHook5 = this;
                                            Method methodInstance = methodData4.getMethodInstance(cl);
                                            set4 = linkedHashSet;
                                            try {
                                                XposedBridge.hookMethod(methodInstance, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$handleLoadPackage$5$4$1
                                                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                        List filtered;
                                                        Intrinsics.checkNotNullParameter(param, "param");
                                                        Object res = param.getResult();
                                                        if ((res instanceof List) && !((Collection) res).isEmpty() && XhsFeedAdHook.this.containsNoteItemBean((List) res) && (filtered = XhsFeedAdHook.this.filterNoteItemList((List) res, "HomeFeedNet")) != res) {
                                                            param.setResult(filtered);
                                                        }
                                                    }
                                                });
                                                objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked HomeFeedNet: " + methodInstance)));
                                            } catch (Throwable th6) {
                                                th = th6;
                                                Result.Companion companion11 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            set4 = linkedHashSet;
                                        }
                                        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl7);
                                        if (thM3562exceptionOrNullimpl != null) {
                                            Log.e("XhsFeedAdHook", "Failed to hook HomeFeedNet " + str2, thM3562exceptionOrNullimpl);
                                        }
                                        linkedHashSet = set4;
                                    }
                                }
                                Set linkedHashSet2 = new LinkedHashSet();
                                Iterator it3 = methodDataListFindMethod2.iterator();
                                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                while (it3.hasNext()) {
                                    Object next2 = it3.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    MethodData methodData5 = (MethodData) next2;
                                    String str3 = methodData5.getDeclaredClassName() + "#" + methodData5.getName();
                                    if (linkedHashSet2.add(str3)) {
                                        try {
                                            Result.Companion companion12 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            final XhsFeedAdHook xhsFeedAdHook6 = this;
                                            Method methodInstance2 = methodData5.getMethodInstance(cl);
                                            set2 = linkedHashSet2;
                                            try {
                                                set3 = set5;
                                                try {
                                                    XposedBridge.hookMethod(methodInstance2, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$handleLoadPackage$5$6$1
                                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                            List filtered;
                                                            Intrinsics.checkNotNullParameter(param, "param");
                                                            Object[] args = param.args;
                                                            if (args == null) {
                                                                return;
                                                            }
                                                            int length = args.length;
                                                            for (int i4 = 0; i4 < length; i4++) {
                                                                Object arg = args[i4];
                                                                if ((arg instanceof List) && !((Collection) arg).isEmpty() && XhsFeedAdHook.this.containsNoteItemBean((List) arg) && (filtered = XhsFeedAdHook.this.filterNoteItemList((List) arg, "ExploreConvert")) != arg) {
                                                                    args[i4] = filtered;
                                                                }
                                                            }
                                                        }
                                                    });
                                                    objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked ExploreConvert: " + methodInstance2)));
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    Result.Companion companion13 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                    objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                set3 = set5;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            set2 = linkedHashSet2;
                                            set3 = set5;
                                        }
                                        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl6);
                                        if (thM3562exceptionOrNullimpl2 != null) {
                                            Log.e("XhsFeedAdHook", "Failed to hook ExploreConvert " + str3, thM3562exceptionOrNullimpl2);
                                        }
                                        linkedHashSet2 = set2;
                                        set5 = set3;
                                    }
                                }
                                Set linkedHashSet3 = new LinkedHashSet();
                                Iterator it4 = methodDataListFindMethod3.iterator();
                                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                                while (it4.hasNext()) {
                                    Object next3 = it4.next();
                                    Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                    MethodData methodData6 = (MethodData) next3;
                                    String str4 = methodData6.getDeclaredClassName() + "#" + methodData6.getName();
                                    if (linkedHashSet3.add(str4)) {
                                        try {
                                            Result.Companion companion14 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            final XhsFeedAdHook xhsFeedAdHook7 = this;
                                            Method methodInstance3 = methodData6.getMethodInstance(cl);
                                            set = linkedHashSet3;
                                            try {
                                                XposedBridge.hookMethod(methodInstance3, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$handleLoadPackage$5$8$1
                                                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                        List filtered;
                                                        Intrinsics.checkNotNullParameter(param, "param");
                                                        Object res = param.getResult();
                                                        if ((res instanceof List) && ((List) res).size() > 1 && (filtered = XhsFeedAdHook.this.filterVideoFeedList((List) res)) != res) {
                                                            param.setResult(filtered);
                                                        }
                                                    }
                                                });
                                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked VideoFeedMap: " + methodInstance3)));
                                            } catch (Throwable th11) {
                                                th = th11;
                                                Result.Companion companion15 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            set = linkedHashSet3;
                                        }
                                        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                                        if (thM3562exceptionOrNullimpl3 != null) {
                                            Log.e("XhsFeedAdHook", "Failed to hook VideoFeedMap " + str4, thM3562exceptionOrNullimpl3);
                                        }
                                        linkedHashSet3 = set;
                                    }
                                }
                                XhsEnhanceHook.INSTANCE.installDexKitHooks(dexKitBridge, cl);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(dexKitBridgeCreate, null);
                            } catch (Throwable th13) {
                                th = th13;
                                try {
                                    throw th;
                                } catch (Throwable th14) {
                                    CloseableKt.closeFinally(dexKitBridgeCreate, th);
                                    throw th14;
                                }
                            }
                        } catch (Throwable ignored) {}
                    } catch (Throwable ignored) {}
                } catch (Throwable th17) {
                    Throwable t = th17;
                    Log.e("XhsFeedAdHook", "DexKit scan failed", t);
                }
            } catch (Throwable th18) {
                Throwable t = th18;
                Log.e("XhsFeedAdHook", "DexKit scan failed", t);
            }
        } catch (Throwable t) {
            Log.e("XhsFeedAdHook", "Failed to load dexkit native lib", t);
        }
    }

    private final void hookSplashHomeFeedAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.advert.spi.AdsHomeFeedManagerServiceImpl");
            Set setHookAllMethods = XposedBridge.hookAllMethods(clsLoadClass, "handleFeedDataIfNeed", new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$hookSplashHomeFeedAds$1$h1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    XhsFeedAdHook.INSTANCE.logInfo("[Splash2Pos] Blocked handleFeedDataIfNeed");
                    param.setResult((Object) null);
                }
            });
            Set setHookAllMethods2 = XposedBridge.hookAllMethods(clsLoadClass, "recordAdsNoteData", new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$hookSplashHomeFeedAds$1$h2$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    XhsFeedAdHook.INSTANCE.logInfo("[Splash2Pos] Blocked recordAdsNoteData");
                    param.setResult((Object) null);
                }
            });
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked com.xingin.advert.spi.AdsHomeFeedManagerServiceImpl (handle=" + setHookAllMethods.size() + ", record=" + setHookAllMethods2.size() + ")")));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsFeedAdHook", "Failed to hook com.xingin.advert.spi.AdsHomeFeedManagerServiceImpl: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookFollowFeedBiserial(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final XhsFeedAdHook xhsFeedAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked com.xingin.xhs.homepage.followfeed.page.feed.data.entities.FollowFeedBiserialResponse constructors (" + XposedBridge.hookAllConstructors(cl.loadClass("com.xingin.xhs.homepage.followfeed.page.feed.data.entities.FollowFeedBiserialResponse"), new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$hookFollowFeedBiserial$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    List filtered;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    if (args == null) {
                        return;
                    }
                    int length = args.length;
                    for (int i = 0; i < length; i++) {
                        Object arg = args[i];
                        if ((arg instanceof List) && !((Collection) arg).isEmpty() && XhsFeedAdHook.this.containsNoteItemBean((List) arg) && (filtered = XhsFeedAdHook.this.filterNoteItemList((List) arg, "FollowBiserial")) != arg) {
                            args[i] = filtered;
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
            Log.w("XhsFeedAdHook", "Failed to hook com.xingin.xhs.homepage.followfeed.page.feed.data.entities.FollowFeedBiserialResponse: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookSearchAdOperator(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final XhsFeedAdHook xhsFeedAdHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.alioth.dataengine.searchnote.dataoperator.AdTrackDataOperator");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XhsFeedAdHook$hookSearchAdOperator$1$callback$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    List list = TypeIntrinsics.isMutableList(objFirstOrNull) ? (List) objFirstOrNull : null;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    int dropped = 0;
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Object item = it.next();
                            String reason = XhsFeedAdHook.this.detectSearchAdReason(item);
                            if (reason != null) {
                                it.remove();
                                dropped++;
                                int total = XhsFeedAdHook.totalRemoved.incrementAndGet();
                                XhsFeedAdHook.INSTANCE.logInfo("[SearchFeed] Removed ad #" + total + " (" + reason + ")");
                            }
                        }
                    } catch (UnsupportedOperationException e) {
                    }
                }
            };
            Set setHookAllMethods = XposedBridge.hookAllMethods(clsLoadClass, "insertOrRemoveDataOnNewData", xC_MethodHook);
            Set setHookAllMethods2 = XposedBridge.hookAllMethods(clsLoadClass, "consumeNewData", xC_MethodHook);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("XhsFeedAdHook", "Hooked com.xingin.alioth.dataengine.searchnote.dataoperator.AdTrackDataOperator (insertOrRemove=" + setHookAllMethods.size() + ", consume=" + setHookAllMethods2.size() + ")")));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsFeedAdHook", "Failed to hook com.xingin.alioth.dataengine.searchnote.dataoperator.AdTrackDataOperator: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean containsNoteItemBean(List<?> list) {
        Class<?> cls = this.noteItemBeanClass;
        if (cls == null) {
            return false;
        }
        for (Object item : list) {
            if (item != null && cls.isInstance(item)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Object> filterNoteItemList(List<?> list, String source) {
        Object lastKept;
        ArrayList kept = new ArrayList(list.size());
        LinkedHashMap typeCounts = new LinkedHashMap();
        Iterator<?> it = list.iterator();
        Object lastDroppedCursor = null;
        int dropped = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object item = it.next();
            if (item != null) {
                String modelType = getStringFieldSafe(item, "modelType");
                if (modelType == null) {
                    modelType = item.getClass().getSimpleName();
                }
                LinkedHashMap linkedHashMap = typeCounts;
                Integer num = (Integer) typeCounts.get(modelType);
                linkedHashMap.put(modelType, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                String reason = detectNoteAdReason(item);
                if (reason != null) {
                    int dropped2 = dropped + 1;
                    int total = totalRemoved.incrementAndGet();
                    String title = getStringFieldSafe(item, "displayTitle");
                    if (title == null && (title = getStringFieldSafe(item, "name")) == null) {
                        title = "";
                    }
                    Object cursor = getStringFieldSafe(item, "cursorScore");
                    CharSequence str = (CharSequence) cursor;
                    if (!(str == null || StringsKt.isBlank(str))) {
                        lastDroppedCursor = cursor;
                    }
                    INSTANCE.logInfo("[" + source + "] Removed ad #" + total + " (" + reason + ") modelType=" + modelType + " title=" + StringsKt.take(title, 30));
                    dropped = dropped2;
                } else {
                    kept.add(item);
                }
            }
        }
        if (dropped == 0) {
            return (List<Object>) list;
        }
        CharSequence str2 = (CharSequence) lastDroppedCursor;
        if (!(str2 == null || StringsKt.isBlank(str2)) && !kept.isEmpty() && (lastKept = CollectionsKt.last((List<? extends Object>) kept)) != null) {
            Class<?> cls = this.noteItemBeanClass;
            if (cls != null && cls.isInstance(lastKept)) {
                String existing = getStringFieldSafe(lastKept, "cursorScore");
                String str3 = existing;
                if (str3 == null || StringsKt.isBlank(str3)) {
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        XhsFeedAdHook xhsFeedAdHook = this;
                        XposedHelpers.setObjectField(lastKept, "cursorScore", lastDroppedCursor);
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
        INSTANCE.logInfo("[" + source + "] Batch filtered: total=" + list.size() + ", dropped=" + dropped + ", kept=" + kept.size() + ", types=" + typeCounts);
        return kept;
    }

    private final String detectNoteAdReason(Object item) {
        String modelType;
        String lowerCase;
        Class<?> cls = this.adsInfoClass;
        if (cls != null && cls.isInstance(item)) {
            return "AdsInfoInstance";
        }
        String clsName = item.getClass().getName();
        if (Intrinsics.areEqual(clsName, "com.xingin.entities.NativeMediaBean")) {
            return "NativeMediaBean";
        }
        if (Intrinsics.areEqual(clsName, "com.xingin.entities.SurveyItemBean") || Intrinsics.areEqual(clsName, "com.xingin.entities.card.QuestionnaireBean") || Intrinsics.areEqual(clsName, "com.xingin.entities.card.QuestionnaireSurveyBean") || Intrinsics.areEqual(clsName, "com.xingin.entities.card.QuestionnaireSurveyDSLBean")) {
            return "SurveyInstance(" + item.getClass().getSimpleName() + ")";
        }
        Class<?> cls2 = this.noteItemBeanClass;
        if (!(cls2 != null && cls2.isInstance(item))) {
            return null;
        }
        String stringFieldSafe = getStringFieldSafe(item, "modelType");
        if (stringFieldSafe != null) {
            modelType = stringFieldSafe.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(modelType, "toLowerCase(...)");
        } else {
            modelType = null;
        }
        if (modelType == null) {
            modelType = "";
        }
        String stringFieldSafe2 = getStringFieldSafe(item, "type");
        if (stringFieldSafe2 != null) {
            lowerCase = stringFieldSafe2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String itemType = lowerCase != null ? lowerCase : "";
        if (getBooleanFieldSafe(item, "isAd")) {
            return "isAd=true";
        }
        if (getBooleanFieldSafe(item, "isShowAdTips")) {
            return "isShowAdTips=true";
        }
        if (AD_MODEL_TYPES.contains(modelType)) {
            return "adModelType=" + modelType;
        }
        Object adsInfo = getObjectFieldSafe(item, "adsInfo");
        if (adsInfo != null) {
            String adsId = getStringFieldSafe(adsInfo, "id");
            String str = adsId;
            if (!(str == null || StringsKt.isBlank(str))) {
                return "adsInfo.id=" + adsId;
            }
            String adsType = getStringFieldSafe(adsInfo, "adsType");
            String str2 = adsType;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                return "adsInfo.adsType=" + adsType;
            }
            String trackUrl = getStringFieldSafe(adsInfo, "trackUrl");
            String str3 = trackUrl;
            if (!(str3 == null || StringsKt.isBlank(str3))) {
                return "adsInfo.trackUrl";
            }
            if (getObjectFieldSafe(adsInfo, "nativeVideoAd") != null) {
                return "adsInfo.nativeVideoAd";
            }
            if (getObjectFieldSafe(adsInfo, "imageCardAd") != null) {
                return "adsInfo.imageCardAd";
            }
            if (getBooleanFieldSafe(adsInfo, "showTag")) {
                return "adsInfo.showTag=true";
            }
        }
        if (LIVE_MODEL_TYPES.contains(modelType)) {
            return "liveModelType=" + modelType;
        }
        if (Intrinsics.areEqual(itemType, "live")) {
            return "type=live";
        }
        if (getObjectFieldSafe(item, "trailerNote") != null) {
            return "liveTrailerNote";
        }
        if (GOODS_MODEL_TYPES.contains(modelType)) {
            return "goodsModelType=" + modelType;
        }
        if (getBooleanFieldSafe(item, "isGoodsNote")) {
            return "isGoodsNote=true";
        }
        if (getBooleanFieldSafe(item, "isBrand")) {
            return "isBrand=true";
        }
        Object objectFieldSafe = getObjectFieldSafe(item, "brandList");
        Collection brandList = objectFieldSafe instanceof Collection ? (Collection) objectFieldSafe : null;
        if (!(brandList == null || brandList.isEmpty())) {
            return "cooperateBinds(" + brandList.size() + ")";
        }
        Object objectFieldSafe2 = getObjectFieldSafe(item, "goodsCooperateList");
        Collection goodsCoop = objectFieldSafe2 instanceof Collection ? (Collection) objectFieldSafe2 : null;
        if (!(goodsCoop == null || goodsCoop.isEmpty())) {
            return "goodsCooperate(" + goodsCoop.size() + ")";
        }
        if (getObjectFieldSafe(item, "orderCooperate") != null) {
            return "orderCooperate";
        }
        if (getObjectFieldSafe(item, "displayGoodsInfo") != null) {
            return "displayGoodsInfo";
        }
        if (getObjectFieldSafe(item, "goodsInfo") != null) {
            return "goodsInfo";
        }
        if (getObjectFieldSafe(item, "goodsNoteV2") != null) {
            return "goodsNoteV2";
        }
        String stringFieldSafe3 = getStringFieldSafe(item, "goodsCardIcon");
        if (!(stringFieldSafe3 == null || StringsKt.isBlank(stringFieldSafe3))) {
            return "goodsCardIcon";
        }
        if (SURVEY_AND_PROMO_MODEL_TYPES.contains(modelType)) {
            return "surveyOrPromoModelType=" + modelType;
        }
        if (Intrinsics.areEqual(modelType, "image_card") && StringsKt.equals(getStringFieldSafe(item, "imageCardBizType"), "ug", true)) {
            return "ugImageCard";
        }
        String stringFieldSafe4 = getStringFieldSafe(item, "questionnaireId");
        if (!(stringFieldSafe4 == null || StringsKt.isBlank(stringFieldSafe4))) {
            return "questionnaireId";
        }
        if (getObjectFieldSafe(item, "attachQuestionnaire") != null) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XhsFeedAdHook xhsFeedAdHook = this;
                XposedHelpers.setObjectField(item, "attachQuestionnaire", (Object) null);
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (getObjectFieldSafe(item, "relatedQuestionnaire") != null) {
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XhsFeedAdHook xhsFeedAdHook2 = this;
                XposedHelpers.setObjectField(item, "relatedQuestionnaire", (Object) null);
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Object> filterVideoFeedList(List<?> list) {
        int dropped = 0;
        ArrayList kept = new ArrayList(list.size());
        int i = 0;
        for (Object item : list) {
            int index = i;
            i++;
            if (index == 0 || item == null) {
                kept.add(item);
            } else {
                String reason = detectVideoFeedAdReason(item);
                if (reason != null) {
                    dropped++;
                    int total = totalRemoved.incrementAndGet();
                    INSTANCE.logInfo("[VideoFeed] Removed ad #" + total + " (" + reason + ") class=" + item.getClass().getSimpleName());
                } else {
                    kept.add(item);
                }
            }
        }
        if (dropped == 0) {
            return (List<Object>) list;
        }
        INSTANCE.logInfo("[VideoFeed] Batch filtered: total=" + list.size() + ", dropped=" + dropped + ", kept=" + kept.size());
        return kept;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
    
        if ((r10 == null || kotlin.text.StringsKt.isBlank(r10)) == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final String detectVideoFeedAdReason(Object item) {
        String name = item.getClass().getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.contains((CharSequence) name, (CharSequence) "adsbrandmax", true) || StringsKt.contains((CharSequence) name, (CharSequence) ".advert.", true)) {
            return "adClass=" + name;
        }
        if (StringsKt.contains((CharSequence) name, (CharSequence) "questionnaire", true)) {
            return "surveyClass=" + name;
        }
        Class<?> cls = this.noteFeedClass;
        if (cls != null && cls.isInstance(item)) {
            String rawModelType = getStringFieldSafe(item, "modelType");
            String lowerModelType = rawModelType != null ? rawModelType.toLowerCase(Locale.ROOT) : "";
            String rawType = getStringFieldSafe(item, "type");
            String lowerType = rawType != null ? rawType.toLowerCase(Locale.ROOT) : "";
            if (AD_MODEL_TYPES.contains(lowerModelType)) {
                return "NoteFeed.modelType=" + lowerModelType;
            }
            Object adObj = getObjectFieldSafe(item, "ad");
            if (adObj != null) {
                String adsId = getStringFieldSafe(adObj, "adsId");
                String adsTrackUrl = getStringFieldSafe(adObj, "adsTrackUrl");
                if ((adsId != null && !StringsKt.isBlank(adsId)) || (adsTrackUrl != null && !StringsKt.isBlank(adsTrackUrl))) {
                    return "NoteFeed.ad(adsId=" + adsId + ")";
                }
            }
            if (LIVE_MODEL_TYPES.contains(lowerModelType) || Intrinsics.areEqual(lowerType, "live")) {
                return "NoteFeed.live(modelType=" + lowerModelType + ",type=" + lowerType + ")";
            }
            if (getBooleanFieldSafe(item, "isGoodsNote")) {
                return "NoteFeed.isGoodsNote";
            }
            Object cooperateBinds = getObjectFieldSafe(item, "cooperateBinds");
            if ((cooperateBinds instanceof Collection) && !((Collection<?>) cooperateBinds).isEmpty()) {
                return "NoteFeed.cooperateBinds(" + ((Collection<?>) cooperateBinds).size() + ")";
            }
            if (getObjectFieldSafe(item, "orderCooperate") != null) {
                return "NoteFeed.orderCooperate";
            }
            if (getObjectFieldSafe(item, "cooperateCard") != null) {
                return "NoteFeed.cooperateCard";
            }
            if (getObjectFieldSafe(item, "poiCooperateCard") != null) {
                return "NoteFeed.poiCooperateCard";
            }
            if (getObjectFieldSafe(item, "goodsInfo") != null) {
                return "NoteFeed.goodsInfo";
            }
            if (getObjectFieldSafe(item, "goodsCardV2") != null) {
                return "NoteFeed.goodsCardV2";
            }
            if (getObjectFieldSafe(item, "bridgeGoods") != null) {
                return "NoteFeed.bridgeGoods";
            }
            Object goodsList = getObjectFieldSafe(item, "goodsList");
            if ((goodsList instanceof Collection) && !((Collection<?>) goodsList).isEmpty()) {
                return "NoteFeed.goodsList(" + ((Collection<?>) goodsList).size() + ")";
            }
            Object videoGoodsCardList = getObjectFieldSafe(item, "videoGoodsCardList");
            if ((videoGoodsCardList instanceof Collection) && !((Collection<?>) videoGoodsCardList).isEmpty()) {
                return "NoteFeed.videoGoodsCardList(" + ((Collection<?>) videoGoodsCardList).size() + ")";
            }
            Object imageGoodsCardList = getObjectFieldSafe(item, "imageGoodsCardList");
            if ((imageGoodsCardList instanceof Collection) && !((Collection<?>) imageGoodsCardList).isEmpty()) {
                return "NoteFeed.imageGoodsCardList(" + ((Collection<?>) imageGoodsCardList).size() + ")";
            }
            if (SURVEY_AND_PROMO_MODEL_TYPES.contains(lowerModelType)) {
                return "NoteFeed.surveyOrPromo=" + lowerModelType;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String detectSearchAdReason(Object item) {
        if (item == null) {
            return null;
        }
        String clsName = item.getClass().getName();
        if (this.searchAdEntityClasses.contains(clsName)) {
            return "SearchAdEntity(" + clsName + ")";
        }
        Intrinsics.checkNotNull(clsName);
        if (com.qq.xposedtest.KtShim.Strings.startsWith$default(clsName, "com.xingin.alioth.entities.", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "SearchNoteItem", false, 2, (Object) null)) {
            String stringFieldSafe = getStringFieldSafe(item, "adsId");
            if (stringFieldSafe != null && (StringsKt.isBlank(stringFieldSafe) ^ true)) {
                return "SearchEntity.adsId=" + getStringFieldSafe(item, "adsId");
            }
        }
        if (Intrinsics.areEqual(clsName, "com.xingin.entities.GoodsItem") || com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "GoodsCardBean", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "SearchGoodsItem", false, 2, (Object) null)) {
            return "SearchGoodsEntity(" + item.getClass().getSimpleName() + ")";
        }
        if (com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "LiveCardBean", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "LiveNoteItemBean", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.endsWith$default(clsName, "SearchLiveItem", false, 2, (Object) null)) {
            return "SearchLiveEntity(" + item.getClass().getSimpleName() + ")";
        }
        if (StringsKt.contains((CharSequence) clsName, (CharSequence) "Questionnaire", true)) {
            return "SearchSurveyEntity(" + item.getClass().getSimpleName() + ")";
        }
        Class<?> cls = this.searchNoteItemClass;
        if (cls != null && cls.isInstance(item)) {
            Object adsInfo = getObjectFieldSafe(item, "adsInfo");
            if (adsInfo != null) {
                String adsId = getStringFieldSafe(adsInfo, "id");
                String str = adsId;
                if (!(str == null || StringsKt.isBlank(str))) {
                    return "SearchNoteItem.adsInfo.id=" + adsId;
                }
                if (getBooleanFieldSafe(adsInfo, "isBanner")) {
                    return "SearchNoteItem.adsInfo.isBanner";
                }
                if (getBooleanFieldSafe(adsInfo, "isGoods")) {
                    return "SearchNoteItem.adsInfo.isGoods";
                }
                if (getBooleanFieldSafe(adsInfo, "showTag")) {
                    return "SearchNoteItem.adsInfo.showTag";
                }
            }
            if (StringsKt.equals(getStringFieldSafe(item, "type"), "live", true)) {
                return "SearchNoteItem.type=live";
            }
            String stringFieldSafe2 = getStringFieldSafe(item, "goodsCardIcon");
            if (!(stringFieldSafe2 == null || StringsKt.isBlank(stringFieldSafe2))) {
                return "SearchNoteItem.goodsCardIcon";
            }
            if (getObjectFieldSafe(item, "skuInfo") != null) {
                return "SearchNoteItem.skuInfo";
            }
            if (getObjectFieldSafe(item, "capsuleSkuInfo") != null) {
                return "SearchNoteItem.capsuleSkuInfo";
            }
            if (getObjectFieldSafe(item, "attachQuestion") != null) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XhsFeedAdHook xhsFeedAdHook = this;
                    XposedHelpers.setObjectField(item, "attachQuestion", (Object) null);
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    private final void logSuspiciousKeptNote(Object item, String source) {
        boolean hasCommercialMeta;
        Class<?> cls = this.noteItemBeanClass;
        if (cls != null && cls.isInstance(item)) {
            String modelType = getStringFieldSafe(item, "modelType");
            if (modelType == null) {
                modelType = "";
            }
            boolean isTracking = getBooleanFieldSafe(item, "isAdTracking");
            boolean isBrand = getBooleanFieldSafe(item, "isBrand");
            boolean isGoods = getBooleanFieldSafe(item, "isGoodsNote");
            String cornerText = getStringFieldSafe(item, "cornerText");
            if (cornerText == null) {
                cornerText = "";
            }
            Object objectFieldSafe = getObjectFieldSafe(item, "brandList");
            Collection brandList = objectFieldSafe instanceof Collection ? (Collection) objectFieldSafe : null;
            Object objectFieldSafe2 = getObjectFieldSafe(item, "goodsCooperateList");
            Collection goodsCoop = objectFieldSafe2 instanceof Collection ? (Collection) objectFieldSafe2 : null;
            Object orderCoop = getObjectFieldSafe(item, "orderCooperate");
            Object displayGoods = getObjectFieldSafe(item, "displayGoodsInfo");
            if (brandList == null || brandList.isEmpty()) {
                if ((goodsCoop == null || goodsCoop.isEmpty()) && orderCoop == null && displayGoods == null) {
                    hasCommercialMeta = false;
                } else {
                    hasCommercialMeta = true;
                }
            } else {
                hasCommercialMeta = true;
            }
            if (!isTracking && !isBrand && !isGoods && !hasCommercialMeta) {
                if (!(modelType.length() > 0) || Intrinsics.areEqual(modelType, "note") || Intrinsics.areEqual(modelType, "live") || Intrinsics.areEqual(modelType, "live_v2")) {
                    return;
                }
            }
            String stringFieldSafe = getStringFieldSafe(item, "displayTitle");
            String title = (stringFieldSafe == null && (stringFieldSafe = getStringFieldSafe(item, "name")) == null) ? "" : stringFieldSafe;
            INSTANCE.logInfo("[" + source + "][KEPT-INFO] modelType=" + modelType + " isTracking=" + isTracking + " isBrand=" + isBrand + " isGoods=" + isGoods + " brands=" + (brandList != null ? brandList.size() : 0) + " goodsCoop=" + (goodsCoop != null ? goodsCoop.size() : 0) + " orderCoop=" + (orderCoop != null) + " dispGoods=" + (displayGoods != null) + " corner=" + cornerText + " title=" + StringsKt.take(title, 25));
        }
    }

    private final Field findFieldCached(Class<?> clazz, String fieldName) {
        String key = clazz.getName() + "#" + fieldName;
        Field field = fieldCache.get(key);
        if (field != null) {
            return field;
        }
        if (fieldLookupMiss.containsKey(key)) {
            return null;
        }
        for (Class<?> superclass = clazz; superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            try {
                Field f = superclass.getDeclaredField(fieldName);
                f.setAccessible(true);
                fieldCache.put(key, f);
                return f;
            } catch (NoSuchFieldException e) {
            }
        }
        fieldLookupMiss.put(key, missingFieldMarker);
        return null;
    }

    private final Object getObjectFieldSafe(Object obj, String fieldName) {
        Object objM3559constructorimpl = null;
        Field f = findFieldCached(obj.getClass(), fieldName);
        if (f == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f.get(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            return null;
        }
        return objM3559constructorimpl;
    }

    private final String getStringFieldSafe(Object obj, String fieldName) {
        Object objectFieldSafe = getObjectFieldSafe(obj, fieldName);
        if (objectFieldSafe instanceof String) {
            return (String) objectFieldSafe;
        }
        return null;
    }

    private final boolean getBooleanFieldSafe(Object obj, String fieldName) {
        Object objM3559constructorimpl = null;
        Field f = findFieldCached(obj.getClass(), fieldName);
        if (f == null) {
            return false;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsFeedAdHook xhsFeedAdHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(f.getBoolean(obj)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        return ((Boolean) objM3559constructorimpl).booleanValue();
    }
}
