package br.com.xpinc.termspolicy.ui.detail;

import br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.viewmodel.dsl.ModuleExtKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/detail/TermsPolicyDetailDI;", "", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtils", "Lorg/koin/core/module/Module;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyDetailDI {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    public static final TermsPolicyDetailDI INSTANCE = new TermsPolicyDetailDI();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Module FlutterError = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailDI$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws DefinitionOverrideException {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 89;
            ColorUtils = i2 % 128;
            Object obj2 = null;
            Module module = (Module) obj;
            if (i2 % 2 == 0) {
                TermsPolicyDetailDI.IsEnabledMessageCompanion(module);
                throw null;
            }
            Unit unitIsEnabledMessageCompanion = TermsPolicyDetailDI.IsEnabledMessageCompanion(module);
            int i3 = ColorUtils + 95;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return unitIsEnabledMessageCompanion;
            }
            obj2.hashCode();
            throw null;
        }
    });

    private TermsPolicyDetailDI() {
    }

    static {
        int i = Messages_gKt + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
    }

    private static final TermsPolicyDetailViewModel IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        TermsPolicyDetailViewModel termsPolicyDetailViewModel = new TermsPolicyDetailViewModel((TermsPolicyRepository) scope.ColorUtils(Reflection.getOrCreateKotlinClass(TermsPolicyRepository.class), null, null));
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termsPolicyDetailViewModel;
    }

    private static final Unit ColorUtils(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        Function2 function2 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailDI$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TermsPolicyDetailViewModel termsPolicyDetailViewModelColorUtils = TermsPolicyDetailDI.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                if (i4 == 0) {
                    int i5 = 21 / 0;
                }
                return termsPolicyDetailViewModelColorUtils;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        BeanDefinition beanDefinition = new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(TermsPolicyDetailViewModel.class), null, function2, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null);
        ScopeDefinition.ColorUtils(scopeDefinition, beanDefinition);
        ModuleExtKt.ColorUtils(beanDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return unit;
    }

    public static /* synthetic */ TermsPolicyDetailViewModel ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(scope, definitionParameters);
        }
        IsEnabledMessage(scope, definitionParameters);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(module);
        int i4 = FlutterError + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
