package br.com.xpinc.finance.pix.di;

import br.com.xpinc.finance.appconfig.firebase.pix.IPixDictApiGeeFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.PixDictApiGeeFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.IPixTransferFlowInFlutterFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.ISummaryScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.PixTransferFlowInFlutterFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.pix.new_experience.SummaryScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.pix.PixInterceptor;
import br.com.xpinc.finance.pix.di.PixModuleBuilder;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitBrandApiGee;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.ICoroutineNetworkHelper;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import br.com.xpinc.pix.pix_service.api.IPixApiGeeService;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.api.PixService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.util.Objects;
import java.util.UUID;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/pix/di/PixModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_service/api/CoroutineNetworkHelper;", "p0", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "FlutterError", "(Lbr/com/xpinc/pix/pix_service/api/CoroutineNetworkHelper;)Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/PixDictApiGeeFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/IPixDictApiGeeFeatureToggle;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/appconfig/firebase/pix/PixDictApiGeeFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/pix/IPixDictApiGeeFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/SummaryScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/ISummaryScreenInFlutterFeatureToggle;", "ColorUtils", "(Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/SummaryScreenInFlutterFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/ISummaryScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/PixTransferFlowInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/IPixTransferFlowInFlutterFeatureToggle;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/PixTransferFlowInFlutterFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/pix/new_experience/IPixTransferFlowInFlutterFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixModuleBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Binds
    public abstract ISummaryScreenInFlutterFeatureToggle ColorUtils(SummaryScreenInFlutterFeatureToggle p0);

    @Binds
    public abstract IPixTransferFlowInFlutterFeatureToggle ColorUtilsCompanion(PixTransferFlowInFlutterFeatureToggle p0);

    @Binds
    public abstract ICoroutineNetworkHelper FlutterError(CoroutineNetworkHelper p0);

    @Binds
    public abstract IPixDictApiGeeFeatureToggle IsEnabledMessage(PixDictApiGeeFeatureToggle p0);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/pix/di/PixModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;", "p0", "Lretrofit2/Retrofit;", "p1", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;Lretrofit2/Retrofit;)Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_service/api/ICoroutineNetworkHelper;Lretrofit2/Retrofit;)Lbr/com/xpinc/pix/pix_service/api/IPixApiGeeRequestHandler;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)Lretrofit2/Retrofit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IPixRequestHandler ColorUtils(ICoroutineNetworkHelper p0, Retrofit p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object objIsEnabledMessage = p1.IsEnabledMessage(PixService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            IPixRequestHandler.PixRequestHandler pixRequestHandler = new IPixRequestHandler.PixRequestHandler((PixService) objIsEnabledMessage, p0, Dispatchers.IsEnabledMessageCompanion());
            int i2 = IsEnabledMessageCompanion + 55;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return pixRequestHandler;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final IPixApiGeeRequestHandler IsEnabledMessage(ICoroutineNetworkHelper p0, @CommonsRetrofitBrandApiGee Retrofit p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object objIsEnabledMessage = p1.IsEnabledMessage(IPixApiGeeService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = new IPixApiGeeRequestHandler.PixApiGeeRequestHandler((IPixApiGeeService) objIsEnabledMessage, p0, Dispatchers.IsEnabledMessageCompanion());
            int i2 = FlutterError + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return pixApiGeeRequestHandler;
        }

        private static final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i4 = FlutterError + 41;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return string;
        }

        private static final Unit IsEnabledMessageCompanion(PixInterceptor pixInterceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 37;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(pixInterceptor, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.addInterceptor(pixInterceptor);
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(pixInterceptor, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.addInterceptor(pixInterceptor);
            Unit unit = Unit.INSTANCE;
            throw null;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper p0, UserSessionManager p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            final PixInterceptor pixInterceptor = new PixInterceptor(new Function0() { // from class: br.com.xpinc.finance.pix.di.PixModuleBuilder$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 39;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        return PixModuleBuilder.Companion.IsEnabledMessageCompanion();
                    }
                    PixModuleBuilder.Companion.IsEnabledMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }, p1.ColorUtilsCompanion());
            final OkHttpClient okHttpClientIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.pix.di.PixModuleBuilder$Companion$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 7;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = PixModuleBuilder.Companion.ColorUtils(pixInterceptor, (OkHttpClient.Builder) obj);
                    int i5 = FlutterError + 109;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return unitColorUtils;
                }
            });
            Retrofit retrofitIsEnabledMessage = p0.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.finance.pix.di.PixModuleBuilder$Companion$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 73;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    OkHttpClient okHttpClient = okHttpClientIsEnabledMessageCompanion;
                    Retrofit.Builder builder = (Retrofit.Builder) obj;
                    if (i4 != 0) {
                        return PixModuleBuilder.Companion.IsEnabledMessage(okHttpClient, builder);
                    }
                    PixModuleBuilder.Companion.IsEnabledMessage(okHttpClient, builder);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return retrofitIsEnabledMessage;
            }
            throw null;
        }

        private static final Unit ColorUtils(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(okHttpClient, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
                Unit unit = Unit.INSTANCE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(okHttpClient, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
            Unit unit2 = Unit.INSTANCE;
            int i3 = FlutterError + 57;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 91 / 0;
            }
            return unit2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit ColorUtils(PixInterceptor pixInterceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = FlutterError + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pixInterceptor, builder);
            int i4 = IsEnabledMessageCompanion + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return unitIsEnabledMessageCompanion;
            }
            throw null;
        }

        public static /* synthetic */ Unit IsEnabledMessage(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtils(okHttpClient, builder);
            }
            ColorUtils(okHttpClient, builder);
            throw null;
        }

        public static /* synthetic */ String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion();
                throw null;
            }
            String strColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = IsEnabledMessageCompanion + 23;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 34 / 0;
            }
            return strColorUtilsCompanion;
        }
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Retrofit IsEnabledMessage(CommonsNetworkWrapper commonsNetworkWrapper, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(commonsNetworkWrapper, userSessionManager);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return retrofitIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final IPixRequestHandler ColorUtilsCompanion(ICoroutineNetworkHelper iCoroutineNetworkHelper, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler iPixRequestHandlerColorUtils = INSTANCE.ColorUtils(iCoroutineNetworkHelper, retrofit);
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return iPixRequestHandlerColorUtils;
    }

    @Provides
    @JvmStatic
    public static final IPixApiGeeRequestHandler IsEnabledMessageCompanion(ICoroutineNetworkHelper iCoroutineNetworkHelper, @CommonsRetrofitBrandApiGee Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IPixApiGeeRequestHandler iPixApiGeeRequestHandlerIsEnabledMessage = INSTANCE.IsEnabledMessage(iCoroutineNetworkHelper, retrofit);
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iPixApiGeeRequestHandlerIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 107;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 84 / 0;
        }
    }
}
