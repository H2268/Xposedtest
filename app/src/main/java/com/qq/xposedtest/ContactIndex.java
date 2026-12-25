package com.qq.xposedtest;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiFunction;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class ContactIndex {
    static final String ACTION = "com.qq.xposedtest.CONTACT_INDEX";
    static final String EXTRA_JSON = "json";
    static final long REFRESH_INTERVAL = 604800000;

    public interface Callback {
        void done(boolean z, String str);
    }

    private ContactIndex() {
    }

    public static final class Entry {
        final String alias;
        final String insert;
        final String nickname;
        final String remark;
        int sameName;
        final String wxid;

        Entry(String wxid, String remark, String nickname, String alias) {
            this.wxid = wxid;
            this.remark = remark;
            this.nickname = nickname;
            this.alias = alias;
            this.insert = !remark.isEmpty() ? remark : !nickname.isEmpty() ? nickname : wxid;
        }

        boolean matches(String q) {
            String k = q.toLowerCase(Locale.ROOT);
            return this.remark.toLowerCase(Locale.ROOT).contains(k) || this.nickname.toLowerCase(Locale.ROOT).contains(k) || this.alias.toLowerCase(Locale.ROOT).contains(k) || this.wxid.toLowerCase(Locale.ROOT).contains(k);
        }

        String label() {
            StringBuilder sb = new StringBuilder(this.insert);
            if (!this.remark.isEmpty() && !this.nickname.isEmpty() && !this.remark.equals(this.nickname)) {
                sb.append("（").append(this.nickname).append("）");
            }
            if (!this.alias.isEmpty()) {
                sb.append(" · ").append(this.alias);
            }
            if (this.sameName > 1) {
                sb.append("  ⚠️同名 ").append(this.sameName).append(" 人，都会生效");
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences store(Context c) {
        return c.getSharedPreferences("contact_index", 0);
    }

    public static List<Entry> load(Context c) {
        List<Entry> out = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(store(c).getString("json", "[]"));
            for (int i = 0; i < arr.length(); i++) {
                JSONArray e = arr.getJSONArray(i);
                out.add(new Entry(e.optString(0), e.optString(1), e.optString(2), e.optString(3)));
            }
        } catch (Exception e2) {
        }
        Map<String, Integer> count = new HashMap<>();
        Iterator<Entry> it = out.iterator();
        while (it.hasNext()) {
            count.merge(it.next().insert, 1, new BiFunction() { // from class: com.qq.xposedtest.ContactIndex$$ExternalSyntheticLambda1
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                }
            });
        }
        for (Entry e3 : out) {
            e3.sameName = count.get(e3.insert).intValue();
        }
        return out;
    }

    public static long updatedAt(Context c) {
        return store(c).getLong("time", 0L);
    }

    public static boolean stale(Context c) {
        return System.currentTimeMillis() - updatedAt(c) > 604800000;
    }

    public static void refresh(final Context c, final Callback cb) {
        Intent i = new Intent("com.qq.xposedtest.CONTACT_INDEX").setPackage("com.tencent.mm");
        Handler main = new Handler(Looper.getMainLooper());
        final boolean[] finished = {false};
        BroadcastReceiver result = new BroadcastReceiver() { // from class: com.qq.xposedtest.ContactIndex.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                if (finished[0]) {
                    return;
                }
                finished[0] = true;
                Bundle extras = getResultExtras(false);
                String json = extras == null ? null : extras.getString("json");
                if (getResultCode() == -1 && json != null) {
                    ContactIndex.store(c).edit().putString("json", json).putLong("time", System.currentTimeMillis()).apply();
                    cb.done(true, "已更新，共 " + ContactIndex.load(c).size() + " 位好友");
                } else {
                    cb.done(false, "微信没响应：先打开一次微信（等它加载完），再点刷新");
                }
            }
        };
        c.sendOrderedBroadcast(i, null, result, main, 0, null, null);
        main.postDelayed(new Runnable() { // from class: com.qq.xposedtest.ContactIndex$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ContactIndex.lambda$refresh$0(finished, cb);
            }
        }, 8000L);
    }

    static /* synthetic */ void lambda$refresh$0(boolean[] finished, Callback cb) {
        if (!finished[0]) {
            finished[0] = true;
            cb.done(false, "微信没响应：先打开一次微信，再点刷新");
        }
    }

    public static final class LineTokenizer implements MultiAutoCompleteTextView.Tokenizer {
        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public int findTokenStart(CharSequence text, int cursor) {
            int i = cursor;
            while (i > 0 && text.charAt(i - 1) != '\n') {
                i--;
            }
            return i;
        }

        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public int findTokenEnd(CharSequence text, int cursor) {
            int i = cursor;
            while (i < text.length() && text.charAt(i) != '\n') {
                i++;
            }
            return i;
        }

        @Override // android.widget.MultiAutoCompleteTextView.Tokenizer
        public CharSequence terminateToken(CharSequence text) {
            return (TextUtils.isEmpty(text) || text.charAt(text.length() + (-1)) == '\n') ? text : ((Object) text) + "\n";
        }
    }

    public static final class Adapter extends BaseAdapter implements Filterable {
        private List<Entry> all;
        private final Context ctx;
        private List<Entry> shown = new ArrayList();

        public Adapter(Context ctx, List<Entry> all) {
            this.ctx = ctx;
            this.all = all;
        }

        public void setAll(List<Entry> all) {
            this.all = all;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.shown.size();
        }

        @Override // android.widget.Adapter
        public Entry getItem(int position) {
            return this.shown.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convert, ViewGroup parent) {
            TextView tv = (TextView) (convert != null ? convert : LayoutInflater.from(this.ctx).inflate(17367050, parent, false));
            tv.setText(getItem(position).label());
            return tv;
        }

        @Override // android.widget.Filterable
        public Filter getFilter() {
            return new Filter() { // from class: com.qq.xposedtest.ContactIndex.Adapter.1
                @Override // android.widget.Filter
                protected Filter.FilterResults performFiltering(CharSequence q) {
                    List<Entry> hit = new ArrayList<>();
                    String k = q == null ? "" : q.toString().split("\\|")[0].trim();
                    if (!k.isEmpty()) {
                        for (Entry e : Adapter.this.all) {
                            if (e.matches(k)) {
                                hit.add(e);
                            }
                            if (hit.size() >= 50) {
                                break;
                            }
                        }
                    }
                    Filter.FilterResults r = new Filter.FilterResults();
                    r.values = hit;
                    r.count = hit.size();
                    return r;
                }

                @Override // android.widget.Filter
                protected void publishResults(CharSequence q, Filter.FilterResults r) {
                    Adapter.this.shown = r.values == null ? new ArrayList() : (List) r.values;
                    Adapter.this.notifyDataSetChanged();
                }

                @Override // android.widget.Filter
                public CharSequence convertResultToString(Object v) {
                    return ((Entry) v).insert;
                }
            };
        }
    }
}
