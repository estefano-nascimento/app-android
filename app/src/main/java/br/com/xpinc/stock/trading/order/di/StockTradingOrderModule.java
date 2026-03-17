package br.com.xpinc.stock.trading.order.di;

import androidx.view.ViewModel;
import br.com.xpinc.commons.shared.sse.SSEMessageProcessorQualifier;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.network.sse.di.RxJavaSSECallAdapterFactory;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderRepository;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderRepositoryImpl;
import br.com.xpinc.stock.trading.order.data.StockTradingOrderService;
import br.com.xpinc.stock.trading.order.data.sse.SseMoshiMessageProcessor;
import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepository;
import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderRepositoryImpl;
import br.com.xpinc.stock.trading.order.data.sse.StockTradingSSEOrderService;
import br.com.xpinc.stock.trading.order.di.StockTradingOrderModule;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalytics;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderAnalyticsImpl;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractor;
import br.com.xpinc.stock.trading.order.domain.StockTradingOrderInteractorImpl;
import br.com.xpinc.stock.trading.order.presentation.view.StockTradingOrderFragment;
import br.com.xpinc.stock.trading.order.presentation.viewmodel.StockTradingOrderViewModel;
import com.google.common.net.HttpHeaders;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u000e\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0018H'¢\u0006\u0004\b\u000e\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/trading/order/presentation/view/StockTradingOrderFragment;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/StockTradingOrderViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalyticsImpl;)Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderAnalytics;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractorImpl;", "Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractorImpl;)Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepositoryImpl;", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepositoryImpl;)Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderRepository;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepositoryImpl;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "(Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepositoryImpl;)Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingOrderModule {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1 ColorUtils = new StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1();

    @Binds
    public abstract StockTradingSSEOrderRepository ColorUtils(StockTradingSSEOrderRepositoryImpl p0);

    @Binds
    public abstract StockTradingOrderAnalytics ColorUtils(StockTradingOrderAnalyticsImpl p0);

    @Binds
    public abstract StockTradingOrderRepository ColorUtilsCompanion(StockTradingOrderRepositoryImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(StockTradingOrderViewModel p0);

    @Binds
    public abstract StockTradingOrderInteractor IsEnabledMessage(StockTradingOrderInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract StockTradingOrderFragment IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0006\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0006\u0010\u000eJ\u0017\u0010\u000b\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u000b\u0010\u0011J)\u0010\u0016\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "IsEnabledMessage", "()Lio/reactivex/subjects/PublishSubject;", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;", "Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;", "Lcom/squareup/moshi/Moshi;", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "(Lcom/squareup/moshi/Moshi;)Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "", "p2", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;Lbr/com/xpinc/mobile/commons/environment/Environments;Ljava/lang/String;)Lretrofit2/Retrofit;", "Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1;", "Lbr/com/xpinc/stock/trading/order/di/StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherViewPagerOrder")
        @ActivityScope
        public final PublishSubject<Boolean> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
                obj.hashCode();
                throw null;
            }
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i3 = ColorUtils + 47;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return publishSubjectIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final StockTradingOrderService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingOrderService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            StockTradingOrderService stockTradingOrderService = (StockTradingOrderService) objIsEnabledMessage;
            int i4 = ColorUtils + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderService;
        }

        @Provides
        @JvmStatic
        public final StockTradingSSEOrderService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingSSEOrderService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (StockTradingSSEOrderService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTradingSSEOrderService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 28 / 0;
            return (StockTradingSSEOrderService) objIsEnabledMessage2;
        }

        @Provides
        @JvmStatic
        @SSEMessageProcessorQualifier
        public final SSEMessageProcessor ColorUtils(Moshi p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            SseMoshiMessageProcessor sseMoshiMessageProcessor = new SseMoshiMessageProcessor(p0);
            int i2 = ColorUtilsCompanion + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return sseMoshiMessageProcessor;
        }

        private static final Response FlutterError(String str, Interceptor.Chain chain) throws IOException {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                return chain.proceed(chain.request().newBuilder().removeHeader(HttpHeaders.USER_AGENT).addHeader(HttpHeaders.USER_AGENT, str).build());
            }
            Intrinsics.checkNotNullParameter(str, "");
            chain.proceed(chain.request().newBuilder().removeHeader(HttpHeaders.USER_AGENT).addHeader(HttpHeaders.USER_AGENT, str).build());
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final Retrofit ColorUtilsCompanion(@SSEMessageProcessorQualifier SSEMessageProcessor p0, Environments p1, final String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(new OkHttpClient.Builder().readTimeout(30L, TimeUnit.SECONDS).connectTimeout(30L, TimeUnit.SECONDS).addNetworkInterceptor(new Interceptor() { // from class: br.com.xpinc.stock.trading.order.di.StockTradingOrderModule$Companion$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) throws IOException {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 3;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    String str = p2;
                    if (i4 == 0) {
                        return StockTradingOrderModule.Companion.IsEnabledMessageCompanion(str, chain);
                    }
                    StockTradingOrderModule.Companion.IsEnabledMessageCompanion(str, chain);
                    throw null;
                }
            }).build(), "client == null"), "factory == null");
            String strIsEnabledMessage = p1.IsEnabledMessage();
            Objects.requireNonNull(strIsEnabledMessage, "baseUrl == null");
            Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strIsEnabledMessage));
            builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(StockTradingOrderModule.IsEnabledMessage(), "factory == null"));
            Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
            builderIsEnabledMessage.ColorUtils.add(new RxJavaSSECallAdapterFactory(schedulerColorUtilsCompanion, p0, BackpressureStrategy.LATEST));
            Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
            int i2 = ColorUtilsCompanion + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 97 / 0;
            }
            return retrofitColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Response IsEnabledMessageCompanion(String str, Interceptor.Chain chain) throws IOException {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return FlutterError(str, chain);
            }
            FlutterError(str, chain);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static {
        int i = IsEnabledMessage + 9;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherViewPagerOrder")
    @ActivityScope
    public static final PublishSubject<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectIsEnabledMessage = INSTANCE.IsEnabledMessage();
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return publishSubjectIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final StockTradingOrderService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(retrofit);
            throw null;
        }
        StockTradingOrderService stockTradingOrderServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i3 = IsEnabledMessageCompanion + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTradingOrderServiceColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockTradingSSEOrderService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSSEOrderService stockTradingSSEOrderServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = IsEnabledMessageCompanion + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSSEOrderServiceIsEnabledMessage;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final Retrofit IsEnabledMessageCompanion(@SSEMessageProcessorQualifier SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        Retrofit retrofitColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            retrofitColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(sSEMessageProcessor, environments, str);
            int i3 = 81 / 0;
        } else {
            retrofitColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(sSEMessageProcessor, environments, str);
        }
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return retrofitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @SSEMessageProcessorQualifier
    public static final SSEMessageProcessor ColorUtils(Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtils = INSTANCE.ColorUtils(moshi);
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return sSEMessageProcessorColorUtils;
        }
        throw null;
    }

    public static final /* synthetic */ StockTradingOrderModule$Companion$nullOnEmptyConverterFactory$1 IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils;
        }
        throw null;
    }
}
