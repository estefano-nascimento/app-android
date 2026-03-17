package br.com.xpinc.mobile.commons.session.id.di;

import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SessionIdModule_ProvideUserSessionManagerFactory implements Factory<UserSessionManager> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<Scheduler> ColorUtils;
    private final SessionIdModule FlutterError;
    private final Provider<AppSessionIdBuilder> IsEnabledMessage;
    private final Provider<AppSessionIdRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        UserSessionManager userSessionManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return userSessionManagerIsEnabledMessageCompanion;
    }

    private SessionIdModule_ProvideUserSessionManagerFactory(SessionIdModule sessionIdModule, Provider<AppSessionIdRepository> provider, Provider<AppSessionIdBuilder> provider2, Provider<Scheduler> provider3) {
        this.FlutterError = sessionIdModule;
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
    }

    private UserSessionManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UserSessionManager userSessionManagerColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return userSessionManagerColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SessionIdModule_ProvideUserSessionManagerFactory ColorUtils(SessionIdModule sessionIdModule, Provider<AppSessionIdRepository> provider, Provider<AppSessionIdBuilder> provider2, Provider<Scheduler> provider3) {
        int i = 2 % 2;
        SessionIdModule_ProvideUserSessionManagerFactory sessionIdModule_ProvideUserSessionManagerFactory = new SessionIdModule_ProvideUserSessionManagerFactory(sessionIdModule, provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return sessionIdModule_ProvideUserSessionManagerFactory;
    }

    private static UserSessionManager ColorUtils(SessionIdModule sessionIdModule, AppSessionIdRepository appSessionIdRepository, AppSessionIdBuilder appSessionIdBuilder, Scheduler scheduler) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(sessionIdModule.FlutterError(appSessionIdRepository, appSessionIdBuilder, scheduler), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (UserSessionManager) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
