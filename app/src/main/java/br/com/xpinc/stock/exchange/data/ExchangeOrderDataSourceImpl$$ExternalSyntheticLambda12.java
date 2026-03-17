package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Limit;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda12 implements Function {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ExchangeOrderDataSourceImpl.Messages_gKt(this.FlutterError, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Limit limitMessages_gKt = ExchangeOrderDataSourceImpl.Messages_gKt(this.FlutterError, obj);
        int i3 = ColorUtilsCompanion + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return limitMessages_gKt;
    }
}
