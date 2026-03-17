package br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState;", "", "<init>", "()V", "Enable", "Disable", "Loading", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Disable;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Enable;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Loading;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistCreateButtonState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Enable;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Enable extends WatchlistCreateButtonState {
        private static int FlutterError = 1;
        public static final Enable INSTANCE = new Enable();
        private static int IsEnabledMessageCompanion;

        private Enable() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 97;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private WatchlistCreateButtonState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Disable;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disable extends WatchlistCreateButtonState {
        private static int FlutterError = 1;
        public static final Disable INSTANCE = new Disable();
        private static int IsEnabledMessageCompanion;

        private Disable() {
            super(null);
        }

        static {
            int i = FlutterError + 27;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/WatchlistCreateButtonState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends WatchlistCreateButtonState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 51;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ WatchlistCreateButtonState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
