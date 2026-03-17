package br.com.xp.carteira.splash.presentation;

import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.NotificationRouter;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.rasp.domain.RaspDetection;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import com.squareup.moshi.Moshi;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashPresenter_MembersInjector implements MembersInjector<SplashPresenter> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Eventbus> ColorUtils;
    private final Provider<Logger> ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;
    private final Provider<NotificationRouter> IsEnabledMessage;
    private final Provider<NotificationCache> IsEnabledMessageCompanion;
    private final Provider<RaspDetection> Messages_gKt;
    private final Provider<SelectedFlavor> WakelockPlusApi;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage((SplashPresenter) obj);
        if (i3 != 0) {
            throw null;
        }
    }

    private void IsEnabledMessage(SplashPresenter splashPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(splashPresenter, this.IsEnabledMessageCompanion.get());
        FlutterError(splashPresenter, this.Messages_gKt.get());
        ColorUtilsCompanion(splashPresenter, this.IsEnabledMessage.get());
        IsEnabledMessage(splashPresenter, this.ColorUtils.get());
        ColorUtilsCompanion(splashPresenter, this.ColorUtilsCompanion.get());
        ColorUtilsCompanion(splashPresenter, this.FlutterError.get());
        ColorUtilsCompanion(splashPresenter, this.WakelockPlusApi.get());
        int i4 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void ColorUtils(SplashPresenter splashPresenter, NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.notificationCache = notificationCache;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void FlutterError(SplashPresenter splashPresenter, RaspDetection raspDetection) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.raspDetection = raspDetection;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtilsCompanion(SplashPresenter splashPresenter, NotificationRouter notificationRouter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.notificationRouter = notificationRouter;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
    }

    public static void IsEnabledMessage(SplashPresenter splashPresenter, Eventbus eventbus) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.eventbus = eventbus;
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(SplashPresenter splashPresenter, Logger logger) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.logger = logger;
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }

    public static void ColorUtilsCompanion(SplashPresenter splashPresenter, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.moshi = moshi;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        int i5 = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(SplashPresenter splashPresenter, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        splashPresenter.selectedFlavor = selectedFlavor;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
