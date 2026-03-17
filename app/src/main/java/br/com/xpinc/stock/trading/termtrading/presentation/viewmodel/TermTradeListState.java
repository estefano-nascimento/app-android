package br.com.xpinc.stock.trading.termtrading.presentation.viewmodel;

import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "", "<init>", "()V", "Loading", "Error", "Empty", "ClosedMarket", "Success", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$ClosedMarket;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Empty;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermTradeListState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends TermTradeListState {
        private static int ColorUtils = 0;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 7;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private TermTradeListState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends TermTradeListState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = FlutterError + 53;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 21 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Empty;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends TermTradeListState {
        private static int ColorUtils = 1;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtils + 11;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$ClosedMarket;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ClosedMarket extends TermTradeListState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClosedMarket(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.FlutterError = str;
            this.ColorUtilsCompanion = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            String str2 = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("ClosedMarket(FlutterError=");
            sb.append(str);
            sb.append(", ColorUtilsCompanion=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 33 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            return i3 != 0 ? (iHashCode % 38) * this.ColorUtilsCompanion.hashCode() : (iHashCode * 31) + this.ColorUtilsCompanion.hashCode();
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            if (i3 != 0) {
                int i4 = 36 / 0;
            }
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 95;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ClosedMarket)) {
                int i4 = i2 + 7;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 != 0;
            }
            ClosedMarket closedMarket = (ClosedMarket) p0;
            if (!Intrinsics.areEqual(this.FlutterError, closedMarket.FlutterError)) {
                int i5 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtilsCompanion, closedMarket.ColorUtilsCompanion)) {
                return true;
            }
            int i7 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState$Success;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/viewmodel/TermTradeListState;", "", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/util/List;", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends TermTradeListState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final List<StockTradingTermTradeItemUIModel> ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<StockTradingTermTradeItemUIModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtils = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockTradingTermTradeItemUIModel> list = this.ColorUtils;
            StringBuilder sb = new StringBuilder("Success(ColorUtils=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 43 / 0;
            }
            return iHashCode;
        }

        public final List<StockTradingTermTradeItemUIModel> ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtils;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i2 = IsEnabledMessage + 69;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return false;
                }
                throw null;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, ((Success) p0).ColorUtils)) {
                int i6 = ColorUtilsCompanion + 43;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            int i8 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                return true;
            }
            throw null;
        }
    }

    public /* synthetic */ TermTradeListState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
