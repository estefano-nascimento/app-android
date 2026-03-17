package br.com.xpinc.riskgenius.core.initializer;

import android.app.Activity;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData;
import br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule;
import br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule;
import br.com.xpinc.riskgenius.config.di.RiskGeniusClientSuitabilityInfoModule;
import br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import br.com.xpinc.riskgenius.simulate.di.RiskGeniusPortfolioCacheModule;
import br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule;
import br.com.xpinc.riskgenius.simulate.di.SimulateBottomSheetAnalyticsModule;
import br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0014"}, d2 = {"Lbr/com/xpinc/riskgenius/core/initializer/RiskGeniusBottomSimulatorInitializer;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "Landroid/app/Activity;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Landroid/app/Activity;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "ColorUtils", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroid/app/Activity;", "FlutterError", "", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "()[Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusBottomSimulatorInitializer implements RiskGeniusModulesInitializer {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;
    private final SuitabilityData ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Activity FlutterError;

    public RiskGeniusBottomSimulatorInitializer(SuitabilityData suitabilityData, FirebaseRemoteConfig firebaseRemoteConfig, Activity activity) {
        Intrinsics.checkNotNullParameter(suitabilityData, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(activity, "");
        this.ColorUtilsCompanion = suitabilityData;
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
        this.FlutterError = activity;
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer
    public final RiskGeniusModuleProvider[] ColorUtilsCompanion() {
        int i = 2 % 2;
        RiskGeniusModuleProvider[] riskGeniusModuleProviderArr = {new RiskGeniusClientSuitabilityInfoModule(this.ColorUtilsCompanion), new RiskGeniusPortfolioCacheModule(), new GeniusOfflineModule(this.IsEnabledMessageCompanion), new RiskGeniusSimulateModule(), new SimulateBottomSheetAnalyticsModule(this.FlutterError), new RiskGeniusSummaryModule(), new RiskGeniusAuthorizeFallbackModule(), new RiskGeniusAuthorizeModule()};
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusModuleProviderArr;
    }
}
