package br.com.xpinc.stock.trading.newturbotrade.terms.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepository;
import br.com.xpinc.stock.trading.newturbotrade.terms.data.StockTurboTradingTermRepositoryImpl;
import br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.terms.domain.StockTurboTradingTermAnalyticsImpl;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermActivity;
import br.com.xpinc.stock.trading.newturbotrade.terms.presentation.StockTurboTradingTermViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/di/StockTurboTradingTermModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepositoryImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepositoryImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/terms/data/StockTurboTradingTermRepository;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalyticsImpl;)Lbr/com/xpinc/stock/trading/newturbotrade/terms/domain/StockTurboTradingTermAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTurboTradingTermModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(StockTurboTradingTermViewModel p0);

    @Binds
    @ActivityScope
    public abstract StockTurboTradingTermRepository FlutterError(StockTurboTradingTermRepositoryImpl p0);

    @Binds
    @ActivityScope
    public abstract StockTurboTradingTermAnalytics IsEnabledMessage(StockTurboTradingTermAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/terms/di/StockTurboTradingTermModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/newturbotrade/terms/presentation/StockTurboTradingTermActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(StockTurboTradingTermActivity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
            int i4 = ColorUtils + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 99 / 0;
            }
            return strIsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(StockTurboTradingTermActivity stockTurboTradingTermActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.IsEnabledMessageCompanion(stockTurboTradingTermActivity);
        }
        companion.IsEnabledMessageCompanion(stockTurboTradingTermActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 55;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
