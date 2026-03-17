package br.com.xpinc.stock.trading.basetrade.di;

import android.net.Uri;
import androidx.view.MutableLiveData;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepository;
import br.com.xpinc.stock.trading.basetrade.data.StockBaseTradeRepositoryImpl;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalyticsImpl;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractorImpl;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import br.com.xpinc.stock.trading.basetrade.presentation.viewmodel.StockBaseTradeViewModel;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl;
import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepository;
import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeRepositoryImpl;
import br.com.xpinc.stock.trading.simpletrading.data.StockTradingSimpleTradeService;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeInteractor;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeInteractorImpl;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor;
import br.com.xpinc.stock.trading.trade.domain.StockTradingInteractorImpl;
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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0007\u0010\u0017J\u0017\u0010\u0013\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0018H'¢\u0006\u0004\b\u0013\u0010\u001aJ\u0017\u0010\u0013\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH'¢\u0006\u0004\b\u0013\u0010\u001dJ\u0017\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001eH'¢\u0006\u0004\b\u0007\u0010 "}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/di/StockBaseTradeModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockBaseTradeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalyticsImpl;)Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeAnalytics;", "Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractorImpl;", "Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractorImpl;)Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractorImpl;)Lbr/com/xpinc/stock/trading/basetrade/domain/StockBaseTradeInteractor;", "Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "(Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepositoryImpl;)Lbr/com/xpinc/stock/trading/basetrade/data/StockBaseTradeRepository;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractorImpl;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "(Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractorImpl;)Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;", "(Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractorImpl;)Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeInteractor;", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;", "(Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepositoryImpl;)Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockBaseTradeModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract StockBaseTradeInteractor ColorUtils(StockBaseTradeInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTradingCustodyInteractor ColorUtils(StockTradingCustodyInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTradingSimpleTradeInteractor ColorUtils(StockTradingSimpleTradeInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTradingInteractor ColorUtilsCompanion(StockTradingInteractorImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(StockBaseTradeViewModel p0);

    @Binds
    @ActivityScope
    public abstract StockBaseTradeRepository FlutterError(StockBaseTradeRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTradingSimpleTradeRepository FlutterError(StockTradingSimpleTradeRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract StockBaseTradeAnalytics IsEnabledMessage(StockBaseTradeAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0007¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00120\tH\u0007¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0007¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0011\u0010\u0017J\u0017\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0007\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/di/StockBaseTradeModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;", "Landroidx/lifecycle/MutableLiveData;", "", "WakelockPlusApi", "()Landroidx/lifecycle/MutableLiveData;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "IsEnabledMessage", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "FlutterError", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "ColorUtils", "Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity;", "", "(Lbr/com/xpinc/stock/trading/basetrade/presentation/view/StockBaseTradeActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingSimpleTradeService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingSimpleTradeService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (StockTradingSimpleTradeService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTradingSimpleTradeService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 12 / 0;
            return (StockTradingSimpleTradeService) objIsEnabledMessage2;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<Double> WakelockPlusApi() {
            int i = 2 % 2;
            MutableLiveData<Double> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return mutableLiveData;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<Double> ColorUtilsCompanion() {
            int i = 2 % 2;
            MutableLiveData<Double> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
            return mutableLiveData;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessage() {
            int i = 2 % 2;
            MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveData = new MutableLiveData<>();
            int i2 = FlutterError + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return mutableLiveData;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<TermTradeState> FlutterError() {
            int i = 2 % 2;
            MutableLiveData<TermTradeState> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 47;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return mutableLiveData;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<StopTradeState> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            MutableLiveData<StopTradeState> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 61 / 0;
            }
            return mutableLiveData;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<Side> ColorUtils() {
            int i = 2 % 2;
            MutableLiveData<Side> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return mutableLiveData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final String FlutterError(StockBaseTradeActivity p0) {
            String queryParameter;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p0.getIntent().hasExtra("productName")) {
                int i4 = IsEnabledMessage + 57;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "productName");
            }
            Uri data = p0.getIntent().getData();
            if (data != null && (queryParameter = data.getQueryParameter("productName")) != null) {
                return queryParameter;
            }
            int i6 = FlutterError + 29;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return "";
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(StockBaseTradeActivity p0) {
            String queryParameter;
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (!p0.getIntent().hasExtra("tradingType")) {
                Uri data = p0.getIntent().getData();
                return (data == null || (queryParameter = data.getQueryParameter("tradingType")) == null) ? "simpleTrading" : queryParameter;
            }
            int i4 = IsEnabledMessage + 125;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "tradingType");
            }
            ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "tradingType");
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
    public static final String ColorUtils(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockBaseTradeActivity);
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtilsCompanion(StockBaseTradeActivity stockBaseTradeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = INSTANCE.FlutterError(stockBaseTradeActivity);
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<Double> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Double> mutableLiveDataWakelockPlusApi = INSTANCE.WakelockPlusApi();
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataWakelockPlusApi;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<TermTradeState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<TermTradeState> mutableLiveDataFlutterError = INSTANCE.FlutterError();
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataFlutterError;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<StopTradeState> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StopTradeState> mutableLiveDataIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<StockTradingSimpleTradeUIModel> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<StockTradingSimpleTradeUIModel> mutableLiveDataIsEnabledMessage = INSTANCE.IsEnabledMessage();
        int i4 = FlutterError + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveDataIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<Side> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils();
        }
        companion.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockTradingSimpleTradeService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeService stockTradingSimpleTradeServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingSimpleTradeServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<Double> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.ColorUtilsCompanion();
        }
        companion.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
