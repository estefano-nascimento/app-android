package br.com.xpinc.stock.exchange.domain.extension;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "", "p0", "Ljava/util/Locale;", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;DLjava/util/Locale;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class QuoteExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:47:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String IsEnabledMessage(br.com.xpinc.stock.exchange.domain.model.Quote r7, double r8, java.util.Locale r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L89
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            br.com.xpinc.stock.exchange.domain.model.Exchange r1 = r7.getExchange()
            br.com.xpinc.stock.exchange.domain.model.Exchange r3 = br.com.xpinc.stock.exchange.domain.model.Exchange.XPBSP
            if (r1 != r3) goto L6b
            int r1 = br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.ColorUtils
            int r1 = r1 + 31
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L67
            java.lang.Integer r1 = r7.getDecimalPlaces()
            if (r1 == 0) goto L36
            int r1 = r1.intValue()
            if (r1 == 0) goto L6b
        L36:
            java.lang.Integer r7 = r7.getDecimalPlaces()
            if (r7 == 0) goto L4a
            int r1 = br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.ColorUtils
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            int r0 = r7.intValue()
            goto L57
        L4a:
            int r7 = br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.IsEnabledMessageCompanion
            int r7 = r7 + 63
            int r1 = r7 % 128
            br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.ColorUtils = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L57
            int r7 = r0 / 3
        L57:
            java.lang.String r1 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.FlutterError(r8, r0, r10)
            java.lang.String r2 = "R$"
            java.lang.String r3 = "R$"
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r7 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            goto L84
        L67:
            r7.getDecimalPlaces()
            throw r2
        L6b:
            java.lang.String r0 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.FlutterError(r8, r7, r10)
            java.lang.String r1 = "R$"
            java.lang.String r2 = ""
            r3 = 0
            r4 = 4
            r5 = 0
            java.lang.String r7 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.CharSequence r7 = kotlin.text.StringsKt.trim(r7)
            java.lang.String r7 = r7.toString()
        L84:
            java.lang.String r7 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.FlutterError(r7)
            return r7
        L89:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r7.getExchange()
            br.com.xpinc.stock.exchange.domain.model.Exchange r7 = br.com.xpinc.stock.exchange.domain.model.Exchange.XPBSP
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt.IsEnabledMessage(br.com.xpinc.stock.exchange.domain.model.Quote, double, java.util.Locale):java.lang.String");
    }
}
