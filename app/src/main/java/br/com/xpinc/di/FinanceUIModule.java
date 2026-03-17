package br.com.xpinc.di;

import android.content.Context;
import br.com.xpinc.di.FinanceUIModule;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.digitalaccount.service.DigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.api.DigitalAccountApiGeeService;
import br.com.xpinc.finance.digitalaccount.service.api.DigitalAccountService;
import br.com.xpinc.finance.financecomponents.patterns.facade.ISchedulersFacade;
import br.com.xpinc.finance.financecomponents.patterns.facade.SchedulersFacade;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.network.di.qualifiers.CommonsRetrofitApiGee;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsUserInterceptor;
import br.com.xpinc.mobile.commons.network.wrapper.CommonsNetworkWrapper;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.util.Objects;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/di/FinanceUIModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/patterns/facade/SchedulersFacade;", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/financecomponents/patterns/facade/SchedulersFacade;)Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IsFlutterHomeEnabledFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IsFlutterHomeEnabledFeatureToggle;)Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FinanceUIModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IIsFlutterHomeEnabledFeatureToggle ColorUtilsCompanion(IsFlutterHomeEnabledFeatureToggle p0);

    @Binds
    public abstract ISchedulersFacade IsEnabledMessage(SchedulersFacade p0);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0007\u0010\u0010J!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000e2\b\b\u0001\u0010\u000b\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/di/FinanceUIModule$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "Lretrofit2/Retrofit;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/network/wrapper/CommonsNetworkWrapper;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)Lretrofit2/Retrofit;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;Lretrofit2/Retrofit;)Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
            int i7 = ~i4;
            int i8 = ~i6;
            int i9 = ~(i7 | i8);
            int i10 = ~(i3 | i6);
            int i11 = i9 | i10;
            int i12 = i9 | (~(i4 | i6)) | i10;
            int i13 = (~(i6 | i4 | i3)) | (~(i8 | (~i3)));
            int i14 = i4 + i3 + i2 + ((-2005657349) * i) + (1476006321 * i5);
            int i15 = i14 * i14;
            int i16 = ((583353605 * i4) - 1319501824) + (407026429 * i3) + ((-176327176) * i11) + (i12 * (-2059320060)) + ((-2059320060) * i13) + ((-1652293632) * i2) + ((-798228480) * i) + ((-1404829696) * i5) + ((-1043726336) * i15);
            int i17 = (i4 * 961754349) + 784684277 + (i3 * 961754277) + (i11 * (-72)) + (i12 * 36) + (i13 * 36) + (i2 * 961754313) + (i * (-1264871149)) + (i5 * 72538105) + (i15 * 798621696);
            return i16 + ((i17 * i17) * (-1437204480)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
        }

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(Context p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(p0, "scheme_app");
            if (strIsEnabledMessageCompanion != null) {
                return strIsEnabledMessageCompanion;
            }
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return "";
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final Unit ColorUtils(SelectedEnvironment selectedEnvironment, CommonsUserInterceptor commonsUserInterceptor, OkHttpClient.Builder builder) {
            HttpLoggingInterceptor.Level level;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(selectedEnvironment, "");
            Intrinsics.checkNotNullParameter(commonsUserInterceptor, "");
            Intrinsics.checkNotNullParameter(builder, "");
            if (selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.FlutterError || selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.IsEnabledMessageCompanion) {
                builder.addInterceptor(commonsUserInterceptor);
            }
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            if (selectedEnvironment.IsEnabledMessageCompanion().WakelockPlusApiCompanion()) {
                int i4 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    HttpLoggingInterceptor.Level level2 = HttpLoggingInterceptor.Level.BODY;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                level = HttpLoggingInterceptor.Level.BODY;
            } else {
                level = HttpLoggingInterceptor.Level.NONE;
                int i5 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
            httpLoggingInterceptor.setLevel(level);
            builder.addInterceptor(httpLoggingInterceptor);
            return Unit.INSTANCE;
        }

        private static final Unit IsEnabledMessageCompanion(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(okHttpClient, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
                return Unit.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(okHttpClient, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Retrofit IsEnabledMessage(CommonsNetworkWrapper p0, final SelectedEnvironment p1, CustomerCache p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            final CommonsUserInterceptor commonsUserInterceptor = new CommonsUserInterceptor(p1, p2);
            final OkHttpClient okHttpClientIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.di.FinanceUIModule$Companion$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 121;
                    ColorUtilsCompanion = i3 % 128;
                    Object obj2 = null;
                    if (i3 % 2 == 0) {
                        FinanceUIModule.Companion.IsEnabledMessage(p1, commonsUserInterceptor, (OkHttpClient.Builder) obj);
                        throw null;
                    }
                    Unit unitIsEnabledMessage = FinanceUIModule.Companion.IsEnabledMessage(p1, commonsUserInterceptor, (OkHttpClient.Builder) obj);
                    int i4 = FlutterError + 3;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return unitIsEnabledMessage;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
            Retrofit retrofitIsEnabledMessage = p0.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.di.FinanceUIModule$Companion$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 79;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    OkHttpClient okHttpClient = okHttpClientIsEnabledMessageCompanion;
                    Retrofit.Builder builder = (Retrofit.Builder) obj;
                    if (i4 != 0) {
                        return FinanceUIModule.Companion.IsEnabledMessage(okHttpClient, builder);
                    }
                    Unit unitIsEnabledMessage = FinanceUIModule.Companion.IsEnabledMessage(okHttpClient, builder);
                    int i5 = 63 / 0;
                    return unitIsEnabledMessage;
                }
            });
            int i2 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return retrofitIsEnabledMessage;
        }

        private static final Unit FlutterError(SelectedEnvironment selectedEnvironment, CommonsUserInterceptor commonsUserInterceptor, OkHttpClient.Builder builder) {
            HttpLoggingInterceptor.Level level;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(selectedEnvironment, "");
            Intrinsics.checkNotNullParameter(commonsUserInterceptor, "");
            Intrinsics.checkNotNullParameter(builder, "");
            if (selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.FlutterError || selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.IsEnabledMessageCompanion) {
                builder.addInterceptor(commonsUserInterceptor);
                int i4 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            if (selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() != EnvironmentType.ColorUtils) {
                HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
                if (selectedEnvironment.IsEnabledMessageCompanion().WakelockPlusApiCompanion()) {
                    int i6 = IsEnabledMessage + 123;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    level = HttpLoggingInterceptor.Level.HEADERS;
                } else {
                    level = HttpLoggingInterceptor.Level.NONE;
                }
                httpLoggingInterceptor.setLevel(level);
                builder.addInterceptor(httpLoggingInterceptor);
                int i8 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
            return Unit.INSTANCE;
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            OkHttpClient okHttpClient = (OkHttpClient) objArr[0];
            Retrofit.Builder builder = (Retrofit.Builder) objArr[1];
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(okHttpClient, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            Intrinsics.checkNotNullParameter(okHttpClient, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(okHttpClient, "client == null"), "factory == null");
            Unit unit2 = Unit.INSTANCE;
            int i3 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return unit2;
            }
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            CommonsNetworkWrapper commonsNetworkWrapper = (CommonsNetworkWrapper) objArr[1];
            final SelectedEnvironment selectedEnvironment = (SelectedEnvironment) objArr[2];
            CustomerCache customerCache = (CustomerCache) objArr[3];
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(commonsNetworkWrapper, "");
            Intrinsics.checkNotNullParameter(selectedEnvironment, "");
            Intrinsics.checkNotNullParameter(customerCache, "");
            final CommonsUserInterceptor commonsUserInterceptor = new CommonsUserInterceptor(selectedEnvironment, customerCache);
            final OkHttpClient okHttpClientIsEnabledMessageCompanion = commonsNetworkWrapper.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.di.FinanceUIModule$Companion$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 113;
                    IsEnabledMessage = i3 % 128;
                    Object obj2 = null;
                    if (i3 % 2 != 0) {
                        FinanceUIModule.Companion.ColorUtilsCompanion(selectedEnvironment, commonsUserInterceptor, (OkHttpClient.Builder) obj);
                        throw null;
                    }
                    Unit unitColorUtilsCompanion = FinanceUIModule.Companion.ColorUtilsCompanion(selectedEnvironment, commonsUserInterceptor, (OkHttpClient.Builder) obj);
                    int i4 = IsEnabledMessage + 35;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        return unitColorUtilsCompanion;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
            Retrofit retrofitFlutterError = commonsNetworkWrapper.FlutterError(new Function1() { // from class: br.com.xpinc.di.FinanceUIModule$Companion$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 63;
                    FlutterError = i3 % 128;
                    if (i3 % 2 != 0) {
                        FinanceUIModule.Companion.ColorUtilsCompanion(okHttpClientIsEnabledMessageCompanion, (Retrofit.Builder) obj);
                        throw null;
                    }
                    Unit unitColorUtilsCompanion = FinanceUIModule.Companion.ColorUtilsCompanion(okHttpClientIsEnabledMessageCompanion, (Retrofit.Builder) obj);
                    int i4 = ColorUtils + 51;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return unitColorUtilsCompanion;
                }
            });
            int i2 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return retrofitFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final IDigitalAccountRequestHandler ColorUtilsCompanion(Retrofit p0, @CommonsRetrofitApiGee Retrofit p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(DigitalAccountService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            Object objIsEnabledMessage2 = p1.IsEnabledMessage(DigitalAccountApiGeeService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            DigitalAccountRequestHandler digitalAccountRequestHandler = new DigitalAccountRequestHandler((DigitalAccountService) objIsEnabledMessage, (DigitalAccountApiGeeService) objIsEnabledMessage2);
            int i2 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return digitalAccountRequestHandler;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final Retrofit IsEnabledMessageCompanion(CommonsNetworkWrapper p0, SelectedEnvironment p1, CustomerCache p2) {
            return (Retrofit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this, p0, p1, p2}, 405616182, -405616181, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage());
        }

        private static final Unit ColorUtils(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{okHttpClient, builder}, -1118823687, 1118823687, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit IsEnabledMessage(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(okHttpClient, builder);
            int i4 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 57 / 0;
            }
            return unitIsEnabledMessageCompanion;
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(OkHttpClient okHttpClient, Retrofit.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (Unit) IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{okHttpClient, builder}, -1118823687, 1118823687, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage());
            }
            int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Unit ColorUtilsCompanion(SelectedEnvironment selectedEnvironment, CommonsUserInterceptor commonsUserInterceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Unit unitFlutterError = FlutterError(selectedEnvironment, commonsUserInterceptor, builder);
            int i4 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return unitFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Unit IsEnabledMessage(SelectedEnvironment selectedEnvironment, CommonsUserInterceptor commonsUserInterceptor, OkHttpClient.Builder builder) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = ColorUtils(selectedEnvironment, commonsUserInterceptor, builder);
            int i4 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 54 / 0;
            }
            return unitColorUtils;
        }
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Retrofit IsEnabledMessage(CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(commonsNetworkWrapper, selectedEnvironment, customerCache);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Retrofit retrofitIsEnabledMessage = INSTANCE.IsEnabledMessage(commonsNetworkWrapper, selectedEnvironment, customerCache);
        int i3 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return retrofitIsEnabledMessage;
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final Retrofit FlutterError(CommonsNetworkWrapper commonsNetworkWrapper, SelectedEnvironment selectedEnvironment, CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofit = (Retrofit) Companion.IsEnabledMessageCompanion(ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{INSTANCE, commonsNetworkWrapper, selectedEnvironment, customerCache}, 405616182, -405616181, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return retrofit;
    }

    @Provides
    @JvmStatic
    public static final IDigitalAccountRequestHandler ColorUtils(Retrofit retrofit, @CommonsRetrofitApiGee Retrofit retrofit3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IDigitalAccountRequestHandler iDigitalAccountRequestHandlerColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit, retrofit3);
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iDigitalAccountRequestHandlerColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(context);
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 97;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
