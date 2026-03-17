package br.com.xpinc.mobile.commons.session.portfolio.fallback;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class UserPortfolioFallbackImpl_Factory implements Factory<UserPortfolioFallbackImpl> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<PortfolioRepository> FlutterError;
    private final Provider<FirebaseRemoteConfig> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        UserPortfolioFallbackImpl userPortfolioFallbackImplFlutterError = FlutterError();
        int i3 = ToggleMessage + 45;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return userPortfolioFallbackImplFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private UserPortfolioFallbackImpl_Factory(Provider<FirebaseRemoteConfig> provider, Provider<PortfolioRepository> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<IReporter> provider5) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.ColorUtils = provider5;
    }

    private UserPortfolioFallbackImpl FlutterError() {
        int i = 2 % 2;
        UserPortfolioFallbackImpl userPortfolioFallbackImpl = new UserPortfolioFallbackImpl(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return userPortfolioFallbackImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static UserPortfolioFallbackImpl_Factory FlutterError(Provider<FirebaseRemoteConfig> provider, Provider<PortfolioRepository> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4, Provider<IReporter> provider5) {
        int i = 2 % 2;
        UserPortfolioFallbackImpl_Factory userPortfolioFallbackImpl_Factory = new UserPortfolioFallbackImpl_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return userPortfolioFallbackImpl_Factory;
    }
}
