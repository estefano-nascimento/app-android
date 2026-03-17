package br.com.xpinc.stock.trading.termtrading.presentation.model;

import br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState;", "", "<init>", "()V", "Loading", "Error", "Empty", "Success", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Empty;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockTradingTermTradeListState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Loading;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockTradingTermTradeListState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 111;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private StockTradingTermTradeListState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Error;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends StockTradingTermTradeListState {
        private static int ColorUtils = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 77;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Empty;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends StockTradingTermTradeListState {
        private static int ColorUtils = 0;
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtils + 81;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 28 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Success;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState;", "", "Lbr/com/xpinc/stock/trading/termtrading/domain/model/StockTradingTermTrade;", "termList", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeListState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getTermList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockTradingTermTradeListState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final List<StockTradingTermTrade> termList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<StockTradingTermTrade> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.termList = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockTradingTermTrade> list = this.termList;
            StringBuilder sb = new StringBuilder("Success(termList=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                this.termList.hashCode();
                throw null;
            }
            int iHashCode = this.termList.hashCode();
            int i3 = FlutterError + 81;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 95 / 0;
            }
            return iHashCode;
        }

        public final List<StockTradingTermTrade> getTermList() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<StockTradingTermTrade> list = this.termList;
            int i5 = i3 + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success) == true) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r1 = r1 + 35;
            br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success.FlutterError = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.termList, ((br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success) r6).termList) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success.ColorUtilsCompanion
                int r2 = r1 + 109
                int r3 = r2 % 128
                br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success.FlutterError = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 40
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success
                if (r2 == r3) goto L25
                int r1 = r1 + 35
                int r6 = r1 % 128
                br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success.FlutterError = r6
                int r1 = r1 % r0
                return r4
            L25:
                br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState$Success r6 = (br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success) r6
                java.util.List<br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade> r0 = r5.termList
                java.util.List<br.com.xpinc.stock.trading.termtrading.domain.model.StockTradingTermTrade> r6 = r6.termList
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L32
                return r4
            L32:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeListState.Success.equals(java.lang.Object):boolean");
        }

        public final Success copy(List<StockTradingTermTrade> termList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(termList, "");
            Success success = new Success(termList);
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final List<StockTradingTermTrade> component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            List<StockTradingTermTrade> list = this.termList;
            int i5 = i3 + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 15;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 27;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    list = success.termList;
                    int i7 = 55 / 0;
                } else {
                    list = success.termList;
                }
                int i8 = i4 + 5;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 2 / 5;
                }
            }
            return success.copy(list);
        }
    }

    public /* synthetic */ StockTradingTermTradeListState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
