package br.com.xpinc.riskgenius.simulate.di;

import android.app.Activity;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.simulate.domain.ISimulateAnalytics;
import br.com.xpinc.riskgenius.simulate.domain.SimulateAnalytics;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\u000b\u001a\u00020\t8WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/di/SimulateBottomSheetAnalyticsModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "Landroid/app/Activity;", "p0", "<init>", "(Landroid/app/Activity;)V", "FlutterError", "Landroid/app/Activity;", "ColorUtils", "Lorg/koin/core/module/Module;", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateBottomSheetAnalyticsModule implements RiskGeniusModuleProvider {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Activity ColorUtils;

    public SimulateBottomSheetAnalyticsModule(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        this.ColorUtils = activity;
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.simulate.di.SimulateBottomSheetAnalyticsModule$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 95;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    SimulateBottomSheetAnalyticsModule.ColorUtils(this.IsEnabledMessage);
                    throw null;
                }
                Module moduleColorUtils = SimulateBottomSheetAnalyticsModule.ColorUtils(this.IsEnabledMessage);
                int i3 = FlutterError + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return moduleColorUtils;
            }
        });
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Module module = (Module) this.ColorUtilsCompanion.getValue();
        int i3 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return module;
        }
        throw null;
    }

    private static final Module FlutterError(final SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simulateBottomSheetAnalyticsModule, "");
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.di.SimulateBottomSheetAnalyticsModule$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule2 = this.ColorUtils;
                Module module = (Module) obj;
                if (i4 != 0) {
                    return SimulateBottomSheetAnalyticsModule.ColorUtilsCompanion(simulateBottomSheetAnalyticsModule2, module);
                }
                SimulateBottomSheetAnalyticsModule.ColorUtilsCompanion(simulateBottomSheetAnalyticsModule2, module);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return moduleColorUtilsCompanion;
        }
        throw null;
    }

    private static final ISimulateAnalytics IsEnabledMessage(SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simulateBottomSheetAnalyticsModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SimulateAnalytics simulateAnalytics = new SimulateAnalytics((IAnalytics) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(IAnalytics.class), QualifiersKt.ColorUtils(), null), (IReporter) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(IReporter.class), QualifiersKt.FlutterError(), null), simulateBottomSheetAnalyticsModule.ColorUtils);
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simulateAnalytics;
    }

    private static final Unit IsEnabledMessageCompanion(final SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simulateBottomSheetAnalyticsModule, "");
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.simulate.di.SimulateBottomSheetAnalyticsModule$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    SimulateBottomSheetAnalyticsModule.FlutterError(this.ColorUtilsCompanion, (Scope) obj, (DefinitionParameters) obj2);
                    throw null;
                }
                ISimulateAnalytics iSimulateAnalyticsFlutterError = SimulateBottomSheetAnalyticsModule.FlutterError(this.ColorUtilsCompanion, (Scope) obj, (DefinitionParameters) obj2);
                int i4 = FlutterError + 37;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return iSimulateAnalyticsFlutterError;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(ISimulateAnalytics.class), null, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(simulateBottomSheetAnalyticsModule, module);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        int i5 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Module ColorUtils(SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Module moduleFlutterError = FlutterError(simulateBottomSheetAnalyticsModule);
        int i4 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return moduleFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ ISimulateAnalytics FlutterError(SimulateBottomSheetAnalyticsModule simulateBottomSheetAnalyticsModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ISimulateAnalytics iSimulateAnalyticsIsEnabledMessage = IsEnabledMessage(simulateBottomSheetAnalyticsModule, scope, definitionParameters);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iSimulateAnalyticsIsEnabledMessage;
    }
}
