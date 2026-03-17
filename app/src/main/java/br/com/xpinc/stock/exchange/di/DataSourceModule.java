package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeGraphDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeGraphDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSource;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDetailDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDetailDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSourceImpl;
import br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepository;
import br.com.xpinc.stock.exchange.data.ExchangeWatchlistRepositoryImpl;
import br.com.xpinc.stock.exchange.data.service.AuthSignalRService;
import br.com.xpinc.stock.exchange.data.service.ExchangeAveragePriceService;
import br.com.xpinc.stock.exchange.data.service.ExchangeBffService;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import br.com.xpinc.stock.exchange.data.service.ExchangeService;
import br.com.xpinc.stock.exchange.data.service.ExchangeServiceImpl;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl;
import br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager;
import br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManagerImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import io.reactivex.Scheduler;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u0013\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H'¢\u0006\u0004\b\u0013\u0010\u001aJ\u0017\u0010\u000b\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u000b\u0010\u001dJ\u0017\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b\u0007\u0010 J\u0017\u0010\u0013\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020!H'¢\u0006\u0004\b\u0013\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020$H'¢\u0006\u0004\b&\u0010'J\u0017\u0010&\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020(H'¢\u0006\u0004\b&\u0010*"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/DataSourceModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeServiceImpl;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeServiceImpl;)Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepositoryImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeGraphDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSource;", "(Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSourceImpl;)Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDetailDataSource;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DataSourceModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Singleton
    @Binds
    public abstract ExchangeBookingDataSource ColorUtils(ExchangeBookingDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeService ColorUtils(ExchangeServiceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeQuoteDetailDataSource ColorUtilsCompanion(ExchangeQuoteDetailDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeSecurityListDataSource ColorUtilsCompanion(ExchangeSecurityListDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeOrderDataSource FlutterError(ExchangeOrderDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangePositionDataSource FlutterError(ExchangePositionDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeQuoteDataSource FlutterError(ExchangeQuoteDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeBookSignalRDataSource FlutterError(ExchangeBookSignalRDataSourceImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeGraphDataSource IsEnabledMessage(ExchangeGraphDataSourceImpl p0);

    @Binds
    public abstract ExchangeWatchlistRepository IsEnabledMessage(ExchangeWatchlistRepositoryImpl p0);

    @Singleton
    @Binds
    public abstract ExchangeQuoteSignalRDataSource IsEnabledMessageCompanion(ExchangeQuoteSignalRDataSourceImpl p0);

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\r\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\r\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/DataSourceModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/exchange/data/service/ExchangeAveragePriceService;", "Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/stock/exchange/data/service/AuthSignalRService;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ExchangeAveragePriceService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 15;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ExchangeAveragePriceService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ExchangeAveragePriceService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ExchangeAveragePriceService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 83 / 0;
            return (ExchangeAveragePriceService) objIsEnabledMessage2;
        }

        @Provides
        @JvmStatic
        public final AuthSignalRService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(AuthSignalRService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            AuthSignalRService authSignalRService = (AuthSignalRService) objIsEnabledMessage;
            int i4 = ColorUtils + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return authSignalRService;
        }

        @Provides
        @JvmStatic
        public final ExchangeBffService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ExchangeBffService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ExchangeBffService exchangeBffService = (ExchangeBffService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 65;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return exchangeBffService;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final ExchangeQuoteService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ExchangeQuoteService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ExchangeQuoteService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ExchangeQuoteService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final ExchangeSecurityListService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ExchangeSecurityListService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ExchangeSecurityListService exchangeSecurityListService = (ExchangeSecurityListService) objIsEnabledMessage;
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return exchangeSecurityListService;
        }

        @Provides
        @Singleton
        @JvmStatic
        public final SignalRConnectManager IsEnabledMessage(BearerProviderSession p0, AuthSignalRService p1, @Named(IsEnabledMessage = "MainScheduler") Scheduler p2, @Named(IsEnabledMessage = "IOScheduler") Scheduler p3, SelectedEnvironment p4, IReporter p5) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            Intrinsics.checkNotNullParameter(p5, "");
            SignalRConnectManagerImpl signalRConnectManagerImpl = new SignalRConnectManagerImpl(p0, p1, p2, p3, p4, p5);
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return signalRConnectManagerImpl;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final SignalRConnectManager IsEnabledMessage(BearerProviderSession bearerProviderSession, AuthSignalRService authSignalRService, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, SelectedEnvironment selectedEnvironment, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectManager signalRConnectManagerIsEnabledMessage = INSTANCE.IsEnabledMessage(bearerProviderSession, authSignalRService, scheduler, scheduler2, selectedEnvironment, iReporter);
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signalRConnectManagerIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final ExchangeSecurityListService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeSecurityListService exchangeSecurityListServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return exchangeSecurityListServiceColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final ExchangeQuoteService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion(retrofit);
            throw null;
        }
        ExchangeQuoteService exchangeQuoteServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i3 = ColorUtilsCompanion + 35;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return exchangeQuoteServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final ExchangeBffService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessage(retrofit);
            throw null;
        }
        ExchangeBffService exchangeBffServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i3 = FlutterError + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return exchangeBffServiceIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final ExchangeAveragePriceService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeAveragePriceService exchangeAveragePriceServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return exchangeAveragePriceServiceFlutterError;
    }

    @Provides
    @JvmStatic
    public static final AuthSignalRService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthSignalRService authSignalRServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return authSignalRServiceColorUtils;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 11;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
