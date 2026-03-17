package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import com.google.firebase.firestore.DocumentSnapshot;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class StockTurboTradingTermRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        DocumentSnapshot documentSnapshot = (DocumentSnapshot) obj;
        if (i2 % 2 == 0) {
            StockTurboTradingTermRepositoryImpl.IsEnabledMessageCompanion(documentSnapshot);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = StockTurboTradingTermRepositoryImpl.IsEnabledMessageCompanion(documentSnapshot);
        int i3 = FlutterError + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
