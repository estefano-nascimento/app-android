package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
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
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.core.scope.ScopeDefinition;
import org.koin.dsl.ModuleKt;
import org.koin.dsl.ScopeDSL;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0005\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusReactivexModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusReactivexModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexModule$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Module moduleIsEnabledMessage = RiskGeniusReactivexModule.IsEnabledMessage();
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return moduleIsEnabledMessage;
        }
    });

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.ColorUtilsCompanion.getValue();
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module ColorUtils() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexModule$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RiskGeniusReactivexModule.ColorUtilsCompanion((Module) obj);
                int i5 = FlutterError + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static final Scheduler ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        Scheduler schedulerColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            schedulerColorUtilsCompanion = AndroidSchedulers.ColorUtilsCompanion();
            int i3 = 57 / 0;
        } else {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            schedulerColorUtilsCompanion = AndroidSchedulers.ColorUtilsCompanion();
        }
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return schedulerColorUtilsCompanion;
    }

    private static final Scheduler ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            Schedulers.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        int i3 = FlutterError + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return schedulerColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        StringQualifier stringQualifier = (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1484898946, 1484898947, iColorUtils2);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexModule$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                IsEnabledMessageCompanion = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    return RiskGeniusReactivexModule.FlutterError(scope, definitionParameters);
                }
                RiskGeniusReactivexModule.FlutterError(scope, definitionParameters);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(Scheduler.class), stringQualifier, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        StringQualifier stringQualifierColorUtilsCompanion = QualifiersKt.ColorUtilsCompanion();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusReactivexModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Scheduler schedulerIsEnabledMessage = RiskGeniusReactivexModule.IsEnabledMessage((Scope) obj, (DefinitionParameters) obj2);
                if (i4 != 0) {
                    int i5 = 52 / 0;
                }
                int i6 = IsEnabledMessageCompanion + 111;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return schedulerIsEnabledMessage;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(Scheduler.class), stringQualifierColorUtilsCompanion, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Scheduler IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtils = ColorUtils(scope, definitionParameters);
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return schedulerColorUtils;
    }

    public static /* synthetic */ Scheduler FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Scheduler schedulerColorUtilsCompanion = ColorUtilsCompanion(scope, definitionParameters);
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return schedulerColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(module);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(module);
        int i3 = ColorUtils + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Module IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
