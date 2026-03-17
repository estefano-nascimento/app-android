package br.com.xpinc.stock.trading.order.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcceptOrderPushState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Loading;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends AcceptOrderPushState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 11;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 84 / 0;
            }
        }
    }

    private AcceptOrderPushState() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Error;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Error extends AcceptOrderPushState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        public Error(int i) {
            super(null);
            this.ColorUtilsCompanion = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Error(ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.ColorUtilsCompanion;
            int i6 = i3 + 105;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.ColorUtilsCompanion;
            int i5 = i3 + 97;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof Error)) {
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i3 % 128;
                return i3 % 2 == 0;
            }
            if (this.ColorUtilsCompanion != ((Error) p0).ColorUtilsCompanion) {
                return false;
            }
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState$Success;", "Lbr/com/xpinc/stock/trading/order/presentation/viewmodel/AcceptOrderPushState;", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends AcceptOrderPushState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final int ColorUtilsCompanion;

        public Success(int i) {
            super(null);
            this.ColorUtilsCompanion = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 85;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 24 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i5 = 49 / 0;
            }
            return i4;
        }

        public final int IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.ColorUtilsCompanion;
            int i5 = i2 + 117;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 38 / 0;
            }
            return i4;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = i2 + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.ColorUtilsCompanion == ((Success) p0).ColorUtilsCompanion) {
                return true;
            }
            int i6 = i2 + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    public /* synthetic */ AcceptOrderPushState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
