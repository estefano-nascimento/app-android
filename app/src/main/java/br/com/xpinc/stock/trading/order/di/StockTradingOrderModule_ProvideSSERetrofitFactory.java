package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderModule_ProvideSSERetrofitFactory implements Factory<Retrofit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Environments> ColorUtils;
    private final Provider<SSEMessageProcessor> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtilsCompanion;
    }

    private StockTradingOrderModule_ProvideSSERetrofitFactory(Provider<SSEMessageProcessor> provider, Provider<Environments> provider2, Provider<String> provider3) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
    }

    private Retrofit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return retrofitColorUtilsCompanion;
    }

    public static StockTradingOrderModule_ProvideSSERetrofitFactory ColorUtilsCompanion(Provider<SSEMessageProcessor> provider, Provider<Environments> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        StockTradingOrderModule_ProvideSSERetrofitFactory stockTradingOrderModule_ProvideSSERetrofitFactory = new StockTradingOrderModule_ProvideSSERetrofitFactory(provider, provider2, provider3);
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderModule_ProvideSSERetrofitFactory;
    }

    private static Retrofit ColorUtilsCompanion(SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(StockTradingOrderModule.IsEnabledMessageCompanion(sSEMessageProcessor, environments, str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }
}
