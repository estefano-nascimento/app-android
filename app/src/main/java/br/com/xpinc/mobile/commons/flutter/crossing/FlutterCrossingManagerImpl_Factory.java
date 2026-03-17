package br.com.xpinc.mobile.commons.flutter.crossing;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class FlutterCrossingManagerImpl_Factory implements Factory<FlutterCrossingManagerImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final FlutterCrossingManagerImpl_Factory INSTANCE = new FlutterCrossingManagerImpl_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterCrossingManagerImpl flutterCrossingManagerImpl = get();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return flutterCrossingManagerImpl;
    }

    static {
        int i = ColorUtilsCompanion + 17;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // javax.inject.Provider
    public final FlutterCrossingManagerImpl get() {
        int i = 2 % 2;
        FlutterCrossingManagerImpl flutterCrossingManagerImpl = new FlutterCrossingManagerImpl();
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return flutterCrossingManagerImpl;
    }

    public static FlutterCrossingManagerImpl newInstance() {
        int i = 2 % 2;
        FlutterCrossingManagerImpl flutterCrossingManagerImpl = new FlutterCrossingManagerImpl();
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 41 / 0;
        }
        return flutterCrossingManagerImpl;
    }

    public static FlutterCrossingManagerImpl_Factory create() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return INSTANCE;
        }
        throw null;
    }
}
