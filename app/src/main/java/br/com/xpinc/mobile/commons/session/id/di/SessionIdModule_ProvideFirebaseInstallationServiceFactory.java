package br.com.xpinc.mobile.commons.session.id.di;

import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService;
import br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationServiceImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SessionIdModule_ProvideFirebaseInstallationServiceFactory implements Factory<FirebaseInstallationService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SessionIdModule FlutterError;
    private final Provider<FirebaseInstallationServiceImpl> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallationService firebaseInstallationServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return firebaseInstallationServiceIsEnabledMessageCompanion;
    }

    private SessionIdModule_ProvideFirebaseInstallationServiceFactory(SessionIdModule sessionIdModule, Provider<FirebaseInstallationServiceImpl> provider) {
        this.FlutterError = sessionIdModule;
        this.IsEnabledMessage = provider;
    }

    private FirebaseInstallationService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallationService firebaseInstallationServiceColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return firebaseInstallationServiceColorUtils;
    }

    public static SessionIdModule_ProvideFirebaseInstallationServiceFactory ColorUtils(SessionIdModule sessionIdModule, Provider<FirebaseInstallationServiceImpl> provider) {
        int i = 2 % 2;
        SessionIdModule_ProvideFirebaseInstallationServiceFactory sessionIdModule_ProvideFirebaseInstallationServiceFactory = new SessionIdModule_ProvideFirebaseInstallationServiceFactory(sessionIdModule, provider);
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return sessionIdModule_ProvideFirebaseInstallationServiceFactory;
        }
        throw null;
    }

    private static FirebaseInstallationService ColorUtils(SessionIdModule sessionIdModule, FirebaseInstallationServiceImpl firebaseInstallationServiceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FirebaseInstallationService firebaseInstallationService = (FirebaseInstallationService) Preconditions.IsEnabledMessage(sessionIdModule.IsEnabledMessageCompanion(firebaseInstallationServiceImpl), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return firebaseInstallationService;
    }
}
