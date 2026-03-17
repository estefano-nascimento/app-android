package br.com.xp.notificationcenter.providers;

import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.network.Environment;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/notificationcenter/providers/NotificationCenterRetrofitProvider;", "", "<init>", "()V", "Lbr/com/xp/notificationcenter/network/Environment;", "p0", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "p1", "Lretrofit2/Retrofit;", "FlutterError", "(Lbr/com/xp/notificationcenter/network/Environment;Lbr/com/xp/notificationcenter/domain/AuthProvider;)Lretrofit2/Retrofit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NotificationCenterRetrofitProvider {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final NotificationCenterRetrofitProvider INSTANCE = new NotificationCenterRetrofitProvider();
    private static int IsEnabledMessageCompanion = 1;

    private NotificationCenterRetrofitProvider() {
    }

    public static Retrofit FlutterError(Environment p0, AuthProvider p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Retrofit.Builder builder = new Retrofit.Builder();
        NotificationCenterOkHttpProvider notificationCenterOkHttpProvider = NotificationCenterOkHttpProvider.INSTANCE;
        builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(NotificationCenterOkHttpProvider.ColorUtilsCompanion(p0, p1), "client == null"), "factory == null");
        BaseURLProvider baseURLProvider = BaseURLProvider.INSTANCE;
        String strFlutterError = BaseURLProvider.FlutterError(p0);
        Objects.requireNonNull(strFlutterError, "baseUrl == null");
        Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strFlutterError));
        NotificationCenterMoshiProvider notificationCenterMoshiProvider = NotificationCenterMoshiProvider.INSTANCE;
        builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(NotificationCenterMoshiProvider.FlutterError(p0)), "factory == null"));
        builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
        Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return retrofitColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 113;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
