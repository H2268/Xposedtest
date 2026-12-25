package com.qq.xposedtest;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class YoopuHook implements IXposedHookLoadPackage {
    private static final String INJECT_JS = "(function(){  if(window.__yoopuKiller)return; window.__yoopuKiller=true;  var KW=['请先登录','请登录','需要登录','登录才','会员特权','是会员特权','完整功能'];  function hasKw(t){ for(var i=0;i<KW.length;i++){ if(t.indexOf(KW[i])>=0)return true; } return false; }  function resume(){    var b=document.querySelector('.primary-button.svelte-7d7b0h')||document.querySelector('.primary-button');    if(b){ b.click(); }  }  function handle(node){    if(!node||node.nodeType!==1)return false;    var t=node.innerText||node.textContent||'';    if(!hasKw(t))return false;    var btns=node.querySelectorAll('button,a,div,span');    for(var i=0;i<btns.length;i++){      if((btns[i].textContent||'').replace(/\\s/g,'')==='先不了'){        btns[i].click(); setTimeout(resume,120); return true;      }    }    return false;  }  var mo=new MutationObserver(function(muts){    for(var m=0;m<muts.length;m++){      var a=muts[m].addedNodes;      for(var i=0;i<a.length;i++){ if(handle(a[i]))return; }    }  });  mo.observe(document.documentElement,{childList:true,subtree:true});  console.log('[yoopu] dialog killer (fallback) installed');})();";
    private static final String TAG = "[YoopuHook]";
    private static final String TARGET = "me.yoopu.app.songbook";
    private static final String UA = "Mozilla/5.0 (Linux; Android 16) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Mobile Safari/537.36";
    private final Set<String> hookedClients = Collections.synchronizedSet(new HashSet());
    private final AtomicBoolean swClientSet = new AtomicBoolean(false);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"me.yoopu.app.songbook".equals(lpparam.packageName)) {
            return;
        }
        XposedBridge.log("[YoopuHook] attach on " + lpparam.processName);
        XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                try {
                    WebView.setWebContentsDebuggingEnabled(true);
                } catch (Throwable th) {
                }
            }
        }});
        try {
            XposedHelpers.findAndHookMethod(WebView.class, "setWebContentsDebuggingEnabled", new Object[]{Boolean.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    param.args[0] = true;
                }
            }});
        } catch (Throwable th) {
        }
        try {
            XposedHelpers.findAndHookMethod(WebViewClient.class, "shouldInterceptRequest", new Object[]{WebView.class, WebResourceRequest.class, new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.3
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    WebResourceResponse r = YoopuHook.this.interceptPlayEs((WebResourceRequest) param.args[1]);
                    if (r != null) {
                        param.setResult(r);
                    }
                }
            }});
            XposedBridge.log("[YoopuHook] WebViewClient.shouldInterceptRequest hooked");
        } catch (Throwable t) {
            XposedBridge.log("[YoopuHook] hook WebViewClient.shouldInterceptRequest failed: " + t);
        }
        final XC_MethodHook injectHook = new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.4
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                WebView wv = (WebView) param.args[0];
                if (wv != null) {
                    wv.evaluateJavascript("(function(){  if(window.__yoopuKiller)return; window.__yoopuKiller=true;  var KW=['请先登录','请登录','需要登录','登录才','会员特权','是会员特权','完整功能'];  function hasKw(t){ for(var i=0;i<KW.length;i++){ if(t.indexOf(KW[i])>=0)return true; } return false; }  function resume(){    var b=document.querySelector('.primary-button.svelte-7d7b0h')||document.querySelector('.primary-button');    if(b){ b.click(); }  }  function handle(node){    if(!node||node.nodeType!==1)return false;    var t=node.innerText||node.textContent||'';    if(!hasKw(t))return false;    var btns=node.querySelectorAll('button,a,div,span');    for(var i=0;i<btns.length;i++){      if((btns[i].textContent||'').replace(/\\s/g,'')==='先不了'){        btns[i].click(); setTimeout(resume,120); return true;      }    }    return false;  }  var mo=new MutationObserver(function(muts){    for(var m=0;m<muts.length;m++){      var a=muts[m].addedNodes;      for(var i=0;i<a.length;i++){ if(handle(a[i]))return; }    }  });  mo.observe(document.documentElement,{childList:true,subtree:true});  console.log('[yoopu] dialog killer (fallback) installed');})();", null);
                }
                YoopuHook.this.installServiceWorkerIntercept();
            }
        };
        try {
            XposedHelpers.findAndHookMethod(WebViewClient.class, "onPageStarted", new Object[]{WebView.class, String.class, Bitmap.class, injectHook});
        } catch (Throwable t2) {
            XposedBridge.log("[YoopuHook] hook base onPageStarted failed: " + t2);
        }
        try {
            XposedHelpers.findAndHookMethod(WebViewClient.class, "onReceivedSslError", new Object[]{WebView.class, SslErrorHandler.class, SslError.class, new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.5
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    SslErrorHandler h = (SslErrorHandler) param.args[1];
                    if (h != null) {
                        h.proceed();
                    }
                    param.setResult((Object) null);
                }
            }});
        } catch (Throwable th2) {
        }
        try {
            XposedHelpers.findAndHookMethod(WebView.class, "setWebViewClient", new Object[]{WebViewClient.class, new XC_MethodHook() { // from class: com.qq.xposedtest.YoopuHook.6
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object client = param.args[0];
                    if (client == null || !YoopuHook.this.hookedClients.add(client.getClass().getName())) {
                        return;
                    }
                    try {
                        XposedHelpers.findAndHookMethod(client.getClass(), "onPageFinished", new Object[]{WebView.class, String.class, injectHook});
                    } catch (Throwable th3) {
                    }
                }
            }});
        } catch (Throwable th3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void installServiceWorkerIntercept() {
        if (!this.swClientSet.compareAndSet(false, true)) {
            return;
        }
        try {
            ServiceWorkerController.getInstance().setServiceWorkerClient(new ServiceWorkerClient() { // from class: com.qq.xposedtest.YoopuHook.7
                @Override // android.webkit.ServiceWorkerClient
                public WebResourceResponse shouldInterceptRequest(WebResourceRequest request) {
                    return YoopuHook.this.interceptPlayEs(request);
                }
            });
            XposedBridge.log("[YoopuHook] ServiceWorker intercept installed");
        } catch (Throwable t) {
            this.swClientSet.set(false);
            XposedBridge.log("[YoopuHook] install SW intercept failed: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse interceptPlayEs(WebResourceRequest req) {
        String js;
        if (req != null) {
            try {
                if (req.getUrl() != null) {
                    String url = req.getUrl().toString();
                    if (!url.contains("play.es") || !url.contains(".js") || (js = httpGet(url)) == null) {
                        return null;
                    }
                    String patched = patchGate(js);
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Access-Control-Allow-Origin", "*");
                    headers.put("Cache-Control", "no-store");
                    WebResourceResponse resp = new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(patched.getBytes("UTF-8")));
                    resp.setResponseHeaders(headers);
                    XposedBridge.log("[YoopuHook] play.es served (+" + (patched.length() - js.length()) + " bytes)");
                    return resp;
                }
            } catch (Throwable t) {
                XposedBridge.log("[YoopuHook] interceptPlayEs error: " + t);
                return null;
            }
        }
        return null;
    }

    private static String patchGate(String js) {
        return insertReturnTrueBefore(insertReturnTrueBefore(js, "go-to-login"), "isPianoMember");
    }

    private static String insertReturnTrueBefore(String js, String anchor) {
        int fni;
        int brace;
        int gi = js.indexOf(anchor);
        if (gi < 0 || (fni = js.lastIndexOf("function ", gi)) < 0 || (brace = js.indexOf(123, fni)) < 0 || brace > gi) {
            return js;
        }
        return js.substring(0, brace + 1) + "return!0;" + js.substring(brace + 1);
    }

    private static String httpGet(String urlStr) {
        HttpURLConnection c = null;
        try {
            c = (HttpURLConnection) new URL(urlStr).openConnection();
            c.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 16) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Mobile Safari/537.36");
            c.setConnectTimeout(8000);
            c.setReadTimeout(8000);
            InputStream is = c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            while (true) {
                int n = is.read(buf);
                if (n <= 0) {
                    break;
                }
                bo.write(buf, 0, n);
            }
            is.close();
            String str = new String(bo.toByteArray(), "UTF-8");
            if (c != null) {
                c.disconnect();
            }
            return str;
        } catch (Throwable t) {
            try {
                XposedBridge.log("[YoopuHook] httpGet failed: " + t);
            } finally {
                if (c != null) {
                    c.disconnect();
                }
            }
            return null;
        }
    }
}
