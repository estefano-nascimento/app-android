package br.com.xp.carteira.splash.presentation.unauthenticated;

import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class UnauthenticatedSessionViewModel_Factory implements Factory<UnauthenticatedSessionViewModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<CleanUserSession> cleanUserSessionProvider;
    private final Provider<Logger> loggerProvider;
    private final Provider<UnauthorizedMutex> mutexProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return get();
        }
        get();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public UnauthenticatedSessionViewModel_Factory(Provider<CleanUserSession> provider, Provider<UnauthorizedMutex> provider2, Provider<Logger> provider3) {
        this.cleanUserSessionProvider = provider;
        this.mutexProvider = provider2;
        this.loggerProvider = provider3;
    }

    @Override // javax.inject.Provider
    public final UnauthenticatedSessionViewModel get() {
        int i = 2 % 2;
        UnauthenticatedSessionViewModel unauthenticatedSessionViewModel = new UnauthenticatedSessionViewModel(this.cleanUserSessionProvider.get(), this.mutexProvider.get(), this.loggerProvider.get());
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return unauthenticatedSessionViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static UnauthenticatedSessionViewModel_Factory create(Provider<CleanUserSession> provider, Provider<UnauthorizedMutex> provider2, Provider<Logger> provider3) {
        int i = 2 % 2;
        UnauthenticatedSessionViewModel_Factory unauthenticatedSessionViewModel_Factory = new UnauthenticatedSessionViewModel_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return unauthenticatedSessionViewModel_Factory;
    }

    public static UnauthenticatedSessionViewModel newInstance(CleanUserSession cleanUserSession, UnauthorizedMutex unauthorizedMutex, Logger logger) {
        int i = 2 % 2;
        UnauthenticatedSessionViewModel unauthenticatedSessionViewModel = new UnauthenticatedSessionViewModel(cleanUserSession, unauthorizedMutex, logger);
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return unauthenticatedSessionViewModel;
    }
}
