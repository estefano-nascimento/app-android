package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u000f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000f\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "", "<init>", "()V", "Loading", "RemoveLoading", "LoadingGraph", "RemoveLoadingGraph", "Connecting", "Connected", "Disconnect", "Success", "ShowFilter", "ShowChartFilter", "EndFlipperAnimation", "StartFlipperAnimation", "OpenStockTrading", "DisabledScrub", "EnabledScrub", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Connected;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Connecting;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$DisabledScrub;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Disconnect;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$EnabledScrub;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$EndFlipperAnimation;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$LoadingGraph;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$OpenStockTrading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$RemoveLoading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$RemoveLoadingGraph;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$ShowChartFilter;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$ShowFilter;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$StartFlipperAnimation;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WatchListDetailState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Loading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends WatchListDetailState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 119;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 10 / 0;
            }
        }
    }

    private WatchListDetailState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$RemoveLoading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RemoveLoading extends WatchListDetailState {
        private static int FlutterError = 1;
        public static final RemoveLoading INSTANCE = new RemoveLoading();
        private static int IsEnabledMessage;

        private RemoveLoading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 33;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$LoadingGraph;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadingGraph extends WatchListDetailState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final LoadingGraph INSTANCE = new LoadingGraph();

        private LoadingGraph() {
            super(null);
        }

        static {
            int i = FlutterError + 77;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$RemoveLoadingGraph;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RemoveLoadingGraph extends WatchListDetailState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final RemoveLoadingGraph INSTANCE = new RemoveLoadingGraph();

        private RemoveLoadingGraph() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 67;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Connecting;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connecting extends WatchListDetailState {
        private static int ColorUtilsCompanion = 0;
        public static final Connecting INSTANCE = new Connecting();
        private static int IsEnabledMessage = 1;

        private Connecting() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 35;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Connected;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Connected extends WatchListDetailState {
        public static final Connected INSTANCE = new Connected();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Connected() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Disconnect;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnect extends WatchListDetailState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Disconnect INSTANCE = new Disconnect();

        private Disconnect() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 53;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$Success;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends WatchListDetailState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.IsEnabledMessage.hashCode();
                int i3 = 73 / 0;
            } else {
                iHashCode = this.IsEnabledMessage.hashCode();
            }
            int i4 = ColorUtilsCompanion + 13;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
            }
            return iHashCode;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (i3 != 0) {
                int i4 = 50 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Success) {
                if (Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage)) {
                    return true;
                }
                int i5 = ColorUtilsCompanion + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = i3 + 97;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i3 + 15;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$ShowFilter;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowFilter extends WatchListDetailState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final ShowFilter INSTANCE = new ShowFilter();

        private ShowFilter() {
            super(null);
        }

        static {
            int i = ColorUtils + 95;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 98 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$ShowChartFilter;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowChartFilter extends WatchListDetailState {
        private static int FlutterError = 0;
        public static final ShowChartFilter INSTANCE = new ShowChartFilter();
        private static int IsEnabledMessage = 1;

        private ShowChartFilter() {
            super(null);
        }

        static {
            int i = FlutterError + 31;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 41 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$EndFlipperAnimation;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EndFlipperAnimation extends WatchListDetailState {
        private static int FlutterError = 0;
        public static final EndFlipperAnimation INSTANCE = new EndFlipperAnimation();
        private static int IsEnabledMessage = 1;

        private EndFlipperAnimation() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 17;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$StartFlipperAnimation;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StartFlipperAnimation extends WatchListDetailState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final StartFlipperAnimation INSTANCE = new StartFlipperAnimation();

        private StartFlipperAnimation() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 69;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 68 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$OpenStockTrading;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OpenStockTrading extends WatchListDetailState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        public OpenStockTrading(String str) {
            super(null);
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("OpenStockTrading(FlutterError=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 9;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 46 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.FlutterError;
            if (str == null) {
                int i2 = ColorUtilsCompanion + 119;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
                int i4 = FlutterError + 75;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            int i6 = FlutterError + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 109;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof OpenStockTrading) {
                return Intrinsics.areEqual(this.FlutterError, ((OpenStockTrading) p0).FlutterError);
            }
            int i4 = ColorUtilsCompanion + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$DisabledScrub;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DisabledScrub extends WatchListDetailState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final DisabledScrub INSTANCE = new DisabledScrub();

        private DisabledScrub() {
            super(null);
        }

        static {
            int i = FlutterError + 21;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState$EnabledScrub;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchListDetailState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EnabledScrub extends WatchListDetailState {
        private static int ColorUtils = 1;
        public static final EnabledScrub INSTANCE = new EnabledScrub();
        private static int IsEnabledMessageCompanion;

        private EnabledScrub() {
            super(null);
        }

        static {
            int i = ColorUtils + 89;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ WatchListDetailState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
