package br.com.xp.productoperations.redemption.presentation;

import android.content.Context;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCacheImpl;
import br.com.xp.productoperations.flow.bankSelector.domain.BankSelectorAnalytics;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.redemption.data.RedemptionFlowRepository;
import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowInteractor;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.initializer.RiskGeniusBottomSimulatorInitializer;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowPresenter;", "p0", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowPresenter;)Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IPresenter;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowInteractor;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "ColorUtils", "(Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowInteractor;)Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IInteractor;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "ColorUtilsCompanion", "(Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl;)Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "FlutterError", "(Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;)Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RedemptionFlowModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ActivityScope
    public abstract RedemptionFlowContract.IInteractor ColorUtils(RedemptionFlowInteractor p0);

    @Binds
    public abstract AcquisitionFlowValidationCache ColorUtilsCompanion(AcquisitionFlowValidationCacheImpl p0);

    @Binds
    @ActivityScope
    public abstract RedemptionFlowContract.IView FlutterError(RedemptionFlowActivity p0);

    @Binds
    @ActivityScope
    public abstract RedemptionFlowContract.IPresenter IsEnabledMessage(RedemptionFlowPresenter p0);

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0012\u0010\u0016J\u0017\u0010\u000e\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u000e\u0010\u0018J/\u0010\u0012\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u0012\u0010\u001dJ!\u0010\u0012\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001c2\b\b\u0001\u0010\n\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u0012\u0010\u001f"}, d2 = {"Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/redemption/data/service/RedemptionFlowService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/productoperations/redemption/domain/RedemptionFlowContract$IRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "Lbr/com/xp/productoperations/flow/bankSelector/domain/BankSelectorAnalytics;", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "(Lbr/com/xp/productoperations/flow/bankSelector/domain/BankSelectorAnalytics;)Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Ljava/lang/String;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;", "p3", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;Ljava/lang/String;Lbr/com/xp/productoperations/redemption/presentation/RedemptionFlowActivity;)Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "(Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;)Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final RedemptionFlowService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(RedemptionFlowService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(RedemptionFlowService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            RedemptionFlowService redemptionFlowService = (RedemptionFlowService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return redemptionFlowService;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final RedemptionFlowContract.IRepository IsEnabledMessageCompanion(RedemptionFlowService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            RedemptionFlowRepository redemptionFlowRepository = new RedemptionFlowRepository(p0);
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return redemptionFlowRepository;
        }

        @Provides
        @JvmStatic
        public final SuitabilityType ColorUtils(CustomerCache p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SuitabilityType suitabilityTypeIsEnabledMessage = p0.IsEnabledMessage();
            if (suitabilityTypeIsEnabledMessage == null) {
                int i4 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    SuitabilityType suitabilityType = SuitabilityType.NOT_MAPPED;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                suitabilityTypeIsEnabledMessage = SuitabilityType.NOT_MAPPED;
            }
            int i5 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return suitabilityTypeIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        public final IBankSelectorAnalytics ColorUtils(BankSelectorAnalytics p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            BankSelectorAnalytics bankSelectorAnalytics = p0;
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 6 / 0;
            }
            return bankSelectorAnalytics;
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(CustomerCache p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strToggleMessage = p0.ToggleMessage();
            if (strToggleMessage != null) {
                return strToggleMessage;
            }
            int i4 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return "";
            }
            int i5 = 2 / 3;
            return "";
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer")
        @ActivityScope
        public final RiskGeniusModulesInitializer ColorUtils(FirebaseRemoteConfig p0, SuitabilityType p1, String p2, RedemptionFlowActivity p3) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            RiskGeniusBottomSimulatorInitializer riskGeniusBottomSimulatorInitializer = new RiskGeniusBottomSimulatorInitializer(new SuitabilityData(p1, p2), p0, p3);
            int i2 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return riskGeniusBottomSimulatorInitializer;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final XpRiskGeniusSdk ColorUtils(RiskGeniusModulesInitializer p0, @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer") RiskGeniusModulesInitializer p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            XpRiskGeniusSdk xpRiskGeniusSdk = new XpRiskGeniusSdk();
            XpRiskGeniusSdk.IsEnabledMessage();
            XpRiskGeniusSdk.ColorUtilsCompanion(p0, p1);
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return xpRiskGeniusSdk;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final XpRiskGeniusSdk IsEnabledMessage(RiskGeniusModulesInitializer riskGeniusModulesInitializer, @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer") RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkColorUtils = INSTANCE.ColorUtils(riskGeniusModulesInitializer, riskGeniusModulesInitializer2);
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return xpRiskGeniusSdkColorUtils;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer")
    @ActivityScope
    public static final RiskGeniusModulesInitializer IsEnabledMessage(FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, RedemptionFlowActivity redemptionFlowActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerColorUtils = INSTANCE.ColorUtils(firebaseRemoteConfig, suitabilityType, str, redemptionFlowActivity);
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return riskGeniusModulesInitializerColorUtils;
    }

    @Provides
    @JvmStatic
    public static final IBankSelectorAnalytics ColorUtils(BankSelectorAnalytics bankSelectorAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.ColorUtils(bankSelectorAnalytics);
        }
        companion.ColorUtils(bankSelectorAnalytics);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion(customerCache);
        }
        companion.IsEnabledMessageCompanion(customerCache);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final SuitabilityType IsEnabledMessageCompanion(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeColorUtils = INSTANCE.ColorUtils(customerCache);
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return suitabilityTypeColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final RedemptionFlowService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.FlutterError(retrofit);
            obj.hashCode();
            throw null;
        }
        RedemptionFlowService redemptionFlowServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i3 = ColorUtils + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return redemptionFlowServiceFlutterError;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final RedemptionFlowContract.IRepository IsEnabledMessage(RedemptionFlowService redemptionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IRepository iRepositoryIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(redemptionFlowService, context, moshi);
        int i4 = ColorUtils + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepositoryIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 79;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
