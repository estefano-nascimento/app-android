package br.com.xpinc.mobile.commons.session.id.di;

import com.google.firebase.installations.FirebaseInstallations;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class SessionIdModule_ProvideFirebaseInstallationsFactory implements Factory<FirebaseInstallations> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final SessionIdModule ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SessionIdModule_ProvideFirebaseInstallationsFactory(SessionIdModule sessionIdModule) {
        this.ColorUtils = sessionIdModule;
    }

    private FirebaseInstallations IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallations firebaseInstallationsIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils);
        int i4 = ColorUtilsCompanion + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return firebaseInstallationsIsEnabledMessageCompanion;
    }

    public static SessionIdModule_ProvideFirebaseInstallationsFactory ColorUtils(SessionIdModule sessionIdModule) {
        int i = 2 % 2;
        SessionIdModule_ProvideFirebaseInstallationsFactory sessionIdModule_ProvideFirebaseInstallationsFactory = new SessionIdModule_ProvideFirebaseInstallationsFactory(sessionIdModule);
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sessionIdModule_ProvideFirebaseInstallationsFactory;
    }

    private static FirebaseInstallations IsEnabledMessageCompanion(SessionIdModule sessionIdModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(sessionIdModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (FirebaseInstallations) objIsEnabledMessage;
        }
        int i4 = 68 / 0;
        return (FirebaseInstallations) objIsEnabledMessage;
    }
}
