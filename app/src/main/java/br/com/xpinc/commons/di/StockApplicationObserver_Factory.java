package br.com.xpinc.commons.di;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class StockApplicationObserver_Factory implements Factory<StockApplicationObserver> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Boolean> ColorUtils;
    private final Provider<RemoteConfigRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockApplicationObserver stockApplicationObserverColorUtils = ColorUtils();
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockApplicationObserverColorUtils;
    }

    private StockApplicationObserver_Factory(Provider<Boolean> provider, Provider<RemoteConfigRepository> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private StockApplicationObserver ColorUtils() {
        int i = 2 % 2;
        StockApplicationObserver stockApplicationObserver = new StockApplicationObserver(this.ColorUtils.get().booleanValue(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockApplicationObserver;
    }

    public static StockApplicationObserver_Factory IsEnabledMessageCompanion(Provider<Boolean> provider, Provider<RemoteConfigRepository> provider2) {
        int i = 2 % 2;
        StockApplicationObserver_Factory stockApplicationObserver_Factory = new StockApplicationObserver_Factory(provider, provider2);
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
        return stockApplicationObserver_Factory;
    }
}
