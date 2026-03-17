package br.com.xpinc.stock.analysis.insight.di;

import br.com.xpinc.stock.analysis.insight.data.InsightsRepository;
import br.com.xpinc.stock.analysis.insight.data.InsightsRepositoryImpl;
import br.com.xpinc.stock.analysis.insight.data.service.InsightsContentService;
import br.com.xpinc.stock.analysis.insight.data.service.InsightsService;
import com.jakewharton.retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.util.Objects;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import retrofit2.CallAdapter;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/di/InsightsModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepositoryImpl;", "p0", "Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepositoryImpl;)Lbr/com/xpinc/stock/analysis/insight/data/InsightsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InsightsModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract InsightsRepository FlutterError(InsightsRepositoryImpl p0);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0012\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0014J\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/analysis/insight/di/InsightsModule$Companion;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "", "p2", "Lretrofit2/Retrofit;", "ColorUtilsCompanion", "(Lokhttp3/OkHttpClient;Lcom/squareup/moshi/Moshi;Ljava/lang/String;)Lretrofit2/Retrofit;", "ColorUtils", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsService;", "Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsContentService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/insight/data/service/InsightsContentService;", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "InsightsRetrofit")
        public final Retrofit ColorUtilsCompanion(OkHttpClient p0, Moshi p1, @Named(IsEnabledMessage = "InsightsBaseUrl") String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(p0, "client == null"), "factory == null");
            Objects.requireNonNull(p2, "baseUrl == null");
            Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(p2));
            builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(p1), "factory == null"));
            builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
            Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
            int i2 = ColorUtilsCompanion + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return retrofitColorUtilsCompanion;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "InsightsContentRetrofit")
        public final Retrofit ColorUtils(OkHttpClient p0, Moshi p1, @Named(IsEnabledMessage = "InsightsContentBaseUrl") String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(p0, "client == null"), "factory == null");
            Objects.requireNonNull(p2, "baseUrl == null");
            Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(p2));
            builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(MoshiConverterFactory.IsEnabledMessageCompanion(p1), "factory == null"));
            builderIsEnabledMessage.ColorUtils.add((CallAdapter.Factory) Objects.requireNonNull(RxJava2CallAdapterFactory.IsEnabledMessageCompanion(), "factory == null"));
            Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
            int i2 = ColorUtils + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return retrofitColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final InsightsService FlutterError(@Named(IsEnabledMessage = "InsightsRetrofit") Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(InsightsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            InsightsService insightsService = (InsightsService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return insightsService;
        }

        @Provides
        @JvmStatic
        public final InsightsContentService IsEnabledMessage(@Named(IsEnabledMessage = "InsightsContentRetrofit") Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(InsightsContentService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(InsightsContentService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            InsightsContentService insightsContentService = (InsightsContentService) objIsEnabledMessage2;
            int i3 = ColorUtilsCompanion + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return insightsContentService;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "InsightsContentBaseUrl")
        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 15 / 0;
            }
            int i5 = i2 + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return "https://conteudos.xpi.com.br/wp-json/xpinsights/v2/posts/";
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "InsightsBaseUrl")
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return "https://conteudos.xpi.com.br/";
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "InsightsRetrofit")
    public static final Retrofit IsEnabledMessageCompanion(OkHttpClient okHttpClient, Moshi moshi, @Named(IsEnabledMessage = "InsightsBaseUrl") String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(okHttpClient, moshi, str);
        int i4 = ColorUtilsCompanion + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return retrofitColorUtilsCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final InsightsService IsEnabledMessage(@Named(IsEnabledMessage = "InsightsRetrofit") Retrofit retrofit) {
        InsightsService insightsServiceFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            insightsServiceFlutterError = INSTANCE.FlutterError(retrofit);
            int i3 = 89 / 0;
        } else {
            insightsServiceFlutterError = INSTANCE.FlutterError(retrofit);
        }
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return insightsServiceFlutterError;
    }

    @Provides
    @JvmStatic
    public static final InsightsContentService IsEnabledMessageCompanion(@Named(IsEnabledMessage = "InsightsContentRetrofit") Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(retrofit);
            obj.hashCode();
            throw null;
        }
        InsightsContentService insightsContentServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i3 = ColorUtilsCompanion + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return insightsContentServiceIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "InsightsContentBaseUrl")
    public static final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        int i3 = ColorUtils + 19;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "InsightsBaseUrl")
    public static final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage();
            throw null;
        }
        String strIsEnabledMessage = INSTANCE.IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "InsightsContentRetrofit")
    public static final Retrofit FlutterError(OkHttpClient okHttpClient, Moshi moshi, @Named(IsEnabledMessage = "InsightsContentBaseUrl") String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitColorUtils = INSTANCE.ColorUtils(okHttpClient, moshi, str);
        int i4 = ColorUtilsCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return retrofitColorUtils;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
