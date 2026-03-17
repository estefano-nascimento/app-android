package br.com.xpinc.stock.trading.termtrading.presentation.viewmodel;

import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "", "<init>", "()V", "Loading", "EnableSendButton", "ScrollToTop", "Error", "ErrorTimeout", "ErrorClosedMarket", "SendOrder", "ShowOverview", "UpdateQuantity", "Success", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$EnableSendButton;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ErrorClosedMarket;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ScrollToTop;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$SendOrder;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ShowOverview;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Success;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$UpdateQuantity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermTradeState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TermTradeState {
        private static int ColorUtilsCompanion = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessageCompanion = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private TermTradeState() {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$EnableSendButton;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "IsEnabledMessage", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class EnableSendButton extends TermTradeState {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        public EnableSendButton(boolean z) {
            super(null);
            this.IsEnabledMessage = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("EnableSendButton(IsEnabledMessage=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final boolean IsEnabledMessage() {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                z = this.IsEnabledMessage;
                int i4 = 71 / 0;
            } else {
                z = this.IsEnabledMessage;
            }
            int i5 = i2 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 76 / 0;
            }
            return z;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.IsEnabledMessage;
            if (i3 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(z);
            }
            UByte$$ExternalSyntheticBackport0.m(z);
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof EnableSendButton)) {
                return false;
            }
            if (this.IsEnabledMessage == ((EnableSendButton) p0).IsEnabledMessage) {
                return true;
            }
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ScrollToTop;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ScrollToTop extends TermTradeState {
        private static int FlutterError = 1;
        public static final ScrollToTop INSTANCE = new ScrollToTop();
        private static int IsEnabledMessageCompanion;

        private ScrollToTop() {
            super(null);
        }

        static {
            int i = FlutterError + 21;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends TermTradeState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = FlutterError + 9;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorTimeout extends TermTradeState {
        private static int FlutterError = 0;
        public static final ErrorTimeout INSTANCE = new ErrorTimeout();
        private static int IsEnabledMessage = 1;

        private ErrorTimeout() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 11;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ErrorClosedMarket;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ErrorClosedMarket extends TermTradeState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorClosedMarket(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.ColorUtilsCompanion = str;
            this.ColorUtils = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtilsCompanion;
            String str2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder("ErrorClosedMarket(ColorUtilsCompanion=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.ColorUtilsCompanion.hashCode() * 31) + this.ColorUtils.hashCode();
            int i4 = ColorUtils + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i3 + 29;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 40 / 0;
            }
            return str;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtils;
            int i5 = i2 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ErrorClosedMarket)) {
                int i4 = i2 + 49;
                int i5 = i4 % 128;
                ColorUtilsCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 93;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            ErrorClosedMarket errorClosedMarket = (ErrorClosedMarket) p0;
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, errorClosedMarket.ColorUtilsCompanion) || !Intrinsics.areEqual(this.ColorUtils, errorClosedMarket.ColorUtils)) {
                return false;
            }
            int i9 = ColorUtils + 103;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$SendOrder;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SendOrder extends TermTradeState {
        private static int ColorUtils = 1;
        public static final SendOrder INSTANCE = new SendOrder();
        private static int IsEnabledMessage;

        private SendOrder() {
            super(null);
        }

        static {
            int i = ColorUtils + 35;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$ShowOverview;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowOverview extends TermTradeState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final ShowOverview INSTANCE = new ShowOverview();

        private ShowOverview() {
            super(null);
        }

        static {
            int i = FlutterError + 9;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$UpdateQuantity;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "", "p0", "<init>", "(D)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "D", "()D"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateQuantity extends TermTradeState {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final double IsEnabledMessage;

        public UpdateQuantity(double d) {
            super(null);
            this.IsEnabledMessage = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("UpdateQuantity(IsEnabledMessage=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            }
            UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final double IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            double d = this.IsEnabledMessage;
            int i4 = i3 + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return d;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 19;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (p0 instanceof UpdateQuantity) {
                if (Double.compare(this.IsEnabledMessage, ((UpdateQuantity) p0).IsEnabledMessage) == 0) {
                    return true;
                }
                int i7 = IsEnabledMessageCompanion + 123;
                FlutterError = i7 % 128;
                return i7 % 2 == 0;
            }
            int i8 = i3 + 87;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 14 / 0;
            }
            return false;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R*\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState$Success;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeState;", "", "p0", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "Ljava/util/ArrayList;", "IsEnabledMessageCompanion", "()Ljava/util/ArrayList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends TermTradeState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final ArrayList<FeedbackInfo> ColorUtils;
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str, ArrayList<FeedbackInfo> arrayList) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(arrayList, "");
            this.FlutterError = str;
            this.ColorUtils = arrayList;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            ArrayList<FeedbackInfo> arrayList = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtils=");
            sb.append(arrayList);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.FlutterError.hashCode() * 31) + this.ColorUtils.hashCode();
            int i4 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 != 0) {
                int i4 = 24 / 0;
            }
            return str;
        }

        public final ArrayList<FeedbackInfo> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            ArrayList<FeedbackInfo> arrayList = this.ColorUtils;
            int i5 = i3 + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return arrayList;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            Success success = (Success) p0;
            if (!Intrinsics.areEqual(this.FlutterError, success.FlutterError)) {
                int i4 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, success.ColorUtils)) {
                return true;
            }
            int i6 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    public /* synthetic */ TermTradeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
