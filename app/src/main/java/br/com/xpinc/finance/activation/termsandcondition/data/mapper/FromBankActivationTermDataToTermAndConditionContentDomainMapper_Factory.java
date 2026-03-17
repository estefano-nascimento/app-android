package br.com.xpinc.finance.activation.termsandcondition.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class FromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory implements Factory<FromBankActivationTermDataToTermAndConditionContentDomainMapper> {
    private static int ColorUtils = 1;
    private static final FromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory ColorUtilsCompanion = new FromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FromBankActivationTermDataToTermAndConditionContentDomainMapper fromBankActivationTermDataToTermAndConditionContentDomainMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fromBankActivationTermDataToTermAndConditionContentDomainMapperIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 15;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static FromBankActivationTermDataToTermAndConditionContentDomainMapper IsEnabledMessage() {
        int i = 2 % 2;
        FromBankActivationTermDataToTermAndConditionContentDomainMapper fromBankActivationTermDataToTermAndConditionContentDomainMapper = new FromBankActivationTermDataToTermAndConditionContentDomainMapper();
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return fromBankActivationTermDataToTermAndConditionContentDomainMapper;
    }

    public static FromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        FromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory fromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory = ColorUtilsCompanion;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return fromBankActivationTermDataToTermAndConditionContentDomainMapper_Factory;
    }
}
