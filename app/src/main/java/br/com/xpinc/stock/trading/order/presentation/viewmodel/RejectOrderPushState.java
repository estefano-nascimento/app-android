package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RejectOrderPushState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends RejectOrderPushState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 41;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private RejectOrderPushState() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends RejectOrderPushState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int ColorUtils;

        public Error(int i) {
            super(null);
            this.ColorUtils = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Error(ColorUtils=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 81;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.ColorUtils;
            int i5 = i2 + 61;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.ColorUtils;
            int i6 = i2 + 93;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 84 / 0;
            }
            return i5;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Error)) {
                int i4 = ColorUtilsCompanion + 55;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.ColorUtils == ((Error) p0).ColorUtils) {
                return true;
            }
            int i6 = ColorUtilsCompanion + 93;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/RejectOrderPushState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends RejectOrderPushState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final int ColorUtils;

        public Success(int i) {
            super(null);
            this.ColorUtils = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 70 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.ColorUtils;
            int i6 = i3 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 0;
            }
            return i5;
        }

        public final int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(!(p0 instanceof Success))) {
                return this.ColorUtils == ((Success) p0).ColorUtils;
            }
            int i4 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
    }

    public /* synthetic */ RejectOrderPushState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
