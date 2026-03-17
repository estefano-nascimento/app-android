package com.appsamurai.storyly.log;

import com.appsamurai.storyly.util.i;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a a = new a();
    public static StorylyLogLevel b = StorylyLogLevel.OFF;
    public static final Lazy c = LazyKt.lazy(C0150a.a);
    public static StorylyLogListener d;

    public final String a() {
        return (String) c.getValue();
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (b.ordinal() > StorylyLogLevel.ERROR.ordinal()) {
            return;
        }
        String strA = i.a();
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append('|');
        sb.append(a());
        sb.append('|');
        sb.append(str);
        String string = sb.toString();
        StorylyLogListener storylyLogListener = d;
        if (storylyLogListener != null) {
            storylyLogListener.onSTRLogReceived(Intrinsics.stringPlus("ERROR|", string));
        }
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (b.ordinal() > StorylyLogLevel.WARNING.ordinal()) {
            return;
        }
        String strA = i.a();
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append('|');
        sb.append(a());
        sb.append('|');
        sb.append(str);
        String string = sb.toString();
        StorylyLogListener storylyLogListener = d;
        if (storylyLogListener != null) {
            storylyLogListener.onSTRLogReceived(Intrinsics.stringPlus("WARN|", string));
        }
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (b.ordinal() > StorylyLogLevel.DEBUG.ordinal()) {
            return;
        }
        String strA = i.a();
        StringBuilder sb = new StringBuilder();
        sb.append(strA);
        sb.append('|');
        sb.append(a());
        sb.append('|');
        sb.append(str);
        String string = sb.toString();
        StorylyLogListener storylyLogListener = d;
        if (storylyLogListener != null) {
            storylyLogListener.onSTRLogReceived(Intrinsics.stringPlus("DEBUG|", string));
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.log.a$a, reason: collision with other inner class name */
    public static final class C0150a extends Lambda implements Function0<String> {
        public static final C0150a a = new C0150a();

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String upperCase = string.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            return upperCase;
        }

        public C0150a() {
            super(0);
        }
    }
}
