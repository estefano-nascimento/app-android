package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda20 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Quote quote = (Quote) ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1057548154, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1057548153, new Object[]{(List) obj});
        int i4 = ColorUtilsCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return quote;
    }
}
