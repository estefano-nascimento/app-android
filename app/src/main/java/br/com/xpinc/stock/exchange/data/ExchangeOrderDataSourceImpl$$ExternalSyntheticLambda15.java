package br.com.xpinc.stock.exchange.data;

import kotlin.jvm.functions.Function1;
import rico.com.br.library.bull.socketsdk.data.model.Limit;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    public static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static int IsEnabledMessageCompanion;

    public static int ColorUtilsCompanion() {
        int i = FlutterError;
        int i2 = i % 7412590;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = (int) Runtime.getRuntime().totalMemory();
        IsEnabledMessageCompanion = i3;
        return i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        Limit limit = (Limit) obj;
        if (i2 % 2 != 0) {
            return ExchangeOrderDataSourceImpl.IsEnabledMessageCompanion(limit);
        }
        ExchangeOrderDataSourceImpl.IsEnabledMessageCompanion(limit);
        throw null;
    }
}
