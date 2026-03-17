package br.com.xpinc.financeui.bankcontacts.detail.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BeneficiaryLimitMapper_Factory implements Factory<BeneficiaryLimitMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static final BeneficiaryLimitMapper_Factory IsEnabledMessage = new BeneficiaryLimitMapper_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryLimitMapper beneficiaryLimitMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return beneficiaryLimitMapperIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = FlutterError + 47;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static BeneficiaryLimitMapper IsEnabledMessage() {
        int i = 2 % 2;
        BeneficiaryLimitMapper beneficiaryLimitMapper = new BeneficiaryLimitMapper();
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return beneficiaryLimitMapper;
    }

    public static BeneficiaryLimitMapper_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        BeneficiaryLimitMapper_Factory beneficiaryLimitMapper_Factory = IsEnabledMessage;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryLimitMapper_Factory;
    }
}
