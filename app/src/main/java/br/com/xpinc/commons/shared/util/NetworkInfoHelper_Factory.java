package br.com.xpinc.commons.shared.util;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkInfoHelper_Factory implements Factory<NetworkInfoHelper> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final NetworkInfoHelper_Factory IsEnabledMessage = new NetworkInfoHelper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        NetworkInfoHelper networkInfoHelperFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return networkInfoHelperFlutterError;
    }

    static {
        int i = ColorUtils + 85;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static NetworkInfoHelper FlutterError() {
        int i = 2 % 2;
        NetworkInfoHelper networkInfoHelper = new NetworkInfoHelper();
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return networkInfoHelper;
        }
        throw null;
    }

    public static NetworkInfoHelper_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        NetworkInfoHelper_Factory networkInfoHelper_Factory = IsEnabledMessage;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return networkInfoHelper_Factory;
    }
}
