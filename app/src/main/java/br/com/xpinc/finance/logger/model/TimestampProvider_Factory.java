package br.com.xpinc.finance.logger.model;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class TimestampProvider_Factory implements Factory<TimestampProvider> {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static final TimestampProvider_Factory INSTANCE = new TimestampProvider_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TimestampProvider timestampProvider = get();
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return timestampProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 0 / 0;
        }
    }

    @Override // javax.inject.Provider
    public final TimestampProvider get() {
        int i = 2 % 2;
        TimestampProvider timestampProvider = new TimestampProvider();
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return timestampProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TimestampProvider newInstance() {
        int i = 2 % 2;
        TimestampProvider timestampProvider = new TimestampProvider();
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return timestampProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TimestampProvider_Factory create() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TimestampProvider_Factory timestampProvider_Factory = INSTANCE;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return timestampProvider_Factory;
        }
        throw null;
    }
}
