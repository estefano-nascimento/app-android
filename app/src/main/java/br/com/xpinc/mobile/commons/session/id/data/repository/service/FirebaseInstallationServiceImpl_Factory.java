package br.com.xpinc.mobile.commons.session.id.data.repository.service;

import com.google.firebase.installations.FirebaseInstallations;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstallationServiceImpl_Factory implements Factory<FirebaseInstallationServiceImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<FirebaseInstallations> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallationServiceImpl firebaseInstallationServiceImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return firebaseInstallationServiceImplColorUtilsCompanion;
        }
        throw null;
    }

    private FirebaseInstallationServiceImpl_Factory(Provider<FirebaseInstallations> provider) {
        this.IsEnabledMessage = provider;
    }

    private FirebaseInstallationServiceImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        FirebaseInstallationServiceImpl firebaseInstallationServiceImpl = new FirebaseInstallationServiceImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return firebaseInstallationServiceImpl;
    }

    public static FirebaseInstallationServiceImpl_Factory ColorUtilsCompanion(Provider<FirebaseInstallations> provider) {
        int i = 2 % 2;
        FirebaseInstallationServiceImpl_Factory firebaseInstallationServiceImpl_Factory = new FirebaseInstallationServiceImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return firebaseInstallationServiceImpl_Factory;
    }
}
