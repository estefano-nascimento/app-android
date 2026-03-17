package br.com.xpinc.riskgenius.authorizefallback.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository;
import br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepositoryImpl;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCacheImpl;
import br.com.xpinc.riskgenius.authorizefallback.data.mock.AuthorizeFallbackDecoration;
import br.com.xpinc.riskgenius.authorizefallback.data.service.AuthorizeFallbackApi;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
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
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;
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
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/authorizefallback/di/RiskGeniusAuthorizeFallbackModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusAuthorizeFallbackModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Module moduleIsEnabledMessageCompanion = RiskGeniusAuthorizeFallbackModule.IsEnabledMessageCompanion();
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 51 / 0;
            }
            return moduleIsEnabledMessageCompanion;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~((~i6) | i7);
        int i9 = (~i5) | (~(i7 | i6));
        int i10 = i6 | i5 | i7;
        int i11 = i5 + i2 + i3 + (1635157569 * i) + ((-1141649966) * i4);
        int i12 = i11 * i11;
        int i13 = (((-1186836012) * i5) - 711983104) + (488484398 * i2) + (i8 * 1309823443) + (1309823443 * i9) + ((-1309823443) * i10) + (1798307840 * i3) + (1462763520 * i) + (1566572544 * i4) + (1631846400 * i12);
        int i14 = (i5 * 1521345644) + 2088555610 + (i2 * 1521346098) + (i8 * (-227)) + (i9 * (-227)) + (i10 * 227) + (i3 * 1521345871) + (i * (-1382509809)) + (i4 * 37969358) + (i12 * (-671350784));
        return i13 + ((i14 * i14) * (-1069809664)) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.ColorUtils.getValue();
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return module;
        }
        throw null;
    }

    private static final Module ColorUtils() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RiskGeniusAuthorizeFallbackModule.IsEnabledMessage((Module) obj);
                int i5 = ColorUtils + 81;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return moduleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final OfflineAuthorizeCache FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        OfflineAuthorizeCacheImpl offlineAuthorizeCacheImpl = new OfflineAuthorizeCacheImpl((ICache) scope.ColorUtils(Reflection.getOrCreateKotlinClass(ICache.class), QualifiersKt.IsEnabledMessage(), null));
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return offlineAuthorizeCacheImpl;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        AuthorizeFallbackApi authorizeFallbackApi = (AuthorizeFallbackApi) ((Retrofit) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifiersKt.Messages_gKt(), null)).IsEnabledMessage(AuthorizeFallbackApi.class);
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authorizeFallbackApi;
    }

    private static final AuthorizeFallbackRepository ToggleMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        XpRiskGeniusEnvironment xpRiskGeniusEnvironment = (XpRiskGeniusEnvironment) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(XpRiskGeniusEnvironment.class), QualifiersKt.ToggleMessage(), null);
        AuthorizeFallbackApi authorizeFallbackApi = (AuthorizeFallbackApi) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeFallbackApi.class), null, null);
        if (xpRiskGeniusEnvironment instanceof XpRiskGeniusEnvironment.Mock) {
            return new AuthorizeFallbackDecoration();
        }
        AuthorizeFallbackRepositoryImpl authorizeFallbackRepositoryImpl = new AuthorizeFallbackRepositoryImpl(authorizeFallbackApi);
        int i4 = ColorUtils + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authorizeFallbackRepositoryImpl;
    }

    private static final Unit FlutterError(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                OfflineAuthorizeCache offlineAuthorizeCacheIsEnabledMessage = RiskGeniusAuthorizeFallbackModule.IsEnabledMessage((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtils + 23;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return offlineAuthorizeCacheIsEnabledMessage;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(OfflineAuthorizeCache.class), null, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeFallbackApi authorizeFallbackApi = (AuthorizeFallbackApi) RiskGeniusAuthorizeFallbackModule.ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{(Scope) obj, (DefinitionParameters) obj2}, -1459888615, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1459888616, DigestSignatureSpi.SHA512_256.ColorUtils());
                int i5 = ColorUtils + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 86 / 0;
                }
                return authorizeFallbackApi;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(AuthorizeFallbackApi.class), null, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.authorizefallback.di.RiskGeniusAuthorizeFallbackModule$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeFallbackRepository authorizeFallbackRepositoryColorUtils = RiskGeniusAuthorizeFallbackModule.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtils + 47;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return authorizeFallbackRepositoryColorUtils;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = scopeDSL.IsEnabledMessage;
        Options options3 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition4, new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(AuthorizeFallbackRepository.class), null, function23, Kind.Single, CollectionsKt.emptyList(), options3, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 86 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (AuthorizeFallbackApi) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{scope, definitionParameters}, 1570909404, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1570909404, DigestSignatureSpi.SHA512_256.ColorUtils());
        }
        throw null;
    }

    private static final AuthorizeFallbackApi IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        return (AuthorizeFallbackApi) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{scope, definitionParameters}, 1570909404, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -1570909404, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ AuthorizeFallbackApi ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        return (AuthorizeFallbackApi) ColorUtils(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{scope, definitionParameters}, -1459888615, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 1459888616, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ AuthorizeFallbackRepository ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeFallbackRepository authorizeFallbackRepositoryToggleMessage = ToggleMessage(scope, definitionParameters);
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return authorizeFallbackRepositoryToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(module);
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Module IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Module moduleColorUtils = ColorUtils();
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return moduleColorUtils;
    }

    public static /* synthetic */ OfflineAuthorizeCache IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(scope, definitionParameters);
        }
        FlutterError(scope, definitionParameters);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
