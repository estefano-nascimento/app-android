package br.com.xpinc.stock.trading.termtrading.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepository;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeRepositoryImpl;
import br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalyticsImpl;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractorImpl;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.StockTradingTermTradeViewModel;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0007\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/di/StockTradingTermTradeFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/StockTradingTermTradeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalyticsImpl;)Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeAnalytics;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractorImpl;", "Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractorImpl;)Lbr/com/xpinc/stock/trading/termtrading/domain/StockTradingTermTradeInteractor;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepositoryImpl;", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "(Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepositoryImpl;)Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingTermTradeFragmentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel ColorUtils(StockTradingTermTradeViewModel p0);

    @Binds
    public abstract StockTradingTermTradeRepository ColorUtils(StockTradingTermTradeRepositoryImpl p0);

    @Binds
    public abstract StockTradingTermTradeInteractor FlutterError(StockTradingTermTradeInteractorImpl p0);

    @Binds
    public abstract StockTradingTermTradeAnalytics IsEnabledMessageCompanion(StockTradingTermTradeAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/di/StockTradingTermTradeFragmentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/view/StockTradingTermTradeFragment;)Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingTermTradeService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingTermTradeService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (StockTradingTermTradeService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTradingTermTradeService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 66 / 0;
            return (StockTradingTermTradeService) objIsEnabledMessage2;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r12
          0x0027: PHI (r12v2 android.os.Bundle) = (r12v1 android.os.Bundle), (r12v7 android.os.Bundle) binds: [B:8:0x0025, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel IsEnabledMessageCompanion(br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment r12) {
            /*
                r11 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.FlutterError
                int r1 = r1 + 45
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L1e
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)
                android.os.Bundle r12 = r12.getArguments()
                r1 = 51
                int r1 = r1 / 0
                if (r12 == 0) goto L31
                goto L27
            L1e:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r2)
                android.os.Bundle r12 = r12.getArguments()
                if (r12 == 0) goto L31
            L27:
                java.lang.String r1 = "stock_trading_term_trade_ui_model"
                android.os.Parcelable r12 = r12.getParcelable(r1)
                br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r12 = (br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel) r12
                if (r12 != 0) goto L4a
            L31:
                br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel r12 = new br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel
                r2 = 0
                r3 = 0
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 31
                r10 = 0
                r1 = r12
                r1.<init>(r2, r3, r5, r7, r8, r9, r10)
                int r1 = br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.ColorUtils
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.FlutterError = r2
                int r1 = r1 % r0
            L4a:
                int r1 = br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.ColorUtils
                int r1 = r1 + 65
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.FlutterError = r2
                int r1 = r1 % r0
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.di.StockTradingTermTradeFragmentModule.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.trading.termtrading.presentation.view.StockTradingTermTradeFragment):br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingTermTradeUIModel IsEnabledMessageCompanion(StockTradingTermTradeFragment stockTradingTermTradeFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeUIModel stockTradingTermTradeUIModelIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingTermTradeFragment);
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeUIModelIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final StockTradingTermTradeService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeService stockTradingTermTradeServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessageCompanion + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingTermTradeServiceFlutterError;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 75;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 8 / 0;
        }
    }
}
