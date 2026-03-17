package br.com.xpinc.riskgenius.geniusoffline.di;

import android.content.res.Resources;
import br.com.xpinc.riskgenius.availability.IsRiskGeniusEnabledUseCase;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepository;
import br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepositoryImpl;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepositoryImpl;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSource;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSourceLocal;
import br.com.xpinc.riskgenius.remoteconfig.datasource.RiskGeniusRemoteConfigDataSourceRemote;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.AbstractC0374c;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\u000e\u001a\u00020\t8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusoffline/di/GeniusOfflineModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "ColorUtils", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "FlutterError", "Lorg/koin/core/module/Module;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lorg/koin/core/module/Module;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeniusOfflineModule implements RiskGeniusModuleProvider {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) throws DefinitionOverrideException {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~i) | i8;
        int i10 = i7 | (~i9);
        int i11 = i | i8;
        int i12 = ~(i9 | i6);
        int i13 = i3 + i6 + i2 + (1075552530 * i4) + ((-1519595880) * i5);
        int i14 = i13 * i13;
        int i15 = (i3 * 251836610) + 257048825 + (i6 * 251838484) + (i10 * 937) + (i11 * (-937)) + (i12 * 937) + (251837547 * i2) + (1710852742 * i4) + ((-1855850104) * i5) + (i14 * (-1244921856));
        int i16 = (((-1050772794) * i3) - 1639710720) + ((-2116975300) * i6) + (i10 * (-533101253)) + (533101253 * i11) + ((-533101253) * i12) + ((-1583874048) * i2) + ((-189792256) * i4) + (1111490560 * i5) + (1415839744 * i14) + (i15 * i15 * (-1300496384));
        if (i16 != 1) {
            return i16 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        final GeniusOfflineModule geniusOfflineModule = (GeniusOfflineModule) objArr[0];
        Module module = (Module) objArr[1];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(geniusOfflineModule, "");
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        StringQualifier stringQualifierIsEnabledMessageCompanion = GeniusOfflineModuleKt.IsEnabledMessageCompanion();
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i18 = 2 % 2;
                int i19 = ColorUtils + 23;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
                RiskGeniusRemoteConfigDataSource riskGeniusRemoteConfigDataSourceIsEnabledMessage = GeniusOfflineModule.IsEnabledMessage((Scope) obj, (DefinitionParameters) obj2);
                int i21 = ColorUtils + 93;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 == 0) {
                    int i22 = 47 / 0;
                }
                return riskGeniusRemoteConfigDataSourceIsEnabledMessage;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigDataSource.class), stringQualifierIsEnabledMessageCompanion, function2, Kind.Single, CollectionsKt.emptyList(), new Options(false, false), null, null, 384, null));
        StringQualifier stringQualifierIsEnabledMessage = GeniusOfflineModuleKt.IsEnabledMessage();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i18 = 2 % 2;
                int i19 = ColorUtils + 47;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                GeniusOfflineModule geniusOfflineModule2 = this.FlutterError;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i20 != 0) {
                    return GeniusOfflineModule.IsEnabledMessage(geniusOfflineModule2, scope, definitionParameters);
                }
                GeniusOfflineModule.IsEnabledMessage(geniusOfflineModule2, scope, definitionParameters);
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigDataSource.class), stringQualifierIsEnabledMessage, function22, Kind.Single, CollectionsKt.emptyList(), new Options(false, false), null, null, 384, null));
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i18 = 2 % 2;
                int i19 = ColorUtilsCompanion + 61;
                FlutterError = i19 % 128;
                int i20 = i19 % 2;
                GeniusOfflineContentRepository geniusOfflineContentRepositoryColorUtils = GeniusOfflineModule.ColorUtils((Scope) obj, (DefinitionParameters) obj2);
                int i21 = FlutterError + 67;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 == 0) {
                    return geniusOfflineContentRepositoryColorUtils;
                }
                throw null;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = scopeDSL.IsEnabledMessage;
        ScopeDefinition.ColorUtils(scopeDefinition4, new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(GeniusOfflineContentRepository.class), null, function23, Kind.Single, CollectionsKt.emptyList(), new Options(false, false), null, null, 384, null));
        Function2 function24 = new Function2() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i18 = 2 % 2;
                int i19 = ColorUtils + 29;
                IsEnabledMessage = i19 % 128;
                int i20 = i19 % 2;
                RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepository = (RiskGeniusRemoteConfigRepository) GeniusOfflineModule.ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1844167622, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1844167622, new Object[]{(Scope) obj, (DefinitionParameters) obj2});
                int i21 = ColorUtils + 45;
                IsEnabledMessage = i21 % 128;
                int i22 = i21 % 2;
                return riskGeniusRemoteConfigRepository;
            }
        };
        Definitions definitions4 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition5 = scopeDSL.IsEnabledMessage;
        ScopeDefinition.ColorUtils(scopeDefinition5, new BeanDefinition(scopeDefinition5, Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigRepository.class), null, function24, Kind.Single, CollectionsKt.emptyList(), new Options(false, false), null, null, 384, null));
        Function2 function25 = new Function2() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 61;
                ColorUtils = i19 % 128;
                Object obj3 = null;
                Scope scope = (Scope) obj;
                DefinitionParameters definitionParameters = (DefinitionParameters) obj2;
                if (i19 % 2 != 0) {
                    throw null;
                }
                IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase = (IsRiskGeniusEnabledUseCase) GeniusOfflineModule.ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1384060664, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1384060662, new Object[]{scope, definitionParameters});
                int i20 = ColorUtils + 23;
                IsEnabledMessage = i20 % 128;
                if (i20 % 2 != 0) {
                    return isRiskGeniusEnabledUseCase;
                }
                obj3.hashCode();
                throw null;
            }
        };
        Definitions definitions5 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition6 = scopeDSL.IsEnabledMessage;
        ScopeDefinition.ColorUtils(scopeDefinition6, new BeanDefinition(scopeDefinition6, Reflection.getOrCreateKotlinClass(IsRiskGeniusEnabledUseCase.class), null, function25, Kind.Single, CollectionsKt.emptyList(), new Options(false, false), null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i18 = ColorUtilsCompanion + 77;
        FlutterError = i18 % 128;
        int i19 = i18 % 2;
        return unit;
    }

    public GeniusOfflineModule(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                GeniusOfflineModule geniusOfflineModule = this.FlutterError;
                if (i3 == 0) {
                    return GeniusOfflineModule.ColorUtils(geniusOfflineModule);
                }
                GeniusOfflineModule.ColorUtils(geniusOfflineModule);
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.IsEnabledMessage.getValue();
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module ColorUtilsCompanion(final GeniusOfflineModule geniusOfflineModule) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(geniusOfflineModule, "");
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.geniusoffline.di.GeniusOfflineModule$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                GeniusOfflineModule geniusOfflineModule2 = this.ColorUtilsCompanion;
                Module module = (Module) obj;
                if (i4 != 0) {
                    return GeniusOfflineModule.FlutterError(geniusOfflineModule2, module);
                }
                GeniusOfflineModule.FlutterError(geniusOfflineModule2, module);
                throw null;
            }
        });
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return moduleColorUtilsCompanion;
    }

    private static final RiskGeniusRemoteConfigDataSource FlutterError(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        RiskGeniusRemoteConfigDataSourceLocal riskGeniusRemoteConfigDataSourceLocal = new RiskGeniusRemoteConfigDataSourceLocal((Resources) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Resources.class), QualifiersKt.ToggleMessageCompanion(), null));
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigDataSourceLocal;
    }

    private static final RiskGeniusRemoteConfigDataSource IsEnabledMessageCompanion(GeniusOfflineModule geniusOfflineModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(geniusOfflineModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Scope scope2 = (Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null);
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        JsonAdapter jsonAdapterAdapter = ((Moshi) scope2.ColorUtils(Reflection.getOrCreateKotlinClass(Moshi.class), (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1035976199, 1035976199, iColorUtils2), null)).adapter(RiskGeniusRemoteConfigContentVO.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        RiskGeniusRemoteConfigDataSourceRemote riskGeniusRemoteConfigDataSourceRemote = new RiskGeniusRemoteConfigDataSourceRemote(jsonAdapterAdapter, geniusOfflineModule.FlutterError);
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigDataSourceRemote;
    }

    private static final GeniusOfflineContentRepository ToggleMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        GeniusOfflineContentRepositoryImpl geniusOfflineContentRepositoryImpl = new GeniusOfflineContentRepositoryImpl((Resources) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(Resources.class), QualifiersKt.ToggleMessageCompanion(), null));
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return geniusOfflineContentRepositoryImpl;
        }
        throw null;
    }

    private static final RiskGeniusRemoteConfigRepository WakelockPlusApiCompanion(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        RiskGeniusRemoteConfigRepositoryImpl riskGeniusRemoteConfigRepositoryImpl = new RiskGeniusRemoteConfigRepositoryImpl((RiskGeniusRemoteConfigDataSource) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigDataSource.class), GeniusOfflineModuleKt.IsEnabledMessage(), null), (RiskGeniusRemoteConfigDataSource) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigDataSource.class), GeniusOfflineModuleKt.IsEnabledMessageCompanion(), null));
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusRemoteConfigRepositoryImpl;
    }

    private static final IsRiskGeniusEnabledUseCase ToggleMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCase = new IsRiskGeniusEnabledUseCase((RiskGeniusRemoteConfigRepository) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), QualifiersKt.WakelockPlusApi(), null)).ColorUtils(Reflection.getOrCreateKotlinClass(RiskGeniusRemoteConfigRepository.class), null, null));
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return isRiskGeniusEnabledUseCase;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsRiskGeniusEnabledUseCase isRiskGeniusEnabledUseCaseToggleMessage = ToggleMessage(scope, definitionParameters);
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return isRiskGeniusEnabledUseCaseToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Scope scope = (Scope) objArr[0];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepositoryWakelockPlusApiCompanion = WakelockPlusApiCompanion(scope, definitionParameters);
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        int i5 = FlutterError + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return riskGeniusRemoteConfigRepositoryWakelockPlusApiCompanion;
    }

    private static final Unit IsEnabledMessageCompanion(GeniusOfflineModule geniusOfflineModule, Module module) {
        return (Unit) ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1769980756, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1769980757, new Object[]{geniusOfflineModule, module});
    }

    public static /* synthetic */ IsRiskGeniusEnabledUseCase ColorUtilsCompanion(Scope scope, DefinitionParameters definitionParameters) {
        return (IsRiskGeniusEnabledUseCase) ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1384060664, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1384060662, new Object[]{scope, definitionParameters});
    }

    public static /* synthetic */ Module ColorUtils(GeniusOfflineModule geniusOfflineModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Module moduleColorUtilsCompanion = ColorUtilsCompanion(geniusOfflineModule);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        int i5 = FlutterError + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return moduleColorUtilsCompanion;
    }

    public static /* synthetic */ RiskGeniusRemoteConfigRepository IsEnabledMessageCompanion(Scope scope, DefinitionParameters definitionParameters) {
        return (RiskGeniusRemoteConfigRepository) ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1844167622, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1844167622, new Object[]{scope, definitionParameters});
    }

    public static /* synthetic */ GeniusOfflineContentRepository ColorUtils(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(scope, definitionParameters);
            throw null;
        }
        GeniusOfflineContentRepository geniusOfflineContentRepositoryToggleMessageCompanion = ToggleMessageCompanion(scope, definitionParameters);
        int i3 = ColorUtilsCompanion + 109;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 29 / 0;
        }
        return geniusOfflineContentRepositoryToggleMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(GeniusOfflineModule geniusOfflineModule, Module module) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1769980756, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1769980757, new Object[]{geniusOfflineModule, module});
        }
        throw null;
    }

    public static /* synthetic */ RiskGeniusRemoteConfigDataSource IsEnabledMessage(Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(scope, definitionParameters);
        }
        FlutterError(scope, definitionParameters);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RiskGeniusRemoteConfigDataSource IsEnabledMessage(GeniusOfflineModule geniusOfflineModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(geniusOfflineModule, scope, definitionParameters);
        }
        IsEnabledMessageCompanion(geniusOfflineModule, scope, definitionParameters);
        throw null;
    }
}
