package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "", "<init>", "()V", "Loading", "Error", "Success", "Disconnected", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Disconnected;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SseConnectionState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends SseConnectionState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        public Loading(int i) {
            super(null);
            this.FlutterError = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.FlutterError;
            StringBuilder sb = new StringBuilder("Loading(FlutterError=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 109;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = this.FlutterError;
            int i5 = i2 + 11;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 90 / 0;
            }
            return i4;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                return true;
            }
            if (p0 instanceof Loading) {
                return this.FlutterError == ((Loading) p0).FlutterError;
            }
            int i5 = i2 + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    private SseConnectionState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends SseConnectionState {
        private static int FlutterError = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = FlutterError + 93;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends SseConnectionState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        static {
            int i = FlutterError + 9;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState$Disconnected;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/SseConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Disconnected extends SseConnectionState {
        private static int FlutterError = 1;
        public static final Disconnected INSTANCE = new Disconnected();
        private static int IsEnabledMessageCompanion;

        private Disconnected() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ SseConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
