package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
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
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;
import org.koin.ext.InstanceScopeExtKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusSdkInitializerModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtils", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusSdkInitializerModule implements RiskGeniusModuleProvider {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusSdkInitializerModule$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                RiskGeniusSdkInitializerModule.IsEnabledMessageCompanion();
                throw null;
            }
            Module moduleIsEnabledMessageCompanion = RiskGeniusSdkInitializerModule.IsEnabledMessageCompanion();
            int i3 = ColorUtils + 119;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return moduleIsEnabledMessageCompanion;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Module module = (Module) this.FlutterError.getValue();
        int i3 = IsEnabledMessage + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return module;
    }

    private static final Module IsEnabledMessage() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusSdkInitializerModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RiskGeniusSdkInitializerModule.FlutterError((Module) obj);
                int i5 = FlutterError + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return moduleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final XpRiskGeniusSdk IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        XpRiskGeniusSdk xpRiskGeniusSdk = new XpRiskGeniusSdk();
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xpRiskGeniusSdk;
    }

    private static final Scope FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            InstanceScopeExtKt.ColorUtils(scope.ColorUtils(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class), null, null));
            throw null;
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Scope scopeColorUtils = InstanceScopeExtKt.ColorUtils(scope.ColorUtils(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class), null, null));
        int i3 = IsEnabledMessage + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return scopeColorUtils;
    }

    private static final Unit IsEnabledMessageCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusSdkInitializerModule$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessage = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 != 0) {
                    return RiskGeniusSdkInitializerModule.ColorUtilsCompanion(scope, definitionParameters);
                }
                XpRiskGeniusSdk xpRiskGeniusSdkColorUtilsCompanion = RiskGeniusSdkInitializerModule.ColorUtilsCompanion(scope, definitionParameters);
                int i4 = 74 / 0;
                return xpRiskGeniusSdkColorUtilsCompanion;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
        StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusSdkInitializerModule$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Scope scopeColorUtils = RiskGeniusSdkInitializerModule.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                int i5 = FlutterError + 7;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return scopeColorUtils;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion2 = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, function22, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion2, null, null, 384, null));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Scope ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Scope scopeFlutterError = FlutterError(scope, definitionParameters);
        int i4 = FlutterError + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return scopeFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(module);
        int i4 = FlutterError + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Module IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ XpRiskGeniusSdk ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XpRiskGeniusSdk xpRiskGeniusSdkIsEnabledMessageCompanion = IsEnabledMessageCompanion(scope, definitionParameters);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = FlutterError + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return xpRiskGeniusSdkIsEnabledMessageCompanion;
    }
}
