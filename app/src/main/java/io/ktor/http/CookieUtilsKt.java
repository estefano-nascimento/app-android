package io.ktor.http;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.util.date.Month;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\t\u001a\u0013\u0010\r\u001a\u00020\u0007*\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\t\u001a%\u0010\u0010\u001a\u00020\u0003*\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0015\u001a\u00020\u0003*\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0012H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0018\u001a\u00020\u0003*\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0012H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a7\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u001e\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0019H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001c\u001a\u00020\u0003*\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030\u0012H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/http/CookieDateBuilder;", "", "token", "", "handleToken", "(Lio/ktor/http/CookieDateBuilder;Ljava/lang/String;)V", "", "", "isDelimiter", "(C)Z", "isDigit", "isNonDelimiter", "isNonDigit", "isOctet", "Lkotlin/Function0;", "block", "otherwise", "(ZLkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", FirebaseAnalytics.Param.SUCCESS, "tryParseDayOfMonth", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/util/date/Month;", "tryParseMonth", "Lkotlin/Function3;", "tryParseTime", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "tryParseYear"}, k = 2, mv = {1, 4, 1})
public final class CookieUtilsKt {
    public static final boolean isDelimiter(char c) {
        return c == '\t' || (' ' <= c && '/' >= c) || ((';' <= c && '@' >= c) || (('[' <= c && '`' >= c) || ('{' <= c && '~' >= c)));
    }

    public static final boolean isDigit(char c) {
        return '0' <= c && '9' >= c;
    }

    public static final boolean isNonDelimiter(char c) {
        return (c >= 0 && '\b' >= c) || ('\n' <= c && 31 >= c) || (('0' <= c && '9' >= c) || c == ':' || (('a' <= c && 'z' >= c) || (('A' <= c && 'Z' >= c) || (127 <= c && 255 >= c))));
    }

    public static final boolean isNonDigit(char c) {
        return (c >= 0 && '/' >= c) || ('J' <= c && 255 >= c);
    }

    public static final boolean isOctet(char c) {
        return c >= 0 && 255 >= c;
    }

    public static final void otherwise(boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        if (z) {
            return;
        }
        function0.invoke();
    }

    public static final void tryParseTime(String str, Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function3, "");
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        if (stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$1.INSTANCE)) {
            stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$3.INSTANCE);
            String source = stringLexer.getSource();
            int index2 = stringLexer.getIndex();
            if (source != null) {
                String strSubstring = source.substring(index, index2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                int i = Integer.parseInt(strSubstring);
                if (stringLexer.accept(C04481.INSTANCE)) {
                    int index3 = stringLexer.getIndex();
                    if (stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$1.INSTANCE)) {
                        stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$3.INSTANCE);
                        String source2 = stringLexer.getSource();
                        int index4 = stringLexer.getIndex();
                        if (source2 != null) {
                            String strSubstring2 = source2.substring(index3, index4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                            int i2 = Integer.parseInt(strSubstring2);
                            if (stringLexer.accept(AnonymousClass3.INSTANCE)) {
                                int index5 = stringLexer.getIndex();
                                if (stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$1.INSTANCE)) {
                                    stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$3.INSTANCE);
                                    String source3 = stringLexer.getSource();
                                    int index6 = stringLexer.getIndex();
                                    if (source3 != null) {
                                        String strSubstring3 = source3.substring(index5, index6);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
                                        int i3 = Integer.parseInt(strSubstring3);
                                        if (stringLexer.accept(AnonymousClass5.INSTANCE)) {
                                            stringLexer.acceptWhile(AnonymousClass6.INSTANCE);
                                        }
                                        function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                                return;
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$5, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass5 extends Lambda implements Function1<Character, Boolean> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isNonDigit(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public AnonymousClass5() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$6, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass6 extends Lambda implements Function1<Character, Boolean> {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isOctet(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public AnonymousClass6() {
            super(1);
        }
    }

    public static final void tryParseMonth(String str, Function1<? super Month, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        if (str.length() < 3) {
            return;
        }
        for (Month month : Month.values()) {
            if (StringsKt.startsWith(str, month.getValue(), true)) {
                function1.invoke(month);
                return;
            }
        }
    }

    public static final void tryParseDayOfMonth(String str, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        if (stringLexer.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$1.INSTANCE)) {
            stringLexer.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$3.INSTANCE);
            String source = stringLexer.getSource();
            int index2 = stringLexer.getIndex();
            if (source != null) {
                String strSubstring = source.substring(index, index2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                int i = Integer.parseInt(strSubstring);
                if (stringLexer.accept(AnonymousClass1.INSTANCE)) {
                    stringLexer.acceptWhile(AnonymousClass2.INSTANCE);
                }
                function1.invoke(Integer.valueOf(i));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass1 extends Lambda implements Function1<Character, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isNonDigit(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public AnonymousClass1() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass2 extends Lambda implements Function1<Character, Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isOctet(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public AnonymousClass2() {
            super(1);
        }
    }

    public static final void tryParseYear(String str, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        StringLexer stringLexer = new StringLexer(str);
        int index = stringLexer.getIndex();
        for (int i = 0; i < 2; i++) {
            if (!stringLexer.accept(CookieUtilsKt$tryParseYear$year$1$1$1.INSTANCE)) {
                return;
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            stringLexer.accept(CookieUtilsKt$tryParseYear$year$1$2$1.INSTANCE);
        }
        String source = stringLexer.getSource();
        int index2 = stringLexer.getIndex();
        if (source != null) {
            String strSubstring = source.substring(index, index2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            int i3 = Integer.parseInt(strSubstring);
            if (stringLexer.accept(C04491.INSTANCE)) {
                stringLexer.acceptWhile(C04502.INSTANCE);
            }
            function1.invoke(Integer.valueOf(i3));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseYear$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class C04491 extends Lambda implements Function1<Character, Boolean> {
        public static final C04491 INSTANCE = new C04491();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isNonDigit(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public C04491() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseYear$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class C04502 extends Lambda implements Function1<Character, Boolean> {
        public static final C04502 INSTANCE = new C04502();

        public final boolean invoke(char c) {
            return CookieUtilsKt.isOctet(c);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public C04502() {
            super(1);
        }
    }

    public static final void handleToken(CookieDateBuilder cookieDateBuilder, String str) {
        Intrinsics.checkNotNullParameter(cookieDateBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (cookieDateBuilder.getHours() == null || cookieDateBuilder.getMinutes() == null || cookieDateBuilder.getSeconds() == null) {
            StringLexer stringLexer = new StringLexer(str);
            int index = stringLexer.getIndex();
            if (stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$1.INSTANCE)) {
                stringLexer.accept(CookieUtilsKt$tryParseTime$hour$1$3.INSTANCE);
                String source = stringLexer.getSource();
                int index2 = stringLexer.getIndex();
                if (source != null) {
                    String strSubstring = source.substring(index, index2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    int i = Integer.parseInt(strSubstring);
                    if (stringLexer.accept(C04481.INSTANCE)) {
                        int index3 = stringLexer.getIndex();
                        if (stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$1.INSTANCE)) {
                            stringLexer.accept(CookieUtilsKt$tryParseTime$minute$1$3.INSTANCE);
                            String source2 = stringLexer.getSource();
                            int index4 = stringLexer.getIndex();
                            if (source2 != null) {
                                String strSubstring2 = source2.substring(index3, index4);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                                int i2 = Integer.parseInt(strSubstring2);
                                if (stringLexer.accept(AnonymousClass3.INSTANCE)) {
                                    int index5 = stringLexer.getIndex();
                                    if (stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$1.INSTANCE)) {
                                        stringLexer.accept(CookieUtilsKt$tryParseTime$second$1$3.INSTANCE);
                                        String source3 = stringLexer.getSource();
                                        int index6 = stringLexer.getIndex();
                                        if (source3 != null) {
                                            String strSubstring3 = source3.substring(index5, index6);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
                                            int i3 = Integer.parseInt(strSubstring3);
                                            if (stringLexer.accept(AnonymousClass5.INSTANCE)) {
                                                stringLexer.acceptWhile(AnonymousClass6.INSTANCE);
                                            }
                                            cookieDateBuilder.setHours(Integer.valueOf(i));
                                            cookieDateBuilder.setMinutes(Integer.valueOf(i2));
                                            cookieDateBuilder.setSeconds(Integer.valueOf(i3));
                                            return;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                    }
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                        }
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            }
        }
        if (cookieDateBuilder.getDayOfMonth() == null) {
            StringLexer stringLexer2 = new StringLexer(str);
            int index7 = stringLexer2.getIndex();
            if (stringLexer2.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$1.INSTANCE)) {
                stringLexer2.accept(CookieUtilsKt$tryParseDayOfMonth$day$1$3.INSTANCE);
                String source4 = stringLexer2.getSource();
                int index8 = stringLexer2.getIndex();
                if (source4 != null) {
                    String strSubstring4 = source4.substring(index7, index8);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "");
                    int i4 = Integer.parseInt(strSubstring4);
                    if (stringLexer2.accept(AnonymousClass1.INSTANCE)) {
                        stringLexer2.acceptWhile(AnonymousClass2.INSTANCE);
                    }
                    cookieDateBuilder.setDayOfMonth(Integer.valueOf(i4));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        if (cookieDateBuilder.getMonth() == null && str.length() >= 3) {
            for (Month month : Month.values()) {
                if (StringsKt.startsWith(str, month.getValue(), true)) {
                    cookieDateBuilder.setMonth(month);
                    return;
                }
            }
        }
        if (cookieDateBuilder.getYear() == null) {
            StringLexer stringLexer3 = new StringLexer(str);
            int index9 = stringLexer3.getIndex();
            for (int i5 = 0; i5 < 2; i5++) {
                if (!stringLexer3.accept(CookieUtilsKt$tryParseYear$year$1$1$1.INSTANCE)) {
                    return;
                }
            }
            for (int i6 = 0; i6 < 2; i6++) {
                stringLexer3.accept(CookieUtilsKt$tryParseYear$year$1$2$1.INSTANCE);
            }
            String source5 = stringLexer3.getSource();
            int index10 = stringLexer3.getIndex();
            if (source5 != null) {
                String strSubstring5 = source5.substring(index9, index10);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "");
                int i7 = Integer.parseInt(strSubstring5);
                if (stringLexer3.accept(C04491.INSTANCE)) {
                    stringLexer3.acceptWhile(C04502.INSTANCE);
                }
                cookieDateBuilder.setYear(Integer.valueOf(i7));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class C04481 extends Lambda implements Function1<Character, Boolean> {
        public static final C04481 INSTANCE = new C04481();

        public final boolean invoke(char c) {
            return c == ':';
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public C04481() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.CookieUtilsKt$tryParseTime$3, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass3 extends Lambda implements Function1<Character, Boolean> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public final boolean invoke(char c) {
            return c == ':';
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Character ch) {
            return Boolean.valueOf(invoke(ch.charValue()));
        }

        public AnonymousClass3() {
            super(1);
        }
    }
}
