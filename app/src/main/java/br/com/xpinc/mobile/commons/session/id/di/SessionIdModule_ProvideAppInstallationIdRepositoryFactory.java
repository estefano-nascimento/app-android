package br.com.xpinc.mobile.commons.session.id.di;

import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository;
import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SessionIdModule_ProvideAppInstallationIdRepositoryFactory implements Factory<AppSessionIdRepository> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SessionIdModule ColorUtilsCompanion;
    private final Provider<AppSessionIdRepositoryImpl> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AppSessionIdRepository appSessionIdRepositoryFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            appSessionIdRepositoryFlutterError = FlutterError();
            int i3 = 26 / 0;
        } else {
            appSessionIdRepositoryFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return appSessionIdRepositoryFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SessionIdModule_ProvideAppInstallationIdRepositoryFactory(SessionIdModule sessionIdModule, Provider<AppSessionIdRepositoryImpl> provider) {
        this.ColorUtilsCompanion = sessionIdModule;
        this.FlutterError = provider;
    }

    private AppSessionIdRepository FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AppSessionIdRepository appSessionIdRepositoryColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return appSessionIdRepositoryColorUtilsCompanion;
        }
        throw null;
    }

    public static SessionIdModule_ProvideAppInstallationIdRepositoryFactory FlutterError(SessionIdModule sessionIdModule, Provider<AppSessionIdRepositoryImpl> provider) {
        int i = 2 % 2;
        SessionIdModule_ProvideAppInstallationIdRepositoryFactory sessionIdModule_ProvideAppInstallationIdRepositoryFactory = new SessionIdModule_ProvideAppInstallationIdRepositoryFactory(sessionIdModule, provider);
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sessionIdModule_ProvideAppInstallationIdRepositoryFactory;
    }

    private static AppSessionIdRepository ColorUtilsCompanion(SessionIdModule sessionIdModule, AppSessionIdRepositoryImpl appSessionIdRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AppSessionIdRepository appSessionIdRepository = (AppSessionIdRepository) Preconditions.IsEnabledMessage(sessionIdModule.IsEnabledMessage(appSessionIdRepositoryImpl), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appSessionIdRepository;
    }
}
