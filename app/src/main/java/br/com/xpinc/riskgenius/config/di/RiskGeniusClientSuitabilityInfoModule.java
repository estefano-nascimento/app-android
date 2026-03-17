package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityData;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\t8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusClientSuitabilityInfoModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityData;", "ColorUtilsCompanion", "Lorg/koin/core/module/Module;", "FlutterError", "Lkotlin/Lazy;", "()Lorg/koin/core/module/Module;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusClientSuitabilityInfoModule implements RiskGeniusModuleProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SuitabilityData ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public RiskGeniusClientSuitabilityInfoModule(SuitabilityData suitabilityData) {
        Intrinsics.checkNotNullParameter(suitabilityData, "");
        this.ColorUtilsCompanion = suitabilityData;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusClientSuitabilityInfoModule$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 111;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    RiskGeniusClientSuitabilityInfoModule.IsEnabledMessage(this.ColorUtils);
                    throw null;
                }
                Module moduleIsEnabledMessage = RiskGeniusClientSuitabilityInfoModule.IsEnabledMessage(this.ColorUtils);
                int i3 = FlutterError + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return moduleIsEnabledMessage;
            }
        });
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.IsEnabledMessage.getValue();
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return module;
    }

    private static final Module FlutterError(final RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusClientSuitabilityInfoModule$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RiskGeniusClientSuitabilityInfoModule.ColorUtils(this.IsEnabledMessage, (Module) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = RiskGeniusClientSuitabilityInfoModule.ColorUtils(this.IsEnabledMessage, (Module) obj);
                int i4 = FlutterError + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static final SuitabilityType ColorUtilsCompanion(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            riskGeniusClientSuitabilityInfoModule.ColorUtilsCompanion.getType();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SuitabilityType type = riskGeniusClientSuitabilityInfoModule.ColorUtilsCompanion.getType();
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return type;
        }
        throw null;
    }

    private static final String ColorUtils(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            riskGeniusClientSuitabilityInfoModule.ColorUtilsCompanion.getDescription();
            throw null;
        }
        Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        String description = riskGeniusClientSuitabilityInfoModule.ColorUtilsCompanion.getDescription();
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return description;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(final RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusClientSuitabilityInfoModule, "");
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierArtificialStackFrames = QualifiersKt.ArtificialStackFrames();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusClientSuitabilityInfoModule$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SuitabilityType suitabilityTypeFlutterError = RiskGeniusClientSuitabilityInfoModule.FlutterError(this.ColorUtils, (Scope) obj, (DefinitionParameters) obj2);
                int i5 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 47 / 0;
                }
                return suitabilityTypeFlutterError;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(SuitabilityType.class), stringQualifierArtificialStackFrames, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        StringQualifier stringQualifierWakelockPlusApiCompanionExternalSyntheticLambda1 = QualifiersKt.WakelockPlusApiCompanionExternalSyntheticLambda1();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusClientSuitabilityInfoModule$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule2 = this.IsEnabledMessage;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i4 == 0) {
                    return RiskGeniusClientSuitabilityInfoModule.IsEnabledMessageCompanion(riskGeniusClientSuitabilityInfoModule2, scope, definitionParameters);
                }
                RiskGeniusClientSuitabilityInfoModule.IsEnabledMessageCompanion(riskGeniusClientSuitabilityInfoModule2, scope, definitionParameters);
                throw null;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(String.class), stringQualifierWakelockPlusApiCompanionExternalSyntheticLambda1, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 44 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Module IsEnabledMessage(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(riskGeniusClientSuitabilityInfoModule);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Module moduleFlutterError = FlutterError(riskGeniusClientSuitabilityInfoModule);
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return moduleFlutterError;
    }

    public static /* synthetic */ SuitabilityType FlutterError(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuitabilityType suitabilityTypeColorUtilsCompanion = ColorUtilsCompanion(riskGeniusClientSuitabilityInfoModule, scope, definitionParameters);
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return suitabilityTypeColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(riskGeniusClientSuitabilityInfoModule, module);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ String IsEnabledMessageCompanion(RiskGeniusClientSuitabilityInfoModule riskGeniusClientSuitabilityInfoModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(riskGeniusClientSuitabilityInfoModule, scope, definitionParameters);
            throw null;
        }
        String strColorUtils = ColorUtils(riskGeniusClientSuitabilityInfoModule, scope, definitionParameters);
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtils;
        }
        throw null;
    }
}
