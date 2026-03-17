package br.com.xp.productoperations.redemption.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowNavigation;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RedemptionFlowActivity_MembersInjector implements MembersInjector<RedemptionFlowActivity> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<IBankSelectorAnalytics> ColorUtils;
    private final Provider<RedemptionFlowAnalytics> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;
    private final Provider<RedemptionFlowContract.IPresenter> ToggleMessageCompanion;
    private final Provider<RedemptionFlowNavigation> WakelockPlusApiCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((RedemptionFlowActivity) obj);
        if (i3 == 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(RedemptionFlowActivity redemptionFlowActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(redemptionFlowActivity, this.IsEnabledMessageCompanion.get());
        BaseActivity_MembersInjector.injectAdobe(redemptionFlowActivity, this.FlutterError.get());
        ColorUtilsCompanion(redemptionFlowActivity, this.ToggleMessageCompanion.get());
        ColorUtils(redemptionFlowActivity, this.ColorUtilsCompanion.get());
        IsEnabledMessage(redemptionFlowActivity, this.ColorUtils.get());
        ColorUtils(redemptionFlowActivity, this.WakelockPlusApiCompanion.get());
        FlutterError(redemptionFlowActivity, this.IsEnabledMessage.get());
        int i4 = Messages_gKt + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(RedemptionFlowActivity redemptionFlowActivity, RedemptionFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        redemptionFlowActivity.presenter = iPresenter;
        int i4 = Messages_gKt + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void ColorUtils(RedemptionFlowActivity redemptionFlowActivity, RedemptionFlowAnalytics redemptionFlowAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        redemptionFlowActivity.analytics = redemptionFlowAnalytics;
        int i4 = ToggleMessage + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }

    public static void IsEnabledMessage(RedemptionFlowActivity redemptionFlowActivity, IBankSelectorAnalytics iBankSelectorAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        redemptionFlowActivity.bankAnalytics = iBankSelectorAnalytics;
        int i4 = Messages_gKt + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(RedemptionFlowActivity redemptionFlowActivity, RedemptionFlowNavigation redemptionFlowNavigation) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        redemptionFlowActivity.navigator = redemptionFlowNavigation;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void FlutterError(RedemptionFlowActivity redemptionFlowActivity, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        redemptionFlowActivity.geniusSdk = xpRiskGeniusSdk;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
