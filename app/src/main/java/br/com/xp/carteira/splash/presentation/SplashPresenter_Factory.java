package br.com.xp.carteira.splash.presentation;

import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.NotificationRouter;
import br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.rasp.domain.RaspDetection;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashPresenter_Factory implements Factory<SplashPresenter> {
    private static int ICustomTabsCallback = 0;
    private static int _BOUNDARY = 1;
    private final Provider<RaspDetection> ArtificialStackFrames;
    private final Provider<Eventbus> ColorUtils;
    private final Provider<DeeplinkCache> ColorUtilsCompanion;
    private final Provider<AppInitTracker> FlutterError;
    private final Provider<Boolean> ICustomTabsCallbackDefault;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<CleanUserSession> IsEnabledMessageCompanion;
    private final Provider<Scheduler> Messages_gKt;
    private final Provider<Scheduler> ToggleMessage;
    private final Provider<Moshi> ToggleMessageCompanion;
    private final Provider<Logger> WakelockPlusApi;
    private final Provider<SelectedFlavor> WakelockPlusApiCodec;
    private final Provider<SplashContract.IInteractor> WakelockPlusApiCompanion;
    private final Provider<IReporter> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<NotificationCache> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<NotificationRouter> WakelockPlusApiCompanioncodec2;
    private final Provider<SplashContract.IView> _CREATION;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 75;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        SplashPresenter splashPresenterColorUtils = ColorUtils();
        int i3 = ICustomTabsCallback + 39;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return splashPresenterColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private SplashPresenter ColorUtils() {
        int i = 2 % 2;
        SplashPresenter splashPresenter = new SplashPresenter(this._CREATION.get(), this.WakelockPlusApiCompanion.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.Messages_gKt.get(), this.ToggleMessage.get(), this.IsEnabledMessage.get(), this.ICustomTabsCallbackDefault.get().booleanValue(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        SplashPresenter_MembersInjector.ColorUtils(splashPresenter, this.WakelockPlusApiCompanionExternalSyntheticLambda1.get());
        SplashPresenter_MembersInjector.FlutterError(splashPresenter, this.ArtificialStackFrames.get());
        SplashPresenter_MembersInjector.ColorUtilsCompanion(splashPresenter, this.WakelockPlusApiCompanioncodec2.get());
        SplashPresenter_MembersInjector.IsEnabledMessage(splashPresenter, this.ColorUtils.get());
        SplashPresenter_MembersInjector.ColorUtilsCompanion(splashPresenter, this.WakelockPlusApi.get());
        SplashPresenter_MembersInjector.ColorUtilsCompanion(splashPresenter, this.ToggleMessageCompanion.get());
        SplashPresenter_MembersInjector.ColorUtilsCompanion(splashPresenter, this.WakelockPlusApiCodec.get());
        int i2 = _BOUNDARY + 5;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return splashPresenter;
    }

    public static SplashPresenter IsEnabledMessageCompanion(SplashContract.IView iView, SplashContract.IInteractor iInteractor, IReporter iReporter, Scheduler scheduler, Scheduler scheduler2, CustomerCache customerCache, boolean z, DeeplinkCache deeplinkCache, CleanUserSession cleanUserSession, AppInitTracker appInitTracker) {
        int i = 2 % 2;
        SplashPresenter splashPresenter = new SplashPresenter(iView, iInteractor, iReporter, scheduler, scheduler2, customerCache, z, deeplinkCache, cleanUserSession, appInitTracker);
        int i2 = ICustomTabsCallback + 117;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return splashPresenter;
        }
        throw null;
    }
}
