package br.com.xpinc.stock.analysis.watchlist.di;

import br.com.xpinc.stock.analysis.watchlist.presentation.StockAnalysisWatchlistActivity;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/di/StockAnalysisWatchlistModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockAnalysisWatchlistModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/di/StockAnalysisWatchlistModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/presentation/StockAnalysisWatchlistActivity;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/presentation/StockAnalysisWatchlistActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(StockAnalysisWatchlistActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "PRE_SELECTED_WATCHLIST");
            int i4 = IsEnabledMessage + 5;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 34 / 0;
            }
            return strIsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(StockAnalysisWatchlistActivity stockAnalysisWatchlistActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion(stockAnalysisWatchlistActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(stockAnalysisWatchlistActivity);
        int i3 = IsEnabledMessageCompanion + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtilsCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 83;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
