package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.finance.appconfig.firebase.pix.limits.IPixBeneficiaryLimitsFeatureToggle;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class BankContactDetailUIModel_Factory implements Factory<BankContactDetailUIModel> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IPixBeneficiaryLimitsFeatureToggle> ColorUtils;
    private final Provider<IUUIDGenerationStrategy> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactDetailUIModel bankContactDetailUIModelColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankContactDetailUIModelColorUtils;
    }

    private BankContactDetailUIModel_Factory(Provider<IUUIDGenerationStrategy> provider, Provider<IPixBeneficiaryLimitsFeatureToggle> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private BankContactDetailUIModel ColorUtils() {
        int i = 2 % 2;
        BankContactDetailUIModel bankContactDetailUIModel = new BankContactDetailUIModel(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactDetailUIModel;
        }
        throw null;
    }

    public static BankContactDetailUIModel_Factory FlutterError(Provider<IUUIDGenerationStrategy> provider, Provider<IPixBeneficiaryLimitsFeatureToggle> provider2) {
        int i = 2 % 2;
        BankContactDetailUIModel_Factory bankContactDetailUIModel_Factory = new BankContactDetailUIModel_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return bankContactDetailUIModel_Factory;
        }
        throw null;
    }
}
