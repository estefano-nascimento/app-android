package br.com.xpinc.riskgenius.authorize.di;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.authorize.data.AuthorizeRepository;
import br.com.xpinc.riskgenius.authorize.data.AuthorizeRepositoryImpl;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCacheImpl;
import br.com.xpinc.riskgenius.authorize.data.mock.AuthorizeDecoration;
import br.com.xpinc.riskgenius.authorize.data.service.AuthorizeApi;
import br.com.xpinc.riskgenius.authorize.domain.AuthorizeUseCase;
import br.com.xpinc.riskgenius.authorize.domain.SetScheduledOrderUseCase;
import br.com.xpinc.riskgenius.authorizefallback.data.AuthorizeFallbackRepository;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
import io.grpc.SynchronizationContext;
import io.reactivex.Scheduler;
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
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0005\u001a\u00020\u00048WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/authorize/di/RiskGeniusAuthorizeModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "<init>", "()V", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusAuthorizeModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda5
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Module moduleIsEnabledMessage = RiskGeniusAuthorizeModule.IsEnabledMessage();
            int i4 = FlutterError + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return moduleIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = ~i;
        int i10 = ~(i9 | i5);
        int i11 = i8 | i10;
        int i12 = ~i5;
        int i13 = ~(i12 | i2);
        int i14 = (~(i | i7)) | i13 | i10;
        int i15 = (~(i9 | i2)) | (~(i12 | i9)) | i13;
        int i16 = i5 + i2 + i6 + ((-954185507) * i3) + (2055044340 * i4);
        int i17 = i16 * i16;
        int i18 = ((1110557339 * i5) - 760807424) + ((-878567756) * i2) + ((-1537228134) * i11) + (i14 * 768614067) + (768614067 * i15) + ((-1647181824) * i6) + (1313472512 * i3) + (606601216 * i4) + ((-1232666624) * i17);
        int i19 = (i5 * 1290134917) + 267690129 + (i2 * 1290136780) + (i11 * (-1242)) + (i14 * 621) + (i15 * 621) + (i6 * 1290136159) + (i3 * 826674179) + (i4 * 1594648204) + (i17 * 572063744);
        int i20 = i18 + (i19 * i19 * 607715328);
        if (i20 == 1) {
            return FlutterError(objArr);
        }
        if (i20 == 2) {
            return ColorUtils(objArr);
        }
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i21 = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        SetScheduledOrderUseCase setScheduledOrderUseCase = new SetScheduledOrderUseCase((AuthorizeRequestCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeRequestCache.class), null, null), (OfflineAuthorizeCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(OfflineAuthorizeCache.class), null, null));
        int i22 = ColorUtils + 25;
        FlutterError = i22 % 128;
        int i23 = i22 % 2;
        return setScheduledOrderUseCase;
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (Module) this.IsEnabledMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RiskGeniusAuthorizeModule.IsEnabledMessage((Module) obj);
                int i5 = ColorUtils + 23;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        AuthorizeRequestCacheImpl authorizeRequestCacheImpl = new AuthorizeRequestCacheImpl((ICache) scope.ColorUtils(Reflection.getOrCreateKotlinClass(ICache.class), QualifiersKt.IsEnabledMessage(), null));
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return authorizeRequestCacheImpl;
        }
        throw null;
    }

    private static final AuthorizeApi Messages_gKt(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        AuthorizeApi authorizeApi = (AuthorizeApi) ((Retrofit) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Retrofit.class), QualifiersKt.Messages_gKt(), null)).IsEnabledMessage(AuthorizeApi.class);
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return authorizeApi;
    }

    private static final AuthorizeRepository WakelockPlusApiCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        XpRiskGeniusEnvironment xpRiskGeniusEnvironment = (XpRiskGeniusEnvironment) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(XpRiskGeniusEnvironment.class), QualifiersKt.ToggleMessage(), null);
        AuthorizeApi authorizeApi = (AuthorizeApi) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeApi.class), null, null);
        if (!(xpRiskGeniusEnvironment instanceof XpRiskGeniusEnvironment.Mock)) {
            return new AuthorizeRepositoryImpl(authorizeApi);
        }
        AuthorizeDecoration authorizeDecoration = new AuthorizeDecoration();
        int i4 = ColorUtils + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authorizeDecoration;
    }

    private static final AuthorizeUseCase ToggleMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        AuthorizeUseCase authorizeUseCase = new AuthorizeUseCase((AuthorizeRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeRepository.class), null, null), (AuthorizeFallbackRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeFallbackRepository.class), null, null), (AuthorizeRequestCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(AuthorizeRequestCache.class), null, null), (IReporter) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(IReporter.class), QualifiersKt.FlutterError(), null), (Scheduler) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Scheduler.class), QualifiersKt.ColorUtilsCompanion(), null), (OfflineAuthorizeCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(OfflineAuthorizeCache.class), null, null));
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return authorizeUseCase;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeRequestCache authorizeRequestCache = (AuthorizeRequestCache) RiskGeniusAuthorizeModule.ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 1167436657, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1167436656, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{(Scope) obj, (DefinitionParameters) obj2});
                int i5 = FlutterError + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return authorizeRequestCache;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(AuthorizeRequestCache.class), null, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    RiskGeniusAuthorizeModule.ColorUtils(scope, definitionParameters);
                    throw null;
                }
                AuthorizeApi authorizeApiColorUtils = RiskGeniusAuthorizeModule.ColorUtils(scope, definitionParameters);
                int i4 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 58 / 0;
                }
                return authorizeApiColorUtils;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(AuthorizeApi.class), null, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeRepository authorizeRepositoryFlutterError = RiskGeniusAuthorizeModule.FlutterError((Scope) obj, (DefinitionParameters) obj2);
                int i5 = FlutterError + 53;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return authorizeRepositoryFlutterError;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = scopeDSL.IsEnabledMessage;
        Options options3 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition4, new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(AuthorizeRepository.class), null, function23, Kind.Single, CollectionsKt.emptyList(), options3, null, null, 384, null));
        Function2 function24 = new Function2() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AuthorizeUseCase authorizeUseCaseIsEnabledMessageCompanion = RiskGeniusAuthorizeModule.IsEnabledMessageCompanion((Scope) obj, (DefinitionParameters) obj2);
                int i5 = ColorUtils + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return authorizeUseCaseIsEnabledMessageCompanion;
            }
        };
        Definitions definitions4 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition5 = scopeDSL.IsEnabledMessage;
        Options options4 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition5, new BeanDefinition(scopeDefinition5, Reflection.getOrCreateKotlinClass(AuthorizeUseCase.class), null, function24, Kind.Single, CollectionsKt.emptyList(), options4, null, null, 384, null));
        Function2 function25 = new Function2() { // from class: br.com.xpinc.riskgenius.authorize.di.RiskGeniusAuthorizeModule$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SetScheduledOrderUseCase setScheduledOrderUseCaseIsEnabledMessage;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                IsEnabledMessage = i3 % 128;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i3 % 2 == 0) {
                    setScheduledOrderUseCaseIsEnabledMessage = RiskGeniusAuthorizeModule.IsEnabledMessage(scope, definitionParameters);
                    int i4 = 95 / 0;
                } else {
                    setScheduledOrderUseCaseIsEnabledMessage = RiskGeniusAuthorizeModule.IsEnabledMessage(scope, definitionParameters);
                }
                int i5 = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return setScheduledOrderUseCaseIsEnabledMessage;
            }
        };
        Definitions definitions5 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition6 = scopeDSL.IsEnabledMessage;
        Options options5 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition6, new BeanDefinition(scopeDefinition6, Reflection.getOrCreateKotlinClass(SetScheduledOrderUseCase.class), null, function25, Kind.Single, CollectionsKt.emptyList(), options5, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        AuthorizeRequestCache authorizeRequestCache = (AuthorizeRequestCache) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 1134602259, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1134602257, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{scope, definitionParameters});
        int i3 = ColorUtils + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return authorizeRequestCache;
    }

    private static final SetScheduledOrderUseCase WakelockPlusApi(Scope scope, DefinitionParameters definitionParameters) {
        return (SetScheduledOrderUseCase) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 889112334, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -889112334, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{scope, definitionParameters});
    }

    private static final AuthorizeRequestCache ToggleMessage(Scope scope, DefinitionParameters definitionParameters) {
        return (AuthorizeRequestCache) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 1134602259, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1134602257, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{scope, definitionParameters});
    }

    public static /* synthetic */ AuthorizeRequestCache ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        return (AuthorizeRequestCache) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 1167436657, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1167436656, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{scope, definitionParameters});
    }

    public static /* synthetic */ AuthorizeApi ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeApi authorizeApiMessages_gKt = Messages_gKt(scope, definitionParameters);
        int i4 = FlutterError + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return authorizeApiMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(module);
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Module IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    public static /* synthetic */ AuthorizeRepository FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(scope, definitionParameters);
            obj.hashCode();
            throw null;
        }
        AuthorizeRepository authorizeRepositoryWakelockPlusApiCompanion = WakelockPlusApiCompanion(scope, definitionParameters);
        int i3 = ColorUtils + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return authorizeRepositoryWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ SetScheduledOrderUseCase IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SetScheduledOrderUseCase setScheduledOrderUseCase = (SetScheduledOrderUseCase) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), 889112334, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -889112334, SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{scope, definitionParameters});
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return setScheduledOrderUseCase;
    }

    public static /* synthetic */ AuthorizeUseCase IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeUseCase authorizeUseCaseToggleMessageCompanion = ToggleMessageCompanion(scope, definitionParameters);
        int i4 = ColorUtils + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return authorizeUseCaseToggleMessageCompanion;
    }
}
