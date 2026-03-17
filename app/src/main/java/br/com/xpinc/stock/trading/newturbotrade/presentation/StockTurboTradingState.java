package br.com.xpinc.stock.trading.newturbotrade.presentation;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "", "<init>", "()V", "Loading", "Error", "Success", "ShowWarningInfos", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Error;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Loading;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$ShowWarningInfos;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTurboTradingState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Loading;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTurboTradingState {
        private static int ColorUtils = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 113;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTurboTradingState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Error;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTurboTradingState {
        private static int ColorUtilsCompanion = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 67;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$Success;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends StockTurboTradingState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 11;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState$ShowWarningInfos;", "Lbr/com/xpinc/stock/trading/newturbotrade/presentation/StockTurboTradingState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtils", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowWarningInfos extends StockTurboTradingState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtils;

        public ShowWarningInfos(boolean z) {
            super(null);
            this.ColorUtils = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ShowWarningInfos(ColorUtils=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 40 / 0;
            }
            return string;
        }

        public final boolean ColorUtils() {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 51;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                z = this.ColorUtils;
                int i4 = 58 / 0;
            } else {
                z = this.ColorUtils;
            }
            int i5 = i2 + 23;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            int i4 = ColorUtils + 47;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iM;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof ShowWarningInfos) {
                return this.ColorUtils == ((ShowWarningInfos) p0).ColorUtils;
            }
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    public /* synthetic */ StockTurboTradingState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
