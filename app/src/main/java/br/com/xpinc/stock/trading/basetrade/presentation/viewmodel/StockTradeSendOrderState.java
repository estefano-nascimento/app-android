package br.com.xpinc.stock.trading.basetrade.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "", "<init>", "()V", "Loading", "Error", "ErrorTimeout", "Success", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Error;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Loading;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradeSendOrderState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Loading;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradeSendOrderState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 9;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 25 / 0;
            }
        }
    }

    private StockTradeSendOrderState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Error;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradeSendOrderState {
        private static int ColorUtilsCompanion = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage;

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 59;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorTimeout extends StockTradeSendOrderState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ErrorTimeout INSTANCE = new ErrorTimeout();

        private ErrorTimeout() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 71;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState$Success;", "Lbr/com/xpinc/stock/trading/basetrade/presentation/viewmodel/StockTradeSendOrderState;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockTradeSendOrderState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtilsCompanion.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i3 = FlutterError + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 5;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 59;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 51;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof Success) {
                return Intrinsics.areEqual(this.ColorUtilsCompanion, ((Success) p0).ColorUtilsCompanion);
            }
            int i4 = FlutterError + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    public /* synthetic */ StockTradeSendOrderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
