package br.com.xp.carteira;

import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.SharedPreferences;
import br.com.xp.analytics.appsflyer.IAppsFlyerConfigurator;
import br.com.xp.carteira.domain.AppPerformanceMonitor;
import br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbus;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.commons.exceptionhandler.handler.ExceptionHandler;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.analytics.LogAnalytics;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.lifecycle.ApplicationLifecycleObserver;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import com.tencent.could.component.common.ai.log.AiLogConfig;
import dagger.MembersInjector;
import dagger.android.DaggerApplication_MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CustomApplication_MembersInjector implements MembersInjector<CustomApplication> {
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int _BOUNDARY;
    private final Provider<DispatchingAndroidInjector<BroadcastReceiver>> ArtificialStackFrames;
    private final Provider<Application.ActivityLifecycleCallbacks> ColorUtils;
    private final Provider<ApplicationLifecycleObserver> ColorUtilsCompanion;
    private final Provider<SelectedFlavor> CoroutineDebuggingKt;
    private final Provider<AppPerformanceMonitor> FlutterError;
    private final Provider<IReporter> ICustomTabsCallback;
    private final Provider<SelectedEnvironment> ICustomTabsCallbackDefault;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;
    private final Provider<IAdobe> IsEnabledMessageCompanion;
    private final Provider<IDeeplinkCache> Messages_gKt;
    private final Provider<CustomApplicationFlutterEventbus> ToggleMessage;
    private final Provider<IAppsFlyerConfigurator> ToggleMessageCompanion;
    private final Provider<IEnvironmentConfig> WakelockPlusApi;
    private final Provider<DispatchingAndroidInjector<Service>> WakelockPlusApiCodec;
    private final Provider<BearerProviderSession> WakelockPlusApiCompanion;
    private final Provider<SharedPreferences> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<ExceptionHandler> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<LogAnalytics> WakelockPlusApiCompanioncodec2;
    private final Provider<UserSessionManager> _CREATION;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i3);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i3;
        int i11 = ~(i10 | i6);
        int i12 = i8 | i11 | (~(i10 | i));
        int i13 = (~((~i) | i10)) | i8 | i11;
        int i14 = i6 + i3 + i4 + ((-369695973) * i2) + (1794320298 * i5);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i6) + 1478230016 + (776760710 * i3) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i4) + (217841664 * i2) + ((-410517504) * i5) + ((-175177728) * i15);
        int i17 = ((i6 * 1872133577) - 2052485254) + (i3 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i4 * 1872134975) + (i2 * (-1328892763)) + (i5 * (-1296121642)) + (i15 * (-1691287552));
        int i18 = i16 + (i17 * i17 * (-1729036288));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((CustomApplication) obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallbackStubProxy + 119;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
    }

    private void FlutterError(CustomApplication customApplication) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 57;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        DaggerApplication_MembersInjector.ColorUtils(customApplication, this.IsEnabledMessage.get());
        IsEnabledMessageCompanion(customApplication, this.ArtificialStackFrames.get());
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -2055523880, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, this.WakelockPlusApiCodec.get()}, 2055523882);
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -288296699, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, this.ToggleMessageCompanion.get()}, 288296700);
        IsEnabledMessage(customApplication, this.ICustomTabsCallback.get());
        IsEnabledMessageCompanion(customApplication, this.ICustomTabsCallbackDefault.get());
        ColorUtils(customApplication, this.WakelockPlusApi.get());
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -915140960, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, this.CoroutineDebuggingKt.get()}, 915140960);
        IsEnabledMessageCompanion(customApplication, this.WakelockPlusApiCompanion.get());
        ColorUtilsCompanion(customApplication, this.ColorUtilsCompanion.get());
        IsEnabledMessage(customApplication, this.ColorUtils.get());
        ColorUtils(customApplication, this.WakelockPlusApiCompanioncodec2.get());
        IsEnabledMessage(customApplication, this.WakelockPlusApiCompanionExternalSyntheticLambda1.get());
        IsEnabledMessageCompanion(customApplication, this._CREATION.get());
        ColorUtilsCompanion(customApplication, this.ToggleMessage.get());
        IsEnabledMessageCompanion(customApplication, this.Messages_gKt.get());
        ColorUtils(customApplication, this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        IsEnabledMessageCompanion(customApplication, this.IsEnabledMessageCompanion.get());
        ColorUtils(customApplication, this.FlutterError.get());
        int i4 = _BOUNDARY + 87;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, DispatchingAndroidInjector<BroadcastReceiver> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 89;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.receiverDispatchingAndroidInjector = dispatchingAndroidInjector;
        int i4 = ICustomTabsCallbackStubProxy + 73;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CustomApplication customApplication = (CustomApplication) objArr[0];
        DispatchingAndroidInjector<Service> dispatchingAndroidInjector = (DispatchingAndroidInjector) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 97;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.receiverServiceDispatchingAndroidInjector = dispatchingAndroidInjector;
        int i4 = ICustomTabsCallbackStubProxy + 63;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CustomApplication customApplication = (CustomApplication) objArr[0];
        IAppsFlyerConfigurator iAppsFlyerConfigurator = (IAppsFlyerConfigurator) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 73;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.appsFlyerConfigurator = iAppsFlyerConfigurator;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        int i5 = _BOUNDARY + 109;
        ICustomTabsCallbackStubProxy = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessage(CustomApplication customApplication, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 119;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.reporter = iReporter;
        if (i3 != 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 1;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.selectedEnvironment = selectedEnvironment;
        int i4 = ICustomTabsCallbackStubProxy + 61;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(CustomApplication customApplication, IEnvironmentConfig iEnvironmentConfig) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 107;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.environmentConfig = iEnvironmentConfig;
        int i4 = _BOUNDARY + 19;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CustomApplication customApplication = (CustomApplication) objArr[0];
        SelectedFlavor selectedFlavor = (SelectedFlavor) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.selectedFlavor = selectedFlavor;
        int i4 = _BOUNDARY + 73;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, BearerProviderSession bearerProviderSession) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 67;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.authProvider = bearerProviderSession;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 17;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(CustomApplication customApplication, ApplicationLifecycleObserver applicationLifecycleObserver) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 37;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.appLifecycle = applicationLifecycleObserver;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
    }

    public static void IsEnabledMessage(CustomApplication customApplication, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 11;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.activityLifecycleCallbacks = activityLifecycleCallbacks;
        int i4 = _BOUNDARY + 53;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(CustomApplication customApplication, LogAnalytics logAnalytics) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 79;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.logAnalytics = logAnalytics;
        int i4 = ICustomTabsCallbackStubProxy + 1;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(CustomApplication customApplication, ExceptionHandler exceptionHandler) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 19;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.exceptionHandler = exceptionHandler;
        int i4 = _BOUNDARY + 11;
        ICustomTabsCallbackStubProxy = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 37;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.userSessionManager = userSessionManager;
        if (i3 != 0) {
            throw null;
        }
    }

    public static void ColorUtilsCompanion(CustomApplication customApplication, CustomApplicationFlutterEventbus customApplicationFlutterEventbus) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 97;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.eventbus = customApplicationFlutterEventbus;
        int i4 = ICustomTabsCallbackStubProxy + 1;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 93;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.deeplinkCache = iDeeplinkCache;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void ColorUtils(CustomApplication customApplication, SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 31;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.preferences = sharedPreferences;
        int i4 = ICustomTabsCallbackStubProxy + 53;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackStubProxy + 93;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        customApplication.adobe = iAdobe;
        int i4 = _BOUNDARY + 107;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(CustomApplication customApplication, AppPerformanceMonitor appPerformanceMonitor) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        ICustomTabsCallbackStubProxy = i2 % 128;
        int i3 = i2 % 2;
        customApplication.appPerformanceMonitor = appPerformanceMonitor;
        int i4 = ICustomTabsCallbackStubProxy + 91;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(CustomApplication customApplication, SelectedFlavor selectedFlavor) {
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -915140960, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, selectedFlavor}, 915140960);
    }

    public static void ColorUtilsCompanion(CustomApplication customApplication, DispatchingAndroidInjector<Service> dispatchingAndroidInjector) {
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -2055523880, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, dispatchingAndroidInjector}, 2055523882);
    }

    public static void IsEnabledMessageCompanion(CustomApplication customApplication, IAppsFlyerConfigurator iAppsFlyerConfigurator) {
        ColorUtils(AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), -288296699, AiLogConfig.AiLogConfigBuilder.FlutterError(), AiLogConfig.AiLogConfigBuilder.FlutterError(), new Object[]{customApplication, iAppsFlyerConfigurator}, 288296700);
    }
}
