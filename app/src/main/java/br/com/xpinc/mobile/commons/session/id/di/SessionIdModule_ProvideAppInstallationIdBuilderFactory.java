package br.com.xpinc.mobile.commons.session.id.di;

import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SessionIdModule_ProvideAppInstallationIdBuilderFactory implements Factory<AppSessionIdBuilder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<AppSessionIdBuilderImpl> FlutterError;
    private final SessionIdModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AppSessionIdBuilder appSessionIdBuilderFlutterError = FlutterError();
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appSessionIdBuilderFlutterError;
    }

    private SessionIdModule_ProvideAppInstallationIdBuilderFactory(SessionIdModule sessionIdModule, Provider<AppSessionIdBuilderImpl> provider) {
        this.IsEnabledMessageCompanion = sessionIdModule;
        this.FlutterError = provider;
    }

    private AppSessionIdBuilder FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AppSessionIdBuilder appSessionIdBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return appSessionIdBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static SessionIdModule_ProvideAppInstallationIdBuilderFactory IsEnabledMessage(SessionIdModule sessionIdModule, Provider<AppSessionIdBuilderImpl> provider) {
        int i = 2 % 2;
        SessionIdModule_ProvideAppInstallationIdBuilderFactory sessionIdModule_ProvideAppInstallationIdBuilderFactory = new SessionIdModule_ProvideAppInstallationIdBuilderFactory(sessionIdModule, provider);
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sessionIdModule_ProvideAppInstallationIdBuilderFactory;
    }

    private static AppSessionIdBuilder IsEnabledMessageCompanion(SessionIdModule sessionIdModule, AppSessionIdBuilderImpl appSessionIdBuilderImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(sessionIdModule.ColorUtils(appSessionIdBuilderImpl), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (AppSessionIdBuilder) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
