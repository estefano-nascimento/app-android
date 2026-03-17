package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidePositionSSERetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final StockPositionModule.Companion ColorUtils;
    private final Provider<String> FlutterError;
    private final Provider<Environments> IsEnabledMessage;
    private final Provider<SSEMessageProcessor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Retrofit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
            obj.hashCode();
            throw null;
        }
        Retrofit retrofitColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 89;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return retrofitColorUtils;
        }
        throw null;
    }

    private static Retrofit ColorUtils(StockPositionModule.Companion companion, SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(sSEMessageProcessor, environments, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 61;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
