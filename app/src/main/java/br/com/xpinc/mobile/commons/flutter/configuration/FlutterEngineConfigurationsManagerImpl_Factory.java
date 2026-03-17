package br.com.xpinc.mobile.commons.flutter.configuration;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class FlutterEngineConfigurationsManagerImpl_Factory implements Factory<FlutterEngineConfigurationsManagerImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final FlutterEngineConfigurationsManagerImpl_Factory INSTANCE = new FlutterEngineConfigurationsManagerImpl_Factory();
    private static int IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterEngineConfigurationsManagerImpl flutterEngineConfigurationsManagerImpl = get();
        int i4 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flutterEngineConfigurationsManagerImpl;
    }

    static {
        int i = ColorUtils + 89;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // javax.inject.Provider
    public final FlutterEngineConfigurationsManagerImpl get() {
        int i = 2 % 2;
        FlutterEngineConfigurationsManagerImpl flutterEngineConfigurationsManagerImpl = new FlutterEngineConfigurationsManagerImpl();
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flutterEngineConfigurationsManagerImpl;
    }

    public static FlutterEngineConfigurationsManagerImpl newInstance() {
        int i = 2 % 2;
        FlutterEngineConfigurationsManagerImpl flutterEngineConfigurationsManagerImpl = new FlutterEngineConfigurationsManagerImpl();
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return flutterEngineConfigurationsManagerImpl;
    }

    public static FlutterEngineConfigurationsManagerImpl_Factory create() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return INSTANCE;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
