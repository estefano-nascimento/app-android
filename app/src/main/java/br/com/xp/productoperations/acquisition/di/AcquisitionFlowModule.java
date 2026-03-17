package br.com.xp.productoperations.acquisition.di;

import android.content.Context;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowRepository;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache;
import br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCacheImpl;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowInteractor;
import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowActivity;
import br.com.xp.productoperations.acquisition.presentation.AcquisitionFlowPresenter;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.initializer.RiskGeniusBottomSimulatorInitializer;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.google.crypto.tink.jwt.JwtHmacParameters;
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
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u0007\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/productoperations/acquisition/di/AcquisitionFlowModule;", "", "<init>", "()V", "Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowPresenter;", "p0", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "IsEnabledMessage", "(Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowPresenter;)Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IPresenter;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowInteractor;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "(Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowInteractor;)Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IInteractor;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "(Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl;)Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "FlutterError", "(Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;)Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionFlowModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i4) | i6);
        int i8 = (~((~i6) | (~i3))) | i7;
        int i9 = i6 | i3;
        int i10 = i6 + i3 + i + ((-39394691) * i5) + ((-2104995841) * i2);
        int i11 = i10 * i10;
        int i12 = (i6 * (-1880913482)) + 198443008 + ((-1880913482) * i3) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i) + ((-1529085952) * i5) + ((-319553536) * i2) + ((-289079296) * i11);
        int i13 = ((i6 * 1773844906) - 1404835566) + (i3 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i * 1773845519) + (i5 * 1055723859) + (i2 * 1996616689) + (i11 * (-1450508288));
        return i12 + ((i13 * i13) * (-778371072)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Binds
    public abstract AcquisitionFlowContract.IView FlutterError(AcquisitionFlowActivity p0);

    @Binds
    public abstract AcquisitionFlowValidationCache IsEnabledMessage(AcquisitionFlowValidationCacheImpl p0);

    @Binds
    public abstract AcquisitionFlowContract.IInteractor IsEnabledMessage(AcquisitionFlowInteractor p0);

    @Binds
    public abstract AcquisitionFlowContract.IPresenter IsEnabledMessage(AcquisitionFlowPresenter p0);

    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u000e\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0017\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u0017\u0010\u001dJ!\u0010\u000e\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001c2\b\b\u0001\u0010\n\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u000e\u0010\u001fJ\u0017\u0010\u0012\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u0012\u0010!J\u0017\u0010\u000e\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u000e\u0010#J\u0017\u0010\u0007\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u0007\u0010%"}, d2 = {"Lbr/com/xp/productoperations/acquisition/di/AcquisitionFlowModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/data/service/AcquisitionFlowService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/productoperations/acquisition/domain/AcquisitionFlowContract$IRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Ljava/lang/String;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Z", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;", "p3", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/presentation/AcquisitionFlowActivity;)Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "(Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;)Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/availability/IsRiskGeniusEnabledUseCase;", "Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/authorize/domain/AuthorizeUseCase;", "Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
            int i7 = ~i5;
            int i8 = ~(i7 | i4);
            int i9 = ~i3;
            int i10 = ~i4;
            int i11 = i8 | (~(i9 | i10 | i5));
            int i12 = (~(i4 | i9 | i5)) | (~(i10 | i7));
            int i13 = ~(i7 | i9);
            int i14 = i3 + i5 + i + (563899752 * i6) + (667302295 * i2);
            int i15 = i14 * i14;
            int i16 = ((i3 * 1426164010) - 416808960) + (1426164010 * i5) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i) + ((-1270874112) * i6) + (1914175488 * i2) + ((-1995833344) * i15);
            int i17 = (i3 * (-901935710)) + 144807674 + (i5 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i * (-901935539)) + (i6 * 42244168) + (i2 * (-913566613)) + (i15 * (-1006501888));
            return i16 + ((i17 * i17) * (-1006239744)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
        }

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AcquisitionFlowService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(AcquisitionFlowService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(AcquisitionFlowService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            AcquisitionFlowService acquisitionFlowService = (AcquisitionFlowService) objIsEnabledMessage2;
            int i3 = ColorUtils + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 42 / 0;
            }
            return acquisitionFlowService;
        }

        @Provides
        @JvmStatic
        public final AcquisitionFlowContract.IRepository ColorUtils(AcquisitionFlowService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            AcquisitionFlowRepository acquisitionFlowRepository = new AcquisitionFlowRepository(p0);
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return acquisitionFlowRepository;
        }

        @Provides
        @JvmStatic
        public final SuitabilityType FlutterError(CustomerCache p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                SuitabilityType suitabilityTypeIsEnabledMessage = p0.IsEnabledMessage();
                int i3 = 3 / 0;
                if (suitabilityTypeIsEnabledMessage != null) {
                    return suitabilityTypeIsEnabledMessage;
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                SuitabilityType suitabilityTypeIsEnabledMessage2 = p0.IsEnabledMessage();
                if (suitabilityTypeIsEnabledMessage2 != null) {
                    return suitabilityTypeIsEnabledMessage2;
                }
            }
            int i4 = FlutterError + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            SuitabilityType suitabilityType = SuitabilityType.NOT_MAPPED;
            int i6 = FlutterError + 83;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return suitabilityType;
        }

        @Provides
        @JvmStatic
        public final String ColorUtils(CustomerCache p0) {
            String str = "";
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strToggleMessage = p0.ToggleMessage();
            if (strToggleMessage == null) {
                int i2 = ColorUtils + 99;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 / 2;
                }
            } else {
                str = strToggleMessage;
            }
            int i4 = ColorUtils + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
            CustomerCache customerCache = (CustomerCache) objArr[1];
            int i = 2 % 2;
            int i2 = ColorUtils + 93;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(customerCache, "");
                return Boolean.valueOf(customerCache.WakelockPlusApi());
            }
            Intrinsics.checkNotNullParameter(customerCache, "");
            customerCache.WakelockPlusApi();
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer")
        @ActivityScope
        public final RiskGeniusModulesInitializer ColorUtilsCompanion(FirebaseRemoteConfig p0, SuitabilityType p1, String p2, AcquisitionFlowActivity p3) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            RiskGeniusBottomSimulatorInitializer riskGeniusBottomSimulatorInitializer = new RiskGeniusBottomSimulatorInitializer(new SuitabilityData(p1, p2), p0, p3);
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return riskGeniusBottomSimulatorInitializer;
            }
            throw null;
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
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return xpRiskGeniusSdk;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            XpRiskGeniusSdk xpRiskGeniusSdk = (XpRiskGeniusSdk) objArr[1];
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(xpRiskGeniusSdk, "");
                QualifiersKt.WakelockPlusApi();
                Scope scope = xpRiskGeniusSdk.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
                throw null;
            }
            Intrinsics.checkNotNullParameter(xpRiskGeniusSdk, "");
            StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
            Scope scope2 = xpRiskGeniusSdk.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
            if (scope2 == null) {
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            int i3 = FlutterError + 97;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return (IsRiskGeniusEnabledUseCase) ((Scope) scope2.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(IsRiskGeniusEnabledUseCase.class), null, null);
            }
            int i4 = 8 / 0;
            return (IsRiskGeniusEnabledUseCase) ((Scope) scope2.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(IsRiskGeniusEnabledUseCase.class), null, null);
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final AuthorizeUseCase ColorUtils(XpRiskGeniusSdk p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
            Scope scope = p0.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
            if (scope == null) {
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AuthorizeUseCase authorizeUseCase = (AuthorizeUseCase) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeUseCase.class), null, null);
            int i4 = FlutterError + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return authorizeUseCase;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        
            if (r6 != null) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
        
            if (r6 != null) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        
            r2 = br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.FlutterError;
            r3 = r2 + 103;
            br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.ColorUtils = r3 % 128;
            r3 = r3 % 2;
            r2 = r2 + 121;
            br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.ColorUtils = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
        
            return (br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate) ((org.koin.core.scope.Scope) r6.ColorUtils(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(org.koin.core.scope.Scope.class), r1, null)).ColorUtils(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate.class), null, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
        
            throw new java.lang.IllegalStateException("No root scoped initialized".toString());
         */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        @br.com.xpinc.mobile.commons.di.ActivityScope
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate IsEnabledMessageCompanion(br.com.xpinc.riskgenius.config.XpRiskGeniusSdk r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.FlutterError
                int r1 = r1 + 67
                int r2 = r1 % 128
                br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L2a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                org.koin.core.KoinComponent r6 = (org.koin.core.KoinComponent) r6
                org.koin.core.qualifier.StringQualifier r1 = br.com.xpinc.riskgenius.library.di.QualifiersKt.WakelockPlusApi()
                org.koin.core.qualifier.Qualifier r1 = (org.koin.core.qualifier.Qualifier) r1
                org.koin.core.Koin r6 = r6.FlutterError()
                org.koin.core.registry.ScopeRegistry r6 = r6.IsEnabledMessage
                org.koin.core.scope.Scope r6 = r6.IsEnabledMessageCompanion
                r2 = 52
                int r2 = r2 / 0
                if (r6 == 0) goto L69
                goto L3f
            L2a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                org.koin.core.KoinComponent r6 = (org.koin.core.KoinComponent) r6
                org.koin.core.qualifier.StringQualifier r1 = br.com.xpinc.riskgenius.library.di.QualifiersKt.WakelockPlusApi()
                org.koin.core.qualifier.Qualifier r1 = (org.koin.core.qualifier.Qualifier) r1
                org.koin.core.Koin r6 = r6.FlutterError()
                org.koin.core.registry.ScopeRegistry r6 = r6.IsEnabledMessage
                org.koin.core.scope.Scope r6 = r6.IsEnabledMessageCompanion
                if (r6 == 0) goto L69
            L3f:
                int r2 = br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.FlutterError
                int r3 = r2 + 103
                int r4 = r3 % 128
                br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.ColorUtils = r4
                int r3 = r3 % r0
                int r2 = r2 + 121
                int r3 = r2 % 128
                br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.ColorUtils = r3
                int r2 = r2 % r0
                java.lang.Class<org.koin.core.scope.Scope> r0 = org.koin.core.scope.Scope.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                r2 = 0
                java.lang.Object r6 = r6.ColorUtils(r0, r1, r2)
                org.koin.core.scope.Scope r6 = (org.koin.core.scope.Scope) r6
                java.lang.Class<br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate> r0 = br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                java.lang.Object r6 = r6.ColorUtils(r0, r2, r2)
                br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate r6 = (br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate) r6
                return r6
            L69:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "No root scoped initialized"
                java.lang.String r0 = r0.toString()
                r6.<init>(r0)
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule.Companion.IsEnabledMessageCompanion(br.com.xpinc.riskgenius.config.XpRiskGeniusSdk):br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate");
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final IsRiskGeniusEnabledUseCase FlutterError(XpRiskGeniusSdk p0) {
            return (IsRiskGeniusEnabledUseCase) ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 355071817, new Object[]{this, p0}, BinarySearchSeeker.ColorUtils(), -355071816, BinarySearchSeeker.ColorUtils());
        }

        @Provides
        @JvmStatic
        public final boolean ColorUtilsCompanion(CustomerCache p0) {
            return ((Boolean) ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -465848780, new Object[]{this, p0}, BinarySearchSeeker.ColorUtils(), 465848780, BinarySearchSeeker.ColorUtils())).booleanValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CustomerCache customerCache = (CustomerCache) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ((Boolean) Companion.ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -465848780, new Object[]{INSTANCE, customerCache}, BinarySearchSeeker.ColorUtils(), 465848780, BinarySearchSeeker.ColorUtils())).booleanValue();
            throw null;
        }
        boolean zBooleanValue = ((Boolean) Companion.ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), -465848780, new Object[]{INSTANCE, customerCache}, BinarySearchSeeker.ColorUtils(), 465848780, BinarySearchSeeker.ColorUtils())).booleanValue();
        int i3 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return Boolean.valueOf(zBooleanValue);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XpRiskGeniusSdk xpRiskGeniusSdk = (XpRiskGeniusSdk) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase = (IsRiskGeniusEnabledUseCase) Companion.ColorUtils(BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), 355071817, new Object[]{INSTANCE, xpRiskGeniusSdk}, BinarySearchSeeker.ColorUtils(), -355071816, BinarySearchSeeker.ColorUtils());
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return isRiskGeniusEnabledUseCase;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final XpRiskGeniusSdk IsEnabledMessageCompanion(RiskGeniusModulesInitializer riskGeniusModulesInitializer, @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer") RiskGeniusModulesInitializer riskGeniusModulesInitializer2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils(riskGeniusModulesInitializer, riskGeniusModulesInitializer2);
        }
        companion.ColorUtils(riskGeniusModulesInitializer, riskGeniusModulesInitializer2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "RiskGeniusBottomSimulatorInitializer")
    @ActivityScope
    public static final RiskGeniusModulesInitializer ColorUtilsCompanion(FirebaseRemoteConfig firebaseRemoteConfig, SuitabilityType suitabilityType, String str, AcquisitionFlowActivity acquisitionFlowActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusModulesInitializer riskGeniusModulesInitializerColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(firebaseRemoteConfig, suitabilityType, str, acquisitionFlowActivity);
        int i4 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return riskGeniusModulesInitializerColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils(customerCache);
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(customerCache);
        int i3 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    public static final SuitabilityType IsEnabledMessage(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeFlutterError = INSTANCE.FlutterError(customerCache);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return suitabilityTypeFlutterError;
    }

    @Provides
    @JvmStatic
    public static final AcquisitionFlowService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowService acquisitionFlowServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionFlowServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final DoRiskGeniusSimulate FlutterError(XpRiskGeniusSdk xpRiskGeniusSdk) {
        DoRiskGeniusSimulate doRiskGeniusSimulateIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            doRiskGeniusSimulateIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(xpRiskGeniusSdk);
            int i3 = 94 / 0;
        } else {
            doRiskGeniusSimulateIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(xpRiskGeniusSdk);
        }
        int i4 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return doRiskGeniusSimulateIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final AcquisitionFlowContract.IRepository FlutterError(AcquisitionFlowService acquisitionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IRepository iRepositoryColorUtils = INSTANCE.ColorUtils(acquisitionFlowService, context, moshi);
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepositoryColorUtils;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final IsRiskGeniusEnabledUseCase ColorUtilsCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        Object[] objArr = {xpRiskGeniusSdk};
        return (IsRiskGeniusEnabledUseCase) ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1490908447, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), objArr, -1490908447);
    }

    @Provides
    @JvmStatic
    public static final boolean ColorUtilsCompanion(CustomerCache customerCache) {
        Object[] objArr = {customerCache};
        return ((Boolean) ColorUtilsCompanion(JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), 1429571453, JwtHmacParameters.Builder.ColorUtils(), JwtHmacParameters.Builder.ColorUtils(), objArr, -1429571452)).booleanValue();
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final AuthorizeUseCase ColorUtils(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeUseCase authorizeUseCaseColorUtils = INSTANCE.ColorUtils(xpRiskGeniusSdk);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return authorizeUseCaseColorUtils;
        }
        throw null;
    }

    static {
        int i = FlutterError + 35;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
