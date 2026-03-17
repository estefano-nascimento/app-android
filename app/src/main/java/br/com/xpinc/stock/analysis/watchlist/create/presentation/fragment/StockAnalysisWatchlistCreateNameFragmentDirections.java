package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment;

import androidx.view.ActionOnlyNavDirections;
import androidx.view.NavDirections;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistCreateNameFragmentDirections;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAnalysisWatchlistCreateNameFragmentDirections {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistCreateNameFragmentDirections$Companion;", "", "<init>", "()V", "Landroidx/navigation/NavDirections;", "IsEnabledMessageCompanion", "()Landroidx/navigation/NavDirections;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static NavDirections IsEnabledMessageCompanion() {
            int i = 2 % 2;
            ActionOnlyNavDirections actionOnlyNavDirections = new ActionOnlyNavDirections(R.id.IsEnabledMessage);
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return actionOnlyNavDirections;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private StockAnalysisWatchlistCreateNameFragmentDirections() {
    }

    static {
        int i = ColorUtilsCompanion + 59;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
