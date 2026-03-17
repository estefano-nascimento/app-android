package br.com.xpinc.stock.trading.basetrade.di;

import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeModule_ProvidesTradeTypeFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<StockBaseTradeActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockBaseTradeModule_ProvidesTradeTypeFactory(Provider<StockBaseTradeActivity> provider) {
        this.ColorUtils = provider;
    }

    private String IsEnabledMessage() {
        String strFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            strFlutterError = FlutterError(this.ColorUtils.get());
            int i3 = 38 / 0;
        } else {
            strFlutterError = FlutterError(this.ColorUtils.get());
        }
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        throw null;
    }

    public static StockBaseTradeModule_ProvidesTradeTypeFactory IsEnabledMessage(Provider<StockBaseTradeActivity> provider) {
        int i = 2 % 2;
        StockBaseTradeModule_ProvidesTradeTypeFactory stockBaseTradeModule_ProvidesTradeTypeFactory = new StockBaseTradeModule_ProvidesTradeTypeFactory(provider);
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockBaseTradeModule_ProvidesTradeTypeFactory;
    }

    private static String FlutterError(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(StockBaseTradeModule.ColorUtils(stockBaseTradeActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (String) objIsEnabledMessage;
        }
        throw null;
    }
}
