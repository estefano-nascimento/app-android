package br.com.xp.productoperations.success.deflector.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessDeflectorMapper_Factory implements Factory<SuccessDeflectorMapper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final SuccessDeflectorMapper_Factory IsEnabledMessage = new SuccessDeflectorMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorMapper successDeflectorMapperFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return successDeflectorMapperFlutterError;
    }

    static {
        int i = FlutterError + 71;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static SuccessDeflectorMapper FlutterError() {
        int i = 2 % 2;
        SuccessDeflectorMapper successDeflectorMapper = new SuccessDeflectorMapper();
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return successDeflectorMapper;
    }

    public static SuccessDeflectorMapper_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SuccessDeflectorMapper_Factory successDeflectorMapper_Factory = IsEnabledMessage;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return successDeflectorMapper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
