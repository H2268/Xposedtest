package com.qq.xposedtest;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrefsProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016JO\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J1\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u001cJ;\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0013\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u001e¨\u0006 "}, d2 = {"Lcom/qq/xposedtest/PrefsProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "onCreate", "", "call", "Landroid/os/Bundle;", "method", "", "arg", "extras", "query", "Landroid/database/Cursor;", "uri", "Landroid/net/Uri;", "projection", "", "selection", "selectionArgs", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "insert", "values", "Landroid/content/ContentValues;", "delete", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrefsProvider extends ContentProvider {
    private static final Set<String> ALLOWED_FILES;
    public static final String AUTHORITY = "com.qq.xposedtest.prefs";
    private static final Uri CONTENT_URI;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_DATA = "data";
    public static final String EXTRA_STRING_SET_KEYS = "string_set_keys";
    public static final String METHOD_GET_ALL = "getAll";

    /* JADX INFO: compiled from: PrefsProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/qq/xposedtest/PrefsProvider$Companion;", "", "<init>", "()V", "AUTHORITY", "", "CONTENT_URI", "Landroid/net/Uri;", "getCONTENT_URI", "()Landroid/net/Uri;", "METHOD_GET_ALL", "EXTRA_DATA", "EXTRA_STRING_SET_KEYS", "ALLOWED_FILES", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Uri getCONTENT_URI() {
            return PrefsProvider.CONTENT_URI;
        }
    }

    static {
        Uri uri = Uri.parse("content://com.qq.xposedtest.prefs");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        CONTENT_URI = uri;
        ALLOWED_FILES = SetsKt.setOf(new String[]{"wechat_autoreply", "coloros_enhance"});
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.ContentProvider
    public Bundle call(String method, String arg, Bundle extras) {
        Context ctx;
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, "getAll") && arg != null) {
            String fileName = ALLOWED_FILES.contains(arg) ? arg : null;
            if (fileName == null || (ctx = getContext()) == null) {
                return null;
            }
            try {
                Map<String, ?> all = RemotePrefs.INSTANCE.openModulePrefs(ctx, fileName).getAll();
                Intrinsics.checkNotNull(all);
                Bundle bundle = new Bundle();
                ArrayList<String> setKeys = new ArrayList<>();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String k = entry.getKey();
                    Object v = entry.getValue();
                    if (v instanceof Boolean) {
                        bundle.putBoolean(k, ((Boolean) v).booleanValue());
                    } else if (v instanceof Integer) {
                        bundle.putInt(k, ((Number) v).intValue());
                    } else if (v instanceof Long) {
                        bundle.putLong(k, ((Number) v).longValue());
                    } else if (v instanceof Float) {
                        bundle.putFloat(k, ((Number) v).floatValue());
                    } else if (v instanceof String) {
                        bundle.putString(k, (String) v);
                    } else if (v instanceof Set) {
                        ArrayList list = new ArrayList(((Set) v).size());
                        for (Object item : (Set) v) {
                            if (item instanceof String) {
                                list.add(item);
                            }
                        }
                        bundle.putStringArrayList(k, list);
                        setKeys.add(k);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("data", bundle);
                if (!setKeys.isEmpty()) {
                    bundle2.putStringArrayList("string_set_keys", setKeys);
                }
                return bundle2;
            } catch (Throwable th) {
                return new Bundle();
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
