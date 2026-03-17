package br.com.xpinc.brands.repository;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class XpIncBrandsRepositoryImpl_Factory implements Factory<XpIncBrandsRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImplIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xpIncBrandsRepositoryImplIsEnabledMessage;
    }

    private XpIncBrandsRepositoryImpl_Factory(Provider<FirebaseRemoteConfig> provider) {
        this.IsEnabledMessage = provider;
    }

    private XpIncBrandsRepositoryImpl IsEnabledMessage() {
        int i = 2 % 2;
        XpIncBrandsRepositoryImpl xpIncBrandsRepositoryImpl = new XpIncBrandsRepositoryImpl(this.IsEnabledMessage.get());
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return xpIncBrandsRepositoryImpl;
    }

    public static XpIncBrandsRepositoryImpl_Factory ColorUtilsCompanion(Provider<FirebaseRemoteConfig> provider) {
        int i = 2 % 2;
        XpIncBrandsRepositoryImpl_Factory xpIncBrandsRepositoryImpl_Factory = new XpIncBrandsRepositoryImpl_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xpIncBrandsRepositoryImpl_Factory;
    }
}
