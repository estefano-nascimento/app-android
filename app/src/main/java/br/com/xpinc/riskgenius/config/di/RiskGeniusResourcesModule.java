package br.com.xpinc.riskgenius.config.di;

import android.content.res.Resources;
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
import org.koin.android.ext.koin.ModuleExtKt;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0005\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusResourcesModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusResourcesModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusResourcesModule$$ExternalSyntheticLambda2
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Module moduleFlutterError = RiskGeniusResourcesModule.FlutterError();
            int i4 = FlutterError + 13;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 86 / 0;
            }
            return moduleFlutterError;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (Module) this.IsEnabledMessageCompanion.getValue();
        }
        int i3 = 89 / 0;
        return (Module) this.IsEnabledMessageCompanion.getValue();
    }

    private static final Module ColorUtils() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusResourcesModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 49;
                ColorUtils = i3 % 128;
                Module module = (Module) obj;
                if (i3 % 2 == 0) {
                    return RiskGeniusResourcesModule.IsEnabledMessage(module);
                }
                RiskGeniusResourcesModule.IsEnabledMessage(module);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static final Resources IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Resources resources = ModuleExtKt.FlutterError(scope).getResources();
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return resources;
    }

    private static final Unit ColorUtils(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierToggleMessageCompanion = QualifiersKt.ToggleMessageCompanion();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusResourcesModule$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    return RiskGeniusResourcesModule.ColorUtils(scope, definitionParameters);
                }
                RiskGeniusResourcesModule.ColorUtils(scope, definitionParameters);
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(Resources.class), stringQualifierToggleMessageCompanion, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(module);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(module);
        int i3 = FlutterError + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Resources ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Resources resourcesIsEnabledMessageCompanion = IsEnabledMessageCompanion(scope, definitionParameters);
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return resourcesIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Module FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Module moduleColorUtils = ColorUtils();
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return moduleColorUtils;
    }
}
