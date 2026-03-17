package br.com.xp.main.v2.main.presentation;

import android.content.SharedPreferences;
import br.com.xp.push.router.NotificationRouter;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorker;
import com.appsflyer.AppsFlyerLib;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessageCompanion;
    private final Provider<NotificationRouter> ColorUtils;
    private final Provider<AppsFlyerLib> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;
    private final Provider<PortfolioFirebaseWorker> IsEnabledMessageCompanion;
    private final Provider<SharedPreferences> Messages_gKt;
    private final Provider<SecurityScreenCachingConfig> ToggleMessage;
    private final Provider<DaggerViewModelFactory> WakelockPlusApi;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((MainActivity) obj);
        int i4 = ToggleMessageCompanion + 91;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(MainActivity mainActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(mainActivity, this.IsEnabledMessage.get());
        BaseMvvmActivity_MembersInjector.FlutterError(mainActivity, this.WakelockPlusApi.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(mainActivity, this.ToggleMessage.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(mainActivity, this.FlutterError.get());
        IsEnabledMessage(mainActivity, this.ColorUtils.get());
        IsEnabledMessage(mainActivity, this.ColorUtilsCompanion.get());
        ColorUtils(mainActivity, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(mainActivity, this.WakelockPlusApiCompanion.get());
        FlutterError(mainActivity, this.Messages_gKt.get());
        int i4 = ToggleMessageCompanion + 93;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(MainActivity mainActivity, NotificationRouter notificationRouter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        mainActivity.notificationRouter = notificationRouter;
        int i4 = ToggleMessageCompanion + 53;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(MainActivity mainActivity, AppsFlyerLib appsFlyerLib) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        mainActivity.appsFlyerLib = appsFlyerLib;
        int i4 = ArtificialStackFrames + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtils(MainActivity mainActivity, PortfolioFirebaseWorker portfolioFirebaseWorker) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        mainActivity.portfolioFirebaseWorker = portfolioFirebaseWorker;
        int i4 = ToggleMessageCompanion + 101;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessage(MainActivity mainActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        mainActivity.reporter = iReporter;
        int i4 = ArtificialStackFrames + 121;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(MainActivity mainActivity, SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        mainActivity.preferences = sharedPreferences;
        int i4 = ArtificialStackFrames + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
