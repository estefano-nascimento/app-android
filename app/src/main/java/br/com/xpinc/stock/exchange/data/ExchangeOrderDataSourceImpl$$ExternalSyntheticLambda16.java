package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Limit;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda16 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ExchangeOrderDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtils, obj);
            throw null;
        }
        Limit limitIsEnabledMessageCompanion = ExchangeOrderDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtils, obj);
        int i3 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return limitIsEnabledMessageCompanion;
    }
}
