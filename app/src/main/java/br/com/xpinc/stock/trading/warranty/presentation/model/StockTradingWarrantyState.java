package br.com.xpinc.stock.trading.warranty.presentation.model;

import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState;", "", "<init>", "()V", "Error", "Loading", "Success", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Error;", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Loading;", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingWarrantyState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Error;", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingWarrantyState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 1;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradingWarrantyState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Loading;", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingWarrantyState {
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Success;", "Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState;", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "warranty", "<init>", "(Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;)V", "component1", "()Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "copy", "(Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;)Lbr/com/xpinc/stock/trading/warranty/presentation/model/StockTradingWarrantyState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "getWarranty"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockTradingWarrantyState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final Warranty warranty;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(Warranty warranty) {
            super(null);
            Intrinsics.checkNotNullParameter(warranty, "");
            this.warranty = warranty;
        }

        public final String toString() {
            int i = 2 % 2;
            Warranty warranty = this.warranty;
            StringBuilder sb = new StringBuilder("Success(warranty=");
            sb.append(warranty);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.warranty.hashCode();
            if (i3 == 0) {
                int i4 = 66 / 0;
            }
            return iHashCode;
        }

        public final Warranty getWarranty() {
            Warranty warranty;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                warranty = this.warranty;
                int i4 = 29 / 0;
            } else {
                warranty = this.warranty;
            }
            int i5 = i3 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 54 / 0;
            }
            return warranty;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                int i2 = ColorUtils + 83;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.warranty, ((Success) other).warranty)) {
                int i4 = ColorUtils + 17;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = ColorUtils + 29;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 94 / 0;
            }
            return true;
        }

        public final Success copy(Warranty warranty) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(warranty, "");
            Success success = new Success(warranty);
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final Warranty component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Warranty warranty = this.warranty;
            if (i3 != 0) {
                int i4 = 25 / 0;
            }
            return warranty;
        }

        public static /* synthetic */ Success copy$default(Success success, Warranty warranty, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                warranty = success.warranty;
            }
            Success successCopy = success.copy(warranty);
            int i5 = ColorUtils + 57;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return successCopy;
            }
            throw null;
        }
    }

    public /* synthetic */ StockTradingWarrantyState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
