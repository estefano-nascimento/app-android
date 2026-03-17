package br.com.xp.productoperations.flow.bankSelector.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankSelectorRepository_Factory implements Factory<BankSelectorRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<IBankSelectorCache> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private BankSelectorRepository_Factory(Provider<IBankSelectorCache> provider) {
        this.FlutterError = provider;
    }

    private BankSelectorRepository IsEnabledMessage() {
        int i = 2 % 2;
        BankSelectorRepository bankSelectorRepository = new BankSelectorRepository(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankSelectorRepository;
    }

    public static BankSelectorRepository_Factory ColorUtilsCompanion(Provider<IBankSelectorCache> provider) {
        int i = 2 % 2;
        BankSelectorRepository_Factory bankSelectorRepository_Factory = new BankSelectorRepository_Factory(provider);
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bankSelectorRepository_Factory;
        }
        throw null;
    }
}
