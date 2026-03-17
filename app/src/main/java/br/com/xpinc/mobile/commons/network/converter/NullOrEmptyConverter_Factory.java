package br.com.xpinc.mobile.commons.network.converter;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class NullOrEmptyConverter_Factory implements Factory<NullOrEmptyConverter> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final NullOrEmptyConverter_Factory IsEnabledMessageCompanion = new NullOrEmptyConverter_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        NullOrEmptyConverter nullOrEmptyConverterColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return nullOrEmptyConverterColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessage + 37;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static NullOrEmptyConverter ColorUtilsCompanion() {
        int i = 2 % 2;
        NullOrEmptyConverter nullOrEmptyConverter = new NullOrEmptyConverter();
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return nullOrEmptyConverter;
    }

    public static NullOrEmptyConverter_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        NullOrEmptyConverter_Factory nullOrEmptyConverter_Factory = IsEnabledMessageCompanion;
        int i4 = i2 + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return nullOrEmptyConverter_Factory;
    }
}
