package com.qq.xposedtest;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class DouyinSkipPromoHook implements IXposedHookLoadPackage {
    private static final int CACHE_MAX = 200;
    private static final String CLS_FEED_ITEM_LIST = "com.ss.android.ugc.aweme.feed.model.FeedItemList";
    private static final String CLS_PLAYER_MANAGER = "com.ss.android.ugc.aweme.video.PlayerManager";
    private static final String CLS_PROGRESS_DELEGATE = "com.ss.android.ugc.aweme.video.simplayer.listener.base.OnUIPlayListenerDelegate";
    private static final String CLS_PROGRESS_SIMKIT = "com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl";
    private static final boolean DEBUG_DUMP_CHAPTERS = false;
    private static final String GUARD_FIELD = "dySkipPromoProcessedSig";
    private static final long MIN_PROMO_MS = 1500;
    private static final String[] PROMO_KEYWORDS = {"推广", "广告", "带货", "购物", "商品", "恰饭", "商单", "赞助", "口播", "广子", "金主", "硬广", "软广", "插播", "好物"};
    private static final boolean SKIP_ENABLED = true;
    private static final long SKIP_MARGIN_MS = 200;
    private static final String TAG = "DySkipPromo";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private final Map<String, Boolean> dumped;
    private final AtomicBoolean hooked = new AtomicBoolean(false);
    private volatile String lastProgressAid;
    private volatile String lastSkipAid;
    private volatile long lastSkipAt;
    private volatile long lastSkipTo;
    private volatile Handler main;
    private Class<?> playerManagerCls;
    private final Map<String, List<long[]>> promoByAid;

    public DouyinSkipPromoHook() {
        int i = 16;
        float f = 0.75f;
        boolean z = false;
        this.promoByAid = new LinkedHashMap<String, List<long[]>>(i, f, z) { // from class: com.qq.xposedtest.DouyinSkipPromoHook.1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, List<long[]>> eldest) {
                return size() > 200;
            }
        };
        this.dumped = new LinkedHashMap<String, Boolean>(i, f, z) { // from class: com.qq.xposedtest.DouyinSkipPromoHook.2
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                return size() > 200;
            }
        };
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.ss.android.ugc.aweme".equals(lpparam.packageName) || !"com.ss.android.ugc.aweme".equals(lpparam.processName) || !this.hooked.compareAndSet(false, true)) {
            return;
        }
        log("已注入 " + lpparam.processName + " (SKIP_ENABLED=true)");
        ClassLoader cl = lpparam.classLoader;
        try {
            this.playerManagerCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.video.PlayerManager", cl);
        } catch (Throwable t) {
            log("找不到 PlayerManager,无法 seek: " + t);
        }
        try {
            hookFeed(cl);
        } catch (Throwable t2) {
            log("hookFeed 异常: " + t2);
        }
        try {
            hookProgress(cl);
        } catch (Throwable t3) {
            log("hookProgress 异常: " + t3);
        }
    }

    private Handler main() {
        if (this.main == null) {
            synchronized (this) {
                if (this.main == null) {
                    this.main = new Handler(Looper.getMainLooper());
                }
            }
        }
        return this.main;
    }

    private void hookFeed(ClassLoader cl) {
        XC_MethodHook h = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinSkipPromoHook.3
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object r = param.getResult();
                if (r instanceof List) {
                    DouyinSkipPromoHook.this.scanFeedList((List) r);
                }
            }
        };
        String[] strArr = {"getItems", "getItemsP", "getItemsNotNull"};
        for (int i = 0; i < 3; i++) {
            String m = strArr[i];
            try {
                XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.feed.model.FeedItemList", cl, m, new Object[]{h});
            } catch (Throwable t) {
                log("hook FeedItemList." + m + " 失败: " + t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scanFeedList(List<?> list) {
        if (list.isEmpty()) {
            return;
        }
        long sigNow = listSignature(list);
        try {
            Object mark = XposedHelpers.getAdditionalInstanceField(list, "dySkipPromoProcessedSig");
            if ((mark instanceof Long) && ((Long) mark).longValue() == sigNow) {
                return;
            }
        } catch (Throwable th) {
        }
        try {
            for (Object aweme : list) {
                indexChapters(aweme);
            }
            XposedHelpers.setAdditionalInstanceField(list, "dySkipPromoProcessedSig", Long.valueOf(sigNow));
        } catch (Throwable th2) {
        }
    }

    private static long listSignature(List<?> list) {
        int size = list.size();
        int tail = 0;
        if (size > 0) {
            try {
                tail = System.identityHashCode(list.get(size - 1));
            } catch (Throwable th) {
            }
        }
        return (((long) size) << 32) | (((long) tail) & 4294967295L);
    }

    private void indexChapters(Object aweme) {
        String aid;
        long j;
        if (aweme == null || (aid = str(call(aweme, "getAid"))) == null) {
            return;
        }
        synchronized (this.promoByAid) {
            if (this.promoByAid.containsKey(aid)) {
                return;
            }
            Object listObj = field(aweme, "chapterList");
            if (!(listObj instanceof List) || ((List) listObj).isEmpty()) {
                return;
            }
            List<?> chapters = (List) listObj;
            List<long[]> promos = new ArrayList<>();
            StringBuilder dump = null;
            for (int i = 0; i < chapters.size(); i++) {
                Object c = chapters.get(i);
                Object next = i + 1 < chapters.size() ? chapters.get(i + 1) : null;
                long start = num(c, "timestamp");
                long end = num(c, "endTime");
                if (end <= start) {
                    end = next != null ? num(next, "timestamp") : 0L;
                }
                boolean promo = isPromo(c, next, start, end);
                if (0 != 0) {
                    j = 0;
                    dump.append("\n  #").append(i).append(" [").append(start).append("~").append(end == 0 ? "末尾" : end + "ms").append("] promo=").append(promo).append(" {").append(allFields(c)).append("}");
                } else {
                    j = 0;
                }
                if (promo && (end == j || end - start >= 1500)) {
                    promos.add(new long[]{start, end});
                }
            }
            synchronized (this.promoByAid) {
                this.promoByAid.put(aid, promos);
            }
            if (0 != 0 && !this.dumped.containsKey(aid)) {
                this.dumped.put(aid, Boolean.TRUE);
                log("章节 aid=" + aid + " 共 " + chapters.size() + " 段, 推广段 " + promos.size() + " 个:" + ((Object) null));
                dumpBarColors(aweme, aid);
            }
        }
    }

    private String allFields(Object o) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Field f : o.getClass().getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers())) {
                    f.setAccessible(true);
                    Object v = f.get(o);
                    if (v != null && ((!(v instanceof List) || !((List) v).isEmpty()) && ((!(v instanceof Number) || ((Number) v).longValue() != 0) && (!(v instanceof Boolean) || ((Boolean) v).booleanValue())))) {
                        sb.append(f.getName()).append("=");
                        if (v instanceof List) {
                            sb.append("[");
                            Iterator it = ((List) v).iterator();
                            while (it.hasNext()) {
                                Object e = it.next();
                                sb.append(e == null ? "null" : e.getClass().getSimpleName() + "{" + allFields(e) + "}");
                            }
                            sb.append("]");
                        } else {
                            sb.append(v);
                        }
                        sb.append(", ");
                    }
                }
            }
        } catch (Throwable th) {
        }
        return sb.toString();
    }

    private boolean isPromo(Object chapter, Object nextChapter, long start, long end) {
        if (num(chapter, "ecomWord") != 0) {
            return true;
        }
        String title = chapterTitle(chapter);
        if (title != null) {
            for (String kw : PROMO_KEYWORDS) {
                if (title.contains(kw)) {
                    return (title.contains("结束") || title.contains("正片") || title.contains("回归")) ? false : true;
                }
            }
        }
        if (nextChapter != null && start > 0 && end > start && end - start <= 120000) {
            String curMain = chapterMainTitle(chapter);
            String nextMain = chapterMainTitle(nextChapter);
            if (curMain != null && nextMain != null) {
                boolean curIsStart = "开始".equals(curMain);
                boolean nextIsEnd = "结束".equals(nextMain) || nextMain.endsWith("结束") || nextMain.contains("正片") || nextMain.contains("回归") || "继续".equals(nextMain);
                if (curIsStart && nextIsEnd) {
                    return true;
                }
            }
            String nextAll = chapterTitle(nextChapter);
            if (nextAll != null && nextAll.contains("结束")) {
                for (String kw2 : PROMO_KEYWORDS) {
                    if (nextAll.contains(kw2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private String chapterMainTitle(Object chapter) {
        String[] strArr = {"desc", "keyWord"};
        for (int i = 0; i < 2; i++) {
            String f = strArr[i];
            String s = str(field(chapter, f));
            if (s != null) {
                String t = s.trim();
                if (!t.isEmpty()) {
                    return t;
                }
            }
        }
        return null;
    }

    private String chapterTitle(Object chapter) {
        StringBuilder sb = null;
        String[] strArr = {"desc", "keyWord", "detail"};
        for (int i = 0; i < 3; i++) {
            String f = strArr[i];
            String s = str(field(chapter, f));
            if (s != null) {
                if (sb == null) {
                    sb = new StringBuilder(s);
                } else {
                    sb.append(' ').append(s);
                }
            }
        }
        if (sb == null) {
            return null;
        }
        return sb.toString();
    }

    private void probeOtherChapterFields(Object aweme, String aid) {
        boolean interesting;
        if (this.dumped.containsKey(aid)) {
            return;
        }
        String[] fields = {"chapterBarColor", "chapterData", "recommendChapterInfo", "chapterType", "chapterGenType", "chapterAbstract", "videoInsertionAdConfig", "starAtlasInfo"};
        StringBuilder sb = null;
        for (String f : fields) {
            Object v = field(aweme, f);
            if (v instanceof List) {
                interesting = !((List) v).isEmpty();
            } else if (v instanceof Number) {
                interesting = ((Number) v).longValue() != 0;
            } else {
                interesting = v != null;
            }
            if (interesting) {
                if (sb == null) {
                    sb = new StringBuilder("无 chapterList,但有其他分段字段 aid=" + aid + ":");
                }
                sb.append("\n  ").append(f).append(" = ").append(describe(v));
            }
        }
        if (sb != null) {
            this.dumped.put(aid, Boolean.TRUE);
            log(sb.toString());
        }
    }

    private String describe(Object v) {
        if (!(v instanceof List)) {
            return String.valueOf(v) + " (" + v.getClass().getSimpleName() + ")";
        }
        List<?> l = (List) v;
        StringBuilder sb = new StringBuilder("List[" + l.size() + "]");
        for (int i = 0; i < l.size() && i < 8; i++) {
            Object e = l.get(i);
            if (e != null) {
                sb.append("\n    ").append(e.getClass().getSimpleName()).append(" {");
                try {
                    for (Field f : e.getClass().getDeclaredFields()) {
                        if (!Modifier.isStatic(f.getModifiers())) {
                            f.setAccessible(true);
                            Object fv = f.get(e);
                            if (fv != null && (!(fv instanceof List) || !((List) fv).isEmpty())) {
                                sb.append(f.getName()).append("=").append(fv).append(", ");
                            }
                        }
                    }
                } catch (Throwable th) {
                }
                sb.append("}");
            }
        }
        return sb.toString();
    }

    private void dumpBarColors(Object aweme, String aid) {
        Object bars = field(aweme, "chapterBarColor");
        if (!(bars instanceof List) || ((List) bars).isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("进度条分段 aid=" + aid + ":");
        for (Object b : (List) bars) {
            sb.append(" [").append(num(b, "timestamp")).append("]").append(str(field(b, "color")));
        }
        log(sb.toString());
    }

    private void hookProgress(ClassLoader cl) {
        XC_MethodHook h = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinSkipPromoHook.4
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                try {
                    DouyinSkipPromoHook.this.onProgress((String) param.args[0], ((Long) param.args[1]).longValue(), ((Long) param.args[2]).longValue());
                } catch (Throwable th) {
                }
            }
        };
        String[] strArr = {"com.ss.android.ugc.aweme.video.simplayer.listener.base.OnUIPlayListenerDelegate", "com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl"};
        for (int i = 0; i < 2; i++) {
            String clsName = strArr[i];
            String shortName = clsName.substring(clsName.lastIndexOf(46) + 1);
            try {
                XposedHelpers.findAndHookMethod(clsName, cl, "onPlayProgressChange", new Object[]{String.class, Long.TYPE, Long.TYPE, h});
                log("已 hook " + shortName + ".onPlayProgressChange(心跳)");
            } catch (Throwable t) {
                log("hook " + shortName + ".onPlayProgressChange 失败: " + t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(String aid, long cur, long dur) {
        List<long[]> promos;
        boolean known;
        long target;
        String str = aid;
        if (str == null || dur <= 0) {
            return;
        }
        synchronized (this.promoByAid) {
            promos = this.promoByAid.get(str);
            known = this.promoByAid.containsKey(str);
        }
        if (!str.equals(this.lastProgressAid)) {
            this.lastProgressAid = str;
            if (promos != null && !promos.isEmpty()) {
                log(new StringBuilder().append("正在播放 aid=").append(str).append(" 时长=").append(dur).append("ms 章节数据=").append(known ? "有, 推广段 " + (promos == null ? 0 : promos.size()) + " 个" : "无(没解析到 chapterList)").toString());
            }
        }
        if (promos != null && !promos.isEmpty()) {
            for (long[] seg : promos) {
                long segEnd = seg[1] == 0 ? dur : seg[1];
                if (cur < seg[0]) {
                    str = aid;
                } else if (cur < segEnd) {
                    long target2 = 200 + segEnd;
                    if (target2 < dur) {
                        target = target2;
                    } else if (dur - cur <= 1500) {
                        return;
                    } else {
                        target = Math.max(0L, dur - 400);
                    }
                    long now = System.currentTimeMillis();
                    if (str.equals(this.lastSkipAid) && Math.abs(target - this.lastSkipTo) < 500 && now - this.lastSkipAt < 2000) {
                        return;
                    }
                    this.lastSkipAid = str;
                    this.lastSkipTo = target;
                    this.lastSkipAt = now;
                    final float percent = (target * 100.0f) / dur;
                    log("跳过推广段 aid=" + str + " " + cur + "ms -> " + target + "ms (" + String.format("%.2f", Float.valueOf(percent)) + "%)");
                    main().post(new Runnable() { // from class: com.qq.xposedtest.DouyinSkipPromoHook.5
                        @Override // java.lang.Runnable
                        public void run() {
                            DouyinSkipPromoHook.this.seek(percent);
                        }
                    });
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seek(float percent) {
        if (this.playerManagerCls == null) {
            return;
        }
        try {
            Object pm = getPlayerManager();
            if (pm == null) {
                log("拿不到 IPlayerManager 实例");
            } else {
                XposedHelpers.callMethod(pm, "seek", new Object[]{Float.valueOf(percent)});
            }
        } catch (Throwable t) {
            log("seek 失败: " + t);
        }
    }

    private Object getPlayerManager() {
        Object pm;
        try {
            Object companion = XposedHelpers.getStaticObjectField(this.playerManagerCls, "Companion");
            if (companion != null && (pm = XposedHelpers.callMethod(companion, "inst", new Object[0])) != null) {
                return pm;
            }
        } catch (Throwable th) {
        }
        String[] strArr = {"LJIILL", "LJJLIIIJJIZ", "LJIILIIL"};
        for (int i = 0; i < 3; i++) {
            String m = strArr[i];
            try {
                Object pm2 = XposedHelpers.callStaticMethod(this.playerManagerCls, m, new Object[0]);
                if (pm2 != null) {
                    return pm2;
                }
            } catch (Throwable th2) {
            }
        }
        return null;
    }

    private Object call(Object o, String m) {
        try {
            return XposedHelpers.callMethod(o, m, new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    private Object field(Object o, String name) {
        if (o == null) {
            return null;
        }
        try {
            return XposedHelpers.getObjectField(o, name);
        } catch (Throwable th) {
            return null;
        }
    }

    private long num(Object o, String name) {
        if (o == null) {
            return 0L;
        }
        Object v = XposedHelpers.getObjectField(o, name);
        if (v instanceof Number) {
            return ((Number) v).longValue();
        }
        try {
            return XposedHelpers.getIntField(o, name);
        } catch (Throwable th) {
            return 0L;
        }
    }

    private String str(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o);
        if (s.isEmpty()) {
            return null;
        }
        return s;
    }

    private void log(String msg) {
        Log.i("DySkipPromo", msg);
        XposedBridge.log("[DySkipPromo] " + msg);
    }
}
