package br.com.xpinc.riskgenius.summary.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.GeniusStateCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.summary.domain.GeniusStateUseCase;
import br.com.xpinc.riskgenius.summary.domain.GetSummaryUseCase;
import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel;
import com.google.android.gms.internal.gtm.zznx;
import io.reactivex.Scheduler;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/di/RiskGeniusSummaryModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessage", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusSummaryModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = new Object[0];
            int iColorUtils = zznx.ColorUtils();
            int iColorUtils2 = zznx.ColorUtils();
            int iColorUtils3 = zznx.ColorUtils();
            int iColorUtils4 = zznx.ColorUtils();
            if (i3 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Module module = (Module) RiskGeniusSummaryModule.ColorUtils(iColorUtils2, iColorUtils3, 1119900293, iColorUtils4, objArr, iColorUtils, -1119900293);
            int i4 = FlutterError + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return module;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i6 | i5)) | (~(i3 | i5));
        int i10 = ~i3;
        int i11 = (~(i10 | i5)) | i6;
        int i12 = (~(i5 | i6 | i3)) | (~(i8 | i10));
        int i13 = i6 + i3 + i + ((-373584967) * i2) + ((-1711780345) * i4);
        int i14 = i13 * i13;
        int i15 = (i6 * 1075882953) + 1902575616 + (1075882953 * i3) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i) + ((-375259136) * i2) + ((-1109524480) * i4) + (585564160 * i14);
        int i16 = ((i6 * 235012993) - 778813113) + (i3 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i * 235013625) + (i2 * 915899377) + (i4 * (-1709701169)) + (i14 * 1974403072);
        return i15 + ((i16 * i16) * (-848756736)) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Module module = (Module) this.IsEnabledMessageCompanion.getValue();
        int i3 = ColorUtils + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 5 / 0;
        }
        return module;
    }

    private static final Module FlutterError() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i3 % 128;
                Module module = (Module) obj;
                if (i3 % 2 == 0) {
                    return RiskGeniusSummaryModule.ColorUtils(module);
                }
                RiskGeniusSummaryModule.ColorUtils(module);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return moduleColorUtilsCompanion;
    }

    private static final GeniusStateUseCase FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        GeniusStateUseCase geniusStateUseCase = new GeniusStateUseCase((GeniusStateCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(GeniusStateCache.class), null, null));
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return geniusStateUseCase;
        }
        throw null;
    }

    private static final GetSummaryUseCase IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        GetSummaryUseCase getSummaryUseCase = new GetSummaryUseCase((SimulateRiskCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, null));
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return getSummaryUseCase;
        }
        throw null;
    }

    private static final PortfolioRiskSummaryViewModel WakelockPlusApi(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Object obj = null;
        GetSummaryUseCase getSummaryUseCase = (GetSummaryUseCase) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(GetSummaryUseCase.class), null, null);
        Scheduler scheduler = (Scheduler) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), QualifiersKt.ColorUtilsCompanion(), null);
        Scope scope2 = (Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null);
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel = new PortfolioRiskSummaryViewModel(getSummaryUseCase, scheduler, (Scheduler) scope2.ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1484898946, 1484898947, iColorUtils2), null));
        int i2 = ColorUtils + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return portfolioRiskSummaryViewModel;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) throws DefinitionOverrideException {
        Module module = (Module) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                FlutterError = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 != 0) {
                    return RiskGeniusSummaryModule.IsEnabledMessage(scope, definitionParameters);
                }
                RiskGeniusSummaryModule.IsEnabledMessage(scope, definitionParameters);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(GeniusStateUseCase.class), null, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                GetSummaryUseCase getSummaryUseCaseColorUtilsCompanion = RiskGeniusSummaryModule.ColorUtilsCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessageCompanion + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return getSummaryUseCaseColorUtilsCompanion;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(GetSummaryUseCase.class), null, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.summary.di.RiskGeniusSummaryModule$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModelColorUtils = RiskGeniusSummaryModule.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return portfolioRiskSummaryViewModelColorUtils;
                }
                throw null;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        BeanDefinition beanDefinition = new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(PortfolioRiskSummaryViewModel.class), null, function23, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null);
        ScopeDefinition.ColorUtils(scopeDefinition4, beanDefinition);
        ModuleExtKt.FlutterError(beanDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(Module module) {
        return (Unit) ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), 888136223, zznx.ColorUtils(), new Object[]{module}, zznx.ColorUtils(), -888136222);
    }

    public static /* synthetic */ Unit ColorUtils(Module module) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), 888136223, zznx.ColorUtils(), new Object[]{module}, zznx.ColorUtils(), -888136222);
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ GeniusStateUseCase IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GeniusStateUseCase geniusStateUseCaseFlutterError = FlutterError(scope, definitionParameters);
        int i4 = ColorUtils + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return geniusStateUseCaseFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PortfolioRiskSummaryViewModel ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModelWakelockPlusApi = WakelockPlusApi(scope, definitionParameters);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        return portfolioRiskSummaryViewModelWakelockPlusApi;
    }

    public static /* synthetic */ Module ColorUtils() {
        int iColorUtils = zznx.ColorUtils();
        return (Module) ColorUtils(zznx.ColorUtils(), zznx.ColorUtils(), 1119900293, zznx.ColorUtils(), new Object[0], iColorUtils, -1119900293);
    }

    public static /* synthetic */ GetSummaryUseCase ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GetSummaryUseCase getSummaryUseCaseIsEnabledMessageCompanion = IsEnabledMessageCompanion(scope, definitionParameters);
        int i4 = ColorUtils + 89;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return getSummaryUseCaseIsEnabledMessageCompanion;
    }
}
