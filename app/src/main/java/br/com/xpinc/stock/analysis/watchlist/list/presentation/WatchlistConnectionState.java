package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "", "<init>", "()V", "Connected", "Connecting", "Disconnected", "ConnectionError", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Connected;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Connecting;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$ConnectionError;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Disconnected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchlistConnectionState {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Connected;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connected extends WatchlistConnectionState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.FlutterError;
            int i5 = i2 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }
    }

    private WatchlistConnectionState() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Connecting;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connecting extends WatchlistConnectionState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connecting(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 35;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 31 / 0;
            }
            return str;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$Disconnected;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnected extends WatchlistConnectionState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Disconnected INSTANCE = new Disconnected();

        private Disconnected() {
            super(null);
        }

        static {
            int i = ColorUtils + 23;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState$ConnectionError;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistConnectionState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConnectionError extends WatchlistConnectionState {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionError(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ WatchlistConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
