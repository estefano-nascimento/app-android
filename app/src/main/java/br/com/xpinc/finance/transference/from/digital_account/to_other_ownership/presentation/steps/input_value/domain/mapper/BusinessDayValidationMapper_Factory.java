package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class BusinessDayValidationMapper_Factory implements Factory<BusinessDayValidationMapper> {
    private static final BusinessDayValidationMapper_Factory ColorUtils = new BusinessDayValidationMapper_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationMapper businessDayValidationMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationMapperIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 69;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static BusinessDayValidationMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BusinessDayValidationMapper businessDayValidationMapper = new BusinessDayValidationMapper();
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return businessDayValidationMapper;
    }
}
