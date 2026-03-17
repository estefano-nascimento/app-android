package br.com.xp.push.approvals.presentation;

import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler_MembersInjector;
import br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandler;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsActivity_MembersInjector implements MembersInjector<ApprovalsActivity> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<ApprovalsAnalytics> ColorUtils;
    private final Provider<IAdobe> ColorUtilsCompanion;
    private final Provider<LinkHandler> FlutterError;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;
    private final Provider<FlutterCrossingManager> IsEnabledMessageCompanion;
    private final Provider<SecurityScreenCachingConfig> Messages_gKt;
    private final Provider<RemoteConfig> WakelockPlusApi;
    private final Provider<DaggerViewModelFactory> WakelockPlusApiCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((ApprovalsActivity) obj);
        int i4 = ToggleMessageCompanion + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(ApprovalsActivity approvalsActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(approvalsActivity, this.IsEnabledMessage.get());
        BaseMvvmActivity_MembersInjector.FlutterError(approvalsActivity, this.WakelockPlusApiCompanion.get());
        BaseMvvmActivity_MembersInjector.ColorUtilsCompanion(approvalsActivity, this.Messages_gKt.get());
        BaseMvvmActivity_MembersInjector.IsEnabledMessageCompanion(approvalsActivity, this.ColorUtilsCompanion.get());
        BaseMvvmActivityWithLinkHandler_MembersInjector.ColorUtils(approvalsActivity, this.FlutterError.get());
        IsEnabledMessageCompanion(approvalsActivity, this.ColorUtils.get());
        IsEnabledMessageCompanion(approvalsActivity, this.WakelockPlusApi.get());
        IsEnabledMessage(approvalsActivity, this.IsEnabledMessageCompanion.get());
        int i4 = ToggleMessageCompanion + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
    }

    public static void IsEnabledMessageCompanion(ApprovalsActivity approvalsActivity, ApprovalsAnalytics approvalsAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        approvalsActivity.analytics = approvalsAnalytics;
        int i4 = ToggleMessage + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(ApprovalsActivity approvalsActivity, RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        approvalsActivity.remoteConfig = remoteConfig;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
    }

    public static void IsEnabledMessage(ApprovalsActivity approvalsActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        approvalsActivity.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
