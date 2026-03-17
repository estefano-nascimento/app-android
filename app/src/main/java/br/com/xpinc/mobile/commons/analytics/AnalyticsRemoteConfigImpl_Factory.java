package br.com.xpinc.mobile.commons.analytics;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsRemoteConfigImpl_Factory implements Factory<AnalyticsRemoteConfigImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsRemoteConfigImpl analyticsRemoteConfigImplFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsRemoteConfigImplFlutterError;
    }

    private AnalyticsRemoteConfigImpl_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.ColorUtils = provider;
    }

    private AnalyticsRemoteConfigImpl FlutterError() {
        int i = 2 % 2;
        AnalyticsRemoteConfigImpl analyticsRemoteConfigImpl = new AnalyticsRemoteConfigImpl(this.ColorUtils.get());
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsRemoteConfigImpl;
        }
        throw null;
    }

    public static AnalyticsRemoteConfigImpl_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        AnalyticsRemoteConfigImpl_Factory analyticsRemoteConfigImpl_Factory = new AnalyticsRemoteConfigImpl_Factory(provider);
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsRemoteConfigImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
