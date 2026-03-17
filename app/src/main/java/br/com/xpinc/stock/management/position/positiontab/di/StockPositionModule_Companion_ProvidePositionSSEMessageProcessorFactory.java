package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidePositionSSEMessageProcessorFactory implements Factory<SSEMessageProcessor> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Moshi> FlutterError;
    private final StockPositionModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sSEMessageProcessorIsEnabledMessageCompanion;
    }

    private SSEMessageProcessor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
        }
        int i3 = 32 / 0;
        return ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
    }

    private static SSEMessageProcessor ColorUtilsCompanion(StockPositionModule.Companion companion, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SSEMessageProcessor sSEMessageProcessor = (SSEMessageProcessor) objIsEnabledMessage;
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return sSEMessageProcessor;
    }
}
