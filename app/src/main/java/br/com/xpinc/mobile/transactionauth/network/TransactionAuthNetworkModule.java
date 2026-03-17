package br.com.xpinc.mobile.transactionauth.network;

import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.OitiUrlQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.RetrofitQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.TransactionAuthBioEnviromentQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.TransactionAuthMoshiQualifier;
import br.com.xpinc.mobile.transactionauth.core.di.qualifier.network.TransactionAuthOkHttpQualifier;
import br.com.xpinc.mobile.transactionauth.network.core.SubscriptionsInterceptor;
import br.com.xpinc.mobile.transactionauth.network.enviroment.BiometricEnviroment;
import br.com.xpinc.mobile.transactionauth.network.enviroment.TransactionAuthenticationEnvironment;
import br.com.xpinc.mobile.transactionauth.network.interceptor.TransactionAuthenticationInterceptor;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.squareup.moshi.Moshi;
import dagger.Module;
import dagger.Provides;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0011\u001a\u00020\u00142\b\b\u0001\u0010\u0005\u001a\u00020\u00102\b\b\u0001\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\u000f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0011\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/TransactionAuthNetworkModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;)Ljava/lang/String;", "Lokhttp3/Interceptor;", "p1", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p2", "Lokhttp3/OkHttpClient;", "ColorUtils", "(Lokhttp3/Interceptor;Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)Lokhttp3/OkHttpClient;", "Lcom/squareup/moshi/Moshi;", "Lretrofit2/Retrofit;", "(Lokhttp3/OkHttpClient;Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;Lcom/squareup/moshi/Moshi;)Lretrofit2/Retrofit;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class TransactionAuthNetworkModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @TransactionAuthBioEnviromentQualifier
    public final BiometricEnviroment IsEnabledMessageCompanion(SelectedEnvironment p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.ColorUtils) {
            TransactionAuthenticationEnvironment transactionAuthenticationEnvironment = TransactionAuthenticationEnvironment.INSTANCE;
            return TransactionAuthenticationEnvironment.IsEnabledMessage();
        }
        if (p0.IsEnabledMessageCompanion().ToggleMessage() != EnvironmentType.ColorUtilsCompanion) {
            TransactionAuthenticationEnvironment transactionAuthenticationEnvironment2 = TransactionAuthenticationEnvironment.INSTANCE;
            return TransactionAuthenticationEnvironment.FlutterError();
        }
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        TransactionAuthenticationEnvironment transactionAuthenticationEnvironment3 = TransactionAuthenticationEnvironment.INSTANCE;
        BiometricEnviroment biometricEnviromentColorUtilsCompanion = TransactionAuthenticationEnvironment.ColorUtilsCompanion();
        int i6 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return biometricEnviromentColorUtilsCompanion;
        }
        int i7 = 4 % 5;
        return biometricEnviromentColorUtilsCompanion;
    }

    @Provides
    @OitiUrlQualifier
    public final String IsEnabledMessage(@TransactionAuthBioEnviromentQualifier BiometricEnviroment p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessage = p0.IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 89 / 0;
        }
        return strIsEnabledMessage;
    }

    @Provides
    @TransactionAuthOkHttpQualifier
    public final OkHttpClient ColorUtils(Interceptor p0, @TransactionAuthBioEnviromentQualifier BiometricEnviroment p1, BearerProviderSession p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        SubscriptionsInterceptor subscriptionsInterceptor = new SubscriptionsInterceptor(p1.FlutterError());
        TransactionAuthenticationInterceptor transactionAuthenticationInterceptor = new TransactionAuthenticationInterceptor(p2);
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient okHttpClientBuild = new OkHttpClient.Builder().readTimeout(60L, TimeUnit.SECONDS).connectTimeout(60L, TimeUnit.SECONDS).addInterceptor(subscriptionsInterceptor).addInterceptor(transactionAuthenticationInterceptor).addInterceptor(p0).addInterceptor(httpLoggingInterceptor).build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "");
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return okHttpClientBuild;
    }

    @Provides
    @RetrofitQualifier
    public final Retrofit ColorUtils(@TransactionAuthOkHttpQualifier OkHttpClient p0, @TransactionAuthBioEnviromentQualifier BiometricEnviroment p1, @TransactionAuthMoshiQualifier Moshi p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(p0, "client == null"), "factory == null");
        String strColorUtilsCompanion = p1.ColorUtilsCompanion();
        Objects.requireNonNull(strColorUtilsCompanion, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strColorUtilsCompanion));
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(p2), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return retrofitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/TransactionAuthNetworkModule$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 85;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }
}
