package br.com.xpinc.termspolicy.ui.di;

import br.com.xpinc.termspolicy.core.TermsPolicyCore;
import br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository;
import br.com.xpinc.termspolicy.ui.data.TermsPolicyRepositoryImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/di/TermsPolicyBaseDI;", "", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtils", "Lorg/koin/core/module/Module;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyBaseDI {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public static final TermsPolicyBaseDI INSTANCE = new TermsPolicyBaseDI();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Module FlutterError = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.termspolicy.ui.di.TermsPolicyBaseDI$$ExternalSyntheticLambda2
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws DefinitionOverrideException {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessage = TermsPolicyBaseDI.IsEnabledMessage((Module) obj);
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return unitIsEnabledMessage;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    });

    private TermsPolicyBaseDI() {
    }

    static {
        int i = ToggleMessageCompanion + 23;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static final TermsPolicyCore ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        TermsPolicyKoin termsPolicyKoin = TermsPolicyKoin.INSTANCE;
        TermsPolicyCore termsPolicyCoreColorUtils = TermsPolicyKoin.ColorUtils();
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return termsPolicyCoreColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final TermsPolicyRepository IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Object obj = null;
        TermsPolicyRepositoryImpl termsPolicyRepositoryImpl = new TermsPolicyRepositoryImpl((TermsPolicyCore) scope.ColorUtils(Reflection.getOrCreateKotlinClass(TermsPolicyCore.class), null, null));
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return termsPolicyRepositoryImpl;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        Function2 function2 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.di.TermsPolicyBaseDI$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessage = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 != 0) {
                    return TermsPolicyBaseDI.IsEnabledMessageCompanion(scope, definitionParameters);
                }
                TermsPolicyCore termsPolicyCoreIsEnabledMessageCompanion = TermsPolicyBaseDI.IsEnabledMessageCompanion(scope, definitionParameters);
                int i4 = 22 / 0;
                return termsPolicyCoreIsEnabledMessageCompanion;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(TermsPolicyCore.class), null, function2, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.di.TermsPolicyBaseDI$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                TermsPolicyRepository termsPolicyRepositoryFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    termsPolicyRepositoryFlutterError = TermsPolicyBaseDI.FlutterError(scope, definitionParameters);
                    int i4 = 66 / 0;
                } else {
                    termsPolicyRepositoryFlutterError = TermsPolicyBaseDI.FlutterError(scope, definitionParameters);
                }
                int i5 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 22 / 0;
                }
                return termsPolicyRepositoryFlutterError;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion2 = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(TermsPolicyRepository.class), null, function22, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion2, null, null, 384, null));
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public static /* synthetic */ TermsPolicyRepository FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyRepository termsPolicyRepositoryIsEnabledMessage = IsEnabledMessage(scope, definitionParameters);
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return termsPolicyRepositoryIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(module);
        int i4 = IsEnabledMessage + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ TermsPolicyCore IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyCore termsPolicyCoreColorUtils = ColorUtils(scope, definitionParameters);
        int i4 = FlutterError + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return termsPolicyCoreColorUtils;
        }
        throw null;
    }
}
