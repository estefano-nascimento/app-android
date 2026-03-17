package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidePositionSSEMessageProcessorFactory implements Factory<SSEMessageProcessor> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Moshi> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return sSEMessageProcessorColorUtils;
    }

    private StockPositionModule_ProvidePositionSSEMessageProcessorFactory(Provider<Moshi> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private SSEMessageProcessor ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return sSEMessageProcessorColorUtilsCompanion;
        }
        throw null;
    }

    public static StockPositionModule_ProvidePositionSSEMessageProcessorFactory ColorUtilsCompanion(Provider<Moshi> provider) {
        int i = 2 % 2;
        StockPositionModule_ProvidePositionSSEMessageProcessorFactory stockPositionModule_ProvidePositionSSEMessageProcessorFactory = new StockPositionModule_ProvidePositionSSEMessageProcessorFactory(provider);
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 42 / 0;
        }
        return stockPositionModule_ProvidePositionSSEMessageProcessorFactory;
    }

    private static SSEMessageProcessor ColorUtilsCompanion(Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessor = (SSEMessageProcessor) Preconditions.IsEnabledMessage(StockPositionModule.ColorUtils(moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = ColorUtils + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return sSEMessageProcessor;
    }
}
