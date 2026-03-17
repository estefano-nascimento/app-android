package br.com.xpinc.riskgenius.config.di;

import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.retrofit.CreateRetrofitKt;
import br.com.xpinc.riskgenius.library.retrofit.OkHttpClientBuilderKt;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig;
import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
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
import okhttp3.OkHttpClient;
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
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\f\u001a\u00020\t8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u0006\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/config/di/RiskGeniusNetworkModule;", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "IsEnabledMessage", "Lorg/koin/core/module/Module;", "Lkotlin/Lazy;", "()Lorg/koin/core/module/Module;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RiskGeniusNetworkModule implements RiskGeniusModuleProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpRiskGeniusConfig IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i);
        int i9 = ~i6;
        int i10 = ~(i9 | i);
        int i11 = i8 | i10;
        int i12 = ~i;
        int i13 = ~(i12 | i3);
        int i14 = (~(i6 | i7)) | i13 | i10;
        int i15 = (~(i9 | i3)) | (~(i12 | i9)) | i13;
        int i16 = i + i3 + i2 + ((-954185507) * i5) + (2055044340 * i4);
        int i17 = i16 * i16;
        int i18 = ((1110557339 * i) - 760807424) + ((-878567756) * i3) + ((-1537228134) * i11) + (i14 * 768614067) + (768614067 * i15) + ((-1647181824) * i2) + (1313472512 * i5) + (606601216 * i4) + ((-1232666624) * i17);
        int i19 = (i * 1290134917) + 267690129 + (i3 * 1290136780) + (i11 * (-1242)) + (i14 * 621) + (i15 * 621) + (i2 * 1290136159) + (i5 * 826674179) + (i4 * 1594648204) + (i17 * 572063744);
        return i18 + ((i19 * i19) * 607715328) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    public RiskGeniusNetworkModule(XpRiskGeniusConfig xpRiskGeniusConfig) {
        Intrinsics.checkNotNullParameter(xpRiskGeniusConfig, "");
        this.IsEnabledMessage = xpRiskGeniusConfig;
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 57;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return (Module) RiskGeniusNetworkModule.FlutterError(1963680283, new Object[]{this.IsEnabledMessage}, DecodedChar.FlutterError(), -1963680282, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider
    public final Module ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Module module = (Module) this.FlutterError.getValue();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Module ColorUtilsCompanion(final RiskGeniusNetworkModule riskGeniusNetworkModule) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusNetworkModule, "");
        Module moduleColorUtilsCompanion = ModuleKt.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws DefinitionOverrideException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    RiskGeniusNetworkModule.IsEnabledMessage(this.ColorUtils, (Module) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = RiskGeniusNetworkModule.IsEnabledMessage(this.ColorUtils, (Module) obj);
                int i4 = IsEnabledMessage + 81;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return moduleColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Moshi moshi = (Moshi) objArr[0];
        Scope scope = (Scope) objArr[1];
        DefinitionParameters definitionParameters = (DefinitionParameters) objArr[2];
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(scope, "");
            Intrinsics.checkNotNullParameter(definitionParameters, "");
            Intrinsics.checkNotNull(moshi);
            return moshi;
        }
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        Intrinsics.checkNotNull(moshi);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final XpRiskGeniusEnvironment ColorUtils(RiskGeniusNetworkModule riskGeniusNetworkModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusNetworkModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        XpRiskGeniusEnvironment xpRiskGeniusEnvironmentFlutterError = riskGeniusNetworkModule.IsEnabledMessage.ColorUtils().FlutterError();
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xpRiskGeniusEnvironmentFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Retrofit FlutterError(RiskGeniusNetworkModule riskGeniusNetworkModule, Moshi moshi, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusNetworkModule, "");
        Intrinsics.checkNotNullParameter(scope, "");
        Intrinsics.checkNotNullParameter(definitionParameters, "");
        OkHttpClient okHttpClientColorUtils = OkHttpClientBuilderKt.ColorUtils(riskGeniusNetworkModule.IsEnabledMessage);
        XpRiskGeniusConfig.XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfigColorUtils = riskGeniusNetworkModule.IsEnabledMessage.ColorUtils();
        Intrinsics.checkNotNull(moshi);
        Retrofit retrofitColorUtilsCompanion = CreateRetrofitKt.ColorUtilsCompanion(xpRiskGeniusNetworkConfigColorUtils, okHttpClientColorUtils, moshi);
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofitColorUtilsCompanion;
    }

    private static final Unit ColorUtils(final RiskGeniusNetworkModule riskGeniusNetworkModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(riskGeniusNetworkModule, "");
        Intrinsics.checkNotNullParameter(module, "");
        ScopeDefinition scopeDefinition = new ScopeDefinition(new TypeQualifier(Reflection.getOrCreateKotlinClass(XpRiskGeniusSdk.class)), false, null, 6, null);
        ScopeDSL scopeDSL = new ScopeDSL(scopeDefinition);
        final Moshi moshiIsEnabledMessage = riskGeniusNetworkModule.IsEnabledMessage.ColorUtils().IsEnabledMessage();
        if (moshiIsEnabledMessage == null) {
            moshiIsEnabledMessage = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
        }
        int iColorUtils = WebSocketReader.ColorUtils();
        int iColorUtils2 = WebSocketReader.ColorUtils();
        StringQualifier stringQualifier = (StringQualifier) QualifiersKt.IsEnabledMessageCompanion(iColorUtils, WebSocketReader.ColorUtils(), new Object[0], WebSocketReader.ColorUtils(), -1035976199, 1035976199, iColorUtils2);
        Function2 function2 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Moshi moshiFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    moshiFlutterError = RiskGeniusNetworkModule.FlutterError(moshiIsEnabledMessage, (Scope) obj, (DefinitionParameters) obj2);
                    int i4 = 41 / 0;
                } else {
                    moshiFlutterError = RiskGeniusNetworkModule.FlutterError(moshiIsEnabledMessage, (Scope) obj, (DefinitionParameters) obj2);
                }
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return moshiFlutterError;
            }
        };
        Definitions definitions = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition2 = scopeDSL.IsEnabledMessage;
        Options options = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition2, new BeanDefinition(scopeDefinition2, Reflection.getOrCreateKotlinClass(Moshi.class), stringQualifier, function2, Kind.Single, CollectionsKt.emptyList(), options, null, null, 384, null));
        StringQualifier stringQualifierToggleMessage = QualifiersKt.ToggleMessage();
        Function2 function22 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XpRiskGeniusEnvironment xpRiskGeniusEnvironmentFlutterError = RiskGeniusNetworkModule.FlutterError(this.IsEnabledMessage, (Scope) obj, (DefinitionParameters) obj2);
                int i5 = FlutterError + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return xpRiskGeniusEnvironmentFlutterError;
                }
                throw null;
            }
        };
        Definitions definitions2 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition3 = scopeDSL.IsEnabledMessage;
        Options options2 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition3, new BeanDefinition(scopeDefinition3, Reflection.getOrCreateKotlinClass(XpRiskGeniusEnvironment.class), stringQualifierToggleMessage, function22, Kind.Single, CollectionsKt.emptyList(), options2, null, null, 384, null));
        StringQualifier stringQualifierMessages_gKt = QualifiersKt.Messages_gKt();
        Function2 function23 = new Function2() { // from class: br.com.xpinc.riskgenius.config.di.RiskGeniusNetworkModule$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RiskGeniusNetworkModule riskGeniusNetworkModule2 = this.IsEnabledMessage;
                if (i4 != 0) {
                    return RiskGeniusNetworkModule.ColorUtils(riskGeniusNetworkModule2, moshiIsEnabledMessage, (Scope) obj, (DefinitionParameters) obj2);
                }
                RiskGeniusNetworkModule.ColorUtils(riskGeniusNetworkModule2, moshiIsEnabledMessage, (Scope) obj, (DefinitionParameters) obj2);
                throw null;
            }
        };
        Definitions definitions3 = Definitions.INSTANCE;
        ScopeDefinition scopeDefinition4 = scopeDSL.IsEnabledMessage;
        Options options3 = new Options(false, false);
        ScopeDefinition.ColorUtils(scopeDefinition4, new BeanDefinition(scopeDefinition4, Reflection.getOrCreateKotlinClass(Retrofit.class), stringQualifierMessages_gKt, function23, Kind.Single, CollectionsKt.emptyList(), options3, null, null, 384, null));
        module.IsEnabledMessageCompanion.add(scopeDefinition);
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RiskGeniusNetworkModule riskGeniusNetworkModule = (RiskGeniusNetworkModule) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(riskGeniusNetworkModule);
        }
        ColorUtilsCompanion(riskGeniusNetworkModule);
        throw null;
    }

    private static final Moshi IsEnabledMessageCompanion(Moshi moshi, Scope scope, DefinitionParameters definitionParameters) {
        return (Moshi) FlutterError(-822459472, new Object[]{moshi, scope, definitionParameters}, DecodedChar.FlutterError(), 822459472, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static /* synthetic */ XpRiskGeniusEnvironment FlutterError(RiskGeniusNetworkModule riskGeniusNetworkModule, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(riskGeniusNetworkModule, scope, definitionParameters);
        }
        ColorUtils(riskGeniusNetworkModule, scope, definitionParameters);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(RiskGeniusNetworkModule riskGeniusNetworkModule, Module module) throws DefinitionOverrideException {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(riskGeniusNetworkModule, module);
        int i4 = FlutterError + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Retrofit ColorUtils(RiskGeniusNetworkModule riskGeniusNetworkModule, Moshi moshi, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitFlutterError = FlutterError(riskGeniusNetworkModule, moshi, scope, definitionParameters);
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return retrofitFlutterError;
    }

    public static /* synthetic */ Moshi FlutterError(Moshi moshi, Scope scope, DefinitionParameters definitionParameters) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Moshi moshi2 = (Moshi) FlutterError(-822459472, new Object[]{moshi, scope, definitionParameters}, DecodedChar.FlutterError(), 822459472, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
        int i4 = FlutterError + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
        return moshi2;
    }

    public static /* synthetic */ Module IsEnabledMessageCompanion(RiskGeniusNetworkModule riskGeniusNetworkModule) {
        return (Module) FlutterError(1963680283, new Object[]{riskGeniusNetworkModule}, DecodedChar.FlutterError(), -1963680282, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }
}
