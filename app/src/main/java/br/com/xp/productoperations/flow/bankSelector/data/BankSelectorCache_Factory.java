package br.com.xp.productoperations.flow.bankSelector.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankSelectorCache_Factory implements Factory<BankSelectorCache> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<ICache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankSelectorCache bankSelectorCacheFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bankSelectorCacheFlutterError;
    }

    private BankSelectorCache_Factory(Provider<ICache> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private BankSelectorCache FlutterError() {
        int i = 2 % 2;
        BankSelectorCache bankSelectorCache = new BankSelectorCache(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankSelectorCache;
    }

    public static BankSelectorCache_Factory ColorUtilsCompanion(Provider<ICache> provider) {
        int i = 2 % 2;
        BankSelectorCache_Factory bankSelectorCache_Factory = new BankSelectorCache_Factory(provider);
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return bankSelectorCache_Factory;
    }
}
