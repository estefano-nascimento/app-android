package br.com.xpinc.finance.transference.commons.pattern.strategy;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class InvestmentAccountRequestInputTransferenceValueValidationStrategy_Factory implements Factory<InvestmentAccountRequestInputTransferenceValueValidationStrategy> {
    private static final InvestmentAccountRequestInputTransferenceValueValidationStrategy_Factory ColorUtils = new InvestmentAccountRequestInputTransferenceValueValidationStrategy_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 9;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static InvestmentAccountRequestInputTransferenceValueValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountRequestInputTransferenceValueValidationStrategy investmentAccountRequestInputTransferenceValueValidationStrategy = new InvestmentAccountRequestInputTransferenceValueValidationStrategy();
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return investmentAccountRequestInputTransferenceValueValidationStrategy;
    }
}
