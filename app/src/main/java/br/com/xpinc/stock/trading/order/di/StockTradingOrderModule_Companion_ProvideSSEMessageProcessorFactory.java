package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingOrderModule_Companion_ProvideSSEMessageProcessorFactory implements Factory<SSEMessageProcessor> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final StockTradingOrderModule.Companion FlutterError;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return sSEMessageProcessorColorUtilsCompanion;
        }
        throw null;
    }

    private SSEMessageProcessor ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sSEMessageProcessorColorUtilsCompanion;
    }

    private static SSEMessageProcessor ColorUtilsCompanion(StockTradingOrderModule.Companion companion, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessor = (SSEMessageProcessor) Preconditions.IsEnabledMessage(companion.ColorUtils(moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return sSEMessageProcessor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
