package br.com.xpinc.mobile.commons.rasp.domain;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RaspBlockInteractorImpl_Factory implements Factory<RaspBlockInteractorImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FirebaseRemoteConfig> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RaspBlockInteractorImpl raspBlockInteractorImplFlutterError = FlutterError();
        int i4 = ColorUtils + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return raspBlockInteractorImplFlutterError;
    }

    private RaspBlockInteractorImpl_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private RaspBlockInteractorImpl FlutterError() {
        int i = 2 % 2;
        RaspBlockInteractorImpl raspBlockInteractorImpl = new RaspBlockInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return raspBlockInteractorImpl;
    }

    public static RaspBlockInteractorImpl_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        RaspBlockInteractorImpl_Factory raspBlockInteractorImpl_Factory = new RaspBlockInteractorImpl_Factory(provider);
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return raspBlockInteractorImpl_Factory;
        }
        throw null;
    }
}
