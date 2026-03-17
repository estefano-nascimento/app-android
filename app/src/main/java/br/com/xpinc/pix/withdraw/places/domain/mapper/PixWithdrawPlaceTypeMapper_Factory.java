package br.com.xpinc.pix.withdraw.places.domain.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawPlaceTypeMapper_Factory implements Factory<PixWithdrawPlaceTypeMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final PixWithdrawPlaceTypeMapper_Factory FlutterError = new PixWithdrawPlaceTypeMapper_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlaceTypeMapper pixWithdrawPlaceTypeMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixWithdrawPlaceTypeMapperIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 37;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static PixWithdrawPlaceTypeMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixWithdrawPlaceTypeMapper pixWithdrawPlaceTypeMapper = new PixWithdrawPlaceTypeMapper();
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlaceTypeMapper;
    }

    public static PixWithdrawPlaceTypeMapper_Factory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixWithdrawPlaceTypeMapper_Factory pixWithdrawPlaceTypeMapper_Factory = FlutterError;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixWithdrawPlaceTypeMapper_Factory;
    }
}
