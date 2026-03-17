package br.com.xpinc.finance.logger.model;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildModelProvider_Factory implements Factory<BuildModelProvider> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final BuildModelProvider_Factory INSTANCE = new BuildModelProvider_Factory();
    private static int IsEnabledMessage = 1;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BuildModelProvider buildModelProvider = get();
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return buildModelProvider;
    }

    static {
        int i = FlutterError + 15;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // javax.inject.Provider
    public final BuildModelProvider get() {
        int i = 2 % 2;
        BuildModelProvider buildModelProvider = new BuildModelProvider();
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return buildModelProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static BuildModelProvider newInstance() {
        int i = 2 % 2;
        BuildModelProvider buildModelProvider = new BuildModelProvider();
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return buildModelProvider;
    }

    public static BuildModelProvider_Factory create() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        BuildModelProvider_Factory buildModelProvider_Factory = INSTANCE;
        int i4 = i2 + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return buildModelProvider_Factory;
    }
}
