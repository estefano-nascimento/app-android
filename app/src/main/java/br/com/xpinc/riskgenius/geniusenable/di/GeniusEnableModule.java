package br.com.xpinc.riskgenius.geniusenable.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepository;
import br.com.xpinc.riskgenius.geniusenable.data.RiskGeniusEnabledRepositoryImpl;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.CustomerRiskGeniusDataSource;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.LocalCustomerRiskGeniusDataSource;
import br.com.xpinc.riskgenius.geniusenable.data.datasource.RemoteCustomerRiskGeniusDataSource;
import br.com.xpinc.riskgenius.geniusenable.data.service.GeniusValidationService;
import br.com.xpinc.riskgenius.geniusenable.domain.RiskGeniusEnabledUseCase;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\t\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u000f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/di/GeniusEnableModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;", "", "p2", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;)Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/riskgenius/geniusenable/domain/RiskGeniusEnabledUseCase;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/geniusenable/data/RiskGeniusEnabledRepository;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)Lbr/com/xpinc/riskgenius/geniusenable/domain/RiskGeniusEnabledUseCase;", "Lretrofit2/Retrofit;", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/riskgenius/geniusenable/data/service/GeniusValidationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class GeniusEnableModule {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Provides
    public final CustomerRiskGeniusDataSource FlutterError(ICache p0, CustomerCache p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        LocalCustomerRiskGeniusDataSource localCustomerRiskGeniusDataSource = new LocalCustomerRiskGeniusDataSource(p0, p1);
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return localCustomerRiskGeniusDataSource;
    }

    @Provides
    public final CustomerRiskGeniusDataSource IsEnabledMessage(RemoteConfig p0, GeniusValidationService p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        RemoteCustomerRiskGeniusDataSource remoteCustomerRiskGeniusDataSource = new RemoteCustomerRiskGeniusDataSource(p0, p1, p2);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return remoteCustomerRiskGeniusDataSource;
    }

    @Provides
    public final RiskGeniusEnabledRepository FlutterError(RemoteConfig p0, CustomerRiskGeniusDataSource p1, CustomerRiskGeniusDataSource p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        RiskGeniusEnabledRepositoryImpl riskGeniusEnabledRepositoryImpl = new RiskGeniusEnabledRepositoryImpl(p0, p1, p2);
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusEnabledRepositoryImpl;
    }

    @Provides
    @Singleton
    public final RiskGeniusEnabledUseCase ColorUtilsCompanion(RiskGeniusEnabledRepository p0, IReporter p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCase = new RiskGeniusEnabledUseCase(p0, p1);
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusEnabledUseCase;
    }

    @Provides
    public final GeniusValidationService IsEnabledMessage(Retrofit p0) {
        GeniusValidationService geniusValidationService;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(GeniusValidationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            geniusValidationService = (GeniusValidationService) objIsEnabledMessage;
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(GeniusValidationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            geniusValidationService = (GeniusValidationService) objIsEnabledMessage2;
        }
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return geniusValidationService;
    }
}
