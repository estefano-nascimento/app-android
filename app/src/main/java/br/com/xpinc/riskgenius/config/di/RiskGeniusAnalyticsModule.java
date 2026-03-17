package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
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
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;
import org.koin.dsl.ScopeDSL;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\u000e8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\n\u0010\u0010"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusAnalyticsModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion", "Lorg/koin/core/module/Module;", "Lkotlin/Lazy;", "()Lorg/koin/core/module/Module;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusAnalyticsModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    public RiskGeniusAnalyticsModule(IAnalytics iAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusAnalyticsModule$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                RiskGeniusAnalyticsModule riskGeniusAnalyticsModule = this.IsEnabledMessage;
                if (i3 != 0) {
                    return RiskGeniusAnalyticsModule.FlutterError(riskGeniusAnalyticsModule);
                }
                RiskGeniusAnalyticsModule.FlutterError(riskGeniusAnalyticsModule);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Module) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module IsEnabledMessage(final RiskGeniusAnalyticsModule riskGeniusAnalyticsModule) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusAnalyticsModule, "");
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusAnalyticsModule$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RiskGeniusAnalyticsModule riskGeniusAnalyticsModule2 = this.IsEnabledMessageCompanion;
                Module module = (Module) obj;
                if (i4 == 0) {
                    return RiskGeniusAnalyticsModule.IsEnabledMessageCompanion(riskGeniusAnalyticsModule2, module);
                }
                Unit unitIsEnabledMessageCompanion = RiskGeniusAnalyticsModule.IsEnabledMessageCompanion(riskGeniusAnalyticsModule2, module);
                int i5 = 64 / 0;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return moduleColorUtilsCompanion;
    }

    private static final IAnalytics ColorUtilsCompanion(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusAnalyticsModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        IAnalytics iAnalytics = riskGeniusAnalyticsModule.ColorUtilsCompanion;
        int i4 = ColorUtils + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iAnalytics;
    }

    private static final IReporter ColorUtils(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusAnalyticsModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        IReporter iReporter = riskGeniusAnalyticsModule.IsEnabledMessageCompanion;
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iReporter;
    }

    private static final Unit FlutterError(final RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusAnalyticsModule, "");
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierColorUtils = QualifiersKt.ColorUtils();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusAnalyticsModule$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                IAnalytics iAnalyticsFlutterError = RiskGeniusAnalyticsModule.FlutterError(this.ColorUtils, (Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtilsCompanion + 11;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return iAnalyticsFlutterError;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(IAnalytics.class), stringQualifierColorUtils, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        StringQualifier stringQualifierFlutterError = QualifiersKt.FlutterError();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusAnalyticsModule$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RiskGeniusAnalyticsModule.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Scope) obj, (DefinitionParameters) obj2);
                    throw null;
                }
                IReporter iReporterIsEnabledMessageCompanion = RiskGeniusAnalyticsModule.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Scope) obj, (DefinitionParameters) obj2);
                int i4 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return iReporterIsEnabledMessageCompanion;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(IReporter.class), stringQualifierFlutterError, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Module FlutterError(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Module moduleIsEnabledMessage = IsEnabledMessage(riskGeniusAnalyticsModule);
        int i4 = ColorUtilsCompanion + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return moduleIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(riskGeniusAnalyticsModule, module);
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        int i5 = ColorUtilsCompanion + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ IAnalytics FlutterError(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(riskGeniusAnalyticsModule, scope, definitionParameters);
        }
        ColorUtilsCompanion(riskGeniusAnalyticsModule, scope, definitionParameters);
        throw null;
    }

    public static /* synthetic */ IReporter IsEnabledMessageCompanion(RiskGeniusAnalyticsModule riskGeniusAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(riskGeniusAnalyticsModule, scope, definitionParameters);
        }
        ColorUtils(riskGeniusAnalyticsModule, scope, definitionParameters);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
