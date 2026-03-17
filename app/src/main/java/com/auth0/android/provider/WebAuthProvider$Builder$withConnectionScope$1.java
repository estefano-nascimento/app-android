package com.auth0.android.provider;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "FlutterError", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 5, 1})
final class WebAuthProvider$Builder$withConnectionScope$1 extends Lambda implements Function1<String, CharSequence> {
    public static final WebAuthProvider$Builder$withConnectionScope$1 FlutterError = new WebAuthProvider$Builder$withConnectionScope$1();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return StringsKt.trim((CharSequence) str).toString();
    }

    WebAuthProvider$Builder$withConnectionScope$1() {
        super(1);
    }
}
