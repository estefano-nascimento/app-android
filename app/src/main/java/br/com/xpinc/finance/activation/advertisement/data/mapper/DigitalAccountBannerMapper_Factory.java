package br.com.xpinc.finance.activation.advertisement.data.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountBannerMapper_Factory implements Factory<DigitalAccountBannerMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final DigitalAccountBannerMapper_Factory IsEnabledMessageCompanion = new DigitalAccountBannerMapper_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DigitalAccountBannerMapper digitalAccountBannerMapperColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
        }
        return digitalAccountBannerMapperColorUtils;
    }

    static {
        int i = ColorUtils + 107;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DigitalAccountBannerMapper ColorUtils() {
        int i = 2 % 2;
        DigitalAccountBannerMapper digitalAccountBannerMapper = new DigitalAccountBannerMapper();
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountBannerMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountBannerMapper_Factory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        DigitalAccountBannerMapper_Factory digitalAccountBannerMapper_Factory = IsEnabledMessageCompanion;
        int i4 = i3 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountBannerMapper_Factory;
    }
}
