package br.com.xpinc.riskgenius.simulate.di;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.GeniusStateCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepository;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.SimulateRepository;
import br.com.xpinc.riskgenius.simulate.domain.DoRiskGeniusSimulate;
import br.com.xpinc.riskgenius.simulate.domain.ISimulateAnalytics;
import br.com.xpinc.riskgenius.simulate.domain.ISimulateInteractor;
import br.com.xpinc.riskgenius.simulate.domain.SimulateDispatcher;
import br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor;
import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import br.com.xpinc.riskgenius.simulate.mock.SimulateDecoration;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel;
import br.com.xpinc.riskgenius.simulate.service.SimulateApi;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.internal.ws.WebSocketReader;
import org.koin.androidx.viewmodel.dsl.ModuleExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Definitions;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;
import org.koin.dsl.ScopeDSL;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0005\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/di/RiskGeniusSimulateModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusSimulateModule implements RiskGeniusModuleProvider {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda8
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Module moduleIsEnabledMessage = RiskGeniusSimulateModule.IsEnabledMessage();
            int i4 = FlutterError + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 61 / 0;
            }
            return moduleIsEnabledMessage;
        }
    });

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i2) | i3);
        int i8 = ~((~i5) | i3);
        int i9 = i7 | i8;
        int i10 = i8 | (~((~i3) | i2)) | i7;
        int i11 = i3 + i2 + i + ((-1814252664) * i6) + (2073254503 * i4);
        int i12 = i11 * i11;
        int i13 = ((-223937157) * i3) + 1943797760 + (1745420935 * i2) + (i9 * 1162804602) + (1162804602 * i7) + ((-1162804602) * i10) + ((-1386741760) * i) + ((-1631584256) * i6) + ((-1368915968) * i4) + ((-1053032448) * i12);
        int i14 = (i3 * (-1919122223)) + 1408767311 + (i2 * (-1919121035)) + (i9 * (-594)) + (i7 * (-594)) + (i10 * 594) + (i * (-1919121629)) + (i6 * (-390511720)) + (i4 * 1804971285) + (i12 * 255066112);
        int i15 = i13 + (i14 * i14 * 379846656);
        return i15 != 1 ? i15 != 2 ? FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RiskGeniusSimulateModule riskGeniusSimulateModule = (RiskGeniusSimulateModule) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (Module) riskGeniusSimulateModule.ColorUtilsCompanion.getValue();
        }
        throw null;
    }

    private static final Module ColorUtils() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                ColorUtils = i3 % 128;
                Module module = (Module) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 != 0) {
                    objArr[0] = module;
                    int iIsEnabledMessageCompanion = DeferredScalarSubscriber.IsEnabledMessageCompanion();
                    return (Unit) RiskGeniusSimulateModule.IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), -659426077, 659426077, objArr, DeferredScalarSubscriber.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, DeferredScalarSubscriber.IsEnabledMessageCompanion());
                }
                objArr[0] = module;
                int iIsEnabledMessageCompanion2 = DeferredScalarSubscriber.IsEnabledMessageCompanion();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static final PublishSubject Messages_gKt(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            SimulateDispatcher simulateDispatcher = SimulateDispatcher.INSTANCE;
            SimulateDispatcher.ColorUtils();
            throw null;
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SimulateDispatcher simulateDispatcher2 = SimulateDispatcher.INSTANCE;
        PublishSubject<RequestSimulate> publishSubjectColorUtils = SimulateDispatcher.ColorUtils();
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectColorUtils;
    }

    private static final Observable ToggleMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            SimulateDispatcher simulateDispatcher = SimulateDispatcher.INSTANCE;
            SimulateDispatcher.ColorUtils();
            throw null;
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SimulateDispatcher simulateDispatcher2 = SimulateDispatcher.INSTANCE;
        PublishSubject<RequestSimulate> publishSubjectColorUtils = SimulateDispatcher.ColorUtils();
        int i3 = IsEnabledMessage + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectColorUtils;
    }

    private static final SimulateApi WakelockPlusApi(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Object obj = null;
        SimulateApi simulateApi = (SimulateApi) ((Retrofit) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifiersKt.Messages_gKt(), null)).IsEnabledMessage(SimulateApi.class);
        int i4 = IsEnabledMessage + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateApi;
        }
        obj.hashCode();
        throw null;
    }

    private static final ISimulateRepository WakelockPlusApiCompanioncodec2(Scope scope, DefinitionParameters definitionParameters) {
        SimulateRepository simulateRepository;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        XpRiskGeniusEnvironment xpRiskGeniusEnvironment = (XpRiskGeniusEnvironment) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(XpRiskGeniusEnvironment.class), QualifiersKt.ToggleMessage(), null);
        SimulateApi simulateApi = (SimulateApi) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateApi.class), null, null);
        if (xpRiskGeniusEnvironment instanceof XpRiskGeniusEnvironment.Mock) {
            simulateRepository = new SimulateDecoration();
        } else {
            simulateRepository = new SimulateRepository(simulateApi);
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return simulateRepository;
    }

    private static final ISimulateInteractor WakelockPlusApiCodec(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SimulateInteractor simulateInteractor = new SimulateInteractor((ISimulateRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(ISimulateRepository.class), null, null), (GeniusOfflineContentRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(GeniusOfflineContentRepository.class), null, null), (RiskGeniusRemoteConfigRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigRepository.class), null, null), (SuitabilityType) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(SuitabilityType.class), QualifiersKt.ArtificialStackFrames(), null), (SimulateRiskCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, null), (GeniusStateCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(GeniusStateCache.class), null, null), (Scheduler) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), QualifiersKt.ColorUtilsCompanion(), null), (AuthorizeRequestCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeRequestCache.class), null, null), (IReporter) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(IReporter.class), QualifiersKt.FlutterError(), null), (OfflineAuthorizeCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(OfflineAuthorizeCache.class), null, null));
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return simulateInteractor;
    }

    private static final DoRiskGeniusSimulate WakelockPlusApiCompanionExternalSyntheticLambda1(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        DoRiskGeniusSimulate doRiskGeniusSimulate = new DoRiskGeniusSimulate((PublishSubject) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(PublishSubject.class), RiskGeniusSimulateModuleKt.ColorUtils(), null), (String) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(String.class), QualifiersKt.WakelockPlusApiCompanionExternalSyntheticLambda1(), null));
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return doRiskGeniusSimulate;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Scheduler scheduler = (Scheduler) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), QualifiersKt.ColorUtilsCompanion(), null);
        Scope scope2 = (Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null);
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        PortfolioRiskViewModel portfolioRiskViewModel = new PortfolioRiskViewModel(scheduler, (Scheduler) scope2.ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1484898946, 1484898947, iColorUtils2), null), (ISimulateInteractor) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(ISimulateInteractor.class), null, null), (ISimulateAnalytics) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(ISimulateAnalytics.class), null, null), (Observable) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Observable.class), RiskGeniusSimulateModuleKt.ColorUtilsCompanion(), null));
        int i2 = IsEnabledMessage + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
        return portfolioRiskViewModel;
    }

    private static final Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierColorUtils = RiskGeniusSimulateModuleKt.ColorUtils();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 17;
                ColorUtils = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 != 0) {
                    return RiskGeniusSimulateModule.ToggleMessageCompanion(scope, definitionParameters);
                }
                RiskGeniusSimulateModule.ToggleMessageCompanion(scope, definitionParameters);
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(PublishSubject.class), stringQualifierColorUtils, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        StringQualifier stringQualifierColorUtilsCompanion = RiskGeniusSimulateModuleKt.ColorUtilsCompanion();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                FlutterError = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    return RiskGeniusSimulateModule.ColorUtilsCompanion(scope, definitionParameters);
                }
                RiskGeniusSimulateModule.ColorUtilsCompanion(scope, definitionParameters);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(Observable.class), stringQualifierColorUtilsCompanion, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SimulateApi simulateApiFlutterError = RiskGeniusSimulateModule.FlutterError((Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessageCompanion + 81;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return simulateApiFlutterError;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = scopeDSL.IsEnabledMessage;
        Options options3 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition4, new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(SimulateApi.class), null, function23, Kind.Single, CollectionsKt.emptyList(), options3, null, null, 384, null));
        Function2 function24 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                FlutterError = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    RiskGeniusSimulateModule.WakelockPlusApiCompanion(scope, definitionParameters);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                ISimulateRepository iSimulateRepositoryWakelockPlusApiCompanion = RiskGeniusSimulateModule.WakelockPlusApiCompanion(scope, definitionParameters);
                int i4 = IsEnabledMessage + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 82 / 0;
                }
                return iSimulateRepositoryWakelockPlusApiCompanion;
            }
        };
        Definitions definitions4 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition5 = scopeDSL.IsEnabledMessage;
        Options options4 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition5, new BeanDefinition(scopeDefinition5, Reflection.getOrCreateKotlinClass(ISimulateRepository.class), null, function24, Kind.Single, CollectionsKt.emptyList(), options4, null, null, 384, null));
        Function2 function25 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                FlutterError = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    return RiskGeniusSimulateModule.ColorUtils(scope, definitionParameters);
                }
                RiskGeniusSimulateModule.ColorUtils(scope, definitionParameters);
                throw null;
            }
        };
        Definitions definitions5 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition6 = scopeDSL.IsEnabledMessage;
        Options options5 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition6, new BeanDefinition(scopeDefinition6, Reflection.getOrCreateKotlinClass(ISimulateInteractor.class), null, function25, Kind.Single, CollectionsKt.emptyList(), options5, null, null, 384, null));
        Function2 function26 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtils = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    return RiskGeniusSimulateModule.IsEnabledMessage(scope, definitionParameters);
                }
                RiskGeniusSimulateModule.IsEnabledMessage(scope, definitionParameters);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions6 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition7 = scopeDSL.IsEnabledMessage;
        Options options6 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition7, new BeanDefinition(scopeDefinition7, Reflection.getOrCreateKotlinClass(DoRiskGeniusSimulate.class), null, function26, Kind.Single, CollectionsKt.emptyList(), options6, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Function2 function27 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusSimulateModule$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskViewModel portfolioRiskViewModelIsEnabledMessageCompanion = RiskGeniusSimulateModule.IsEnabledMessageCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return portfolioRiskViewModelIsEnabledMessageCompanion;
            }
        };
        Definitions definitions7 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition8 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        BeanDefinition beanDefinition = new BeanDefinition(scopeDefinition8, Reflection.getOrCreateKotlinClass(PortfolioRiskViewModel.class), null, function27, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null);
        ScopeDefinition.ColorUtils(scopeDefinition8, beanDefinition);
        ModuleExtKt.FlutterError(beanDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws DefinitionOverrideException {
        Module module = (Module) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(module);
        }
        IsEnabledMessage(module);
        throw null;
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        return (Module) IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), 639179869, -639179867, new Object[]{this}, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion());
    }

    private static final PortfolioRiskViewModel ArtificialStackFrames(Scope scope, DefinitionParameters definitionParameters) {
        return (PortfolioRiskViewModel) IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), -173982605, 173982606, new Object[]{scope, definitionParameters}, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ PublishSubject ToggleMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject publishSubjectMessages_gKt = Messages_gKt(scope, definitionParameters);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return publishSubjectMessages_gKt;
    }

    public static /* synthetic */ ISimulateRepository WakelockPlusApiCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanioncodec2(scope, definitionParameters);
            throw null;
        }
        ISimulateRepository iSimulateRepositoryWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(scope, definitionParameters);
        int i3 = FlutterError + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iSimulateRepositoryWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ SimulateApi FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimulateApi simulateApiWakelockPlusApi = WakelockPlusApi(scope, definitionParameters);
        int i4 = FlutterError + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return simulateApiWakelockPlusApi;
    }

    public static /* synthetic */ Module IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Module moduleColorUtils = ColorUtils();
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return moduleColorUtils;
    }

    public static /* synthetic */ PortfolioRiskViewModel IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        PortfolioRiskViewModel portfolioRiskViewModel;
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = DeferredScalarSubscriber.IsEnabledMessageCompanion();
            portfolioRiskViewModel = (PortfolioRiskViewModel) IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), -173982605, 173982606, new Object[]{scope, definitionParameters}, DeferredScalarSubscriber.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, DeferredScalarSubscriber.IsEnabledMessageCompanion());
            int i3 = 91 / 0;
        } else {
            int iIsEnabledMessageCompanion2 = DeferredScalarSubscriber.IsEnabledMessageCompanion();
            portfolioRiskViewModel = (PortfolioRiskViewModel) IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), -173982605, 173982606, new Object[]{scope, definitionParameters}, DeferredScalarSubscriber.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, DeferredScalarSubscriber.IsEnabledMessageCompanion());
        }
        int i4 = IsEnabledMessage + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return portfolioRiskViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ISimulateInteractor ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ISimulateInteractor iSimulateInteractorWakelockPlusApiCodec = WakelockPlusApiCodec(scope, definitionParameters);
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
        return iSimulateInteractorWakelockPlusApiCodec;
    }

    public static /* synthetic */ DoRiskGeniusSimulate IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DoRiskGeniusSimulate doRiskGeniusSimulateWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(scope, definitionParameters);
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return doRiskGeniusSimulateWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Observable ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessage(scope, definitionParameters);
        }
        ToggleMessage(scope, definitionParameters);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Module module) {
        return (Unit) IsEnabledMessageCompanion(DeferredScalarSubscriber.IsEnabledMessageCompanion(), -659426077, 659426077, new Object[]{module}, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion());
    }
}
