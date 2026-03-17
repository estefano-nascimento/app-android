package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidePositionSSERetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<SSEMessageProcessor> ColorUtilsCompanion;
    private final Provider<Environments> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessage;
    }

    private StockPositionModule_ProvidePositionSSERetrofitFactory(Provider<SSEMessageProcessor> provider, Provider<Environments> provider2, Provider<String> provider3) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitFlutterError = FlutterError(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidePositionSSERetrofitFactory ColorUtils(Provider<SSEMessageProcessor> provider, Provider<Environments> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        StockPositionModule_ProvidePositionSSERetrofitFactory stockPositionModule_ProvidePositionSSERetrofitFactory = new StockPositionModule_ProvidePositionSSERetrofitFactory(provider, provider2, provider3);
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return stockPositionModule_ProvidePositionSSERetrofitFactory;
    }

    private static Retrofit FlutterError(SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(StockPositionModule.ColorUtilsCompanion(sSEMessageProcessor, environments, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
