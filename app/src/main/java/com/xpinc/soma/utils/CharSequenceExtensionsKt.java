package com.xpinc.soma.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CharSequenceExtensionsKt {
    public static /* synthetic */ String ColorUtils(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        return new Regex("\\n").replace(new Regex("\\n\\n").replace(charSequence, " "), " ");
    }
}
