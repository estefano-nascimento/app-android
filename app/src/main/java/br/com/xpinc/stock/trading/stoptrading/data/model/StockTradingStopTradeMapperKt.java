package br.com.xpinc.stock.trading.stoptrading.data.model;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.stoptrading.domain.model.StockTradingStopType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\n¢\u0006\u0004\b\u0002\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)I", "Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/stoptrading/domain/model/StockTradingStopType;)I", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)I", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTradingStopTradeMapperKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final int IsEnabledMessageCompanion(OrderTimeInForce orderTimeInForce) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderTimeInForce, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[orderTimeInForce.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            int i4 = IsEnabledMessageCompanion + 47;
            FlutterError = i4 % 128;
            i3 = (i4 % 2 == 0 ? i2 == 2 : i2 == 2) ? 2 : i2 != 3 ? 0 : 7;
        }
        int i5 = IsEnabledMessageCompanion + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i3;
    }

    public static final int ColorUtils(StockTradingStopType stockTradingStopType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingStopType, "");
        int i2 = WhenMappings.$EnumSwitchMapping$1[stockTradingStopType.ordinal()];
        if (i2 == 1) {
            return 2;
        }
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (i2 == 2) {
            return 3;
        }
        int i6 = i3 + 27;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i3 + 9;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        if (r4 != 3) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        r4 = br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.IsEnabledMessageCompanion + 3;
        br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.FlutterError = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r4 != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if (r4 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r4 == 2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.TradeModule r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.FlutterError
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.WhenMappings.$EnumSwitchMapping$2
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == 0) goto L42
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.WhenMappings.$EnumSwitchMapping$2
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L42
        L2c:
            if (r4 == r0) goto L40
            r1 = 3
            if (r4 != r1) goto L3a
            int r4 = br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.IsEnabledMessageCompanion
            int r4 = r4 + r1
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.FlutterError = r1
            int r4 = r4 % r0
            goto L43
        L3a:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L40:
            r0 = r2
            goto L43
        L42:
            r0 = 0
        L43:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.stoptrading.data.model.StockTradingStopTradeMapperKt.ColorUtilsCompanion(br.com.xpinc.stock.exchange.domain.model.TradeModule):int");
    }

    public static final int IsEnabledMessageCompanion(Side side) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(side, "");
        int i4 = WhenMappings.$EnumSwitchMapping$3[side.ordinal()];
        int i5 = 1;
        if (i4 != 1) {
            int i6 = IsEnabledMessageCompanion + 35;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                if (i4 == 2) {
                    i5 = 3;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i4 == 2) {
                i5 = 2;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i7 = IsEnabledMessageCompanion + 91;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i5;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[OrderTimeInForce.values().length];
            try {
                iArr[OrderTimeInForce.DAY.ordinal()] = 1;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 3;
                int i2 = FlutterError + 109;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StockTradingStopType.values().length];
            try {
                iArr2[StockTradingStopType.STOP_LOSS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[StockTradingStopType.STOP_GAIN_LOSS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[TradeModule.values().length];
            try {
                iArr3[TradeModule.UNKNOW.ordinal()] = 1;
                int i4 = ColorUtils + 29;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 / 3;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[TradeModule.DAY_TRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[TradeModule.SWING_TRADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[Side.values().length];
            try {
                iArr4[Side.BUY.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[Side.SELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }
}
