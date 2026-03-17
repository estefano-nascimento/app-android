package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.mobile.commons.cache.Cache;
import br.com.xpinc.mobile.commons.cache.ICache;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusCacheModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "FlutterError", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusCacheModule implements RiskGeniusModuleProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusCacheModule$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Module moduleColorUtils = RiskGeniusCacheModule.ColorUtils();
            int i4 = ColorUtils + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return moduleColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.IsEnabledMessage.getValue();
        int i4 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module IsEnabledMessage() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusCacheModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                ColorUtils = i3 % 128;
                Module module = (Module) obj;
                if (i3 % 2 == 0) {
                    RiskGeniusCacheModule.FlutterError(module);
                    throw null;
                }
                Unit unitFlutterError = RiskGeniusCacheModule.FlutterError(module);
                int i4 = FlutterError + 111;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return moduleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ICache IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Cache cache = new Cache();
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return cache;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierIsEnabledMessage = QualifiersKt.IsEnabledMessage();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusCacheModule$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ICache iCacheFlutterError;
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtilsCompanion = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 != 0) {
                    iCacheFlutterError = RiskGeniusCacheModule.FlutterError(scope, definitionParameters);
                    int i4 = 39 / 0;
                } else {
                    iCacheFlutterError = RiskGeniusCacheModule.FlutterError(scope, definitionParameters);
                }
                int i5 = ColorUtilsCompanion + 17;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return iCacheFlutterError;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(ICache.class), stringQualifierIsEnabledMessage, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(module);
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Module ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Module moduleIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return moduleIsEnabledMessage;
    }

    public static /* synthetic */ ICache FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICache iCacheIsEnabledMessage = IsEnabledMessage(scope, definitionParameters);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return iCacheIsEnabledMessage;
    }
}
