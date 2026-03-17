package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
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
import okhttp3.internal.ws.WebSocketReader;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusReactivexTestModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessage", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusReactivexTestModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexTestModule$$ExternalSyntheticLambda3
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return RiskGeniusReactivexTestModule.IsEnabledMessageCompanion();
            }
            RiskGeniusReactivexTestModule.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Module module = (Module) this.ColorUtilsCompanion.getValue();
        int i3 = ColorUtils + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return module;
        }
        throw null;
    }

    private static final Module IsEnabledMessage() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexTestModule$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = RiskGeniusReactivexTestModule.FlutterError((Module) obj);
                int i5 = ColorUtilsCompanion + 41;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return moduleColorUtilsCompanion;
    }

    private static final Scheduler ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            return Schedulers.FlutterError();
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Schedulers.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Scheduler ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Scheduler schedulerFlutterError = Schedulers.FlutterError();
        int i4 = ColorUtils + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return schedulerFlutterError;
    }

    private static final Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        StringQualifier stringQualifier = (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1484898946, 1484898947, iColorUtils2);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexTestModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Scheduler schedulerIsEnabledMessageCompanion = RiskGeniusReactivexTestModule.IsEnabledMessageCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = FlutterError + 67;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return schedulerIsEnabledMessageCompanion;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition, new BeanDefinition(scopeDefinition, Reflection.getOrCreateKotlinClass(Scheduler.class), stringQualifier, function2, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion, null, null, 384, null));
        StringQualifier stringQualifierColorUtilsCompanion = QualifiersKt.ColorUtilsCompanion();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexTestModule$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Scheduler schedulerFlutterError = RiskGeniusReactivexTestModule.FlutterError((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtils + 51;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return schedulerFlutterError;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = module.ColorUtilsCompanion;
        Options optionsColorUtilsCompanion2 = module.ColorUtilsCompanion(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(Scheduler.class), stringQualifierColorUtilsCompanion, function22, Kind.Factory, CollectionsKt.emptyList(), optionsColorUtilsCompanion2, null, null, 384, null));
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Scheduler IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtils = ColorUtils(scope, definitionParameters);
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return schedulerColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Scheduler FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(scope, definitionParameters);
        }
        ColorUtilsCompanion(scope, definitionParameters);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(module);
        }
        IsEnabledMessage(module);
        throw null;
    }

    public static /* synthetic */ Module IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }
}
