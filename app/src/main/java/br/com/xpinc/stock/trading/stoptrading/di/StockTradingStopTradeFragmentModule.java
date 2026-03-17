package br.com.xpinc.stock.trading.stoptrading.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepository;
import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeRepositoryImpl;
import br.com.xpinc.stock.trading.stoptrading.data.StockTradingStopTradeService;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalyticsImpl;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractorImpl;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopTradeAnalyticsModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StockTradingStopTradeViewModel;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0007\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/di/StockTradingStopTradeFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StockTradingStopTradeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalyticsImpl;)Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeAnalytics;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractor;", "(Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractorImpl;)Lbr/com/xpinc/stock/trading/stoptrading/domain/StockTradingStopTradeInteractor;", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "(Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepositoryImpl;)Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingStopTradeFragmentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Binds
    public abstract StockTradingStopTradeAnalytics ColorUtilsCompanion(StockTradingStopTradeAnalyticsImpl p0);

    @Binds
    public abstract StockTradingStopTradeInteractor ColorUtilsCompanion(StockTradingStopTradeInteractorImpl p0);

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel IsEnabledMessage(StockTradingStopTradeViewModel p0);

    @Binds
    public abstract StockTradingStopTradeRepository IsEnabledMessage(StockTradingStopTradeRepositoryImpl p0);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/di/StockTradingStopTradeFragmentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/stoptrading/data/StockTradingStopTradeService;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/stoptrading/presentation/view/StockTradingStopTradeFragment;)Lbr/com/xpinc/stock/trading/stoptrading/presentation/model/StockTradingStopTradeUIModel;", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;", "()Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopTradeAnalyticsModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingStopTradeService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingStopTradeService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            StockTradingStopTradeService stockTradingStopTradeService = (StockTradingStopTradeService) objIsEnabledMessage;
            int i4 = ColorUtils + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return stockTradingStopTradeService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r0
          0x0029: PHI (r0v2 android.os.Bundle) = (r0v1 android.os.Bundle), (r0v6 android.os.Bundle) binds: [B:8:0x0027, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel IsEnabledMessageCompanion(br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment r29) {
            /*
                r28 = this;
                r0 = r29
                r1 = 2
                int r2 = r1 % r1
                int r2 = br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule.Companion.FlutterError
                int r2 = r2 + 1
                int r3 = r2 % 128
                br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule.Companion.ColorUtils = r3
                int r2 = r2 % r1
                java.lang.String r3 = ""
                if (r2 != 0) goto L20
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
                android.os.Bundle r0 = r29.getArguments()
                r2 = 87
                int r2 = r2 / 0
                if (r0 == 0) goto L33
                goto L29
            L20:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
                android.os.Bundle r0 = r29.getArguments()
                if (r0 == 0) goto L33
            L29:
                java.lang.String r2 = "stock_trading_stop_trade_ui_model"
                android.os.Parcelable r0 = r0.getParcelable(r2)
                br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel r0 = (br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel) r0
                if (r0 != 0) goto L66
            L33:
                br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel r0 = new br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel
                r2 = r0
                r3 = 0
                r4 = 0
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r14 = 0
                r16 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 131071(0x1ffff, float:1.8367E-40)
                r27 = 0
                r2.<init>(r3, r4, r6, r8, r9, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                int r2 = br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule.Companion.ColorUtils
                int r2 = r2 + 63
                int r3 = r2 % 128
                br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule.Companion.FlutterError = r3
                int r2 = r2 % r1
            L66:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.di.StockTradingStopTradeFragmentModule.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.trading.stoptrading.presentation.view.StockTradingStopTradeFragment):br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel");
        }

        @Provides
        @JvmStatic
        public final StockTradingStopTradeAnalyticsModel IsEnabledMessageCompanion() {
            int i = 2 % 2;
            StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModel = new StockTradingStopTradeAnalyticsModel(null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
            int i2 = ColorUtils + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return stockTradingStopTradeAnalyticsModel;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingStopTradeService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(retrofit);
            throw null;
        }
        StockTradingStopTradeService stockTradingStopTradeServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
        return stockTradingStopTradeServiceColorUtils;
    }

    @Provides
    @JvmStatic
    public static final StockTradingStopTradeUIModel ColorUtils(StockTradingStopTradeFragment stockTradingStopTradeFragment) {
        StockTradingStopTradeUIModel stockTradingStopTradeUIModelIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingStopTradeUIModelIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingStopTradeFragment);
            int i3 = 40 / 0;
        } else {
            stockTradingStopTradeUIModelIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingStopTradeFragment);
        }
        int i4 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingStopTradeUIModelIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockTradingStopTradeAnalyticsModel ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeAnalyticsModel stockTradingStopTradeAnalyticsModelIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeAnalyticsModelIsEnabledMessageCompanion;
    }

    static {
        int i = FlutterError + 3;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
