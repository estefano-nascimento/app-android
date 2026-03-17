package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderModule_ProvideSSEMessageProcessorFactory implements Factory<SSEMessageProcessor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Moshi> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private StockTradingOrderModule_ProvideSSEMessageProcessorFactory(Provider<Moshi> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SSEMessageProcessor ColorUtilsCompanion() {
        SSEMessageProcessor sSEMessageProcessorFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            sSEMessageProcessorFlutterError = FlutterError(this.ColorUtilsCompanion.get());
            int i3 = 0 / 0;
        } else {
            sSEMessageProcessorFlutterError = FlutterError(this.ColorUtilsCompanion.get());
        }
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return sSEMessageProcessorFlutterError;
    }

    public static StockTradingOrderModule_ProvideSSEMessageProcessorFactory IsEnabledMessage(Provider<Moshi> provider) {
        int i = 2 % 2;
        StockTradingOrderModule_ProvideSSEMessageProcessorFactory stockTradingOrderModule_ProvideSSEMessageProcessorFactory = new StockTradingOrderModule_ProvideSSEMessageProcessorFactory(provider);
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return stockTradingOrderModule_ProvideSSEMessageProcessorFactory;
    }

    private static SSEMessageProcessor FlutterError(Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessor = (SSEMessageProcessor) Preconditions.IsEnabledMessage(StockTradingOrderModule.ColorUtils(moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return sSEMessageProcessor;
        }
        throw null;
    }
}
