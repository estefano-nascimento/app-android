package br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel;

import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "", "<init>", "()V", "UpdateQuantity", "UpdateSide", "ShowOverview", "ScrollToTop", "Loading", "Error", "ErrorTimeout", "ErrorProfile", "Success", "SendStopOrder", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Error;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ErrorProfile;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Loading;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ScrollToTop;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$SendStopOrder;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ShowOverview;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Success;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$UpdateQuantity;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$UpdateSide;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StopTradeState {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$UpdateQuantity;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "", "p0", "<init>", "(D)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "D", "()D", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateQuantity extends StopTradeState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final double IsEnabledMessageCompanion;

        public UpdateQuantity(double d) {
            super(null);
            this.IsEnabledMessageCompanion = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("UpdateQuantity(IsEnabledMessageCompanion=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 75;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
                throw null;
            }
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
            int i3 = ColorUtilsCompanion + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iM;
        }

        public final double ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            double d = this.IsEnabledMessageCompanion;
            int i4 = i2 + 81;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 27 / 0;
            }
            return d;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == p0) {
                int i5 = i2 + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i2 + 29;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return true;
            }
            if (!(p0 instanceof UpdateQuantity)) {
                int i9 = i2 + 7;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (Double.compare(this.IsEnabledMessageCompanion, ((UpdateQuantity) p0).IsEnabledMessageCompanion) == 0) {
                return true;
            }
            int i11 = ColorUtilsCompanion + 109;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
    }

    private StopTradeState() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$UpdateSide;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/exchange/domain/model/Side;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpdateSide extends StopTradeState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Side ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSide(Side side) {
            super(null);
            Intrinsics.checkNotNullParameter(side, "");
            this.ColorUtilsCompanion = side;
        }

        public final String toString() {
            int i = 2 % 2;
            Side side = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("UpdateSide(ColorUtilsCompanion=");
            sb.append(side);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 103;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Side IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 97;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Side side = this.ColorUtilsCompanion;
            int i5 = i2 + 91;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 38 / 0;
            }
            return side;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = IsEnabledMessageCompanion + 67;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof UpdateSide)) {
                int i4 = FlutterError + 23;
                IsEnabledMessageCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            if (this.ColorUtilsCompanion == ((UpdateSide) p0).ColorUtilsCompanion) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 97;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ShowOverview;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "", "p0", "<init>", "(D)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "D", "FlutterError", "()D", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowOverview extends StopTradeState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final double ColorUtilsCompanion;

        public ShowOverview(double d) {
            super(null);
            this.ColorUtilsCompanion = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ShowOverview(ColorUtilsCompanion=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
            }
            int i3 = 60 / 0;
            return UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        }

        public final double FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            double d = this.ColorUtilsCompanion;
            int i5 = i2 + 13;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof ShowOverview)) {
                int i4 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Double.compare(this.ColorUtilsCompanion, ((ShowOverview) p0).ColorUtilsCompanion) == 0) {
                return true;
            }
            int i6 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ScrollToTop;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ScrollToTop extends StopTradeState {
        public static final ScrollToTop INSTANCE = new ScrollToTop();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private ScrollToTop() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                int i2 = 13 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Loading;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StopTradeState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 83;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Error;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StopTradeState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 43;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 65 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ErrorTimeout;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorTimeout extends StopTradeState {
        private static int FlutterError = 0;
        public static final ErrorTimeout INSTANCE = new ErrorTimeout();
        private static int IsEnabledMessage = 1;

        private ErrorTimeout() {
            super(null);
        }

        static {
            int i = FlutterError + 61;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$ErrorProfile;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ErrorProfile extends StopTradeState {
        private static int ColorUtils = 0;
        public static final ErrorProfile INSTANCE = new ErrorProfile();
        private static int IsEnabledMessage = 1;

        private ErrorProfile() {
            super(null);
        }

        static {
            int i = ColorUtils + 9;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$Success;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "", "p0", "Ljava/util/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Lkotlin/collections/ColorUtilsCompanion;", "p1", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtils", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StopTradeState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ArrayList<FeedbackInfo> FlutterError;
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str, ArrayList<FeedbackInfo> arrayList) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(arrayList, "");
            this.IsEnabledMessageCompanion = str;
            this.FlutterError = arrayList;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            ArrayList<FeedbackInfo> arrayList = this.FlutterError;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessageCompanion=");
            sb.append(str);
            sb.append(", FlutterError=");
            sb.append(arrayList);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 113;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 12 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.IsEnabledMessageCompanion.hashCode() * 31) + this.FlutterError.hashCode();
            int i4 = ColorUtilsCompanion + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 77;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ArrayList<FeedbackInfo> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            ArrayList<FeedbackInfo> arrayList = this.FlutterError;
            int i5 = i3 + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return arrayList;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 35;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(p0 instanceof Success)) {
                return false;
            }
            Success success = (Success) p0;
            if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, success.IsEnabledMessageCompanion)) {
                int i3 = ColorUtilsCompanion + 107;
                FlutterError = i3 % 128;
                return i3 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.FlutterError, success.FlutterError)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 23;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState$SendStopOrder;", "Lbr/com/xpinc/stock/trading/stoptrading/presentation/viewmodel/StopTradeState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SendStopOrder extends StopTradeState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final SendStopOrder INSTANCE = new SendStopOrder();

        private SendStopOrder() {
            super(null);
        }

        static {
            int i = FlutterError + 45;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StopTradeState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
