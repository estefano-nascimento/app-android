package br.com.xpinc.stock.trading.basetrade.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeInteractorImpl_Factory implements Factory<StockBaseTradeInteractorImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<Environments> ColorUtils;
    private final Provider<Resources> FlutterError;
    private final Provider<StockBaseTradeRepository> IsEnabledMessage;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeInteractorImpl stockBaseTradeInteractorImplIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockBaseTradeInteractorImplIsEnabledMessage;
    }

    private StockBaseTradeInteractorImpl_Factory(Provider<RemoteConfigRepository> provider, Provider<Environments> provider2, Provider<StockBaseTradeRepository> provider3, Provider<Resources> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.FlutterError = provider4;
    }

    private StockBaseTradeInteractorImpl IsEnabledMessage() {
        int i = 2 % 2;
        StockBaseTradeInteractorImpl stockBaseTradeInteractorImpl = new StockBaseTradeInteractorImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return stockBaseTradeInteractorImpl;
    }

    public static StockBaseTradeInteractorImpl_Factory IsEnabledMessage(Provider<RemoteConfigRepository> provider, Provider<Environments> provider2, Provider<StockBaseTradeRepository> provider3, Provider<Resources> provider4) {
        int i = 2 % 2;
        StockBaseTradeInteractorImpl_Factory stockBaseTradeInteractorImpl_Factory = new StockBaseTradeInteractorImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = ColorUtilsCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stockBaseTradeInteractorImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
