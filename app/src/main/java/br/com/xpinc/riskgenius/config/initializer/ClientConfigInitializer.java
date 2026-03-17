package br.com.xpinc.riskgenius.config.initializer;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.config.di.RiskGeniusAnalyticsModule;
import br.com.xpinc.riskgenius.config.di.RiskGeniusCacheModule;
import br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule;
import br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexModule;
import br.com.xpinc.riskgenius.config.di.RiskGeniusResourcesModule;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013"}, d2 = {"Lbr/com/xpinc/riskgenius/config/initializer/ClientConfigInitializer;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p2", "<init>", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtils", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "()[Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClientConfigInitializer implements RiskGeniusModulesInitializer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XpRiskGeniusConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    public ClientConfigInitializer(XpRiskGeniusConfig xpRiskGeniusConfig, IReporter iReporter, IAnalytics iAnalytics) {
        Intrinsics.checkNotNullParameter(xpRiskGeniusConfig, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessageCompanion = xpRiskGeniusConfig;
        this.FlutterError = iReporter;
        this.ColorUtilsCompanion = iAnalytics;
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer
    public final RiskGeniusModuleProvider[] ColorUtilsCompanion() {
        int i = 2 % 2;
        RiskGeniusModuleProvider[] riskGeniusModuleProviderArr = {new RiskGeniusNetworkModule(this.IsEnabledMessageCompanion), new RiskGeniusResourcesModule(), new RiskGeniusReactivexModule(), new RiskGeniusCacheModule(), new RiskGeniusAnalyticsModule(this.ColorUtilsCompanion, this.FlutterError)};
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return riskGeniusModuleProviderArr;
        }
        throw null;
    }
}
