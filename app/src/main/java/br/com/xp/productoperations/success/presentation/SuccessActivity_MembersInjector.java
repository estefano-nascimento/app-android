package br.com.xp.productoperations.success.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.productoperations.success.data.SuccessOrderAnalytics;
import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import br.com.xp.productoperations.success.domain.SuccessNavigation;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessActivity_MembersInjector implements MembersInjector<SuccessActivity> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<SuccessOrderAnalytics> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<ICache> IsEnabledMessage;
    private final Provider<SuccessNavigation> IsEnabledMessageCompanion;
    private final Provider<SuccessFlowContract.IPresenter> ToggleMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((SuccessActivity) obj);
        if (i3 != 0) {
            throw null;
        }
    }

    private void ColorUtils(SuccessActivity successActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(successActivity, this.ColorUtils.get());
        BaseActivity_MembersInjector.injectAdobe(successActivity, this.FlutterError.get());
        IsEnabledMessage(successActivity, this.ToggleMessageCompanion.get());
        FlutterError(successActivity, this.ColorUtilsCompanion.get());
        ColorUtilsCompanion(successActivity, this.IsEnabledMessageCompanion.get());
        ColorUtils(successActivity, this.IsEnabledMessage.get());
        int i4 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(SuccessActivity successActivity, SuccessFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        successActivity.presenter = iPresenter;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(SuccessActivity successActivity, SuccessOrderAnalytics successOrderAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        successActivity.analytics = successOrderAnalytics;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    public static void ColorUtilsCompanion(SuccessActivity successActivity, SuccessNavigation successNavigation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        successActivity.navigator = successNavigation;
        if (i3 != 0) {
            throw null;
        }
    }

    public static void ColorUtils(SuccessActivity successActivity, ICache iCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        successActivity.cache = iCache;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
