package br.com.xpinc.mobile.commons.flutter.deeplink;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class FlutterDefaultDeeplink_Factory implements Factory<FlutterDefaultDeeplink> {
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static final FlutterDefaultDeeplink_Factory INSTANCE = new FlutterDefaultDeeplink_Factory();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return get();
        }
        get();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 97;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // javax.inject.Provider
    public final FlutterDefaultDeeplink get() {
        int i = 2 % 2;
        FlutterDefaultDeeplink flutterDefaultDeeplink = new FlutterDefaultDeeplink();
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return flutterDefaultDeeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static FlutterDefaultDeeplink newInstance() {
        int i = 2 % 2;
        FlutterDefaultDeeplink flutterDefaultDeeplink = new FlutterDefaultDeeplink();
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return flutterDefaultDeeplink;
    }

    public static FlutterDefaultDeeplink_Factory create() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FlutterDefaultDeeplink_Factory flutterDefaultDeeplink_Factory = INSTANCE;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return flutterDefaultDeeplink_Factory;
        }
        throw null;
    }
}
