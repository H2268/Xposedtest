package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import de.robv.android.xposed.XC_MethodHook;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WechatEnhanceHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatEnhanceHook$installWebViewHooks$1$3", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatEnhanceHook$installWebViewHooks$1$3 extends XC_MethodHook {
    final /* synthetic */ WechatEnhanceHook $this_runCatching;
    final /* synthetic */ Class<?> $webViewCls;

    WechatEnhanceHook$installWebViewHooks$1$3(WechatEnhanceHook $receiver, Class<?> cls) {
        this.$this_runCatching = $receiver;
        this.$webViewCls = cls;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.thisObject;
        final Activity act = obj instanceof Activity ? (Activity) obj : null;
        if (act == null) {
            return;
        }
        String name = act.getClass().getName();
        Intrinsics.checkNotNull(name);
        final boolean mpNoAd = this.$this_runCatching.prefBool("enhance_mp_no_ad", true);
        final boolean skipIntercept = this.$this_runCatching.prefBool("enhance_skip_link_intercept", true);
        if ((com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) name, (CharSequence) "TmplWebView", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) name, (CharSequence) "WebViewUI", false, 2, (Object) null)) && (mpNoAd || skipIntercept)) {
            final WechatEnhanceHook wechatEnhanceHook = this.$this_runCatching;
            final Class<?> cls = this.$webViewCls;
            Runnable injectTask = new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installWebViewHooks$1$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WechatEnhanceHook$installWebViewHooks$1$3.afterHookedMethod$lambda$1(act, wechatEnhanceHook, cls, mpNoAd, skipIntercept);
                }
            };
            WechatEnhanceHook.mainHandler.postDelayed(injectTask, 300L);
            WechatEnhanceHook.mainHandler.postDelayed(injectTask, 1200L);
            WechatEnhanceHook.mainHandler.postDelayed(injectTask, 2800L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterHookedMethod$lambda$1(Activity $act, WechatEnhanceHook $this_runCatching, Class $webViewCls, boolean $mpNoAd, boolean $skipIntercept) {
        Window window;
        View root;
        if ($act.isDestroyed() || $act.isFinishing() || (window = $act.getWindow()) == null || (root = window.getDecorView()) == null) {
            return;
        }
        Intrinsics.checkNotNull($webViewCls);
        Iterator it = $this_runCatching.findXWebViews(root, $webViewCls).iterator();
        while (it.hasNext()) {
            Object wv = it.next();
            if ($skipIntercept) {
                $this_runCatching.runLinkBypassJs(wv);
            }
            if ($mpNoAd) {
                $this_runCatching.evalJs(wv, "\n    (function(){\n      try {\n        var host = location.hostname || '';\n        var isMp = (host.indexOf('mp.weixin.qq.com') !== -1)\n          || !!document.getElementById('js_article')\n          || !!document.getElementById('js_content');\n        if (!isMp) return 'skip:' + host;\n        // 1. 拦截公众号广告拉取 XHR（/mp/getappmsgad）\n        if (!window.__hxdHookedXhr && window.XMLHttpRequest) {\n          window.__hxdHookedXhr = true;\n          var origOpen = XMLHttpRequest.prototype.open;\n          var origSend = XMLHttpRequest.prototype.send;\n          XMLHttpRequest.prototype.open = function(m, u) {\n            this.__hxdUrl = String(u || '');\n            return origOpen.apply(this, arguments);\n          };\n          XMLHttpRequest.prototype.send = function() {\n            if (this.__hxdUrl && (this.__hxdUrl.indexOf('getappmsgad') !== -1 || this.__hxdUrl.indexOf('mp_ad') !== -1)) {\n              try {\n                Object.defineProperty(this, 'readyState', { value: 4 });\n                Object.defineProperty(this, 'status', { value: 200 });\n                Object.defineProperty(this, 'responseText', { value: '{\"advertisement_info\":[],\"advertisement_num\":0,\"ret\":0}' });\n                if (this.onreadystatechange) this.onreadystatechange();\n                if (this.onload) this.onload();\n              } catch (e) {}\n              return;\n            }\n            return origSend.apply(this, arguments);\n          };\n        }\n        if (!document.getElementById('hxd_mp_noad_style')) {\n          var s = document.createElement('style');\n          s.id = 'hxd_mp_noad_style';\n          s.textContent = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '#js_article_bottom_bar_ad', '.rich_media_area_extra .ad_area', '.appmsg_ad_area',\n            '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.js_ad_link', '.ad_msg_area',\n            '.bottom_ad_area', '.mid_ad_area', '.weui-ad', '.mp_ad_container',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            '[id*=\"ad_area\"]', '[class*=\"js_ad_\"]', '[class*=\"mp_ad\"]', '[class*=\"appmsg_ad\"]',\n            '[data-ad-id]', '[data-ad-type]', '[data-ad-unit]', 'iframe[src*=\"ad\"]'\n          ].join(',') + '{ display:none !important; height:0 !important; min-height:0 !important; margin:0 !important; padding:0 !important; overflow:hidden !important; }';\n          (document.head || document.documentElement).appendChild(s);\n        }\n        var hiddenCount = 0;\n        var extraInfo = [];\n        function hideCard(el) {\n          if (!el || el === document.body || el === document.documentElement) return;\n          if (el.id === 'js_content' || el.id === 'js_article' || el.id === 'img-content') return;\n          if (el.style.display !== 'none') hiddenCount++;\n          el.style.setProperty('display', 'none', 'important');\n        }\n        // 拦截 WeixinJSBridge 的广告调用（如 getAppMsgAd / showAd / magicAd 等）\n        if (window.WeixinJSBridge && !window.__hxdHookedBridge) {\n          window.__hxdHookedBridge = true;\n          var origInvoke = window.WeixinJSBridge.invoke;\n          if (typeof origInvoke === 'function') {\n            window.WeixinJSBridge.invoke = function(api, params, cb) {\n              var a = String(api || '');\n              if (/ad|sponsor|cpc|cps/i.test(a) && !/add|read|load|head|pad/i.test(a)) {\n                if (typeof cb === 'function') try { cb({ err_msg: a + ':ok', data: '{}' }); } catch (e) {}\n                return;\n              }\n              return origInvoke.apply(this, arguments);\n            };\n          }\n        }\n        function scanRoot(root) {\n          if (!root || !root.querySelectorAll) return;\n          var sels = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '.appmsg_ad_area', '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.weui-ad',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            'iframe[src*=\"ad\"]', 'iframe[id*=\"ad_\"]', '[id*=\"ad_area\"]', '[class*=\"mp_ad\"]',\n            '[class*=\"ad_container\"]', '[class*=\"ad-container\"]', '[id*=\"js_ad\"]'\n          ];\n          sels.forEach(function(sel){\n            root.querySelectorAll(sel).forEach(hideCard);\n          });\n          root.querySelectorAll('*').forEach(function(el){\n            if (el.shadowRoot) scanRoot(el.shadowRoot);\n            if (el.tagName === 'IFRAME') {\n              try { if (el.contentDocument) scanRoot(el.contentDocument); } catch (e) {}\n            }\n          });\n        }\n        function clean() {\n          scanRoot(document);\n          var extra = document.querySelector('.rich_media_area_extra') || document.getElementById('js_article');\n          if (extra && extraInfo.length === 0) {\n            Array.prototype.forEach.call(extra.children || [], function(ch){\n              extraInfo.push(ch.tagName + '#' + (ch.id || '') + '.' + String(ch.className || '').slice(0, 30) + '(h=' + (ch.offsetHeight || 0) + ')');\n            });\n          }\n        }\n        clean();\n        if (!window.__hxdMpNoAdObs && document.body) {\n          window.__hxdMpNoAdObs = new MutationObserver(function(){ clean(); });\n          window.__hxdMpNoAdObs.observe(document.body, { childList: true, subtree: true });\n          window.addEventListener('scroll', clean, { passive: true });\n        }\n        return 'ok:' + host + ' hidden=' + hiddenCount + ' extra=[' + extraInfo.slice(0, 8).join(', ') + ']';\n      } catch (e) { return 'err:' + e; }\n    })();\n  ");
            }
        }
    }
}
