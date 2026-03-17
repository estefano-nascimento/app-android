package br.com.xpinc.riskgenius.simulate.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.GeniusStateCache;
import br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCacheImpl;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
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
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Definitions;
import org.koin.core.definition.Kind;
import org.koin.core.definition.Options;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.module.Module;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;
import org.koin.dsl.ScopeDSL;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/di/RiskGeniusPortfolioCacheModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusPortfolioCacheModule implements RiskGeniusModuleProvider {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusPortfolioCacheModule$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Module moduleColorUtils = RiskGeniusPortfolioCacheModule.ColorUtils();
            if (i3 != 0) {
                int i4 = 22 / 0;
            }
            return moduleColorUtils;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.ColorUtilsCompanion.getValue();
        int i4 = ColorUtilsCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusPortfolioCacheModule$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                ColorUtilsCompanion = i3 % 128;
                Module module = (Module) obj;
                if (i3 % 2 == 0) {
                    return RiskGeniusPortfolioCacheModule.IsEnabledMessage(module);
                }
                RiskGeniusPortfolioCacheModule.IsEnabledMessage(module);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return moduleColorUtilsCompanion;
    }

    private static final SimulateRiskCache IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Object obj = null;
        SimulateRiskCacheImpl simulateRiskCacheImpl = new SimulateRiskCacheImpl((ICache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(ICache.class), QualifiersKt.IsEnabledMessage(), null));
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return simulateRiskCacheImpl;
        }
        obj.hashCode();
        throw null;
    }

    private static final GeniusStateCache FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        GeniusStateCacheImp geniusStateCacheImp = new GeniusStateCacheImp((ICache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(ICache.class), QualifiersKt.IsEnabledMessage(), null));
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return geniusStateCacheImp;
    }

    private static final Unit FlutterError(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusPortfolioCacheModule$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SimulateRiskCache simulateRiskCacheIsEnabledMessageCompanion = RiskGeniusPortfolioCacheModule.IsEnabledMessageCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessage + 87;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return simulateRiskCacheIsEnabledMessageCompanion;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.RiskGeniusPortfolioCacheModule$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                GeniusStateCache geniusStateCacheColorUtilsCompanion = RiskGeniusPortfolioCacheModule.ColorUtilsCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = FlutterError + 7;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return geniusStateCacheColorUtilsCompanion;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(GeniusStateCache.class), null, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public static /* synthetic */ Module ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ GeniusStateCache ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(scope, definitionParameters);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        GeniusStateCache geniusStateCacheFlutterError = FlutterError(scope, definitionParameters);
        int i3 = FlutterError + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 60 / 0;
        }
        return geniusStateCacheFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(module);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = FlutterError + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ SimulateRiskCache IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCacheIsEnabledMessage = IsEnabledMessage(scope, definitionParameters);
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskCacheIsEnabledMessage;
    }
}
