package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeConfirmationRepository_Factory implements Factory<FixedIncomeConfirmationRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<FixedIncomeConfirmationService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationRepository fixedIncomeConfirmationRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeConfirmationRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FixedIncomeConfirmationRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FixedIncomeConfirmationRepository fixedIncomeConfirmationRepository = new FixedIncomeConfirmationRepository(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 24 / 0;
        }
        return fixedIncomeConfirmationRepository;
    }
}
