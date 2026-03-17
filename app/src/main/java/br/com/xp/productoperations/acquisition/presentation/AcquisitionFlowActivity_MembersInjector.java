package br.com.xp.productoperations.acquisition.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowAnalytics;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowNavigation;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowActivity_MembersInjector implements MembersInjector<AcquisitionFlowActivity> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<XpRiskGeniusSdk> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<AcquisitionFlowAnalytics> IsEnabledMessageCompanion;
    private final Provider<AcquisitionFlowNavigation> Messages_gKt;
    private final Provider<AcquisitionFlowContract.IPresenter> WakelockPlusApi;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((AcquisitionFlowActivity) obj);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        int i5 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void ColorUtils(AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(acquisitionFlowActivity, this.ColorUtils.get());
        BaseActivity_MembersInjector.injectAdobe(acquisitionFlowActivity, this.FlutterError.get());
        IsEnabledMessage(acquisitionFlowActivity, this.IsEnabledMessageCompanion.get());
        ColorUtils(acquisitionFlowActivity, this.WakelockPlusApi.get());
        FlutterError(acquisitionFlowActivity, this.Messages_gKt.get());
        FlutterError(acquisitionFlowActivity, this.ColorUtilsCompanion.get());
        FlutterError(acquisitionFlowActivity, this.IsEnabledMessage.get());
        int i4 = WakelockPlusApiCompanion + 7;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(AcquisitionFlowActivity acquisitionFlowActivity, AcquisitionFlowAnalytics acquisitionFlowAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.analytics = acquisitionFlowAnalytics;
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtils(AcquisitionFlowActivity acquisitionFlowActivity, AcquisitionFlowContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.presenter = iPresenter;
        int i4 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void FlutterError(AcquisitionFlowActivity acquisitionFlowActivity, AcquisitionFlowNavigation acquisitionFlowNavigation) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.navigator = acquisitionFlowNavigation;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
    }

    public static void FlutterError(AcquisitionFlowActivity acquisitionFlowActivity, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.geniusSdk = xpRiskGeniusSdk;
        if (i3 == 0) {
            throw null;
        }
    }

    public static void FlutterError(AcquisitionFlowActivity acquisitionFlowActivity, XpIncBrandsRepository xpIncBrandsRepository) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        acquisitionFlowActivity.brandsRepository = xpIncBrandsRepository;
        if (i3 != 0) {
            throw null;
        }
    }
}
