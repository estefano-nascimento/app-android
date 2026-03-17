package br.com.xpinc.stock.trading.order.di;

import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class StockTradingOrderModule_Companion_ProvideSSERetrofitFactory implements Factory<Retrofit> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<String> ColorUtils;
    private final StockTradingOrderModule.Companion ColorUtilsCompanion;
    private final Provider<Environments> FlutterError;
    private final Provider<SSEMessageProcessor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        Retrofit retrofitIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            retrofitIsEnabledMessage = IsEnabledMessage();
            int i3 = 79 / 0;
        } else {
            retrofitIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ToggleMessageCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessage;
    }

    private Retrofit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Retrofit retrofitColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i3 = ToggleMessageCompanion + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return retrofitColorUtilsCompanion;
    }

    private static Retrofit ColorUtilsCompanion(StockTradingOrderModule.Companion companion, SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Retrofit retrofit = (Retrofit) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(sSEMessageProcessor, environments, str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofit;
        }
        throw null;
    }
}
