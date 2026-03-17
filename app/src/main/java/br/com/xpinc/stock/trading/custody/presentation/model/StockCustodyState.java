package br.com.xpinc.stock.trading.custody.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "", "<init>", "()V", "Loading", "Success", "SuccessBySSE", "StockCustodyDefault", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$Loading;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$StockCustodyDefault;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$Success;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$SuccessBySSE;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockCustodyState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$Loading;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends StockCustodyState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 43;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private StockCustodyState() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$Success;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "", "", "custodyList", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getCustodyList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockCustodyState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final List<List<String>> custodyList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Success(List<? extends List<String>> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.custodyList = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<List<String>> list = this.custodyList;
            StringBuilder sb = new StringBuilder("Success(custodyList=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.custodyList.hashCode();
            int i4 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<List<String>> getCustodyList() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.custodyList;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 9;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (Intrinsics.areEqual(this.custodyList, ((Success) other).custodyList)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Success copy(List<? extends List<String>> custodyList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(custodyList, "");
            Success success = new Success(custodyList);
            int i2 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return success;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<List<String>> component1() {
            List<List<String>> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 17;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                list = this.custodyList;
                int i4 = 91 / 0;
            } else {
                list = this.custodyList;
            }
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 6 / 0;
            }
            return list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 59;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i & 1;
            if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 79;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                list = success.custodyList;
            }
            Success successCopy = success.copy(list);
            int i8 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return successCopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$SuccessBySSE;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "custodyList", "<init>", "(Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;)V", "component1", "()Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "copy", "(Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$SuccessBySSE;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "getCustodyList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SuccessBySSE extends StockCustodyState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final StockTradingCustodyUiModel custodyList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SuccessBySSE(StockTradingCustodyUiModel stockTradingCustodyUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingCustodyUiModel, "");
            this.custodyList = stockTradingCustodyUiModel;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            StringBuilder sb = new StringBuilder("SuccessBySSE(custodyList=");
            sb.append(stockTradingCustodyUiModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.custodyList.hashCode();
            int i4 = ColorUtilsCompanion + 19;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final StockTradingCustodyUiModel getCustodyList() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            int i5 = i2 + 105;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 64 / 0;
            }
            return stockTradingCustodyUiModel;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            Object obj = null;
            if (!(other instanceof SuccessBySSE)) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return false;
                }
                obj.hashCode();
                throw null;
            }
            if (Intrinsics.areEqual(this.custodyList, ((SuccessBySSE) other).custodyList)) {
                return true;
            }
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 103;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 19;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final SuccessBySSE copy(StockTradingCustodyUiModel custodyList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(custodyList, "");
            SuccessBySSE successBySSE = new SuccessBySSE(custodyList);
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
            return successBySSE;
        }

        public final StockTradingCustodyUiModel component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 97;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            int i5 = i2 + 109;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 84 / 0;
            }
            return stockTradingCustodyUiModel;
        }

        public static /* synthetic */ SuccessBySSE copy$default(SuccessBySSE successBySSE, StockTradingCustodyUiModel stockTradingCustodyUiModel, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                stockTradingCustodyUiModel = successBySSE.custodyList;
            }
            SuccessBySSE successBySSECopy = successBySSE.copy(stockTradingCustodyUiModel);
            int i5 = ColorUtilsCompanion + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return successBySSECopy;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$StockCustodyDefault;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "custodyList", "<init>", "(Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;)V", "component1", "()Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "copy", "(Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;)Lbr/com/xpinc/stock/trading/custody/presentation/model/StockCustodyState$StockCustodyDefault;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/custody/presentation/model/StockTradingCustodyUiModel;", "getCustodyList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class StockCustodyDefault extends StockCustodyState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final StockTradingCustodyUiModel custodyList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StockCustodyDefault(StockTradingCustodyUiModel stockTradingCustodyUiModel) {
            super(null);
            Intrinsics.checkNotNullParameter(stockTradingCustodyUiModel, "");
            this.custodyList = stockTradingCustodyUiModel;
        }

        public final String toString() {
            int i = 2 % 2;
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            StringBuilder sb = new StringBuilder("StockCustodyDefault(custodyList=");
            sb.append(stockTradingCustodyUiModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.custodyList.hashCode();
            int i4 = IsEnabledMessageCompanion + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final StockTradingCustodyUiModel getCustodyList() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            if (i3 == 0) {
                int i4 = 22 / 0;
            }
            return stockTradingCustodyUiModel;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 65;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if ((!(other instanceof StockCustodyDefault)) || !Intrinsics.areEqual(this.custodyList, ((StockCustodyDefault) other).custodyList)) {
                return false;
            }
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        public final StockCustodyDefault copy(StockTradingCustodyUiModel custodyList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(custodyList, "");
            StockCustodyDefault stockCustodyDefault = new StockCustodyDefault(custodyList);
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 62 / 0;
            }
            return stockCustodyDefault;
        }

        public final StockTradingCustodyUiModel component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 3;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            StockTradingCustodyUiModel stockTradingCustodyUiModel = this.custodyList;
            int i4 = i2 + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTradingCustodyUiModel;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ StockCustodyDefault copy$default(StockCustodyDefault stockCustodyDefault, StockTradingCustodyUiModel stockTradingCustodyUiModel, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                stockTradingCustodyUiModel = stockCustodyDefault.custodyList;
            }
            StockCustodyDefault stockCustodyDefaultCopy = stockCustodyDefault.copy(stockTradingCustodyUiModel);
            int i4 = ColorUtils + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockCustodyDefaultCopy;
        }
    }

    public /* synthetic */ StockCustodyState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
