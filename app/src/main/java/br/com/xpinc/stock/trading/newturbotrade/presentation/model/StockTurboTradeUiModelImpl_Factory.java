package br.com.xpinc.stock.trading.newturbotrade.presentation.model;

import android.content.res.Resources;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradeUiModelImpl_Factory implements Factory<StockTurboTradeUiModelImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RemoteConfigRepository> remoteConfigRepositoryProvider;
    private final Provider<Resources> resourcesProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradeUiModelImpl stockTurboTradeUiModelImpl = get();
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTurboTradeUiModelImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public StockTurboTradeUiModelImpl_Factory(Provider<Resources> provider, Provider<RemoteConfigRepository> provider2) {
        this.resourcesProvider = provider;
        this.remoteConfigRepositoryProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final StockTurboTradeUiModelImpl get() {
        int i = 2 % 2;
        StockTurboTradeUiModelImpl stockTurboTradeUiModelImpl = new StockTurboTradeUiModelImpl(this.resourcesProvider.get(), this.remoteConfigRepositoryProvider.get());
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradeUiModelImpl;
    }

    public static StockTurboTradeUiModelImpl_Factory create(Provider<Resources> provider, Provider<RemoteConfigRepository> provider2) {
        int i = 2 % 2;
        StockTurboTradeUiModelImpl_Factory stockTurboTradeUiModelImpl_Factory = new StockTurboTradeUiModelImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradeUiModelImpl_Factory;
    }

    public static StockTurboTradeUiModelImpl newInstance(Resources resources, RemoteConfigRepository remoteConfigRepository) {
        int i = 2 % 2;
        StockTurboTradeUiModelImpl stockTurboTradeUiModelImpl = new StockTurboTradeUiModelImpl(resources, remoteConfigRepository);
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradeUiModelImpl;
    }
}
