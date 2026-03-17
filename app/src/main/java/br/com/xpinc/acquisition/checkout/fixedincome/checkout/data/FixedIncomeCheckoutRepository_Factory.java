package br.com.xpinc.acquisition.checkout.fixedincome.checkout.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeCheckoutRepository_Factory implements Factory<FixedIncomeCheckoutRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FixedIncomeCheckoutService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutRepository fixedIncomeCheckoutRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeCheckoutRepositoryIsEnabledMessage;
    }

    private FixedIncomeCheckoutRepository IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeCheckoutRepository fixedIncomeCheckoutRepository = new FixedIncomeCheckoutRepository(this.FlutterError.get());
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeCheckoutRepository;
    }
}
