package br.com.xpinc.stock.trading.faq.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.trading.faq.domain.StockTradingFaqAnalytics;
import br.com.xpinc.stock.trading.faq.domain.StockTradingFaqAnalyticsImpl;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqActivity;
import br.com.xpinc.stock.trading.faq.presentation.StockTradingFaqViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/faq/di/StockTradingFaqModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalyticsImpl;)Lbr/com/xpinc/stock/trading/faq/domain/StockTradingFaqAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingFaqModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract StockTradingFaqAnalytics ColorUtilsCompanion(StockTradingFaqAnalyticsImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(StockTradingFaqViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/faq/di/StockTradingFaqModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/faq/presentation/StockTradingFaqActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final String IsEnabledMessageCompanion(StockTradingFaqActivity p0) {
            String strIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "stockType");
                int i3 = 11 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "stockType");
            }
            int i4 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return strIsEnabledMessageCompanion;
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
    public static final String IsEnabledMessage(StockTradingFaqActivity stockTradingFaqActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            INSTANCE.IsEnabledMessageCompanion(stockTradingFaqActivity);
            throw null;
        }
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingFaqActivity);
        int i3 = FlutterError + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 11;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
