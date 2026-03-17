package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import br.com.xpinc.termspolicy.core.lgpd.LgpdCore;
import br.com.xpinc.termspolicy.ui.di.TermsPolicyKoin;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.data.LgpdRepository;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.data.LgpdRepositoryImpl;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogDI;", "", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtils", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LgpdDialogDI {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    public static final LgpdDialogDI INSTANCE = new LgpdDialogDI();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Module IsEnabledMessageCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogDI$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) throws DefinitionOverrideException {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = LgpdDialogDI.IsEnabledMessageCompanion((Module) obj);
            int i4 = ColorUtilsCompanion + 95;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return unitIsEnabledMessageCompanion;
            }
            throw null;
        }
    });

    private LgpdDialogDI() {
    }

    static {
        int i = Messages_gKt + 89;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 26 / 0;
        }
    }

    private static final LgpdCore IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            TermsPolicyKoin termsPolicyKoin = TermsPolicyKoin.INSTANCE;
            return TermsPolicyKoin.ColorUtils().FlutterError();
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        TermsPolicyKoin termsPolicyKoin2 = TermsPolicyKoin.INSTANCE;
        int i3 = 51 / 0;
        return TermsPolicyKoin.ColorUtils().FlutterError();
    }

    private static final LgpdRepository FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        LgpdRepositoryImpl lgpdRepositoryImpl = new LgpdRepositoryImpl((LgpdCore) scope.ColorUtils(Reflection.getOrCreateKotlinClass(LgpdCore.class), null, null));
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return lgpdRepositoryImpl;
    }

    private static final LgpdDialogViewModel Messages_gKt(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        LgpdDialogViewModel lgpdDialogViewModel = new LgpdDialogViewModel((LgpdCore) scope.ColorUtils(Reflection.getOrCreateKotlinClass(LgpdCore.class), null, null), (LgpdRepository) scope.ColorUtils(Reflection.getOrCreateKotlinClass(LgpdRepository.class), null, null));
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return lgpdDialogViewModel;
    }

    private static final Unit ColorUtils(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        Function2 function2 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogDI$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                LgpdCore lgpdCoreColorUtils = LgpdDialogDI.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                if (i4 == 0) {
                    int i5 = 9 / 0;
                }
                return lgpdCoreColorUtils;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(LgpdCore.class), null, function2, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogDI$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                LgpdRepository lgpdRepositoryColorUtilsCompanion = LgpdDialogDI.ColorUtilsCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessageCompanion + 79;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return lgpdRepositoryColorUtilsCompanion;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion2 = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(LgpdRepository.class), null, function22, Kind.Single, CollectionsKt.emptyList(), optionsColorUtilsCompanion2, null, null, 384, null));
        Function2 function23 = new Function2() { // from class: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogDI$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                LgpdDialogViewModel lgpdDialogViewModelIsEnabledMessage = LgpdDialogDI.IsEnabledMessage((Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessage + 29;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return lgpdDialogViewModelIsEnabledMessage;
                }
                throw null;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion3 = module.ColorUtilsCompanion(false, false);
        BeanDefinition beanDefinition = new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(LgpdDialogViewModel.class), null, function23, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion3, null, null, 384, null);
        ScopeDefinition.ColorUtils(scopeDefinition3, beanDefinition);
        ModuleExtKt.ColorUtils(beanDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return unit;
    }

    public static /* synthetic */ LgpdDialogViewModel IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LgpdDialogViewModel lgpdDialogViewModelMessages_gKt = Messages_gKt(scope, definitionParameters);
        int i4 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return lgpdDialogViewModelMessages_gKt;
    }

    public static /* synthetic */ LgpdRepository ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(scope, definitionParameters);
            throw null;
        }
        LgpdRepository lgpdRepositoryFlutterError = FlutterError(scope, definitionParameters);
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return lgpdRepositoryFlutterError;
    }

    public static /* synthetic */ LgpdCore ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LgpdCore lgpdCoreIsEnabledMessageCompanion = IsEnabledMessageCompanion(scope, definitionParameters);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        int i5 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return lgpdCoreIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(module);
        int i4 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
