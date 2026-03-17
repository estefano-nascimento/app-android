package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BusinessDayValidationMapper_Factory implements Factory<BusinessDayValidationMapper> {
    private static int ColorUtils = 0;
    private static final BusinessDayValidationMapper_Factory ColorUtilsCompanion = new BusinessDayValidationMapper_Factory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        BusinessDayValidationMapper businessDayValidationMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return businessDayValidationMapperIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 107;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static BusinessDayValidationMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BusinessDayValidationMapper businessDayValidationMapper = new BusinessDayValidationMapper();
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return businessDayValidationMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BusinessDayValidationMapper_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        BusinessDayValidationMapper_Factory businessDayValidationMapper_Factory = ColorUtilsCompanion;
        int i5 = i3 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return businessDayValidationMapper_Factory;
    }
}
