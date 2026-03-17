package br.com.xpinc.stock.trading.newturbotrade.di;

import androidx.view.MutableLiveData;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl;
import br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepository;
import br.com.xpinc.stock.trading.newturbotrade.data.StockTurboTradingRepositoryImpl;
import br.com.xpinc.stock.trading.newturbotrade.data.service.StockTurboTradingService;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalyticsImpl;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractorImpl;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingActivity;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModelImpl;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepository;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTradingTermRepositoryImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013J\u0017\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0007\u0010\u0016J\u0017\u0010\u000f\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u000f\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/di/StockTurboTradingModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepositoryImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/data/StockTurboTradingRepository;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalyticsImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTradingTurboAnalytics;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractorImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "(Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractorImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractorImpl;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "(Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractorImpl;)Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModelImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "(Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModelImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/presentation/model/StockTurboTradeUiModel;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepositoryImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTradingTermRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTurboTradingModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract StockTradingTurboAnalytics ColorUtils(StockTradingTurboAnalyticsImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTurboTradeUiModel ColorUtils(StockTurboTradeUiModelImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTurboTradingRepository ColorUtilsCompanion(StockTurboTradingRepositoryImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessage(StockTurboTradingViewModel p0);

    @Binds
    @ActivityScope
    public abstract StockTradingCustodyInteractor IsEnabledMessage(StockTradingCustodyInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTurboTradingInteractor IsEnabledMessage(StockTurboTradingInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTradingTermRepository IsEnabledMessageCompanion(StockTradingTermRepositoryImpl p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\u0006\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0006\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/di/StockTurboTradingModule$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "ColorUtils", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity;", "p0", "", "(Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingActivity;)Ljava/lang/String;", "Lretrofit2/Retrofit;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<Double> ColorUtils() {
            int i = 2 % 2;
            MutableLiveData<Double> mutableLiveData = new MutableLiveData<>();
            int i2 = ColorUtilsCompanion + 7;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return mutableLiveData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final String ColorUtils(StockTurboTradingActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
            int i4 = ColorUtilsCompanion + 119;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return strIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final StockTurboTradingService ColorUtils(Retrofit p0) {
            StockTurboTradingService stockTurboTradingService;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTurboTradingService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                stockTurboTradingService = (StockTurboTradingService) objIsEnabledMessage;
                int i3 = 71 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTurboTradingService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                stockTurboTradingService = (StockTurboTradingService) objIsEnabledMessage2;
            }
            int i4 = ColorUtils + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTurboTradingService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final StockTurboTradingService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingService stockTurboTradingServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessage + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTurboTradingServiceColorUtils;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(StockTurboTradingActivity stockTurboTradingActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(stockTurboTradingActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(stockTurboTradingActivity);
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<Double> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils();
            throw null;
        }
        MutableLiveData<Double> mutableLiveDataColorUtils = INSTANCE.ColorUtils();
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 86 / 0;
        }
    }
}
