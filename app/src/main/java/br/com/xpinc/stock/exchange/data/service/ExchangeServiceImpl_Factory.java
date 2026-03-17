package br.com.xpinc.stock.exchange.data.service;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import dagger.internal.Factory;
import javax.inject.Provider;
import rico.com.br.library.bull.socketsdk.BullSdk;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
public final class ExchangeServiceImpl_Factory implements Factory<ExchangeServiceImpl> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<ExchangeBookSignalRDataSource> ColorUtils;
    private final Provider<WebSocketEnvironment> ColorUtilsCompanion;
    private final Provider<BullSdk> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<ExchangeQuoteSignalRDataSource> IsEnabledMessageCompanion;
    private final Provider<WebSocketEnvironment> Messages_gKt;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeServiceImpl exchangeServiceImplIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeServiceImplIsEnabledMessage;
    }

    private ExchangeServiceImpl_Factory(Provider<BullSdk> provider, Provider<RemoteConfigRepository> provider2, Provider<ExchangeQuoteSignalRDataSource> provider3, Provider<ExchangeBookSignalRDataSource> provider4, Provider<WebSocketEnvironment> provider5, Provider<WebSocketEnvironment> provider6) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtils = provider4;
        this.ColorUtilsCompanion = provider5;
        this.Messages_gKt = provider6;
    }

    private ExchangeServiceImpl IsEnabledMessage() {
        int i = 2 % 2;
        ExchangeServiceImpl exchangeServiceImpl = new ExchangeServiceImpl(this.FlutterError.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get());
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return exchangeServiceImpl;
    }

    public static ExchangeServiceImpl_Factory IsEnabledMessage(Provider<BullSdk> provider, Provider<RemoteConfigRepository> provider2, Provider<ExchangeQuoteSignalRDataSource> provider3, Provider<ExchangeBookSignalRDataSource> provider4, Provider<WebSocketEnvironment> provider5, Provider<WebSocketEnvironment> provider6) {
        int i = 2 % 2;
        ExchangeServiceImpl_Factory exchangeServiceImpl_Factory = new ExchangeServiceImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return exchangeServiceImpl_Factory;
    }
}
