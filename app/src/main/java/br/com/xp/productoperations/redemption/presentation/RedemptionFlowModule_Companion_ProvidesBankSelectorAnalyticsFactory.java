package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.flow.bankSelector.domain.BankSelectorAnalytics;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvidesBankSelectorAnalyticsFactory implements Factory<IBankSelectorAnalytics> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<BankSelectorAnalytics> ColorUtils;
    private final RedemptionFlowModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IBankSelectorAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBankSelectorAnalytics iBankSelectorAnalyticsIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iBankSelectorAnalyticsIsEnabledMessage;
    }

    private static IBankSelectorAnalytics IsEnabledMessage(RedemptionFlowModule.Companion companion, BankSelectorAnalytics bankSelectorAnalytics) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IBankSelectorAnalytics iBankSelectorAnalytics = (IBankSelectorAnalytics) Preconditions.IsEnabledMessage(companion.ColorUtils(bankSelectorAnalytics), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iBankSelectorAnalytics;
    }
}
