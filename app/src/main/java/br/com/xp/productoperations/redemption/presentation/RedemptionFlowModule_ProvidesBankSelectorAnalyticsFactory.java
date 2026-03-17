package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.productoperations.flow.bankSelector.domain.BankSelectorAnalytics;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowModule_ProvidesBankSelectorAnalyticsFactory implements Factory<IBankSelectorAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<BankSelectorAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IBankSelectorAnalytics ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        IBankSelectorAnalytics iBankSelectorAnalyticsColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iBankSelectorAnalyticsColorUtils;
    }

    public static IBankSelectorAnalytics ColorUtils(BankSelectorAnalytics bankSelectorAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IBankSelectorAnalytics iBankSelectorAnalytics = (IBankSelectorAnalytics) Preconditions.IsEnabledMessage(RedemptionFlowModule.ColorUtils(bankSelectorAnalytics), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iBankSelectorAnalytics;
    }
}
