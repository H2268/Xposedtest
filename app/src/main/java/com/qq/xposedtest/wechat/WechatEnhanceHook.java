package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WechatEnhanceHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0003\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\n2\b\b\u0002\u0010@\u001a\u00020\fH\u0002JØ\u0001\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010+2\b\u0010G\u001a\u0004\u0018\u00010+2\b\u0010H\u001a\u0004\u0018\u00010+2\b\u0010I\u001a\u0004\u0018\u00010+2\b\u0010J\u001a\u0004\u0018\u00010+2\b\u0010K\u001a\u0004\u0018\u00010+2\b\u0010L\u001a\u0004\u0018\u00010+2\b\u0010M\u001a\u0004\u0018\u00010+2\b\u0010N\u001a\u0004\u0018\u00010+2\b\u0010O\u001a\u0004\u0018\u00010+2\f\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010+2\b\u0010S\u001a\u0004\u0018\u00010+2\b\u0010T\u001a\u0004\u0018\u00010+2\b\u0010U\u001a\u0004\u0018\u00010+2\b\u0010V\u001a\u0004\u0018\u00010+2\b\u0010W\u001a\u0004\u0018\u00010+2\b\u0010X\u001a\u0004\u0018\u00010+2\b\u0010Y\u001a\u0004\u0018\u00010+J\u0010\u0010Z\u001a\u00020B2\b\u0010[\u001a\u0004\u0018\u00010+J\u000e\u0010\\\u001a\u00020B2\u0006\u0010D\u001a\u00020EJ\u000e\u0010]\u001a\u00020B2\u0006\u0010D\u001a\u00020EJ\"\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00010_2\u0006\u0010`\u001a\u00020\u000f2\n\u0010a\u001a\u0006\u0012\u0002\b\u00030QH\u0002J\u0012\u0010b\u001a\u00020B2\b\u0010G\u001a\u0004\u0018\u00010+H\u0002J\u0012\u0010c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010d\u001a\u00020\u0001H\u0002J\u0012\u0010e\u001a\u00020B2\b\u0010R\u001a\u0004\u0018\u00010+H\u0002J:\u0010f\u001a\u00020B2\b\u0010U\u001a\u0004\u0018\u00010+2\b\u0010V\u001a\u0004\u0018\u00010+2\b\u0010W\u001a\u0004\u0018\u00010+2\b\u0010X\u001a\u0004\u0018\u00010+2\b\u0010Y\u001a\u0004\u0018\u00010+H\u0002J\u0010\u0010g\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010h\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0012\u0010i\u001a\u0004\u0018\u00010j2\u0006\u0010`\u001a\u00020\u000fH\u0002J\u0010\u0010k\u001a\u00020\f2\u0006\u0010l\u001a\u00020\nH\u0002J\u0010\u0010m\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010n\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010o\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0014\u0010p\u001a\u0004\u0018\u00010\u00122\b\u0010q\u001a\u0004\u0018\u00010rH\u0002J&\u0010s\u001a\u00020B2\b\u0010F\u001a\u0004\u0018\u00010+2\b\u0010H\u001a\u0004\u0018\u00010+2\b\u0010I\u001a\u0004\u0018\u00010+H\u0002J(\u0010t\u001a\u00020B2\u0006\u0010u\u001a\u00020\u00012\u0006\u0010v\u001a\u00020+2\u0006\u0010w\u001a\u00020\u00012\u0006\u0010x\u001a\u00020\u001cH\u0002J\u0012\u0010y\u001a\u00020B2\b\u0010K\u001a\u0004\u0018\u00010+H\u0002J\u0012\u0010z\u001a\u00020B2\b\u0010L\u001a\u0004\u0018\u00010+H\u0002J\u001c\u0010{\u001a\u00020B2\b\u0010|\u001a\u0004\u0018\u00010+2\b\u0010}\u001a\u0004\u0018\u00010+H\u0002J\u0012\u0010~\u001a\u00020B2\b\u0010J\u001a\u0004\u0018\u00010+H\u0002J\u0012\u0010\u007f\u001a\u00020B2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J\u0015\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J%\u0010\u0083\u0001\u001a\u00020B2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0084\u0001\u001a\u00020j2\u0007\u0010\u0085\u0001\u001a\u00020\u000fH\u0002J\u001f\u0010\u0086\u0001\u001a\u00020B2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010+2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010+H\u0002J-\u0010\u0089\u0001\u001a\u00020B2\u0007\u0010\u008a\u0001\u001a\u00020\u00012\u0007\u0010\u008b\u0001\u001a\u00020$2\u0007\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020$H\u0002J\u001a\u0010\u008e\u0001\u001a\u00020$2\u0006\u0010q\u001a\u00020r2\u0007\u0010\u008f\u0001\u001a\u00020\nH\u0002J\u001b\u0010\u0092\u0001\u001a\u00020\n2\u0007\u0010\u0093\u0001\u001a\u00020\n2\u0007\u0010\u0094\u0001\u001a\u00020\nH\u0002J!\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00012\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00012\t\b\u0002\u0010\u0097\u0001\u001a\u00020$H\u0002J\u0014\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u0001H\u0002J\u0014\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0099\u0001\u001a\u00020\u0001H\u0002J\u0012\u0010\u009b\u0001\u001a\u00020B2\u0007\u0010\u009c\u0001\u001a\u00020\u0012H\u0002J\u0015\u0010\u009d\u0001\u001a\u0004\u0018\u00010j2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J\u0012\u0010\u009e\u0001\u001a\u00020\n2\u0007\u0010\u009f\u0001\u001a\u00020\u001cH\u0002J\u0012\u0010 \u0001\u001a\u00020$2\u0007\u0010\u0094\u0001\u001a\u00020\nH\u0002J\u001a\u0010¡\u0001\u001a\u00020B2\u0006\u0010q\u001a\u00020r2\u0007\u0010¢\u0001\u001a\u00020\nH\u0002J%\u0010£\u0001\u001a\u0015\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0¤\u00012\u0007\u0010¥\u0001\u001a\u00020&H\u0002J6\u0010¦\u0001\u001a\u00020B2\u0007\u0010\u009c\u0001\u001a\u00020\u00122\u0007\u0010§\u0001\u001a\u00020\n2\u0007\u0010¨\u0001\u001a\u00020$2\u0007\u0010©\u0001\u001a\u00020\u001c2\u0007\u0010ª\u0001\u001a\u00020\nH\u0002J\u001a\u0010«\u0001\u001a\u00020B2\u0006\u0010q\u001a\u00020r2\u0007\u0010\u0093\u0001\u001a\u00020\nH\u0002J\u001f\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\b\u0010®\u0001\u001a\u00030\u00ad\u00012\u0007\u0010\u0093\u0001\u001a\u00020\nH\u0002J\u0012\u0010¯\u0001\u001a\u00020\n2\u0007\u0010\u009f\u0001\u001a\u00020\u001cH\u0002J\"\u0010°\u0001\u001a\u00020B2\u000b\u0010±\u0001\u001a\u0006\u0012\u0002\b\u00030Q2\n\u0010a\u001a\u0006\u0012\u0002\b\u00030QH\u0002J\u001b\u0010²\u0001\u001a\u00020B2\u0007\u0010³\u0001\u001a\u00020\u00012\u0007\u0010´\u0001\u001a\u00020\nH\u0002J\u001b\u0010µ\u0001\u001a\u00020B2\u0007\u0010³\u0001\u001a\u00020\u00012\u0007\u0010¶\u0001\u001a\u00020\nH\u0002J\u001b\u0010·\u0001\u001a\u00020B2\u0007\u0010³\u0001\u001a\u00020\u00012\u0007\u0010¶\u0001\u001a\u00020\nH\u0002J\u0012\u0010¸\u0001\u001a\u00020\f2\u0007\u0010´\u0001\u001a\u00020\nH\u0002J\u0014\u0010¹\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010´\u0001\u001a\u00020\nH\u0002J\u0011\u0010¼\u0001\u001a\u00020B2\u0006\u0010w\u001a\u00020\nH\u0002J\u001e\u0010½\u0001\u001a\u00020B2\u0006\u0010w\u001a\u00020\n2\u000b\b\u0002\u0010l\u001a\u0005\u0018\u00010¾\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\b\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\f0\f \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\f0\f\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\r\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n\u0018\u00010\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0011\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\f0\f \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00120\u0012\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\f0\f\u0018\u00010\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u000b*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n \u000b*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n \u000b*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n \u000b*\u0004\u0018\u00010 0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020&0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0;X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010<\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0090\u0001\u001a\u00030\u0091\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006¿\u0001"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatEnhanceHook;", "", "<init>", "()V", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "mainHandler", "Landroid/os/Handler;", "hookedWebClientClasses", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "", "kotlin.jvm.PlatformType", "", "clickedOriginButtons", "", "Landroid/view/View;", "", "autoConfirmedLoginActs", "Landroid/app/Activity;", "sandboxInstalled", "activeTransformComp", "Ljava/lang/ref/WeakReference;", "activeTransformTalker", "pendingVoiceByTalker", "Ljava/util/concurrent/ConcurrentHashMap;", "", "autoTransDoneIds", "", "", "ZONE", "Ljava/time/ZoneId;", "FMT_HMS", "Ljava/time/format/DateTimeFormatter;", "FMT_MD_HMS", "FMT_YMD_HMS", "EMOJI_CACHE_LIMIT", "", "emojiBytesCache", "", "appRef", "Landroid/app/Application;", "currentSilkPlayer", "silkSetSpeedRef", "Ljava/lang/reflect/Method;", "voiceForwardPrepRef", "uploadVoiceCtorRef", "Ljava/lang/reflect/Constructor;", "voiceSpeed", "", "META_VIEW_TAG", "ORIG_PAD_TOP_KEY", "MENU_ID_VOICE_FORWARD", "MENU_ID_VOICE_SPEED", "MENU_ID_VOICE_EXPORT", "MENU_ID_EMOJI_SAVE", "webViewInstalled", "appBrandInstalled", "mainInstalled", "patConfirmedPass", "Ljava/lang/ThreadLocal;", "patConfirmDialog", "Landroid/app/AlertDialog;", "prefBool", "key", "def", "installMainHooks", "", "app", "cl", "Ljava/lang/ClassLoader;", "insertMethod", "sendPatMethod", "voiceTransformMethod", "voiceEnterMethod", "chatBindMethod", "snsCopyStateMethod", "emojiDecodeMethod", "silkSetSpeedMethod", "silkStartPlayMethod", "voiceForwardPrepMethod", "uploadVoiceCls", "Ljava/lang/Class;", "sendTypingMethod", "chatMenuCreateMethod", "chatMenuClickMethod", "bizAdOpenMethod", "bizAdRecOpenMethod", "bizAdOftenReadOpenMethod", "bizAdNotifyFrameSetMethod", "bizAdNotifyServerInfoMethod", "installAppBrandHooks", "splashAdMethod", "installSandboxHooks", "installWebViewHooks", "findXWebViews", "", "root", "webViewCls", "installBlockPat", "findPatAvatarView", "handler", "installHideTyping", "installBizTimelineNoAd", "installDefaultOriginalImage", "installAutoPcLogin", "findDesktopLoginConfirmButton", "Landroid/widget/TextView;", "isDesktopLoginConfirmText", "t", "installUnlimitForward", "installBlockUpdate", "installAutoLoadOriginalImage", "findActivity", "ctx", "Landroid/content/Context;", "installAutoVoiceToText", "scheduleVoiceTransform", "comp", "transformMethod", "msg", "delayMs", "installSnsNoFold", "installEmojiDecodeCache", "installVoiceSpeedPlayer", "setSpeedMethod", "startPlayMethod", "installShowMsgTime", "hideMeta", "itemView", "Landroid/view/ViewGroup;", "findAvatarView", "positionMetaAboveAvatar", "metaTv", "avatar", "installNativeChatMenu", "menuCreateMethod", "menuClickMethod", "addNativeMenuItem", "menu", "itemId", "title", "iconRes", "lookupDrawable", "name", "EMOJI_MD5_REGEX", "Lkotlin/text/Regex;", "extractEmojiMd5", "imgPath", "content", "extractMsgFromDataTag", "tag", "depth", "findDataTagField", "listener", "extractActivityFromMenuListener", "showVoiceSpeedPicker", "act", "getOrCreateMetaTextView", "formatAvatarTime", "ts", "parseVoiceDurationMs", "saveEmojiToGallery", "md5", "detectImageFormat", "Lkotlin/Triple;", "bytes", "launchNativeVoiceForward", "voiceImgPath", "durationMs", "msgId", "talker", "exportVoiceFile", "findVoiceFile", "Ljava/io/File;", "accountDir", "formatMsgTime", "hookWebViewClient", "clientCls", "onWebPageEvent", "webView", "url", "evalJs", "js", "evalJsWithResult", "isInterceptPage", "extractRedirectTarget", "MP_AD_CLEANER_JS", "LINK_BYPASS_JS", "logI", "logE", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatEnhanceHook {
    /* private */ static final int EMOJI_CACHE_LIMIT = 40;
    /* private */ static final Regex EMOJI_MD5_REGEX;
    /* private */ static final DateTimeFormatter FMT_HMS;
    /* private */ static final DateTimeFormatter FMT_MD_HMS;
    /* private */ static final DateTimeFormatter FMT_YMD_HMS;
    /* private */ static final String LINK_BYPASS_JS = "\n    (function(){\n      try {\n        if (window.__hxdLinkBypassed) return;\n        var btns = document.querySelectorAll('a,button,div');\n        for (var i = 0; i < btns.length; i++) {\n          var t = (btns[i].textContent || '').trim();\n          if (t === '继续访问' || t === '仍要访问') {\n            window.__hxdLinkBypassed = true;\n            btns[i].click();\n            return;\n          }\n        }\n        var desc = document.querySelector('.weui-msg__desc, #url, p');\n        if (desc) {\n          var m = (desc.textContent || '').match(/https?:\\/\\/[^\\s\"'<>]+/);\n          if (m && m[0] && m[0].indexOf('weixin110.qq.com') === -1) {\n            window.__hxdLinkBypassed = true;\n            location.replace(m[0]);\n          }\n        }\n      } catch (e) {}\n    })();\n  ";
    /* private */ static final int MENU_ID_EMOJI_SAVE = 90014;
    /* private */ static final int MENU_ID_VOICE_EXPORT = 90013;
    /* private */ static final int MENU_ID_VOICE_FORWARD = 90011;
    /* private */ static final int MENU_ID_VOICE_SPEED = 90012;
    /* private */ static final String META_VIEW_TAG = "hxd_msg_meta_tv";
    /* private */ static final String MP_AD_CLEANER_JS = "\n    (function(){\n      try {\n        var host = location.hostname || '';\n        var isMp = (host.indexOf('mp.weixin.qq.com') !== -1)\n          || !!document.getElementById('js_article')\n          || !!document.getElementById('js_content');\n        if (!isMp) return 'skip:' + host;\n        // 1. 拦截公众号广告拉取 XHR（/mp/getappmsgad）\n        if (!window.__hxdHookedXhr && window.XMLHttpRequest) {\n          window.__hxdHookedXhr = true;\n          var origOpen = XMLHttpRequest.prototype.open;\n          var origSend = XMLHttpRequest.prototype.send;\n          XMLHttpRequest.prototype.open = function(m, u) {\n            this.__hxdUrl = String(u || '');\n            return origOpen.apply(this, arguments);\n          };\n          XMLHttpRequest.prototype.send = function() {\n            if (this.__hxdUrl && (this.__hxdUrl.indexOf('getappmsgad') !== -1 || this.__hxdUrl.indexOf('mp_ad') !== -1)) {\n              try {\n                Object.defineProperty(this, 'readyState', { value: 4 });\n                Object.defineProperty(this, 'status', { value: 200 });\n                Object.defineProperty(this, 'responseText', { value: '{\"advertisement_info\":[],\"advertisement_num\":0,\"ret\":0}' });\n                if (this.onreadystatechange) this.onreadystatechange();\n                if (this.onload) this.onload();\n              } catch (e) {}\n              return;\n            }\n            return origSend.apply(this, arguments);\n          };\n        }\n        if (!document.getElementById('hxd_mp_noad_style')) {\n          var s = document.createElement('style');\n          s.id = 'hxd_mp_noad_style';\n          s.textContent = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '#js_article_bottom_bar_ad', '.rich_media_area_extra .ad_area', '.appmsg_ad_area',\n            '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.js_ad_link', '.ad_msg_area',\n            '.bottom_ad_area', '.mid_ad_area', '.weui-ad', '.mp_ad_container',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            '[id*=\"ad_area\"]', '[class*=\"js_ad_\"]', '[class*=\"mp_ad\"]', '[class*=\"appmsg_ad\"]',\n            '[data-ad-id]', '[data-ad-type]', '[data-ad-unit]', 'iframe[src*=\"ad\"]'\n          ].join(',') + '{ display:none !important; height:0 !important; min-height:0 !important; margin:0 !important; padding:0 !important; overflow:hidden !important; }';\n          (document.head || document.documentElement).appendChild(s);\n        }\n        var hiddenCount = 0;\n        var extraInfo = [];\n        function hideCard(el) {\n          if (!el || el === document.body || el === document.documentElement) return;\n          if (el.id === 'js_content' || el.id === 'js_article' || el.id === 'img-content') return;\n          if (el.style.display !== 'none') hiddenCount++;\n          el.style.setProperty('display', 'none', 'important');\n        }\n        // 拦截 WeixinJSBridge 的广告调用（如 getAppMsgAd / showAd / magicAd 等）\n        if (window.WeixinJSBridge && !window.__hxdHookedBridge) {\n          window.__hxdHookedBridge = true;\n          var origInvoke = window.WeixinJSBridge.invoke;\n          if (typeof origInvoke === 'function') {\n            window.WeixinJSBridge.invoke = function(api, params, cb) {\n              var a = String(api || '');\n              if (/ad|sponsor|cpc|cps/i.test(a) && !/add|read|load|head|pad/i.test(a)) {\n                if (typeof cb === 'function') try { cb({ err_msg: a + ':ok', data: '{}' }); } catch (e) {}\n                return;\n              }\n              return origInvoke.apply(this, arguments);\n            };\n          }\n        }\n        function scanRoot(root) {\n          if (!root || !root.querySelectorAll) return;\n          var sels = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '.appmsg_ad_area', '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.weui-ad',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            'iframe[src*=\"ad\"]', 'iframe[id*=\"ad_\"]', '[id*=\"ad_area\"]', '[class*=\"mp_ad\"]',\n            '[class*=\"ad_container\"]', '[class*=\"ad-container\"]', '[id*=\"js_ad\"]'\n          ];\n          sels.forEach(function(sel){\n            root.querySelectorAll(sel).forEach(hideCard);\n          });\n          root.querySelectorAll('*').forEach(function(el){\n            if (el.shadowRoot) scanRoot(el.shadowRoot);\n            if (el.tagName === 'IFRAME') {\n              try { if (el.contentDocument) scanRoot(el.contentDocument); } catch (e) {}\n            }\n          });\n        }\n        function clean() {\n          scanRoot(document);\n          var extra = document.querySelector('.rich_media_area_extra') || document.getElementById('js_article');\n          if (extra && extraInfo.length === 0) {\n            Array.prototype.forEach.call(extra.children || [], function(ch){\n              extraInfo.push(ch.tagName + '#' + (ch.id || '') + '.' + String(ch.className || '').slice(0, 30) + '(h=' + (ch.offsetHeight || 0) + ')');\n            });\n          }\n        }\n        clean();\n        if (!window.__hxdMpNoAdObs && document.body) {\n          window.__hxdMpNoAdObs = new MutationObserver(function(){ clean(); });\n          window.__hxdMpNoAdObs.observe(document.body, { childList: true, subtree: true });\n          window.addEventListener('scroll', clean, { passive: true });\n        }\n        return 'ok:' + host + ' hidden=' + hiddenCount + ' extra=[' + extraInfo.slice(0, 8).join(', ') + ']';\n      } catch (e) { return 'err:' + e; }\n    })();\n  ";
    /* private */ static final int ORIG_PAD_TOP_KEY = 1594495541;
    /* private */ static final ZoneId ZONE;
    /* private */ static volatile WeakReference<Object> activeTransformComp;
    /* private */ static volatile String activeTransformTalker;
    /* private */ static volatile boolean appBrandInstalled;
    /* private */ static volatile Application appRef;
    /* private */ static final Set<Long> autoTransDoneIds;
    /* private */ static volatile WeakReference<Object> currentSilkPlayer;
    /* private */ static final Map<String, byte[]> emojiBytesCache;
    /* private */ static volatile boolean mainInstalled;
    /* private */ static volatile WeakReference<AlertDialog> patConfirmDialog;
    /* private */ static final ThreadLocal<Boolean> patConfirmedPass;
    /* private */ static volatile boolean sandboxInstalled;
    /* private */ static volatile Method silkSetSpeedRef;
    /* private */ static volatile Constructor<?> uploadVoiceCtorRef;
    /* private */ static volatile Method voiceForwardPrepRef;
    /* private */ static volatile float voiceSpeed;
    /* private */ static volatile boolean webViewInstalled;
    public static final WechatEnhanceHook INSTANCE = new WechatEnhanceHook();
    /* private */ static final RemotePrefs prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");
    /* private */ static final Handler mainHandler = new Handler(Looper.getMainLooper());
    /* private */ static final ConcurrentHashMap.KeySetView<String, Boolean> hookedWebClientClasses = ConcurrentHashMap.newKeySet();
    /* private */ static final Map<View, String> clickedOriginButtons = Collections.synchronizedMap(new WeakHashMap());
    /* private */ static final Map<Activity, Boolean> autoConfirmedLoginActs = Collections.synchronizedMap(new WeakHashMap());
    /* private */ static final ConcurrentHashMap<String, List<Object>> pendingVoiceByTalker = new ConcurrentHashMap<>();

    /* private */ WechatEnhanceHook() {
    }

    static {
        Set<Long> setSynchronizedSet = Collections.synchronizedSet(Collections.newSetFromMap(new LinkedHashMap<Long, Boolean>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Long, Boolean> eldest) {
                return size() > 200;
            }
    }));
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        autoTransDoneIds = setSynchronizedSet;
        ZONE = ZoneId.systemDefault();
        FMT_HMS = DateTimeFormatter.ofPattern("HH:mm:ss");
        FMT_MD_HMS = DateTimeFormatter.ofPattern("MM-dd HH:mm:ss");
        FMT_YMD_HMS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Map<String, byte[]> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, byte[]>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, byte[]> eldest) {
                return size() > 40;
            }
    });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        emojiBytesCache = mapSynchronizedMap;
        voiceSpeed = 1.0f;
        patConfirmedPass = new ThreadLocal<>();
        EMOJI_MD5_REGEX = new Regex("md5\\s*=\\s*\"([0-9a-fA-F]{16,64})\"");
    }

    static /* synthetic */ boolean prefBool$default(WechatEnhanceHook wechatEnhanceHook, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return wechatEnhanceHook.prefBool(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean prefBool(String key, boolean def) {
        boolean val = prefs.getBoolean(key, def);
        if ("enhance_block_tinker".equals(key)) {
            syncLocalBlockTinker(val);
        }
        return val;
    }

    private final void syncLocalBlockTinker(boolean enabled) {
        Application app = appRef;
        if (app == null) {
            return;
        }
        try {
            SharedPreferences sp = app.getSharedPreferences("hxd_enhance_local", 0);
            if (!sp.contains("enhance_block_tinker") || sp.getBoolean("enhance_block_tinker", true) != enabled) {
                sp.edit().putBoolean("enhance_block_tinker", enabled).apply();
            }
        } catch (Throwable ignored) {
        }
    }

    public final void installMainHooks(Application app, ClassLoader cl, Method insertMethod, Method sendPatMethod, Method voiceTransformMethod, Method voiceEnterMethod, Method chatBindMethod, Method snsCopyStateMethod, Method emojiDecodeMethod, Method silkSetSpeedMethod, Method silkStartPlayMethod, Method voiceForwardPrepMethod, Class<?> uploadVoiceCls, Method sendTypingMethod, Method chatMenuCreateMethod, Method chatMenuClickMethod, Method bizAdOpenMethod, Method bizAdRecOpenMethod, Method bizAdOftenReadOpenMethod, Method bizAdNotifyFrameSetMethod, Method bizAdNotifyServerInfoMethod) {
        Constructor<?>[] declaredConstructors;
        Constructor<?> constructor;
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (mainInstalled) {
            return;
        }
        mainInstalled = true;
        appRef = app;
        voiceSpeed = app.getSharedPreferences("hxd_enhance_local", 0).getFloat("voice_speed", 1.0f);
        voiceForwardPrepRef = voiceForwardPrepMethod;
        Constructor<?> constructor2 = null;
        if (uploadVoiceCls != null && (declaredConstructors = uploadVoiceCls.getDeclaredConstructors()) != null) {
            int length = declaredConstructors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    constructor = null;
                    break;
                }
                constructor = declaredConstructors[i];
                if (Arrays.equals(constructor.getParameterTypes(), new Class[]{String.class, Integer.TYPE})) {
                    break;
                } else {
                    i++;
                }
            }
            if (constructor != null) {
                constructor2 = constructor;
                constructor2.setAccessible(true);
            }
        }
        uploadVoiceCtorRef = constructor2;
        installBlockPat(sendPatMethod);
        installHideTyping(sendTypingMethod);
        installDefaultOriginalImage(cl);
        installAutoLoadOriginalImage(cl);
        installAutoPcLogin(cl);
        installUnlimitForward(cl);
        installBlockUpdate(cl);
        installBlockTinkerRuntime(cl);
        mainHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                prefBool("enhance_block_tinker", true);
            }
        }, 2500L);
        installAutoVoiceToText(insertMethod, voiceTransformMethod, voiceEnterMethod);
        installSnsNoFold(snsCopyStateMethod);
        installEmojiDecodeCache(emojiDecodeMethod);
        installVoiceSpeedPlayer(silkSetSpeedMethod, silkStartPlayMethod);
        installShowMsgTime(chatBindMethod);
        installNativeChatMenu(chatMenuCreateMethod, chatMenuClickMethod);
        installBizTimelineNoAd(bizAdOpenMethod, bizAdRecOpenMethod, bizAdOftenReadOpenMethod, bizAdNotifyFrameSetMethod, bizAdNotifyServerInfoMethod);
        logI("语音直接转发就绪: prep=" + (voiceForwardPrepRef != null) + " uploadCtor=" + (uploadVoiceCtorRef != null));
    }

    public final void installAppBrandHooks(Method splashAdMethod) {
        if (appBrandInstalled || splashAdMethod == null) {
            return;
        }
        appBrandInstalled = true;
        XposedBridge.hookMethod(splashAdMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installAppBrandHooks.1
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws JSONException {
                Intrinsics.checkNotNullParameter(param, "param");
                if (WechatEnhanceHook.INSTANCE.prefBool("enhance_appbrand_no_ad", true)) {
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 1);
                    JSONObject json = orNull instanceof JSONObject ? (JSONObject) orNull : null;
                    if (json != null && json.optBoolean("show", false)) {
                        json.put("show", false);
                        WechatEnhanceHook.INSTANCE.logI("已跳过小程序开屏广告");
                    }
                }
            }
        });
        logI("小程序通用去开屏广告已安装 → " + splashAdMethod.getDeclaringClass().getName() + "." + splashAdMethod.getName());
    }

    public final void installSandboxHooks(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (sandboxInstalled) {
            return;
        }
        sandboxInstalled = true;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatEnhanceHook wechatEnhanceHook = this;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.sandbox.updater.AppUpdaterUI"), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installSandboxHooks$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatEnhanceHook.this.prefBool("enhance_block_update", true)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act == null) {
                            return;
                        }
                        WechatEnhanceHook.this.logI("已在 :sandbox 拦截并关闭微信更新弹窗 (AppUpdaterUI)");
                        act.finish();
                    }
                }
            }});
            wechatEnhanceHook.logI("更新弹窗拦截已安装 (:sandbox AppUpdaterUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE(":sandbox 更新弹窗拦截安装失败", thM3562exceptionOrNullimpl);
        }
    }

    public final void installWebViewHooks(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object obj;
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (webViewInstalled) {
            return;
        }
        boolean z = true;
        webViewInstalled = true;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatEnhanceHook wechatEnhanceHook = this;
            final Class<?> clsLoadClass = cl.loadClass("com.tencent.xweb.WebView");
            XposedBridge.hookAllMethods(clsLoadClass, "loadUrl", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installWebViewHooks$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String target;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    String url = orNull instanceof String ? (String) orNull : null;
                    if (url == null || !WechatEnhanceHook.this.prefBool("enhance_skip_link_intercept", true) || (target = WechatEnhanceHook.this.extractRedirectTarget(url)) == null) {
                        return;
                    }
                    WechatEnhanceHook.this.logI("跳过外链拦截(loadUrl): " + StringsKt.take(target, 120));
                    param.args[0] = target;
                }
            });
            Object[] declaredMethods = clsLoadClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            Object[] objArr = declaredMethods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    obj = objArr[i];
                    Method method = (Method) obj;
                    if (Intrinsics.areEqual(method.getName(), "setWebViewClient") && method.getParameterCount() == 1) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Method method2 = (Method) obj;
            if (method2 != null) {
                XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installWebViewHooks$1$2
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object[] args = param.args;
                        Intrinsics.checkNotNullExpressionValue(args, "args");
                        Object client = ArraysKt.getOrNull(args, 0);
                        if (client == null) {
                            return;
                        }
                        WechatEnhanceHook wechatEnhanceHook2 = WechatEnhanceHook.this;
                        Class<?> cls = client.getClass();
                        Class<?> cls2 = clsLoadClass;
                        Intrinsics.checkNotNull(cls2);
                        wechatEnhanceHook2.hookWebViewClient(cls, cls2);
                    }
                });
            }
            XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new WechatEnhanceHook$installWebViewHooks$1$3(wechatEnhanceHook, clsLoadClass)});
            if (method2 == null) {
                z = false;
            }
            wechatEnhanceHook.logI("WebView 增强已安装 (setWebViewClient=" + z + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("WebView 增强安装失败", thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Object> findXWebViews(View root, Class<?> webViewCls) {
        ArrayList out = new ArrayList();
        findXWebViews$walk(webViewCls, out, root);
        return out;
    }

    /* private */ static final void findXWebViews$walk(Class<?> cls, ArrayList<Object> arrayList, View v) {
        if (cls.isInstance(v)) {
            arrayList.add(v);
        }
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                findXWebViews$walk(cls, arrayList, childAt);
            }
        }
    }

    /* private */ final void installBlockPat(Method sendPatMethod) {
        if (sendPatMethod == null) {
            logE$default(this, "拍一拍防误触：未命中 sendPatMsg 锚点", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(sendPatMethod, new AnonymousClass1(sendPatMethod));
        logI("拍一拍防误触(确认弹窗)已安装 → " + sendPatMethod.getDeclaringClass().getName() + "." + sendPatMethod.getName());
    }

    /* JADX INFO: renamed from: com.qq.xposedtest.wechat.WechatEnhanceHook$installBlockPat$1, reason: invalid class name */
    /* JADX INFO: compiled from: WechatEnhanceHook.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatEnhanceHook$installBlockPat$1", "Lde/robv/android/xposed/XC_MethodHook;", "beforeHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends XC_MethodHook {
        final /* synthetic */ Method $sendPatMethod;

        AnonymousClass1(Method $sendPatMethod) {
            this.$sendPatMethod = $sendPatMethod;
        }

        /* JADX WARN: Code duplicated, block: B:70:0x00f4  */
        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
            final Object handler;
            Object[] objArr;
            String str;
            Object objM3559constructorimpl = null;
            Object objM3559constructorimpl2 = null;
            Intrinsics.checkNotNullParameter(param, "param");
            if (Intrinsics.areEqual(WechatEnhanceHook.patConfirmedPass.get(), (Object) true) || !WechatEnhanceHook.INSTANCE.prefBool("enhance_block_pat", true) || (handler = param.thisObject) == null) {
                return;
            }
            Object[] objArr2 = param.args;
            if (objArr2 == null || (objArr = (Object[]) objArr2.clone()) == null) {
                objArr = new Object[0];
            }
            final Object[] argsSnapshot = objArr;
            param.setResult((Object) null);
            View patView = WechatEnhanceHook.INSTANCE.findPatAvatarView(handler);
            final Activity act = WechatEnhanceHook.INSTANCE.findActivity(patView != null ? patView.getContext() : null);
            if (act == null || act.isFinishing() || act.isDestroyed()) {
                WechatEnhanceHook.INSTANCE.logI("已拦截拍一拍误触（未获取到有效 Activity）");
                return;
            }
            if (patView == null) {
                str = null;
            } else {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Method noArgMethod = WechatReflect.INSTANCE.getNoArgMethod(patView.getClass(), "getTagUsername");
                    Object objInvoke = noArgMethod != null ? noArgMethod.invoke(patView, new Object[0]) : null;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objInvoke instanceof String ? (String) objInvoke : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                    objM3559constructorimpl2 = null;
                }
                str = (String) objM3559constructorimpl2;
            }
            String str2 = "";
            final String targetWxid = str == null ? "" : str;
            if (targetWxid.length() > 0) {
                try {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(WechatData.INSTANCE.displayName(targetWxid));
                } catch (Throwable th2) {
                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = null;
                }
                String str3 = (String) objM3559constructorimpl;
                if (str3 == null) {
                    str2 = targetWxid;
                } else {
                    String str4 = StringsKt.isBlank(str3) ? null : str3;
                    if (str4 == null) {
                        str2 = targetWxid;
                    } else {
                        str2 = str4;
                    }
                }
            }
            String targetName = str2;
            final String msg = targetName.length() > 0 ? "确定要拍一拍「" + targetName + "」吗？" : "确定要拍一拍对方吗？";
            Handler handler2 = WechatEnhanceHook.mainHandler;
            final Method method = this.$sendPatMethod;
            handler2.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installBlockPat$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WechatEnhanceHook.AnonymousClass1.beforeHookedMethod$lambda$7(act, WechatEnhanceHook.AnonymousClass1.this, msg, method, handler, argsSnapshot, targetWxid);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void beforeHookedMethod$lambda$7(Activity $act, AnonymousClass1 this$0, String $msg, final Method $sendPatMethod, final Object $handler, final Object[] $argsSnapshot, final String $targetWxid) {
            Object objM3559constructorimpl = null;
            AlertDialog alertDialog;
            if (!$act.isFinishing() && !$act.isDestroyed()) {
                WeakReference weakReference = WechatEnhanceHook.patConfirmDialog;
                boolean z = false;
                if (weakReference != null && (alertDialog = (AlertDialog) weakReference.get()) != null && alertDialog.isShowing()) {
                    z = true;
                }
                if (z) {
                    return;
                }
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    AlertDialog alertDialogCreate = new AlertDialog.Builder($act).setTitle("拍一拍确认").setMessage($msg).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("拍一拍", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installBlockPat$1$$ExternalSyntheticLambda1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            WechatEnhanceHook.AnonymousClass1.beforeHookedMethod$lambda$7$lambda$5$lambda$4($sendPatMethod, $handler, $argsSnapshot, $targetWxid, dialogInterface, i);
                        }
                    }).create();
                    WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                    WechatEnhanceHook.patConfirmDialog = new WeakReference(alertDialogCreate);
                    alertDialogCreate.show();
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                if (thM3562exceptionOrNullimpl != null) {
                    WechatEnhanceHook.INSTANCE.logE("弹出拍一拍确认框失败", thM3562exceptionOrNullimpl);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void beforeHookedMethod$lambda$7$lambda$5$lambda$4(Method $sendPatMethod, Object $handler, Object[] $argsSnapshot, String $targetWxid, DialogInterface dialogInterface, int i) {
            WechatEnhanceHook.patConfirmedPass.set(true);
            try {
                $sendPatMethod.invoke($handler, Arrays.copyOf($argsSnapshot, $argsSnapshot.length));
                WechatEnhanceHook.INSTANCE.logI("已确认并发送拍一拍 → " + $targetWxid);
            } catch (Throwable t) {
                try {
                    WechatEnhanceHook.INSTANCE.logE("确认后发送拍一拍失败", t);
                } finally {
                    WechatEnhanceHook.patConfirmedPass.set(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View findPatAvatarView(Object handler) {
        Object objM3559constructorimpl = null;
        View fallback = null;
        for (Class<?> superclass = handler.getClass(); superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            Iterator it = ArrayIteratorKt.iterator(superclass.getDeclaredFields());
            while (it.hasNext()) {
                Field f = (Field) it.next();
                if (!Modifier.isStatic(f.getModifiers())) {
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        WechatEnhanceHook wechatEnhanceHook = this;
                        f.setAccessible(true);
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f.get(handler));
                    } catch (Throwable th) {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                        objM3559constructorimpl = null;
                    }
                    View v = objM3559constructorimpl instanceof View ? (View) objM3559constructorimpl : null;
                    if (v == null) {
                        continue;
                    } else {
                        if (WechatReflect.INSTANCE.getNoArgMethod(v.getClass(), "getTagUsername") != null) {
                            return v;
                        }
                        if (fallback == null) {
                            fallback = v;
                        }
                    }
                }
            }
        }
        return fallback;
    }

    /* private */ final void installHideTyping(Method sendTypingMethod) {
        if (sendTypingMethod == null) {
            logE$default(this, "隐藏正在输入：未命中 sendTyping 锚点", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(sendTypingMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installHideTyping.1
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (WechatEnhanceHook.INSTANCE.prefBool("enhance_hide_typing", true)) {
                    param.setResult((Object) null);
                }
            }
        });
        logI("隐藏正在输入已安装 → " + sendTypingMethod.getDeclaringClass().getName() + "." + sendTypingMethod.getName());
    }

    /* private */ final void installBizTimelineNoAd(Method bizAdOpenMethod, Method bizAdRecOpenMethod, Method bizAdOftenReadOpenMethod, Method bizAdNotifyFrameSetMethod, Method bizAdNotifyServerInfoMethod) {
        Class<?> declaringClass;
        Method baseCheckMethod;
        Method[] declaredMethods;
        int hookedCount = 0;
        if (bizAdOpenMethod != null) {
            final Class<?> declaringClass2 = bizAdOpenMethod.getDeclaringClass();
            XposedBridge.hookMethod(bizAdOpenMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installBizTimelineNoAd.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatEnhanceHook.INSTANCE.prefBool("enhance_biz_tl_no_ad", true)) {
                        param.setResult(false);
                    }
                }
            });
            hookedCount = 0 + 1;
            Class<?> superclass = declaringClass2.getSuperclass();
            if (superclass == null || (declaredMethods = superclass.getDeclaredMethods()) == null) {
                baseCheckMethod = null;
            } else {
                int length = declaredMethods.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        baseCheckMethod = declaredMethods[i];
                        if (!Modifier.isStatic(baseCheckMethod.getModifiers()) && !Modifier.isAbstract(baseCheckMethod.getModifiers()) && Modifier.isFinal(baseCheckMethod.getModifiers()) && baseCheckMethod.getParameterCount() == 0 && Intrinsics.areEqual(baseCheckMethod.getReturnType(), Boolean.TYPE)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        baseCheckMethod = null;
                        break;
                    }
                }
            }
            if (baseCheckMethod != null) {
                XposedBridge.hookMethod(baseCheckMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installBizTimelineNoAd.2
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.thisObject;
                        if (Intrinsics.areEqual(obj != null ? obj.getClass() : null, declaringClass2) && WechatEnhanceHook.INSTANCE.prefBool("enhance_biz_tl_no_ad", true)) {
                            param.setResult(false);
                        }
                    }
                });
                hookedCount++;
            }
        }
        for (Pair pair : CollectionsKt.listOf(new Pair[]{TuplesKt.to("推荐流广告开关", bizAdRecOpenMethod), TuplesKt.to("常读广告开关", bizAdOftenReadOpenMethod)})) {
            final String label = (String) pair.component1();
            Method m = (Method) pair.component2();
            if (m != null) {
                XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installBizTimelineNoAd.3
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (WechatEnhanceHook.INSTANCE.prefBool("enhance_biz_tl_no_ad", true)) {
                            param.setResult(false);
                            WechatEnhanceHook.INSTANCE.logI("已关闭公众号" + label);
                        }
                    }
                });
                hookedCount++;
            }
        }
        if (bizAdNotifyFrameSetMethod != null) {
            XposedBridge.hookMethod(bizAdNotifyFrameSetMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installBizTimelineNoAd.4
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatEnhanceHook.INSTANCE.prefBool("enhance_biz_tl_no_ad", true)) {
                        param.setResult((Object) null);
                        WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                        Object[] args = param.args;
                        Intrinsics.checkNotNullExpressionValue(args, "args");
                        wechatEnhanceHook.logI("已拦截公众号信息流广告卡片帧: " + ArraysKt.getOrNull(args, 1));
                    }
                }
            });
            hookedCount++;
        }
        if (bizAdNotifyServerInfoMethod != null) {
            XposedBridge.hookMethod(bizAdNotifyServerInfoMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installBizTimelineNoAd.5
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatEnhanceHook.INSTANCE.prefBool("enhance_biz_tl_no_ad", true)) {
                        param.setResult((Object) null);
                        WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                        Object[] args = param.args;
                        Intrinsics.checkNotNullExpressionValue(args, "args");
                        wechatEnhanceHook.logI("已拦截公众号信息流广告事件 feedsType=" + ArraysKt.getOrNull(args, 0));
                    }
                }
            });
            hookedCount++;
        }
        logI("公众号信息流去广告已安装 (hooks=" + hookedCount + ", open=" + ((bizAdOpenMethod == null || (declaringClass = bizAdOpenMethod.getDeclaringClass()) == null) ? null : declaringClass.getName()) + "." + (bizAdOpenMethod != null ? bizAdOpenMethod.getName() : null) + ", rec=" + (bizAdRecOpenMethod != null) + ", oftenRead=" + (bizAdOftenReadOpenMethod != null) + ", frameSet=" + (bizAdNotifyFrameSetMethod != null) + ", serverInfo=" + (bizAdNotifyServerInfoMethod != null) + ")");
    }

    /* private */ final void installDefaultOriginalImage(ClassLoader cl) {
        boolean hookedAlbum = false;
        boolean hookedPicker = false;
        boolean hookedPickerArgs = false;
        boolean hookedPreview = false;
        final WechatEnhanceHook wechatEnhanceHook = this;
        try {
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI"), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() {
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intent intent;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    Activity act = obj instanceof Activity ? (Activity) obj : null;
                    if (act == null || (intent = act.getIntent()) == null || intent.getBooleanExtra("is_from_emoji_ALBUM", false)) {
                        return;
                    }
                    Bundle savedState = (param.args != null && param.args.length > 0 && param.args[0] instanceof Bundle)
                            ? (Bundle) param.args[0]
                            : null;
                    if (savedState == null && WechatEnhanceHook.this.prefBool("enhance_original_img", true)) {
                        intent.putExtra("send_raw_img", true);
                        intent.putExtra("key_send_raw_image", true);
                    }
                    if (WechatEnhanceHook.this.prefBool("enhance_unlimit_select", true)) {
                        int sourceType = intent.getIntExtra("query_source_type", 0);
                        int curMax = intent.getIntExtra("max_select_count", -1);
                        if (sourceType != 4 && curMax == 9) {
                            intent.putExtra("max_select_count", 30);
                            WechatEnhanceHook.this.logI("聊天选图上限已提升: 9 → 30 (AlbumPreviewUI, source=" + sourceType + ")");
                        }
                    }
                }
            }});
            hookedAlbum = true;
        } catch (Throwable th) {
            INSTANCE.logE("发图默认原图(AlbumPreviewUI)安装失败", th);
        }

        try {
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.plugin.gallery.ui.ImagePreviewUI"), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object obj = param.thisObject;
                    Activity act = obj instanceof Activity ? (Activity) obj : null;
                    Intent intent = act != null ? act.getIntent() : null;
                    if (intent == null || intent.getBooleanExtra("is_from_emoji_ALBUM", false)) {
                        return;
                    }
                    Bundle savedState = (param.args != null && param.args.length > 0 && param.args[0] instanceof Bundle)
                            ? (Bundle) param.args[0]
                            : null;
                    if (savedState == null && !intent.hasExtra("send_raw_img") && WechatEnhanceHook.this.prefBool("enhance_original_img", true)) {
                        intent.putExtra("send_raw_img", true);
                    }
                }
            }});
            hookedPreview = true;
        } catch (Throwable ignored) {
        }

        try {
            Class<?> pickerArgsCls = cl.loadClass("com.tencent.mm.plugin.picker.scene.chatting.ChattingLocalMediaPickerFeatureArguments");
            XposedHelpers.findAndHookMethod(pickerArgsCls, "getInitialSendOriginal", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    if (WechatEnhanceHook.this.prefBool("enhance_original_img", true)) {
                        param.setResult(Boolean.TRUE);
                    }
                }
            });
            XposedBridge.hookAllConstructors(pickerArgsCls, new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    if (param.thisObject != null && WechatEnhanceHook.this.prefBool("enhance_original_img", true)) {
                        try {
                            XposedHelpers.setBooleanField(param.thisObject, "initialSendOriginal", true);
                        } catch (Throwable ignored) {
                        }
                    }
                }
            });
            hookedPickerArgs = true;
        } catch (Throwable th) {
            INSTANCE.logE("新版选图器默认原图(ChattingLocalMediaPickerFeatureArguments)安装失败", th);
        }

        try {
            Class<?> pickerUiCls = cl.loadClass("com.tencent.mm.plugin.picker.LocalMediaPickerUI");
            XposedHelpers.findAndHookMethod(pickerUiCls, "onCreate", Bundle.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    Object obj = param.thisObject;
                    Activity act = obj instanceof Activity ? (Activity) obj : null;
                    Intent intent = act != null ? act.getIntent() : null;
                    if (intent == null) {
                        return;
                    }
                    Bundle savedState = (param.args != null && param.args.length > 0 && param.args[0] instanceof Bundle)
                            ? (Bundle) param.args[0]
                            : null;
                    if (savedState == null && WechatEnhanceHook.this.prefBool("enhance_original_img", true)) {
                        try {
                            Object featArgs = intent.getParcelableExtra("local_media_picker_feature_arguments");
                            if (featArgs != null) {
                                XposedHelpers.setBooleanField(featArgs, "initialSendOriginal", true);
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                    if (WechatEnhanceHook.this.prefBool("enhance_unlimit_select", true)) {
                        int curMax = intent.getIntExtra("local_media_picker_max_select_count", -1);
                        if (curMax == 9) {
                            intent.putExtra("local_media_picker_max_select_count", 30);
                            WechatEnhanceHook.this.logI("聊天选图上限已提升: 9 → 30 (LocalMediaPickerUI)");
                        }
                    }
                }
            });
            hookedPicker = true;
        } catch (Throwable th) {
            INSTANCE.logE("新版选图器选图上限(LocalMediaPickerUI)安装失败", th);
        }

        wechatEnhanceHook.logI("发图默认原图 + 选图上限提升已安装 (AlbumPreviewUI=" + hookedAlbum
                + ", LocalMediaPickerUI=" + hookedPicker
                + ", PickerArgs=" + hookedPickerArgs
                + ", ImagePreviewUI=" + hookedPreview + ")");
    }

    /* private */ final void installAutoPcLogin(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.plugin.webwx.ui.ExtDeviceWXLoginUI"), "onResume", new Object[]{new WechatEnhanceHook$installAutoPcLogin$1$1(wechatEnhanceHook)});
            wechatEnhanceHook.logI("桌面端扫码自动确认登录已安装 (ExtDeviceWXLoginUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("桌面端扫码自动确认安装失败", thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView findDesktopLoginConfirmButton(View root) {
        Ref.ObjectRef buttonMatch = new Ref.ObjectRef();
        Ref.ObjectRef textMatch = new Ref.ObjectRef();
        findDesktopLoginConfirmButton$walk$13(buttonMatch, textMatch, root);
        Object obj = (Button) buttonMatch.element;
        if (obj == null) {
            obj = textMatch.element;
        }
        return (TextView) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* private */ static final void findDesktopLoginConfirmButton$walk$13(Ref.ObjectRef<Button> objectRef, Ref.ObjectRef<TextView> objectRef2, View view) {
        String string;
        if (view.getVisibility() != 0 || !view.isEnabled()) {
            return;
        }
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            String t = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
            if (t == null) {
                t = "";
            }
            if (INSTANCE.isDesktopLoginConfirmText(t)) {
                if ((view instanceof Button) && objectRef.element == null) {
                    objectRef.element = (Button) view;
                } else if (((TextView) view).isClickable() && objectRef2.element == null) {
                    objectRef2.element = (TextView) view;
                }
            }
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                findDesktopLoginConfirmButton$walk$13(objectRef, objectRef2, childAt);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        if (r7.equals("确认登录") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r7.equals("允许登录") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r7.equals("登录") == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        return true;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isDesktopLoginConfirmText(String t) {
        if (t == null || t.length() == 0 || t.length() > 18
                || t.contains("取消") || t.contains("退出") || t.contains("拒绝") || t.contains("不")) {
            return false;
        }
        if ("登录".equals(t) || "允许登录".equals(t) || "确认登录".equals(t)) {
            return true;
        }
        if (StringsKt.equals(t, "Log In", true) || StringsKt.equals(t, "Confirm Login", true)) {
            return true;
        }
        return t.startsWith("登录") && (StringsKt.contains((CharSequence) t, (CharSequence) "Windows", true)
                || StringsKt.contains((CharSequence) t, (CharSequence) "Mac", true)
                || StringsKt.contains((CharSequence) t, (CharSequence) "iPad", true)
                || t.contains("电脑") || t.contains("桌面") || t.contains("微信"));
    }

    /* private */ final void installUnlimitForward(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatEnhanceHook wechatEnhanceHook = this;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.ui.transmit.SelectConversationUI"), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installUnlimitForward$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intent intent;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatEnhanceHook.this.prefBool("enhance_unlimit_select", true)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act == null || (intent = act.getIntent()) == null) {
                            return;
                        }
                        int curLimit = intent.getIntExtra("max_limit_num", 9);
                        if (!intent.hasExtra("max_limit_num") || curLimit == 9) {
                            intent.putExtra("max_limit_num", 99);
                            WechatEnhanceHook.this.logI("转发多选上限已提升: " + curLimit + " → 99 (SelectConversationUI)");
                        }
                        if (intent.hasExtra("max_select_count") && intent.getIntExtra("max_select_count", 9) == 9) {
                            intent.putExtra("max_select_count", 99);
                        }
                    }
                }
            }});
            wechatEnhanceHook.logI("转发多选上限提升已安装 (SelectConversationUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("转发多选上限提升安装失败", thM3562exceptionOrNullimpl);
        }
    }

    /* private */ final void installBlockUpdate(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatEnhanceHook wechatEnhanceHook = this;
            XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installBlockUpdate$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    ComponentName component;
                    String target;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    Intent intent = orNull instanceof Intent ? (Intent) orNull : null;
                    if (intent == null || (component = intent.getComponent()) == null || (target = component.getClassName()) == null || !Intrinsics.areEqual(target, "com.tencent.mm.sandbox.updater.AppUpdaterUI") || !WechatEnhanceHook.this.prefBool("enhance_block_update", true)) {
                        return;
                    }
                    WechatEnhanceHook.this.logI("已拦截微信更新弹窗启动 (AppUpdaterUI)");
                    param.setResult((Object) null);
                }
            }});
            wechatEnhanceHook.logI("微信更新弹窗拦截已安装 (startActivityForResult -> AppUpdaterUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("微信更新弹窗拦截安装失败", thM3562exceptionOrNullimpl);
        }
    }

    private final void installBlockTinkerRuntime(ClassLoader cl) {
        boolean hookedSync = false;
        boolean hookedPatchSvc = false;
        try {
            Class<?> syncRespCls = cl.loadClass("com.tencent.mm.plugin.hp.util.TinkerSyncResponse");
            XposedHelpers.findAndHookMethod(syncRespCls, "a", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    if (WechatEnhanceHook.this.prefBool("enhance_block_tinker", true)) {
                        Object patchId = null;
                        try {
                            patchId = XposedHelpers.getObjectField(param.thisObject, "m");
                        } catch (Throwable ignored) {
                        }
                        WechatEnhanceHook.this.logI("已拦截微信热更补丁云控下发 (TinkerSyncResponse, patchId=" + patchId + ")");
                        param.setResult(Boolean.FALSE);
                    }
                }
            });
            hookedSync = true;
        } catch (Throwable th) {
            INSTANCE.logE("TinkerSyncResponse 热更云控拦截安装失败", th);
        }
        try {
            Class<?> patchSvcCls = cl.loadClass("com.tencent.tinker.lib.service.TinkerPatchService");
            XposedHelpers.findAndHookMethod(patchSvcCls, "onHandleIntent", Intent.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    if (WechatEnhanceHook.this.prefBool("enhance_block_tinker", true)) {
                        WechatEnhanceHook.this.logI("已拦截微信 Tinker 热更补丁合成服务 (runtime TinkerPatchService)");
                        param.setResult(null);
                    }
                }
            });
            hookedPatchSvc = true;
        } catch (Throwable ignored) {
        }
        logI("微信热更补丁运行期拦截已安装 (syncResp=" + hookedSync + ", patchService=" + hookedPatchSvc + ")");
    }

    /* private */ final void installAutoLoadOriginalImage(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            cl.loadClass("com.tencent.mm.ui.chatting.gallery.ImageGalleryUI");
            XposedHelpers.findAndHookMethod(View.class, "setVisibility", new Object[]{Integer.TYPE, new WechatEnhanceHook$installAutoLoadOriginalImage$1$1(wechatEnhanceHook)});
            wechatEnhanceHook.logI("自动加载原图已安装 (ImageGalleryUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("自动加载原图安装失败", thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity findActivity(Context ctx) {
        Context c = ctx;
        int guard = 0;
        while (true) {
            Context baseContext = null;
            if (c == null) {
                break;
            }
            int guard2 = guard + 1;
            if (guard >= 8) {
                break;
            }
            if (c instanceof Activity) {
                return (Activity) c;
            }
            ContextWrapper contextWrapper = c instanceof ContextWrapper ? (ContextWrapper) c : null;
            if (contextWrapper != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            c = baseContext;
            guard = guard2;
        }
        return null;
    }

    /* private */ final void installAutoVoiceToText(Method insertMethod, final Method voiceTransformMethod, Method voiceEnterMethod) {
        Object obj;
        if (insertMethod == null || voiceTransformMethod == null || voiceEnterMethod == null) {
            logE$default(this, "语音自动转文字：缺少锚点 (insert=" + (insertMethod != null) + ", transform=" + (voiceTransformMethod != null) + ", enter=" + (voiceEnterMethod != null) + ")", null, 2, null);
            return;
        }
        Object[] declaredFields = voiceTransformMethod.getDeclaringClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        Object[] objArr = declaredFields;
        int length = objArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = objArr[i];
            Field field = (Field) obj;
            if (!Modifier.isStatic(field.getModifiers()) && Intrinsics.areEqual(field.getType(), String.class)) {
                break;
            } else {
                i++;
            }
        }
        final Field talkerField = (Field) obj;
        if (talkerField != null) {
            talkerField.setAccessible(true);
        }
        XposedBridge.hookMethod(voiceEnterMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installAutoVoiceToText.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object objM3559constructorimpl = null;
                List pending;
                List list;
                Intrinsics.checkNotNullParameter(param, "param");
                Object comp = param.thisObject;
                if (comp == null) {
                    return;
                }
                Field field2 = talkerField;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Object obj2 = field2 != null ? field2.get(comp) : null;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(obj2 instanceof String ? (String) obj2 : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                String talker = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
                WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                WechatEnhanceHook.activeTransformComp = new WeakReference(comp);
                WechatEnhanceHook wechatEnhanceHook2 = WechatEnhanceHook.INSTANCE;
                WechatEnhanceHook.activeTransformTalker = talker;
                String str = talker;
                if ((str == null || str.length() == 0) || !WechatEnhanceHook.INSTANCE.prefBool("enhance_auto_voice_text", true) || (pending = (List) WechatEnhanceHook.pendingVoiceByTalker.remove(talker)) == null) {
                    return;
                }
                synchronized (pending) {
                    list = CollectionsKt.toList(pending);
                }
                List snapshot = list;
                Method method = voiceTransformMethod;
                int i2 = 0;
                for (Object obj3 : snapshot) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    WechatEnhanceHook.INSTANCE.scheduleVoiceTransform(comp, method, obj3, (((long) i2) * 350) + 450);
                    i2 = i3;
                }
            }
        });
        XposedBridge.hookMethod(insertMethod, new AnonymousClass2(voiceTransformMethod));
        logI("语音自动转文字已安装 → transform=" + voiceTransformMethod.getDeclaringClass().getName() + "." + voiceTransformMethod.getName() + ", enter=" + voiceEnterMethod.getName() + ", talkerField=" + (talkerField != null ? talkerField.getName() : null));
    }

    /* JADX INFO: renamed from: com.qq.xposedtest.wechat.WechatEnhanceHook$installAutoVoiceToText$2, reason: invalid class name */
    /* JADX INFO: compiled from: WechatEnhanceHook.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatEnhanceHook$installAutoVoiceToText$2", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2 extends XC_MethodHook {
        final /* synthetic */ Method $voiceTransformMethod;

        AnonymousClass2(Method $voiceTransformMethod) {
            this.$voiceTransformMethod = $voiceTransformMethod;
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            if (WechatEnhanceHook.INSTANCE.prefBool("enhance_auto_voice_text", true)) {
                Object[] args = param.args;
                Intrinsics.checkNotNullExpressionValue(args, "args");
                Object msg = ArraysKt.getOrNull(args, 0);
                if (msg == null) {
                    return;
                }
                Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_type");
                Integer num = fieldValue instanceof Integer ? (Integer) fieldValue : null;
                if (num != null) {
                    int type = num.intValue();
                    if (type != 34) {
                        return;
                    }
                    Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_isSend");
                    Integer num2 = fieldValue2 instanceof Integer ? (Integer) fieldValue2 : null;
                    boolean isSend = (num2 != null ? num2.intValue() : 0) != 0;
                    if (isSend) {
                        return;
                    }
                    Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_createTime");
                    Long l = fieldValue3 instanceof Long ? (Long) fieldValue3 : null;
                    if (l != null) {
                        long createTime = l.longValue();
                        if (System.currentTimeMillis() - createTime > 120000) {
                            return;
                        }
                        Object fieldValue4 = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
                        String str = fieldValue4 instanceof String ? (String) fieldValue4 : null;
                        if (str == null) {
                            return;
                        }
                        String talker = str;
                        if (talker.length() == 0) {
                            return;
                        }
                        WeakReference weakReference = WechatEnhanceHook.activeTransformComp;
                        Object comp = weakReference != null ? weakReference.get() : null;
                        if (comp == null || !Intrinsics.areEqual(WechatEnhanceHook.activeTransformTalker, talker)) {
                            ConcurrentHashMap concurrentHashMap = WechatEnhanceHook.pendingVoiceByTalker;
                            final Function1 function1 = new Function1() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installAutoVoiceToText$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WechatEnhanceHook.AnonymousClass2.afterHookedMethod$lambda$0((String) obj);
                                }
                            };
                            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(talker, new Function() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installAutoVoiceToText$2$$ExternalSyntheticLambda1
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return WechatEnhanceHook.AnonymousClass2.afterHookedMethod$lambda$1(function1, obj);
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "computeIfAbsent(...)");
                            List list = (List) objComputeIfAbsent;
                            synchronized (list) {
                                list.add(msg);
                                while (list.size() > 5) {
                                    list.remove(0);
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                            return;
                        }
                        WechatEnhanceHook.INSTANCE.scheduleVoiceTransform(comp, this.$voiceTransformMethod, msg, 450L);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List afterHookedMethod$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Collections.synchronizedList(new ArrayList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List afterHookedMethod$lambda$1(Function1 $tmp0, Object p0) {
            return (List) $tmp0.invoke(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleVoiceTransform(final Object comp, final Method transformMethod, final Object msg, long delayMs) {
        Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_msgId");
        Long l = fieldValue instanceof Long ? (Long) fieldValue : null;
        final long msgId = l != null ? l.longValue() : 0L;
        if (msgId <= 0 || !autoTransDoneIds.add(Long.valueOf(msgId))) {
            return;
        }
        mainHandler.postDelayed(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                WechatEnhanceHook.scheduleVoiceTransform$lambda$24(transformMethod, comp, msg, msgId);
            }
        }, delayMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleVoiceTransform$lambda$24(Method $transformMethod, Object $comp, Object $msg, long $msgId) {
        Object objM3559constructorimpl = null;
        if (INSTANCE.prefBool("enhance_auto_voice_text", true)) {
            WechatEnhanceHook wechatEnhanceHook = INSTANCE;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                switch ($transformMethod.getParameterCount()) {
                    case 4:
                        $transformMethod.invoke($comp, $msg, false, -1, 0);
                        break;
                    case 5:
                        $transformMethod.invoke($comp, $msg, false, -1, 0, 0);
                        break;
                    default:
                        throw new IllegalStateException(("未知语音转文字方法参数个数: " + $transformMethod.getParameterCount()).toString());
                }
                wechatEnhanceHook.logI("已自动触发语音转文字 msgId=" + $msgId);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                INSTANCE.logE("自动语音转文字调用失败 msgId=" + $msgId, thM3562exceptionOrNullimpl);
            }
        }
    }

    /* private */ final void installSnsNoFold(Method snsCopyStateMethod) {
        if (snsCopyStateMethod == null) {
            logE$default(this, "朋友圈防折叠：未命中 SnsCopyStateSave.getCurrentState 锚点", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(snsCopyStateMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installSnsNoFold.1
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (WechatEnhanceHook.INSTANCE.prefBool("enhance_sns_no_fold", true)) {
                    param.setResult((Object) null);
                }
            }
        });
        logI("朋友圈防折叠已安装 → " + snsCopyStateMethod.getDeclaringClass().getName() + "." + snsCopyStateMethod.getName());
    }

    /* private */ final void installEmojiDecodeCache(Method emojiDecodeMethod) {
        if (emojiDecodeMethod == null) {
            logE$default(this, "表情包保存：未命中 decodeEmojiData 锚点", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(emojiDecodeMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installEmojiDecodeCache.1
            /* JADX WARN: Code duplicated, block: B:30:0x0066 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:28:0x0052, B:30:0x0066, B:32:0x006e, B:34:0x0072, B:36:0x0076), top: B:49:0x0052 }] */
            /* JADX WARN: Code duplicated, block: B:31:0x006d  */
            /* JADX WARN: Code duplicated, block: B:34:0x0072 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:28:0x0052, B:30:0x0066, B:32:0x006e, B:34:0x0072, B:36:0x0076), top: B:49:0x0052 }] */
            /* JADX WARN: Code duplicated, block: B:35:0x0075  */
            /* JADX WARN: Code duplicated, block: B:43:0x008d  */
            /* JADX WARN: Code duplicated, block: B:46:0x0093 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:49:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object objM3559constructorimpl = null;
                Method noArgMethod;
                Object objInvoke;
                String str;
                Intrinsics.checkNotNullParameter(param, "param");
                Object result = param.getResult();
                byte[] bytes = result instanceof byte[] ? (byte[]) result : null;
                if (bytes != null && bytes.length >= 12) {
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object emojiInfo = ArraysKt.getOrNull(args, 0);
                    if (emojiInfo == null) {
                        return;
                    }
                    Object fieldValue = WechatReflect.INSTANCE.getFieldValue(emojiInfo, "field_md5");
                    String md5 = fieldValue instanceof String ? (String) fieldValue : null;
                    if (md5 == null) {
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            noArgMethod = WechatReflect.INSTANCE.getNoArgMethod(emojiInfo.getClass(), "getMd5");
                            if (noArgMethod != null) {
                                try { objInvoke = noArgMethod.invoke(emojiInfo, new Object[0]); } catch (Exception _e) { objInvoke = null; }
                            } else {
                                objInvoke = null;
                            }
                            if (objInvoke instanceof String) {
                                str = (String) objInvoke;
                            } else {
                                str = null;
                            }
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(str);
                        } catch (Throwable th) {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        md5 = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
                        if (md5 == null) {
                            return;
                        }
                    } else {
                        if (!(md5.length() > 0)) {
                            md5 = null;
                        }
                        if (md5 == null) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            noArgMethod = WechatReflect.INSTANCE.getNoArgMethod(emojiInfo.getClass(), "getMd5");
                            if (noArgMethod != null) {
                                try { objInvoke = noArgMethod.invoke(emojiInfo, new Object[0]); } catch (Exception _e) { objInvoke = null; }
                            } else {
                                objInvoke = null;
                            }
                            if (objInvoke instanceof String) {
                                str = (String) objInvoke;
                            } else {
                                str = null;
                            }
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(str);
                            md5 = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
                            if (md5 == null) {
                                return;
                            }
                        }
                    }
                    WechatEnhanceHook.emojiBytesCache.put(md5, bytes);
                }
            }
        });
        logI("表情包解密缓存已安装 → " + emojiDecodeMethod.getDeclaringClass().getName() + "." + emojiDecodeMethod.getName());
    }

    /* private */ final void installVoiceSpeedPlayer(final Method setSpeedMethod, Method startPlayMethod) {
        silkSetSpeedRef = setSpeedMethod;
        if (setSpeedMethod == null || startPlayMethod == null) {
            logE$default(this, "语音倍速：缺少锚点 (setSpeed=" + (setSpeedMethod != null) + ", startPlay=" + (startPlayMethod != null) + ")", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(startPlayMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installVoiceSpeedPlayer.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Object player = param.thisObject;
                if (player == null) {
                    return;
                }
                WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                WechatEnhanceHook.currentSilkPlayer = new WeakReference(player);
                if (WechatEnhanceHook.INSTANCE.prefBool("enhance_voice_enhance", true)) {
                    float sp = WechatEnhanceHook.voiceSpeed;
                    if (sp > 1.01f) {
                        Method method = setSpeedMethod;
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method.invoke(player, Float.valueOf(sp)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
        });
        logI("语音倍速已安装 → " + startPlayMethod.getDeclaringClass().getName() + "." + startPlayMethod.getName() + " + " + setSpeedMethod.getName() + " (当前 " + voiceSpeed + "x)");
    }

    /* private */ final void installShowMsgTime(Method chatBindMethod) {
        Object objM3559constructorimpl = null;
        Object obj;
        if (chatBindMethod == null) {
            logE$default(this, "聊天消息时间显示：未命中 _onBindViewHolder 锚点", null, 2, null);
            return;
        }
        Class<?> declaringClass = chatBindMethod.getDeclaringClass();
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            Method method = declaringClass.getMethod("getItem", Integer.TYPE);
            method.setAccessible(true);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Method getItemMethod = (Method) objM3559constructorimpl;
        if (getItemMethod == null) {
            Object[] declaredMethods = declaringClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            Object[] objArr = declaredMethods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                Method method2 = (Method) obj;
                if (Intrinsics.areEqual(method2.getName(), "getItem") && method2.getParameterCount() == 1 && Intrinsics.areEqual(method2.getParameterTypes()[0], Integer.TYPE)) {
                    break;
                } else {
                    i++;
                }
            }
            getItemMethod = (Method) obj;
            if (getItemMethod != null) {
                getItemMethod.setAccessible(true);
            }
            final Method _getItemMethod = getItemMethod;
        }
        final Method _finalGetItemMethod = getItemMethod;
        if (getItemMethod == null) {
            logE$default(this, "聊天消息时间显示：未找到 " + declaringClass.getName() + ".getItem(int)", null, 2, null);
        } else {
            XposedBridge.hookMethod(chatBindMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installShowMsgTime.1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object msg;
                    int origPadTop;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object holder = ArraysKt.getOrNull(args, 0);
                    if (holder == null) {
                    }
                    Object fieldValue = WechatReflect.INSTANCE.getFieldValue(holder, "itemView");
                    ViewGroup viewGroup = fieldValue instanceof ViewGroup ? (ViewGroup) fieldValue : null;
                    if (viewGroup == null) {
                        return;
                    }
                    ViewGroup itemView = viewGroup;
                    if (!WechatEnhanceHook.INSTANCE.prefBool("enhance_show_msg_time", true)) {
                        WechatEnhanceHook.INSTANCE.hideMeta(itemView);
                        return;
                    }
                    Object[] args2 = param.args;
                    Intrinsics.checkNotNullExpressionValue(args2, "args");
                    Object orNull = ArraysKt.getOrNull(args2, 1);
                    Integer num = orNull instanceof Integer ? (Integer) orNull : null;
                    if (num == null) {
                        return;
                    }
                    int pos = num.intValue();
                    Method method3 = _finalGetItemMethod;
                    try {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        msg = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method3.invoke(param.thisObject, Integer.valueOf(pos)));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        msg = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(msg)) {
                        msg = null;
                    }
                    if (msg == null) {
                        return;
                    }
                    Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_type");
                    Integer num2 = fieldValue2 instanceof Integer ? (Integer) fieldValue2 : null;
                    int type = num2 != null ? num2.intValue() : 1;
                    switch (type) {
                        case 10000:
                        case 268445456:
                            WechatEnhanceHook.INSTANCE.hideMeta(itemView);
                            break;
                        default:
                            Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_createTime");
                            Long l = fieldValue3 instanceof Long ? (Long) fieldValue3 : null;
                            if (l != null) {
                                long createTime = l.longValue();
                                if (createTime <= 0) {
                                    WechatEnhanceHook.INSTANCE.hideMeta(itemView);
                                    break;
                                } else {
                                    Object fieldValue4 = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
                                    String talker = fieldValue4 instanceof String ? (String) fieldValue4 : null;
                                    if (talker == null) {
                                        talker = "";
                                    }
                                    if (com.qq.xposedtest.KtShim.Strings.startsWith$default(talker, "gh_", false, 2, (Object) null) || Intrinsics.areEqual(talker, "notifymessage") || Intrinsics.areEqual(talker, "weixin") || Intrinsics.areEqual(talker, "newsapp")) {
                                        WechatEnhanceHook.INSTANCE.hideMeta(itemView);
                                        break;
                                    } else {
                                        View avatar = WechatEnhanceHook.INSTANCE.findAvatarView(itemView);
                                        if (avatar == null || avatar.getVisibility() != 0) {
                                            WechatEnhanceHook.INSTANCE.hideMeta(itemView);
                                            break;
                                        } else {
                                            TextView metaTv = WechatEnhanceHook.INSTANCE.getOrCreateMetaTextView(itemView);
                                            if (metaTv != null) {
                                                String label = WechatEnhanceHook.INSTANCE.formatAvatarTime(createTime);
                                                CharSequence text = metaTv.getText();
                                                if (!Intrinsics.areEqual(text != null ? text.toString() : null, label)) {
                                                    metaTv.setText(label);
                                                }
                                                if (metaTv.getVisibility() != 0) {
                                                    metaTv.setVisibility(0);
                                                }
                                                float dp = itemView.getResources().getDisplayMetrics().density;
                                                Object tag = itemView.getTag(1594495541);
                                                Integer num3 = tag instanceof Integer ? (Integer) tag : null;
                                                if (num3 != null) {
                                                    origPadTop = num3.intValue();
                                                } else {
                                                    origPadTop = itemView.getPaddingTop();
                                                    Object msg2 = Integer.valueOf(origPadTop);
                                                    itemView.setTag(1594495541, msg2);
                                                }
                                                float needTopDp = com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) label, '\n', false, 2, (Object) null) ? 23.0f : 13.0f;
                                                int targetPadTop = Math.max(origPadTop, (int) (needTopDp * dp));
                                                if (itemView.getPaddingTop() != targetPadTop) {
                                                    itemView.setPadding(itemView.getPaddingLeft(), targetPadTop, itemView.getPaddingRight(), itemView.getPaddingBottom());
                                                }
                                                itemView.setClipToPadding(false);
                                                itemView.setClipChildren(false);
                                                WechatEnhanceHook.INSTANCE.positionMetaAboveAvatar(itemView, metaTv, avatar);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            logI("聊天消息头像顶部时间已安装 → " + declaringClass.getName() + "." + chatBindMethod.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideMeta(ViewGroup itemView) {
        int origPadTop;
        View viewFindViewWithTag = itemView.findViewWithTag("hxd_msg_meta_tv");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setVisibility(8);
        }
        Object tag = itemView.getTag(1594495541);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null && itemView.getPaddingTop() != (origPadTop = num.intValue())) {
            itemView.setPadding(itemView.getPaddingLeft(), origPadTop, itemView.getPaddingRight(), itemView.getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View findAvatarView(ViewGroup itemView) {
        Object tag = itemView.getTag();
        if (tag != null) {
            Object fieldValue = WechatReflect.INSTANCE.getFieldValue(tag, "avatarIV");
            View view = fieldValue instanceof View ? (View) fieldValue : null;
            if (view != null) {
                return view;
            }
        }
        return findAvatarView$walk$31(itemView);
    }

    /* private */ static final View findAvatarView$walk$31(View v) {
        String string;
        CharSequence contentDescription = v.getContentDescription();
        boolean z = false;
        if (contentDescription != null && (string = contentDescription.toString()) != null && com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) string, (CharSequence) "头像", false, 2, (Object) null)) {
            z = true;
        }
        if (z && v.getVisibility() == 0) {
            return v;
        }
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                View viewFindAvatarView$walk$31 = findAvatarView$walk$31(childAt);
                if (viewFindAvatarView$walk$31 != null) {
                    return viewFindAvatarView$walk$31;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void positionMetaAboveAvatar(final ViewGroup itemView, final TextView metaTv, final View avatar) {
        final float dp = itemView.getResources().getDisplayMetrics().density;
        final int gap = (int) (1 * dp);
        final int widthPx = (int) (52 * dp);
        itemView.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                WechatEnhanceHook.positionMetaAboveAvatar$syncPos(metaTv, avatar, itemView, dp, gap, widthPx);
            }
        });
        if (avatar.getTag(1594495540) == null) {
            avatar.setTag(1594495540, true);
            avatar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda5
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    WechatEnhanceHook.positionMetaAboveAvatar$syncPos(metaTv, avatar, itemView, dp, gap, widthPx);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void positionMetaAboveAvatar$syncPos(TextView $metaTv, View $avatar, ViewGroup $itemView, float dp, int gap, int widthPx) {
        if ($metaTv.getVisibility() != 0) {
            return;
        }
        if ($avatar.getVisibility() != 0 || $avatar.getWidth() <= 0 || $avatar.getHeight() <= 0) {
            $metaTv.setVisibility(8);
            return;
        }
        int left = $avatar.getLeft();
        int top = $avatar.getTop();
        ViewParent p = $avatar.getParent();
        int guard = 0;
        while ((p instanceof View) && p != $itemView) {
            int guard2 = guard + 1;
            if (guard >= 10) {
                break;
            }
            left += ((View) p).getLeft();
            top += ((View) p).getTop();
            p = ((View) p).getParent();
            guard = guard2;
        }
        if (p != $itemView) {
            $metaTv.setVisibility(8);
            return;
        }
        int metaH = $metaTv.getHeight() > 0 ? $metaTv.getHeight() : (int) (11 * dp);
        float centerX = left + ($avatar.getWidth() / 2.0f);
        int targetY = RangesKt.coerceAtLeast((top - metaH) - gap, 0);
        $metaTv.setX(RangesKt.coerceAtLeast(centerX - (widthPx / 2.0f), 0.0f));
        $metaTv.setY(targetY);
        $metaTv.bringToFront();
    }

    /* private */ final void installNativeChatMenu(Method menuCreateMethod, Method menuClickMethod) {
        if (menuCreateMethod == null || menuClickMethod == null) {
            logE$default(this, "原生长按菜单增强：缺少锚点 (create=" + (menuCreateMethod != null) + ", click=" + (menuClickMethod != null) + ")", null, 2, null);
            return;
        }
        XposedBridge.hookMethod(menuCreateMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installNativeChatMenu.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object msg;
                String string;
                Intrinsics.checkNotNullParameter(param, "param");
                Object[] args = param.args;
                Intrinsics.checkNotNullExpressionValue(args, "args");
                Object menu = ArraysKt.getOrNull(args, 0);
                if (menu == null) {
                    return;
                }
                Object[] args2 = param.args;
                Intrinsics.checkNotNullExpressionValue(args2, "args");
                Object orNull = ArraysKt.getOrNull(args2, 1);
                View view = orNull instanceof View ? (View) orNull : null;
                if (view == null || (msg = WechatEnhanceHook.extractMsgFromDataTag$default(WechatEnhanceHook.INSTANCE, view.getTag(), 0, 2, null)) == null) {
                    return;
                }
                Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_type");
                Integer num = fieldValue instanceof Integer ? (Integer) fieldValue : null;
                if (num == null) {
                    return;
                }
                int type = num.intValue();
                Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_imgPath");
                String imgPath = fieldValue2 instanceof String ? (String) fieldValue2 : null;
                String content = "";
                if (imgPath == null) {
                    imgPath = "";
                }
                Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_content");
                if (fieldValue3 != null && (string = fieldValue3.toString()) != null) {
                    content = string;
                }
                if (type == 34) {
                    if ((imgPath.length() > 0) && WechatEnhanceHook.INSTANCE.prefBool("enhance_voice_enhance", true)) {
                        WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        int shareIcon = wechatEnhanceHook.lookupDrawable(context, "icons_filled_share");
                        WechatEnhanceHook wechatEnhanceHook2 = WechatEnhanceHook.INSTANCE;
                        Context context2 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        int speedIcon = wechatEnhanceHook2.lookupDrawable(context2, "icons_filled_play");
                        WechatEnhanceHook wechatEnhanceHook3 = WechatEnhanceHook.INSTANCE;
                        Context context3 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        int saveIcon = wechatEnhanceHook3.lookupDrawable(context3, "icons_filled_download");
                        WechatEnhanceHook.INSTANCE.addNativeMenuItem(menu, 90011, "转发", shareIcon);
                        String spLabel = WechatEnhanceHook.voiceSpeed > 1.01f ? "倍速(" + WechatEnhanceHook.voiceSpeed + "x)" : "倍速";
                        WechatEnhanceHook.INSTANCE.addNativeMenuItem(menu, 90012, spLabel, speedIcon);
                        WechatEnhanceHook.INSTANCE.addNativeMenuItem(menu, 90013, "导出语音", saveIcon);
                        return;
                    }
                }
                if ((type == 47 || type == 1048625) && WechatEnhanceHook.INSTANCE.prefBool("enhance_emoji_save", true)) {
                    String md5 = WechatEnhanceHook.INSTANCE.extractEmojiMd5(imgPath, content);
                    if (md5.length() > 0) {
                        WechatEnhanceHook wechatEnhanceHook4 = WechatEnhanceHook.INSTANCE;
                        Context context4 = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        int saveIcon2 = wechatEnhanceHook4.lookupDrawable(context4, "icons_filled_download");
                        WechatEnhanceHook.INSTANCE.addNativeMenuItem(menu, 90014, "保存原图", saveIcon2);
                    }
                }
            }
        });
        XposedBridge.hookMethod(menuClickMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.installNativeChatMenu.2
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                Activity act;
                String content;
                Intrinsics.checkNotNullParameter(param, "param");
                Object[] args = param.args;
                Intrinsics.checkNotNullExpressionValue(args, "args");
                Object orNull = ArraysKt.getOrNull(args, 0);
                MenuItem item = orNull instanceof MenuItem ? (MenuItem) orNull : null;
                if (item == null) {
                }
                int id = item.getItemId();
                if (id != 90011 && id != 90012 && id != 90013 && id != 90014) {
                    return;
                }
                param.setResult((Object) null);
                Object listener = param.thisObject;
                if (listener == null) {
                    return;
                }
                Object dataTag = WechatEnhanceHook.INSTANCE.findDataTagField(listener);
                Object msg = WechatEnhanceHook.extractMsgFromDataTag$default(WechatEnhanceHook.INSTANCE, dataTag, 0, 2, null);
                if (msg == null || (act = WechatEnhanceHook.INSTANCE.extractActivityFromMenuListener(listener)) == null) {
                    return;
                }
                Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_imgPath");
                String str = fieldValue instanceof String ? (String) fieldValue : null;
                String imgPath = str == null ? "" : str;
                Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_content");
                if (fieldValue2 == null || (content = fieldValue2.toString()) == null) {
                    content = "";
                }
                Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_msgId");
                Long l = fieldValue3 instanceof Long ? (Long) fieldValue3 : null;
                long msgId = l != null ? l.longValue() : -1L;
                Object fieldValue4 = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
                String str2 = fieldValue4 instanceof String ? (String) fieldValue4 : null;
                String talker = str2 == null ? "" : str2;
                switch (id) {
                    case 90011:
                        if (imgPath.length() > 0) {
                            WechatEnhanceHook.INSTANCE.launchNativeVoiceForward(act, imgPath, WechatEnhanceHook.INSTANCE.parseVoiceDurationMs(content), msgId, talker);
                        }
                        break;
                    case 90012:
                        WechatEnhanceHook.INSTANCE.showVoiceSpeedPicker(act);
                        break;
                    case 90013:
                        if (imgPath.length() > 0) {
                            WechatEnhanceHook.INSTANCE.exportVoiceFile(act, imgPath);
                        }
                        break;
                    case 90014:
                        String md5 = WechatEnhanceHook.INSTANCE.extractEmojiMd5(imgPath, content);
                        if (md5.length() > 0) {
                            WechatEnhanceHook.INSTANCE.saveEmojiToGallery(act, md5);
                        }
                        break;
                }
            }
        });
        logI("原生长按菜单增强已安装 → create=" + menuCreateMethod.getDeclaringClass().getName() + "." + menuCreateMethod.getName() + ", click=" + menuClickMethod.getDeclaringClass().getName() + "." + menuClickMethod.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    public final void addNativeMenuItem(Object menu, int itemId, String title, int iconRes) {
        Object objM3559constructorimpl = null;
        Object obj;
        boolean z = false;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            if (iconRes > 0) {
                Object[] methods = menu.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Object[] objArr = methods;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        obj = objArr[i];
                        Method method = (Method) obj;
                        if (method.getParameterCount() != 5 || !Intrinsics.areEqual(method.getParameterTypes()[0], Integer.TYPE)) {
                            z = false;
                        } else {
                            z = true;
                            if (!Intrinsics.areEqual(method.getParameterTypes()[1], Integer.TYPE) || !Intrinsics.areEqual(method.getParameterTypes()[2], Integer.TYPE) || !CharSequence.class.isAssignableFrom(method.getParameterTypes()[3]) || !Intrinsics.areEqual(method.getParameterTypes()[4], Integer.TYPE)) {
                                z = false;
                            }
                        }
                        if (z) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                Method method2 = (Method) obj;
                if (method2 != null) {
                    method2.invoke(menu, 0, Integer.valueOf(itemId), 0, title, Integer.valueOf(iconRes));
                    return;
                }
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(menu, "add", new Object[]{0, Integer.valueOf(itemId), 0, title}));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("添加菜单项失败 title=" + title, thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int lookupDrawable(Context ctx, String name) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            Resources resources = ctx.getResources();
            String packageName = ctx.getPackageName();
            Integer numValueOf = Integer.valueOf(resources.getIdentifier(name, "raw", packageName));
            if (!(numValueOf.intValue() != 0)) {
                numValueOf = null;
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : resources.getIdentifier(name, "drawable", packageName)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = 0;
        }
        return ((Number) objM3559constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractEmojiMd5(String imgPath, String content) {
        List<String> groupValues;
        if (imgPath.length() > 0) {
            return imgPath;
        }
        String str = null;
        MatchResult matchResultFind$default = com.qq.xposedtest.KtShim.Regexes.find$default(EMOJI_MD5_REGEX, content, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
            str = groupValues.get(1);
        }
        return str == null ? "" : str;
    }

    static /* synthetic */ Object extractMsgFromDataTag$default(WechatEnhanceHook wechatEnhanceHook, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return wechatEnhanceHook.extractMsgFromDataTag(obj, i);
    }

    /* private */ final Object extractMsgFromDataTag(Object tag, int depth) {
        Object v;
        Object objExtractMsgFromDataTag;
        Object v2;
        if (tag == null || depth > 2) {
            return null;
        }
        if (WechatReflect.INSTANCE.getField(tag.getClass(), "field_type") != null) {
            return tag;
        }
        Iterator it = ArrayIteratorKt.iterator(tag.getClass().getMethods());
        while (it.hasNext()) {
            Method m = (Method) it.next();
            if (m.getParameterCount() == 0) {
                String name = m.getReturnType().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "com.tencent.mm.storage.", false, 2, (Object) null)) {
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        WechatEnhanceHook wechatEnhanceHook = this;
                        v2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(m.invoke(tag, new Object[0]));
                    } catch (Throwable th) {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        v2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(v2)) {
                        v2 = null;
                    }
                    if (v2 != null && WechatReflect.INSTANCE.getField(v2.getClass(), "field_type") != null) {
                        return v2;
                    }
                } else {
                    continue;
                }
            }
        }
        for (Class<?> superclass = tag.getClass(); superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            Iterator it2 = ArrayIteratorKt.iterator(superclass.getDeclaredFields());
            while (it2.hasNext()) {
                Field f = (Field) it2.next();
                if (!Modifier.isStatic(f.getModifiers()) && !f.getType().isPrimitive() && !Intrinsics.areEqual(f.getType(), String.class)) {
                    f.setAccessible(true);
                    try {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        WechatEnhanceHook wechatEnhanceHook2 = this;
                        v = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f.get(tag));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        v = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(v)) {
                        v = null;
                    }
                    if (v == null) {
                        continue;
                    } else {
                        if (WechatReflect.INSTANCE.getField(v.getClass(), "field_type") != null) {
                            return v;
                        }
                        if (depth < 2) {
                            String name2 = v.getClass().getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(name2, "android.", false, 2, (Object) null)) {
                                continue;
                            } else {
                                String name3 = v.getClass().getName();
                                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                if (!com.qq.xposedtest.KtShim.Strings.startsWith$default(name3, "java.", false, 2, (Object) null) && (objExtractMsgFromDataTag = extractMsgFromDataTag(v, depth + 1)) != null) {
                                    return objExtractMsgFromDataTag;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object findDataTagField(Object listener) {
        Object v;
        Iterator it = ArrayIteratorKt.iterator(listener.getClass().getDeclaredFields());
        while (it.hasNext()) {
            Field f = (Field) it.next();
            if (!Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    WechatEnhanceHook wechatEnhanceHook = this;
                    v = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f.get(listener));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    v = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(v)) {
                    v = null;
                }
                if (v != null && extractMsgFromDataTag$default(this, v, 0, 2, null) != null) {
                    return v;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity extractActivityFromMenuListener(Object listener) {
        Object outer;
        Object ctxObj;
        Object objM3559constructorimpl = null;
        Iterator it = ArrayIteratorKt.iterator(listener.getClass().getDeclaredFields());
        while (it.hasNext()) {
            Field f = (Field) it.next();
            if (!Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    WechatEnhanceHook wechatEnhanceHook = this;
                    outer = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f.get(listener));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    outer = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(outer)) {
                    outer = null;
                }
                if (outer == null) {
                    continue;
                } else {
                    Iterator it2 = ArrayIteratorKt.iterator(outer.getClass().getDeclaredFields());
                    while (it2.hasNext()) {
                        Field of = (Field) it2.next();
                        if (!Modifier.isStatic(of.getModifiers())) {
                            of.setAccessible(true);
                            try {
                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                WechatEnhanceHook wechatEnhanceHook2 = this;
                                ctxObj = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(of.get(outer));
                            } catch (Throwable th2) {
                                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                ctxObj = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(ctxObj)) {
                                ctxObj = null;
                            }
                            if (ctxObj == null) {
                                continue;
                            } else {
                                if (ctxObj instanceof Activity) {
                                    return (Activity) ctxObj;
                                }
                                Iterator it3 = ArrayIteratorKt.iterator(ctxObj.getClass().getMethods());
                                while (it3.hasNext()) {
                                    Method m = (Method) it3.next();
                                    if (m.getParameterCount() == 0 && Activity.class.isAssignableFrom(m.getReturnType())) {
                                        try {
                                            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            WechatEnhanceHook wechatEnhanceHook3 = this;
                                            Object objInvoke = m.invoke(ctxObj, new Object[0]);
                                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objInvoke instanceof Activity ? (Activity) objInvoke : null);
                                        } catch (Throwable th3) {
                                            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                                        }
                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                                            objM3559constructorimpl = null;
                                        }
                                        Activity activity = (Activity) objM3559constructorimpl;
                                        if (activity != null) {
                                            return activity;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showVoiceSpeedPicker(final Activity act) {
        final float[] speeds = {1.0f, 1.25f, 1.5f, 2.0f};
        String[] labels = new String[4];
        labels[0] = "1.0x 原速" + ((voiceSpeed > 1.0f ? 1 : (voiceSpeed == 1.0f ? 0 : -1)) == 0 ? " ✓" : "");
        labels[1] = "1.25x" + ((voiceSpeed > 1.25f ? 1 : (voiceSpeed == 1.25f ? 0 : -1)) == 0 ? " ✓" : "");
        labels[2] = "1.5x" + ((voiceSpeed > 1.5f ? 1 : (voiceSpeed == 1.5f ? 0 : -1)) == 0 ? " ✓" : "");
        labels[3] = "2.0x" + (voiceSpeed == 2.0f ? " ✓" : "");
        new AlertDialog.Builder(act).setTitle("设置语音播放倍速").setItems(labels, new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatEnhanceHook.showVoiceSpeedPicker$lambda$48(speeds, act, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVoiceSpeedPicker$lambda$48(float[] $speeds, Activity $act, DialogInterface dialogInterface, int which) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        float sp = $speeds[which];
        voiceSpeed = sp;
        Application application = appRef;
        if (application != null && (sharedPreferences = application.getSharedPreferences("hxd_enhance_local", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutFloat = editorEdit.putFloat("voice_speed", sp)) != null) {
            editorPutFloat.apply();
        }
        WeakReference<Object> weakReference = currentSilkPlayer;
        Object player = weakReference != null ? weakReference.get() : null;
        Method setM = silkSetSpeedRef;
        if (player != null && setM != null) {
            WechatEnhanceHook wechatEnhanceHook = INSTANCE;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(setM.invoke(player, Float.valueOf(sp)));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        }
        Toast.makeText($act, "语音播放倍速已设为 " + sp + "x", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getOrCreateMetaTextView(ViewGroup itemView) {
        ViewGroup.LayoutParams lp;
        View viewFindViewWithTag = itemView.findViewWithTag("hxd_msg_meta_tv");
        TextView textView = viewFindViewWithTag instanceof TextView ? (TextView) viewFindViewWithTag : null;
        if (textView != null) {
            return textView;
        }
        float dp = itemView.getResources().getDisplayMetrics().density;
        int widthPx = (int) (52 * dp);
        TextView tv = new TextView(itemView.getContext());
        tv.setTag("hxd_msg_meta_tv");
        tv.setTextSize(2, 8.5f);
        tv.setTextColor(-1719105400);
        tv.setGravity(1);
        tv.setIncludeFontPadding(false);
        tv.setLineSpacing(0.0f, 1.05f);
        if (itemView instanceof RelativeLayout) {
            lp = new RelativeLayout.LayoutParams(widthPx, -2);
        } else if (itemView instanceof FrameLayout) {
            lp = new FrameLayout.LayoutParams(widthPx, -2);
        } else {
            lp = new ViewGroup.LayoutParams(widthPx, -2);
        }
        itemView.setClipChildren(false);
        itemView.setClipToPadding(false);
        itemView.addView(tv, lp);
        return tv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatAvatarTime(long ts) {
        ZonedDateTime dt = Instant.ofEpochMilli(ts).atZone(ZONE);
        LocalDate d = dt.toLocalDate();
        LocalDate today = LocalDate.now(ZONE);
        if (Intrinsics.areEqual(d, today)) {
            String str = dt.format(FMT_HMS);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (Intrinsics.areEqual(d, today.minusDays(1L))) {
            return "昨天\n" + dt.format(FMT_HMS);
        }
        if (d.getYear() == today.getYear()) {
            return dt.getMonthValue() + "-" + dt.getDayOfMonth() + "\n" + dt.format(FMT_HMS);
        }
        return (dt.getYear() % 100) + "-" + dt.getMonthValue() + "-" + dt.getDayOfMonth() + "\n" + dt.format(FMT_HMS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int parseVoiceDurationMs(String content) {
        Integer intOrNull;
        List parts = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) content, new char[]{':'}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.getOrNull(parts, 1);
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return 3000;
        }
        return RangesKt.coerceIn(intOrNull.intValue(), 1000, 60000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveEmojiToGallery(Context ctx, String md5) {
        boolean z = false;
        Object objM3559constructorimpl = null;
        byte[] bArr = emojiBytesCache.get(md5);
        if (bArr == null) {
            Toast.makeText(ctx, "表情尚未解码缓存，点一下表情或稍后再点「存表情」", 0).show();
            return;
        }
        Triple<String, String, String> tripleDetectImageFormat = detectImageFormat(bArr);
        String strComponent1 = tripleDetectImageFormat.component1();
        String strComponent2 = tripleDetectImageFormat.component2();
        String strComponent3 = tripleDetectImageFormat.component3();
        String str = "wx_emoji_" + StringsKt.take(md5, 10) + "_" + (System.currentTimeMillis() % ((long) 10000)) + "." + strComponent1;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            ContentResolver contentResolver = ctx.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", strComponent2);
            z = false;
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/WeChatEmoji");
                    contentValues.put("is_pending", (Integer) 1);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                throw new IllegalStateException("MediaStore insert returned null".toString());
            }
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                throw new IllegalStateException("无法打开输出流".toString());
            }
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                outputStream.write(bArr);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, null);
                if (Build.VERSION.SDK_INT >= 29) {
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                }
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
                Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                if (thM3562exceptionOrNullimpl != null) {
                    INSTANCE.logE("保存表情失败 md5=" + md5, thM3562exceptionOrNullimpl);
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = boolValueOf;
                }
                Toast.makeText(ctx, ((Boolean) objM3559constructorimpl).booleanValue() ? "已保存表情" + strComponent3 + " 到相册 (WeChatEmoji)" : "保存表情失败，请检查相册权限", z ? 1 : 0).show();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStream, th2);
                }
            }
        } catch (Throwable th4) {
            Throwable th = th4;
            z = false;
        }
    }

    /* private */ final Triple<String, String, String> detectImageFormat(byte[] bytes) {
        if (bytes.length >= 6 && bytes[0] == 71 && bytes[1] == 73 && bytes[2] == 70) {
            return new Triple<>("gif", "image/gif", "动图(GIF)");
        }
        if (bytes.length >= 12 && bytes[0] == 82 && bytes[1] == 73 && bytes[8] == 87 && bytes[9] == 69) {
            return new Triple<>("webp", "image/webp", "动图/原图(WebP)");
        }
        if (bytes.length >= 8 && bytes[0] == -119 && bytes[1] == 80 && bytes[2] == 78) {
            return new Triple<>("png", "image/png", "原图(PNG)");
        }
        return new Triple<>("jpg", "image/jpeg", "原图(JPG)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchNativeVoiceForward(Activity act, String voiceImgPath, int durationMs, long msgId, String talker) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            Intent intent = new Intent();
            intent.setClassName(act.getPackageName(), "com.tencent.mm.ui.transmit.MsgRetransmitUI");
            intent.putExtra("Retr_Msg_Type", 7);
            intent.putExtra("Retr_File_Name", voiceImgPath);
            intent.putExtra("Retr_length", durationMs);
            if (msgId > 0) {
                intent.putExtra("Retr_Msg_Id", msgId);
            }
            if (talker.length() > 0) {
                intent.putExtra("Retr_Msg_Talker", talker);
            }
            act.startActivity(intent);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("拉起原生语音转发页失败", thM3562exceptionOrNullimpl);
            Toast.makeText(act, "拉起转发页面失败：" + thM3562exceptionOrNullimpl.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void exportVoiceFile(Context ctx, String imgPath) {
        String str;
        boolean z = false;
        boolean z2 = false;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objDb = WechatData.INSTANCE.db();
        if (objDb != null) {
            WechatEnhanceHook wechatEnhanceHook = INSTANCE;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Object objCallMethod = XposedHelpers.callMethod(objDb, "getPath", new Object[0]);
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof String ? (String) objCallMethod : null);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            str = (String) objM3559constructorimpl2;
        } else {
            str = null;
        }
        String str2 = str;
        File parentFile = str2 != null ? new File(str2).getParentFile() : null;
        File fileFindVoiceFile = null;
        try { fileFindVoiceFile = parentFile != null ? INSTANCE.findVoiceFile(parentFile, imgPath) : null; } catch (Exception _e) {}
        if (fileFindVoiceFile == null || !fileFindVoiceFile.isFile()) {
            Toast.makeText(ctx, "未找到本地语音文件（请先点一下语音下载）", 0).show();
            return;
        }
        String str3 = "wx_voice_" + (System.currentTimeMillis() % ((long) 100000)) + ".amr";
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook2 = this;
            byte[] bytes = FilesKt.readBytes(fileFindVoiceFile);
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues contentValues = new ContentValues();
                    z = false;
                    try {
                        contentValues.put("_display_name", str3);
                        z2 = true;
                        contentValues.put("mime_type", "audio/amr");
                        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/WeChatVoice");
                        Uri uriInsert = ctx.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                        if (uriInsert == null) {
                            throw new IllegalStateException("Downloads insert null".toString());
                        }
                        OutputStream outputStreamOpenOutputStream = ctx.getContentResolver().openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream == null) {
                            throw new IllegalStateException("无法打开输出流".toString());
                        }
                        OutputStream outputStream = outputStreamOpenOutputStream;
                        try {
                            outputStream.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStream, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(outputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        Throwable th = th4;
                        z2 = true;
                        Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    z = false;
                    z2 = true;
                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "WeChatVoice");
                    file.mkdirs();
                    FilesKt.writeBytes(new File(file, str3), bytes);
                }
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(z2));
            } catch (Throwable th5) {
                Throwable th = th5;
                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th6) {
            Throwable th = th6;
            z = false;
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("导出语音失败 imgPath=" + imgPath, thM3562exceptionOrNullimpl);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = boolValueOf;
        }
        Toast.makeText(ctx, ((Boolean) objM3559constructorimpl).booleanValue() ? "已导出到 Download/WeChatVoice/" + str3 : "导出语音失败", z2 ? 1 : 0).show();
    }

    /* private */ final File findVoiceFile(File accountDir, String imgPath) throws NoSuchAlgorithmException {
        Object next;
        File voiceRoot = new File(accountDir, "voice2");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = imgPath.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String md5 = com.qq.xposedtest.KtShim.Arrays.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatEnhanceHook.findVoiceFile$lambda$67(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        String strSubstring = md5.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = md5.substring(2, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = md5.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = md5.substring(2, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        Iterable candidates = CollectionsKt.listOf(new File[]{new File(voiceRoot, strSubstring + "/" + strSubstring2 + "/msg_" + imgPath + ".amr"), new File(voiceRoot, strSubstring3 + "/" + strSubstring4 + "/" + imgPath + ".amr"), new File(voiceRoot, "msg_" + imgPath + ".amr")});
        Iterator it = candidates.iterator();
        while (it.hasNext()) {
            next = it.next();
            File file = (File) next;
            if (file.isFile() && file.length() > 0) {
                return (File) next;
            }
        }
        next = null;
        return (File) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence findVoiceFile$lambda$67(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* private */ final String formatMsgTime(long ts) {
        ZonedDateTime dt = Instant.ofEpochMilli(ts).atZone(ZONE);
        LocalDate d = dt.toLocalDate();
        LocalDate today = LocalDate.now(ZONE);
        if (Intrinsics.areEqual(d, today)) {
            String str = dt.format(FMT_HMS);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (Intrinsics.areEqual(d, today.minusDays(1L))) {
            return "昨天 " + dt.format(FMT_HMS);
        }
        if (d.getYear() == today.getYear()) {
            String str2 = dt.format(FMT_MD_HMS);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String str3 = dt.format(FMT_YMD_HMS);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hookWebViewClient(Class<?> clientCls, Class<?> webViewCls) {
        for (Class<?> superclass = clientCls; superclass != null && !Intrinsics.areEqual(superclass, Object.class) && hookedWebClientClasses.add(superclass.getName()); superclass = superclass.getSuperclass()) {
            Iterator it = ArrayIteratorKt.iterator(superclass.getDeclaredMethods());
            while (it.hasNext()) {
                Method m = (Method) it.next();
                if (!Modifier.isAbstract(m.getModifiers()) && !Modifier.isStatic(m.getModifiers()) && Intrinsics.areEqual(m.getReturnType(), Void.TYPE) && m.getParameterCount() == 2) {
                    Class<?> cls = m.getParameterTypes()[0];
                    Class<?> cls2 = m.getParameterTypes()[1];
                    if (cls.isAssignableFrom(webViewCls) && Intrinsics.areEqual(cls2, String.class)) {
                        String name = m.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.contains((CharSequence) name, (CharSequence) "Resource", true)) {
                            String name2 = m.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (!StringsKt.contains((CharSequence) name2, (CharSequence) "Title", true)) {
                                XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook.hookWebViewClient.1
                                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        Object[] args = param.args;
                                        Intrinsics.checkNotNullExpressionValue(args, "args");
                                        Object wv = ArraysKt.getOrNull(args, 0);
                                        if (wv == null) {
                                            return;
                                        }
                                        Object[] args2 = param.args;
                                        Intrinsics.checkNotNullExpressionValue(args2, "args");
                                        Object orNull = ArraysKt.getOrNull(args2, 1);
                                        String url = orNull instanceof String ? (String) orNull : null;
                                        if (url != null && com.qq.xposedtest.KtShim.Strings.startsWith$default(url, "http", false, 2, (Object) null)) {
                                            WechatEnhanceHook.INSTANCE.onWebPageEvent(wv, url);
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }
    }

    /* private */ final void runLinkBypassJs(final Object webView) {
        final String js = "\n    (function(){\n      try {\n        if (window.__hxdLinkBypassed) return 'already';\n        function tryBypass() {\n          if (window.__hxdLinkBypassed) return true;\n          var host = (location.hostname || '').toLowerCase();\n          var bodyText = (document.body && document.body.innerText) || '';\n          var isIntercept = host.indexOf('weixin110.qq.com') !== -1\n            || (bodyText.indexOf('非微信官方网页') !== -1 && (bodyText.indexOf('继续访问') !== -1 || bodyText.indexOf('仍要访问') !== -1))\n            || (bodyText.indexOf('将要访问') !== -1 && bodyText.indexOf('申请恢复访问') !== -1);\n          if (!isIntercept) return false;\n          var els = document.querySelectorAll('a,button,div,span,p,label');\n          var target = null;\n          for (var i = 0; i < els.length; i++) {\n            var el = els[i];\n            var t = (el.textContent || '').trim();\n            if (t === '继续访问' || t === '仍要访问') {\n              target = el;\n            }\n          }\n          if (target) {\n            window.__hxdLinkBypassed = true;\n            var clickable = target.closest ? (target.closest('a,button,[role=\"button\"]') || target) : target;\n            clickable.click();\n            if (clickable !== target) { try { target.click(); } catch (e) {} }\n            return true;\n          }\n          return false;\n        }\n        if (tryBypass()) return 'clicked';\n        if (!window.__hxdLinkBypassObs && document.body) {\n          window.__hxdLinkBypassObs = new MutationObserver(function(){\n            if (tryBypass() && window.__hxdLinkBypassObs) {\n              window.__hxdLinkBypassObs.disconnect();\n            }\n          });\n          window.__hxdLinkBypassObs.observe(document.body, { childList: true, subtree: true, characterData: true });\n          setTimeout(function(){\n            tryBypass();\n            if (window.__hxdLinkBypassObs) { window.__hxdLinkBypassObs.disconnect(); }\n          }, 4000);\n        }\n        return 'watching';\n      } catch (e) { return 'err:' + e; }\n    })();\n  ";
        evalJs(webView, js);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWebPageEvent(final Object webView, String url) {
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) url, (CharSequence) "mp.weixin.qq.com", false, 2, (Object) null) && prefBool("enhance_mp_no_ad", true)) {
            evalJs(webView, "\n    (function(){\n      try {\n        var host = location.hostname || '';\n        var isMp = (host.indexOf('mp.weixin.qq.com') !== -1)\n          || !!document.getElementById('js_article')\n          || !!document.getElementById('js_content');\n        if (!isMp) return 'skip:' + host;\n        // 1. 拦截公众号广告拉取 XHR（/mp/getappmsgad）\n        if (!window.__hxdHookedXhr && window.XMLHttpRequest) {\n          window.__hxdHookedXhr = true;\n          var origOpen = XMLHttpRequest.prototype.open;\n          var origSend = XMLHttpRequest.prototype.send;\n          XMLHttpRequest.prototype.open = function(m, u) {\n            this.__hxdUrl = String(u || '');\n            return origOpen.apply(this, arguments);\n          };\n          XMLHttpRequest.prototype.send = function() {\n            if (this.__hxdUrl && (this.__hxdUrl.indexOf('getappmsgad') !== -1 || this.__hxdUrl.indexOf('mp_ad') !== -1)) {\n              try {\n                Object.defineProperty(this, 'readyState', { value: 4 });\n                Object.defineProperty(this, 'status', { value: 200 });\n                Object.defineProperty(this, 'responseText', { value: '{\"advertisement_info\":[],\"advertisement_num\":0,\"ret\":0}' });\n                if (this.onreadystatechange) this.onreadystatechange();\n                if (this.onload) this.onload();\n              } catch (e) {}\n              return;\n            }\n            return origSend.apply(this, arguments);\n          };\n        }\n        if (!document.getElementById('hxd_mp_noad_style')) {\n          var s = document.createElement('style');\n          s.id = 'hxd_mp_noad_style';\n          s.textContent = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '#js_article_bottom_bar_ad', '.rich_media_area_extra .ad_area', '.appmsg_ad_area',\n            '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.js_ad_link', '.ad_msg_area',\n            '.bottom_ad_area', '.mid_ad_area', '.weui-ad', '.mp_ad_container',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            '[id*=\"ad_area\"]', '[class*=\"js_ad_\"]', '[class*=\"mp_ad\"]', '[class*=\"appmsg_ad\"]',\n            '[data-ad-id]', '[data-ad-type]', '[data-ad-unit]', 'iframe[src*=\"ad\"]'\n          ].join(',') + '{ display:none !important; height:0 !important; min-height:0 !important; margin:0 !important; padding:0 !important; overflow:hidden !important; }';\n          (document.head || document.documentElement).appendChild(s);\n        }\n        var hiddenCount = 0;\n        var extraInfo = [];\n        function hideCard(el) {\n          if (!el || el === document.body || el === document.documentElement) return;\n          if (el.id === 'js_content' || el.id === 'js_article' || el.id === 'img-content') return;\n          if (el.style.display !== 'none') hiddenCount++;\n          el.style.setProperty('display', 'none', 'important');\n        }\n        // 拦截 WeixinJSBridge 的广告调用（如 getAppMsgAd / showAd / magicAd 等）\n        if (window.WeixinJSBridge && !window.__hxdHookedBridge) {\n          window.__hxdHookedBridge = true;\n          var origInvoke = window.WeixinJSBridge.invoke;\n          if (typeof origInvoke === 'function') {\n            window.WeixinJSBridge.invoke = function(api, params, cb) {\n              var a = String(api || '');\n              if (/ad|sponsor|cpc|cps/i.test(a) && !/add|read|load|head|pad/i.test(a)) {\n                if (typeof cb === 'function') try { cb({ err_msg: a + ':ok', data: '{}' }); } catch (e) {}\n                return;\n              }\n              return origInvoke.apply(this, arguments);\n            };\n          }\n        }\n        function scanRoot(root) {\n          if (!root || !root.querySelectorAll) return;\n          var sels = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '.appmsg_ad_area', '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.weui-ad',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            'iframe[src*=\"ad\"]', 'iframe[id*=\"ad_\"]', '[id*=\"ad_area\"]', '[class*=\"mp_ad\"]',\n            '[class*=\"ad_container\"]', '[class*=\"ad-container\"]', '[id*=\"js_ad\"]'\n          ];\n          sels.forEach(function(sel){\n            root.querySelectorAll(sel).forEach(hideCard);\n          });\n          root.querySelectorAll('*').forEach(function(el){\n            if (el.shadowRoot) scanRoot(el.shadowRoot);\n            if (el.tagName === 'IFRAME') {\n              try { if (el.contentDocument) scanRoot(el.contentDocument); } catch (e) {}\n            }\n          });\n        }\n        function clean() {\n          scanRoot(document);\n          var extra = document.querySelector('.rich_media_area_extra') || document.getElementById('js_article');\n          if (extra && extraInfo.length === 0) {\n            Array.prototype.forEach.call(extra.children || [], function(ch){\n              extraInfo.push(ch.tagName + '#' + (ch.id || '') + '.' + String(ch.className || '').slice(0, 30) + '(h=' + (ch.offsetHeight || 0) + ')');\n            });\n          }\n        }\n        clean();\n        if (!window.__hxdMpNoAdObs && document.body) {\n          window.__hxdMpNoAdObs = new MutationObserver(function(){ clean(); });\n          window.__hxdMpNoAdObs.observe(document.body, { childList: true, subtree: true });\n          window.addEventListener('scroll', clean, { passive: true });\n        }\n        return 'ok:' + host + ' hidden=' + hiddenCount + ' extra=[' + extraInfo.slice(0, 8).join(', ') + ']';\n      } catch (e) { return 'err:' + e; }\n    })();\n  ");
            View view = webView instanceof View ? (View) webView : null;
            if (view != null) {
                view.postDelayed(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WechatEnhanceHook.onWebPageEvent$lambda$69(webView);
                    }
                }, 900L);
                return;
            }
            return;
        }
        if (isInterceptPage(url) && prefBool("enhance_skip_link_intercept", true)) {
            String direct = extractRedirectTarget(url);
            if (direct != null) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    WechatEnhanceHook wechatEnhanceHook = this;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(webView, "loadUrl", new Object[]{direct}));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                logI("跳过外链拦截(onPage): " + StringsKt.take(direct, 120));
                return;
            }
            runLinkBypassJs(webView);
            View view2 = webView instanceof View ? (View) webView : null;
            if (view2 != null) {
                view2.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        WechatEnhanceHook.INSTANCE.runLinkBypassJs(webView);
                    }
                }, 500L);
            }
            logI("尝试通过 JS 跳过外链拦截(onPage): " + StringsKt.take(url, 120));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onWebPageEvent$lambda$69(Object $webView) {
        INSTANCE.evalJs($webView, "\n    (function(){\n      try {\n        var host = location.hostname || '';\n        var isMp = (host.indexOf('mp.weixin.qq.com') !== -1)\n          || !!document.getElementById('js_article')\n          || !!document.getElementById('js_content');\n        if (!isMp) return 'skip:' + host;\n        // 1. 拦截公众号广告拉取 XHR（/mp/getappmsgad）\n        if (!window.__hxdHookedXhr && window.XMLHttpRequest) {\n          window.__hxdHookedXhr = true;\n          var origOpen = XMLHttpRequest.prototype.open;\n          var origSend = XMLHttpRequest.prototype.send;\n          XMLHttpRequest.prototype.open = function(m, u) {\n            this.__hxdUrl = String(u || '');\n            return origOpen.apply(this, arguments);\n          };\n          XMLHttpRequest.prototype.send = function() {\n            if (this.__hxdUrl && (this.__hxdUrl.indexOf('getappmsgad') !== -1 || this.__hxdUrl.indexOf('mp_ad') !== -1)) {\n              try {\n                Object.defineProperty(this, 'readyState', { value: 4 });\n                Object.defineProperty(this, 'status', { value: 200 });\n                Object.defineProperty(this, 'responseText', { value: '{\"advertisement_info\":[],\"advertisement_num\":0,\"ret\":0}' });\n                if (this.onreadystatechange) this.onreadystatechange();\n                if (this.onload) this.onload();\n              } catch (e) {}\n              return;\n            }\n            return origSend.apply(this, arguments);\n          };\n        }\n        if (!document.getElementById('hxd_mp_noad_style')) {\n          var s = document.createElement('style');\n          s.id = 'hxd_mp_noad_style';\n          s.textContent = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '#js_article_bottom_bar_ad', '.rich_media_area_extra .ad_area', '.appmsg_ad_area',\n            '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.js_ad_link', '.ad_msg_area',\n            '.bottom_ad_area', '.mid_ad_area', '.weui-ad', '.mp_ad_container',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            '[id*=\"ad_area\"]', '[class*=\"js_ad_\"]', '[class*=\"mp_ad\"]', '[class*=\"appmsg_ad\"]',\n            '[data-ad-id]', '[data-ad-type]', '[data-ad-unit]', 'iframe[src*=\"ad\"]'\n          ].join(',') + '{ display:none !important; height:0 !important; min-height:0 !important; margin:0 !important; padding:0 !important; overflow:hidden !important; }';\n          (document.head || document.documentElement).appendChild(s);\n        }\n        var hiddenCount = 0;\n        var extraInfo = [];\n        function hideCard(el) {\n          if (!el || el === document.body || el === document.documentElement) return;\n          if (el.id === 'js_content' || el.id === 'js_article' || el.id === 'img-content') return;\n          if (el.style.display !== 'none') hiddenCount++;\n          el.style.setProperty('display', 'none', 'important');\n        }\n        // 拦截 WeixinJSBridge 的广告调用（如 getAppMsgAd / showAd / magicAd 等）\n        if (window.WeixinJSBridge && !window.__hxdHookedBridge) {\n          window.__hxdHookedBridge = true;\n          var origInvoke = window.WeixinJSBridge.invoke;\n          if (typeof origInvoke === 'function') {\n            window.WeixinJSBridge.invoke = function(api, params, cb) {\n              var a = String(api || '');\n              if (/ad|sponsor|cpc|cps/i.test(a) && !/add|read|load|head|pad/i.test(a)) {\n                if (typeof cb === 'function') try { cb({ err_msg: a + ':ok', data: '{}' }); } catch (e) {}\n                return;\n              }\n              return origInvoke.apply(this, arguments);\n            };\n          }\n        }\n        function scanRoot(root) {\n          if (!root || !root.querySelectorAll) return;\n          var sels = [\n            '#js_bottom_ad_area', '#js_ad_area', '#js_sponsor_ad_area', '#js_mp_ad_area',\n            '.appmsg_ad_area', '.js_mp_ad', '.wx_ad_card', '.mp_ad_card', '.weui-ad',\n            'mp-common-ad', 'mp-miniprogram-ad', 'mpcpc', 'mpcps',\n            'iframe[src*=\"ad\"]', 'iframe[id*=\"ad_\"]', '[id*=\"ad_area\"]', '[class*=\"mp_ad\"]',\n            '[class*=\"ad_container\"]', '[class*=\"ad-container\"]', '[id*=\"js_ad\"]'\n          ];\n          sels.forEach(function(sel){\n            root.querySelectorAll(sel).forEach(hideCard);\n          });\n          root.querySelectorAll('*').forEach(function(el){\n            if (el.shadowRoot) scanRoot(el.shadowRoot);\n            if (el.tagName === 'IFRAME') {\n              try { if (el.contentDocument) scanRoot(el.contentDocument); } catch (e) {}\n            }\n          });\n        }\n        function clean() {\n          scanRoot(document);\n          var extra = document.querySelector('.rich_media_area_extra') || document.getElementById('js_article');\n          if (extra && extraInfo.length === 0) {\n            Array.prototype.forEach.call(extra.children || [], function(ch){\n              extraInfo.push(ch.tagName + '#' + (ch.id || '') + '.' + String(ch.className || '').slice(0, 30) + '(h=' + (ch.offsetHeight || 0) + ')');\n            });\n          }\n        }\n        clean();\n        if (!window.__hxdMpNoAdObs && document.body) {\n          window.__hxdMpNoAdObs = new MutationObserver(function(){ clean(); });\n          window.__hxdMpNoAdObs.observe(document.body, { childList: true, subtree: true });\n          window.addEventListener('scroll', clean, { passive: true });\n        }\n        return 'ok:' + host + ' hidden=' + hiddenCount + ' extra=[' + extraInfo.slice(0, 8).join(', ') + ']';\n      } catch (e) { return 'err:' + e; }\n    })();\n  ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evalJs(Object webView, String js) {
        Object obj;
        Object objCallMethod;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            Object[] methods = webView.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] objArr = methods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    obj = objArr[i];
                    Method method = (Method) obj;
                    if (Intrinsics.areEqual(method.getName(), "evaluateJavascript") && method.getParameterCount() == 2 && Intrinsics.areEqual(method.getParameterTypes()[0], String.class)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Method method2 = (Method) obj;
            if (method2 != null) {
                objCallMethod = method2.invoke(webView, js, null);
            } else {
                objCallMethod = XposedHelpers.callMethod(webView, "loadUrl", new Object[]{"javascript:" + js});
            }
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* private */ final void evalJsWithResult(Object webView, String js) {
        Object objM3559constructorimpl = null;
        Object obj;
        Object objCallMethod;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatEnhanceHook wechatEnhanceHook = this;
            Object[] methods = webView.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] objArr = methods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    obj = objArr[i];
                    Method method = (Method) obj;
                    if (Intrinsics.areEqual(method.getName(), "evaluateJavascript") && method.getParameterCount() == 2 && Intrinsics.areEqual(method.getParameterTypes()[0], String.class)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Method method2 = (Method) obj;
            if (method2 != null) {
                objCallMethod = method2.invoke(webView, js, new ValueCallback() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$$ExternalSyntheticLambda1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        WechatEnhanceHook.evalJsWithResult$lambda$75$lambda$74(WechatEnhanceHook.this, (String) obj2);
                    }
                });
            } else {
                wechatEnhanceHook.logI("MP-Ad 无 evaluateJavascript 方法，尝试 loadUrl");
                objCallMethod = XposedHelpers.callMethod(webView, "loadUrl", new Object[]{"javascript:" + js});
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("MP-Ad evalJs 失败", thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void evalJsWithResult$lambda$75$lambda$74(WechatEnhanceHook $this_runCatching, String res) {
        String str = res;
        if ((str == null || str.length() == 0) || Intrinsics.areEqual(res, "null")) {
            return;
        }
        $this_runCatching.logI("MP-Ad eval=" + res);
    }

    /* private */ final boolean isInterceptPage(String url) {
        String lower = url.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lower, (CharSequence) "weixin110.qq.com/", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lower, (CharSequence) "mp.weixin.qq.com/mp/redirect", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lower, (CharSequence) "open.weixin.qq.com/connect/confirm", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractRedirectTarget(String url) {
        Object objM3559constructorimpl = null;
        if (!isInterceptPage(url)) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatEnhanceHook wechatEnhanceHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Uri.parse(url));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Uri uri = (Uri) objM3559constructorimpl;
        if (uri == null) {
            return null;
        }
        String[] strArr = {"url", "target", "redirect_url", "jump_url"};
        for (int i = 0; i < 4; i++) {
            String key = strArr[i];
            String queryParameter = uri.getQueryParameter(key);
            String v = queryParameter != null ? StringsKt.trim((CharSequence) queryParameter).toString() : null;
            String str = v;
            if (!(str == null || str.length() == 0) && (com.qq.xposedtest.KtShim.Strings.startsWith$default(v, "http://", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(v, "https://", false, 2, (Object) null))) {
                return v;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("hxd_enhance", msg);
        XposedBridge.log("[hxd_enhance] " + msg);
        WechatData.INSTANCE.runLog("增强", msg);
    }

    static /* synthetic */ void logE$default(WechatEnhanceHook wechatEnhanceHook, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        wechatEnhanceHook.logE(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String msg, Throwable t) {
        String str;
        Log.e("hxd_enhance", msg, t);
        if (t == null || (str = " : " + t) == null) {
            str = "";
        }
        XposedBridge.log("[hxd_enhance] " + msg + str);
    }
}
