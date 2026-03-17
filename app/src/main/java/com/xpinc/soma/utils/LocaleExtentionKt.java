package com.xpinc.soma.utils;

import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/Locale;", "", "ColorUtils", "(Ljava/util/Locale;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LocaleExtentionKt {
    public static final String ColorUtils(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "");
        String symbol = Currency.getInstance(locale).getSymbol(locale);
        Intrinsics.checkNotNullExpressionValue(symbol, "");
        return symbol;
    }
}
