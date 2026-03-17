package br.com.xp.carteira.splash.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.carteira.domain.AppPerformanceMonitor;
import br.com.xp.carteira.navigator.account.OnboardingNavigator;
import br.com.xp.carteira.splash.data.SplashAnalytics;
import br.com.xp.carteira.splash.domain.SplashContract;
import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.appsflyer.AppsFlyerLib;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashActivity_MembersInjector implements MembersInjector<SplashActivity> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;
    private final Provider<AppInitTracker> ColorUtils;
    private final Provider<AppPerformanceMonitor> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<SplashAnalytics> IsEnabledMessage;
    private final Provider<IAdobe> IsEnabledMessageCompanion;
    private final Provider<AppsFlyerLib> Messages_gKt;
    private final Provider<SplashContract.IPresenter> ToggleMessage;
    private final Provider<OnboardingNavigator> ToggleMessageCompanion;
    private final Provider<UnauthorizedMutex> WakelockPlusApi;
    private final Provider<FlutterCrossingManager> WakelockPlusApiCompanion;
    private final Provider<IReporter> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<FirebaseRemoteConfig> WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = (~(i7 | i3)) | i5;
        int i9 = i3 | i5 | i7;
        int i10 = i5 + i + i6 + (1159740906 * i4) + ((-617157175) * i2);
        int i11 = i10 * i10;
        int i12 = ((i5 * 934236018) - 2089811968) + (934236018 * i) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i6) + (1488977920 * i4) + (2111832064 * i2) + (2070937600 * i11);
        int i13 = (i5 * (-824977050)) + 1921657099 + (i * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i6 * (-824977973)) + (i4 * (-135083378)) + (i2 * 1125239651) + (i11 * 298844160);
        return i12 + ((i13 * i13) * 2098200576) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((SplashActivity) obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void ColorUtils(SplashActivity splashActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(splashActivity, this.FlutterError.get());
        BaseActivity_MembersInjector.injectAdobe(splashActivity, this.IsEnabledMessageCompanion.get());
        Object[] objArr = {splashActivity, this.ToggleMessage.get()};
        ColorUtils(-1796559420, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1796559421, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr);
        ColorUtilsCompanion(splashActivity, this.IsEnabledMessage.get());
        IsEnabledMessageCompanion(splashActivity, this.Messages_gKt.get());
        ColorUtilsCompanion(splashActivity, this.ToggleMessageCompanion.get());
        IsEnabledMessage(splashActivity, this.WakelockPlusApiCompanionExternalSyntheticLambda1.get());
        IsEnabledMessage(splashActivity, this.WakelockPlusApi.get());
        Object[] objArr2 = {splashActivity, this.ColorUtils.get()};
        ColorUtils(-1573728912, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1573728912, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr2);
        IsEnabledMessage(splashActivity, this.WakelockPlusApiCompanion.get());
        FlutterError(splashActivity, this.WakelockPlusApiCompanioncodec2.get());
        ColorUtils(splashActivity, this.ColorUtilsCompanion.get());
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        SplashContract.IPresenter iPresenter = (SplashContract.IPresenter) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.presenter = iPresenter;
        int i4 = WakelockPlusApiCodec + 21;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 90 / 0;
        }
        return null;
    }

    public static void ColorUtilsCompanion(SplashActivity splashActivity, SplashAnalytics splashAnalytics) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.analytics = splashAnalytics;
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(SplashActivity splashActivity, AppsFlyerLib appsFlyerLib) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.appsFlyerLib = appsFlyerLib;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        int i5 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void ColorUtilsCompanion(SplashActivity splashActivity, OnboardingNavigator onboardingNavigator) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.onboardingNavigator = onboardingNavigator;
        int i4 = WakelockPlusApiCodec + 89;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessage(SplashActivity splashActivity, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.reporter = iReporter;
        int i4 = ArtificialStackFrames + 81;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(SplashActivity splashActivity, UnauthorizedMutex unauthorizedMutex) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.mutex = unauthorizedMutex;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 91;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SplashActivity splashActivity = (SplashActivity) objArr[0];
        AppInitTracker appInitTracker = (AppInitTracker) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.appInitTracker = appInitTracker;
        int i4 = ArtificialStackFrames + 107;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return null;
    }

    public static void IsEnabledMessage(SplashActivity splashActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.flutterCrossingManager = flutterCrossingManager;
        int i4 = WakelockPlusApiCodec + 45;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void FlutterError(SplashActivity splashActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.remoteConfig = firebaseRemoteConfig;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(SplashActivity splashActivity, AppPerformanceMonitor appPerformanceMonitor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        splashActivity.appPerformanceMonitor = appPerformanceMonitor;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 119;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
    }

    public static void ColorUtilsCompanion(SplashActivity splashActivity, SplashContract.IPresenter iPresenter) {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        ColorUtils(-1796559420, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1796559421, iIsEnabledMessage2, new Object[]{splashActivity, iPresenter});
    }

    public static void FlutterError(SplashActivity splashActivity, AppInitTracker appInitTracker) {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        ColorUtils(-1573728912, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), 1573728912, iIsEnabledMessage2, new Object[]{splashActivity, appInitTracker});
    }
}
