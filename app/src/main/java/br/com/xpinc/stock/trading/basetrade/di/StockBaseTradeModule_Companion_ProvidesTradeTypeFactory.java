package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.basetrade.di.StockBaseTradeModule;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockBaseTradeModule_Companion_ProvidesTradeTypeFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final StockBaseTradeModule.Companion IsEnabledMessage;
    private final Provider<StockBaseTradeActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static String IsEnabledMessageCompanion(StockBaseTradeModule.Companion companion, StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(stockBaseTradeActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
