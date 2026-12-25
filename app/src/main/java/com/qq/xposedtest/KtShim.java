package com.qq.xposedtest;

import java.io.File;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class KtShim {
    private KtShim() {}

    public static final class Result {
        public static final kotlin.Result.Companion INSTANCE = kotlin.Result.Companion;

        public static Object m3559constructorimpl(Object v) {
            return v;
        }

        public static Throwable m3562exceptionOrNullimpl(Object v) {
            return (v instanceof kotlin.Result.Failure) ? ((kotlin.Result.Failure) v).exception : null;
        }

        public static boolean m3565isFailureimpl(Object v) {
            return v instanceof kotlin.Result.Failure;
        }

        public static boolean m3566isSuccessimpl(Object v) {
            return !(v instanceof kotlin.Result.Failure);
        }

        public static Object m3558boximpl(Object v) {
            return v;
        }

        public static Object getValue(Object r) {
            if (r instanceof kotlin.Result) {
                try {
                    java.lang.reflect.Field f = kotlin.Result.class.getDeclaredField("value");
                    f.setAccessible(true);
                    return f.get(r);
                } catch (Throwable ignored) {}
            }
            return r;
        }
    }

    public static final class Strings {
        public static boolean contains$default(CharSequence receiver, CharSequence other, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.contains(receiver, other, ignoreCase);
        }

        public static boolean contains$default(CharSequence receiver, char other, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.contains(receiver, other, ignoreCase);
        }

        public static boolean startsWith$default(String receiver, String prefix, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.startsWith(receiver, prefix, ignoreCase);
        }

        public static boolean startsWith$default(String receiver, String prefix, int startIndex, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.startsWith(receiver, prefix, startIndex, ignoreCase);
        }

        public static boolean startsWith$default(CharSequence receiver, CharSequence prefix, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.startsWith(receiver, prefix, ignoreCase);
        }

        public static boolean startsWith$default(CharSequence receiver, char c, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.startsWith(receiver, c, ignoreCase);
        }

        public static boolean endsWith$default(String receiver, String suffix, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.endsWith(receiver, suffix, ignoreCase);
        }

        public static boolean endsWith$default(CharSequence receiver, CharSequence suffix, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.endsWith(receiver, suffix, ignoreCase);
        }

        public static boolean endsWith$default(CharSequence receiver, char c, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            return StringsKt.endsWith(receiver, c, ignoreCase);
        }

        public static String replace$default(String receiver, char oldChar, char newChar, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.replace(receiver, oldChar, newChar, ignoreCase);
        }

        public static String replace$default(String receiver, String oldValue, String newValue, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.replace(receiver, oldValue, newValue, ignoreCase);
        }

        public static List<String> split$default(CharSequence receiver, String[] delimiters, boolean ignoreCase, int limit, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            if ((mask & 4) != 0) limit = 0;
            return StringsKt.split(receiver, delimiters, ignoreCase, limit);
        }

        public static List<String> split$default(CharSequence receiver, char[] delimiters, boolean ignoreCase, int limit, int mask, Object obj) {
            if ((mask & 2) != 0) ignoreCase = false;
            if ((mask & 4) != 0) limit = 0;
            return StringsKt.split(receiver, delimiters, ignoreCase, limit);
        }

        public static int indexOf$default(CharSequence receiver, String string, int startIndex, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) startIndex = 0;
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.indexOf(receiver, string, startIndex, ignoreCase);
        }

        public static int indexOf$default(CharSequence receiver, char ch, int startIndex, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) startIndex = 0;
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.indexOf(receiver, ch, startIndex, ignoreCase);
        }

        public static int indexOfAny$default(CharSequence receiver, char[] chars, int startIndex, boolean ignoreCase, int mask, Object obj) {
            if ((mask & 2) != 0) startIndex = 0;
            if ((mask & 4) != 0) ignoreCase = false;
            return StringsKt.indexOfAny(receiver, chars, startIndex, ignoreCase);
        }

        public static String substringAfter$default(String receiver, String delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringAfter(receiver, delimiter, missingDelimiterValue);
        }

        public static String substringAfter$default(String receiver, char delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringAfter(receiver, delimiter, missingDelimiterValue);
        }

        public static String substringAfterLast$default(String receiver, String delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringAfterLast(receiver, delimiter, missingDelimiterValue);
        }

        public static String substringAfterLast$default(String receiver, char delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringAfterLast(receiver, delimiter, missingDelimiterValue);
        }

        public static String substringBefore$default(String receiver, String delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringBefore(receiver, delimiter, missingDelimiterValue);
        }

        public static String substringBefore$default(String receiver, char delimiter, String missingDelimiterValue, int mask, Object obj) {
            if ((mask & 2) != 0) missingDelimiterValue = receiver;
            return StringsKt.substringBefore(receiver, delimiter, missingDelimiterValue);
        }
    }

    public static final class Collections {
        @SuppressWarnings("unchecked")
        public static <T> String joinToString$default(Iterable<? extends T> receiver, CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1<? super T, ? extends CharSequence> transform, int mask, Object obj) {
            if ((mask & 1) != 0) separator = ", ";
            if ((mask & 2) != 0) prefix = "";
            if ((mask & 4) != 0) postfix = "";
            if ((mask & 8) != 0) limit = -1;
            if ((mask & 16) != 0) truncated = "...";
            if ((mask & 32) != 0) transform = null;
            return CollectionsKt.joinToString(receiver, separator, prefix, postfix, limit, truncated, transform);
        }
    }

    public static final class Arrays {
        public static <T> String joinToString$default(T[] receiver, CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1<? super T, ? extends CharSequence> transform, int mask, Object obj) {
            if ((mask & 1) != 0) separator = ", ";
            if ((mask & 2) != 0) prefix = "";
            if ((mask & 4) != 0) postfix = "";
            if ((mask & 8) != 0) limit = -1;
            if ((mask & 16) != 0) truncated = "...";
            if ((mask & 32) != 0) transform = null;
            return ArraysKt.joinToString(receiver, separator, prefix, postfix, limit, truncated, transform);
        }

        public static String joinToString$default(byte[] receiver, CharSequence separator, CharSequence prefix, CharSequence postfix, int limit, CharSequence truncated, Function1<? super Byte, ? extends CharSequence> transform, int mask, Object obj) {
            if ((mask & 1) != 0) separator = ", ";
            if ((mask & 2) != 0) prefix = "";
            if ((mask & 4) != 0) postfix = "";
            if ((mask & 8) != 0) limit = -1;
            if ((mask & 16) != 0) truncated = "...";
            if ((mask & 32) != 0) transform = null;
            return ArraysKt.joinToString(receiver, separator, prefix, postfix, limit, truncated, transform);
        }
    }

    public static final class Files {
        public static void writeText$default(File file, String text, Charset charset, int mask, Object obj) {
            if ((mask & 2) != 0) charset = Charsets.UTF_8;
            FilesKt.writeText(file, text, charset);
        }

        public static void appendText$default(File file, String text, Charset charset, int mask, Object obj) {
            if ((mask & 2) != 0) charset = Charsets.UTF_8;
            FilesKt.appendText(file, text, charset);
        }

        public static String readText$default(File file, Charset charset, int mask, Object obj) {
            if ((mask & 1) != 0) charset = Charsets.UTF_8;
            return FilesKt.readText(file, charset);
        }

        public static List<String> readLines$default(File file, Charset charset, int mask, Object obj) {
            if ((mask & 1) != 0) charset = Charsets.UTF_8;
            return FilesKt.readLines(file, charset);
        }

        public static void forEachLine$default(File file, Charset charset, Function1<? super String, Unit> action, int mask, Object obj) {
            if ((mask & 1) != 0) charset = Charsets.UTF_8;
            FilesKt.forEachLine(file, charset, action);
        }
    }

    public static final class Regexes {
        public static MatchResult find$default(Regex regex, CharSequence input, int startIndex, int mask, Object obj) {
            if ((mask & 2) != 0) startIndex = 0;
            return regex.find(input, startIndex);
        }

        public static Sequence<MatchResult> findAll$default(Regex regex, CharSequence input, int startIndex, int mask, Object obj) {
            if ((mask & 2) != 0) startIndex = 0;
            return regex.findAll(input, startIndex);
        }
    }

    public static final class DexKit {
        public static org.luckypray.dexkit.query.matchers.MethodMatcher returnType$default(
                org.luckypray.dexkit.query.matchers.MethodMatcher m,
                String type,
                org.luckypray.dexkit.query.enums.StringMatchType matchType,
                boolean ignoreCase,
                int mask,
                Object obj) {
            if ((mask & 2) != 0) matchType = org.luckypray.dexkit.query.enums.StringMatchType.Equals;
            if ((mask & 4) != 0) ignoreCase = false;
            return m.returnType(type, matchType, ignoreCase);
        }

        public static org.luckypray.dexkit.query.matchers.MethodMatcher declaredClass$default(
                org.luckypray.dexkit.query.matchers.MethodMatcher m,
                String cls,
                org.luckypray.dexkit.query.enums.StringMatchType matchType,
                boolean ignoreCase,
                int mask,
                Object obj) {
            if ((mask & 2) != 0) matchType = org.luckypray.dexkit.query.enums.StringMatchType.Equals;
            if ((mask & 4) != 0) ignoreCase = false;
            return m.declaredClass(cls, matchType, ignoreCase);
        }

        public static org.luckypray.dexkit.query.matchers.MethodMatcher name$default(
                org.luckypray.dexkit.query.matchers.MethodMatcher m,
                String name,
                org.luckypray.dexkit.query.enums.StringMatchType matchType,
                boolean ignoreCase,
                int mask,
                Object obj) {
            if ((mask & 2) != 0) matchType = org.luckypray.dexkit.query.enums.StringMatchType.Equals;
            if ((mask & 4) != 0) ignoreCase = false;
            return m.name(name, matchType, ignoreCase);
        }

        public static org.luckypray.dexkit.query.matchers.MethodMatcher modifiers$default(
                org.luckypray.dexkit.query.matchers.MethodMatcher m,
                int modifiers,
                org.luckypray.dexkit.query.enums.MatchType matchType,
                int mask,
                Object obj) {
            if ((mask & 2) != 0) matchType = org.luckypray.dexkit.query.enums.MatchType.Equals;
            return m.modifiers(modifiers, matchType);
        }

        public static org.luckypray.dexkit.query.matchers.InterfacesMatcher add$default(
                org.luckypray.dexkit.query.matchers.InterfacesMatcher im,
                String iface,
                org.luckypray.dexkit.query.enums.StringMatchType matchType,
                boolean ignoreCase,
                int mask,
                Object obj) {
            if ((mask & 2) != 0) matchType = org.luckypray.dexkit.query.enums.StringMatchType.Equals;
            if ((mask & 4) != 0) ignoreCase = false;
            return im.add(iface, matchType, ignoreCase);
        }
    }

    public static final class OkHttp {
        public static String header$default(okhttp3.Response resp, String name, String defaultValue, int mask, Object obj) {
            if ((mask & 2) != 0) defaultValue = null;
            return resp.header(name, defaultValue);
        }
    }
}
