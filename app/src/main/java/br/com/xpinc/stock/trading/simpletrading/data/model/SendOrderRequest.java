package br.com.xpinc.stock.trading.simpletrading.data.model;

import br.com.xpinc.stock.exchange.domain.model.OrderTimeInForce;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0011Jl\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b*\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b+\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b,\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b-\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0011R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b/\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderRequest;", "", "", "symbol", "", FirebaseAnalytics.Param.QUANTITY, "", "module", "timeInForce", "side", "expireDate", FirebaseAnalytics.Param.PRICE, "securityType", "uniqueId", "<init>", "(Ljava/lang/String;DIIILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;DIIILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getSymbol", "D", "getQuantity", "I", "getModule", "getTimeInForce", "getSide", "getExpireDate", "getPrice", "getSecurityType", "getUniqueId", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SendOrderRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String expireDate;
    private final int module;
    private final double price;
    private final double quantity;
    private final String securityType;
    private final int side;
    private final String symbol;
    private final int timeInForce;
    private final String uniqueId;

    public SendOrderRequest(String str, double d, int i, int i2, int i3, String str2, double d2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.symbol = str;
        this.quantity = d;
        this.module = i;
        this.timeInForce = i2;
        this.side = i3;
        this.expireDate = str2;
        this.price = d2;
        this.securityType = str3;
        this.uniqueId = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SendOrderRequest(String str, double d, int i, int i2, int i3, String str2, double d2, String str3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        if ((i4 & 256) != 0) {
            int i5 = ColorUtilsCompanion + 125;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i7 = i6 + 33;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str5 = "AXA";
        } else {
            str5 = str4;
        }
        this(str, d, i, i2, i3, str2, d2, str3, str5);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderRequest$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Side;)I", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)I", "Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;", "(Lbr/com/xpinc/stock/exchange/domain/model/OrderTimeInForce;)I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r4
          0x002e: PHI (r4v3 int) = (r4v2 int), (r4v10 int) binds: [B:9:0x002c, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Side r4) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.ColorUtilsCompanion
                int r1 = r1 + 31
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 1
                if (r1 != 0) goto L21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                int[] r1 = br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.WhenMappings.$EnumSwitchMapping$0
                int r4 = r4.ordinal()
                r4 = r1[r4]
                if (r4 == r3) goto L1f
                goto L2e
            L1f:
                r3 = 0
                goto L38
            L21:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                int[] r1 = br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.WhenMappings.$EnumSwitchMapping$0
                int r4 = r4.ordinal()
                r4 = r1[r4]
                if (r4 == r3) goto L38
            L2e:
                if (r4 != r0) goto L32
                r3 = r0
                goto L38
            L32:
                kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                r4.<init>()
                throw r4
            L38:
                int r4 = br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.ColorUtilsCompanion
                int r4 = r4 + 119
                int r1 = r4 % 128
                br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.IsEnabledMessage = r1
                int r4 = r4 % r0
                if (r4 == 0) goto L44
                return r3
            L44:
                r4 = 0
                r4.hashCode()
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest.Companion.IsEnabledMessageCompanion(br.com.xpinc.stock.exchange.domain.model.Side):int");
        }

        public static int ColorUtilsCompanion(TradeModule p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
            if (i4 == 1) {
                return 0;
            }
            if (i4 == 2) {
                return 1;
            }
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return 2;
        }

        public static int IsEnabledMessageCompanion(OrderTimeInForce p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i3 = WhenMappings.$EnumSwitchMapping$2[p0.ordinal()];
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            switch (WhenMappings.$EnumSwitchMapping$2[p0.ordinal()]) {
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    int i4 = ColorUtilsCompanion + 93;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                    return 6;
                case 7:
                    return 7;
                case 8:
                    int i6 = IsEnabledMessage + 55;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 2 / 3;
                    }
                    return 8;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;
            public static final /* synthetic */ int[] $EnumSwitchMapping$2;
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            static {
                int[] iArr = new int[Side.values().length];
                try {
                    iArr[Side.BUY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Side.SELL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[TradeModule.values().length];
                try {
                    iArr2[TradeModule.UNKNOW.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[TradeModule.DAY_TRADE.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[TradeModule.SWING_TRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
                int[] iArr3 = new int[OrderTimeInForce.values().length];
                try {
                    iArr3[OrderTimeInForce.DAY.ordinal()] = 1;
                    int i = ColorUtilsCompanion + 5;
                    ColorUtils = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr3[OrderTimeInForce.GOOD_TILL_CANCEL.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr3[OrderTimeInForce.AT_THE_OPENING.ordinal()] = 3;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr3[OrderTimeInForce.IMEDIATE_OR_CANCEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr3[OrderTimeInForce.FILL_OR_KILL.ordinal()] = 5;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr3[OrderTimeInForce.GOOD_TILL_CROSSING.ordinal()] = 6;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr3[OrderTimeInForce.GOOD_TILL_DATE.ordinal()] = 7;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr3[OrderTimeInForce.AT_THE_CLOSE.ordinal()] = 8;
                    int i3 = ColorUtils + 99;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    int i5 = 2 % 2;
                } catch (NoSuchFieldError unused13) {
                }
                $EnumSwitchMapping$2 = iArr3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        double d = this.quantity;
        int i2 = this.module;
        int i3 = this.timeInForce;
        int i4 = this.side;
        String str2 = this.expireDate;
        double d2 = this.price;
        String str3 = this.securityType;
        String str4 = this.uniqueId;
        StringBuilder sb = new StringBuilder("SendOrderRequest(symbol=");
        sb.append(str);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", module=");
        sb.append(i2);
        sb.append(", timeInForce=");
        sb.append(i3);
        sb.append(", side=");
        sb.append(i4);
        sb.append(", expireDate=");
        sb.append(str2);
        sb.append(", price=");
        sb.append(d2);
        sb.append(", securityType=");
        sb.append(str3);
        sb.append(", uniqueId=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.symbol.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.quantity);
        int i2 = this.module;
        int i3 = this.timeInForce;
        int i4 = this.side;
        String str = this.expireDate;
        if (str == null) {
            int i5 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iM2 = (((((((((((((((iHashCode2 * 31) + iM) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + this.securityType.hashCode()) * 31) + this.uniqueId.hashCode();
        int i7 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 2 / 0;
        }
        return iM2;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.uniqueId;
        }
        throw null;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.timeInForce;
        int i6 = i3 + 85;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 20 / 0;
        }
        return i5;
    }

    public final String getSymbol() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.symbol;
            int i4 = 29 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.side;
        int i6 = i3 + 111;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getSecurityType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.securityType;
        }
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.quantity;
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.price;
        }
        int i3 = 18 / 0;
        return this.price;
    }

    public final int getModule() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.module;
        int i6 = i2 + 11;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.expireDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SendOrderRequest)) {
            int i4 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 14 / 0;
            }
            return false;
        }
        SendOrderRequest sendOrderRequest = (SendOrderRequest) other;
        if (!Intrinsics.areEqual(this.symbol, sendOrderRequest.symbol)) {
            int i6 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.quantity, sendOrderRequest.quantity) != 0 || this.module != sendOrderRequest.module || this.timeInForce != sendOrderRequest.timeInForce) {
            return false;
        }
        if (this.side != sendOrderRequest.side) {
            int i8 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.expireDate, sendOrderRequest.expireDate) || Double.compare(this.price, sendOrderRequest.price) != 0 || !Intrinsics.areEqual(this.securityType, sendOrderRequest.securityType)) {
            return false;
        }
        if (Intrinsics.areEqual(this.uniqueId, sendOrderRequest.uniqueId)) {
            return true;
        }
        int i9 = IsEnabledMessage + 29;
        int i10 = i9 % 128;
        ColorUtilsCompanion = i10;
        boolean z = i9 % 2 == 0;
        int i11 = i10 + 51;
        IsEnabledMessage = i11 % 128;
        if (i11 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SendOrderRequest copy(String symbol, double quantity, int module, int timeInForce, int side, String expireDate, double price, String securityType, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(securityType, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        SendOrderRequest sendOrderRequest = new SendOrderRequest(symbol, quantity, module, timeInForce, side, expireDate, price, securityType, uniqueId);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return sendOrderRequest;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component8() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.securityType;
            int i4 = 85 / 0;
        } else {
            str = this.securityType;
        }
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.price;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.expireDate;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.side;
        int i6 = i2 + 45;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 23 / 0;
        }
        return i5;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.timeInForce;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
        return i4;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.module;
        int i6 = i2 + 35;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.quantity;
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbol;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public static /* synthetic */ SendOrderRequest copy$default(SendOrderRequest sendOrderRequest, String str, double d, int i, int i2, int i3, String str2, double d2, String str3, String str4, int i4, Object obj) {
        int i5;
        int i6;
        String str5;
        double d3;
        String str6;
        int i7 = 2 % 2;
        String str7 = (i4 & 1) != 0 ? sendOrderRequest.symbol : str;
        double d4 = (i4 & 2) != 0 ? sendOrderRequest.quantity : d;
        Object obj2 = null;
        if ((i4 & 4) != 0) {
            int i8 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = sendOrderRequest.module;
                obj2.hashCode();
                throw null;
            }
            i5 = sendOrderRequest.module;
        } else {
            i5 = i;
        }
        int i10 = (i4 & 8) != 0 ? sendOrderRequest.timeInForce : i2;
        if ((i4 & 16) != 0) {
            int i11 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = sendOrderRequest.side;
                obj2.hashCode();
                throw null;
            }
            i6 = sendOrderRequest.side;
        } else {
            i6 = i3;
        }
        if ((i4 & 32) != 0) {
            int i13 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 != 0) {
                String str8 = sendOrderRequest.expireDate;
                throw null;
            }
            str5 = sendOrderRequest.expireDate;
        } else {
            str5 = str2;
        }
        if ((i4 & 64) != 0) {
            int i14 = ColorUtilsCompanion + 103;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            d3 = sendOrderRequest.price;
        } else {
            d3 = d2;
        }
        if ((i4 & 128) != 0) {
            int i16 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
            str6 = sendOrderRequest.securityType;
        } else {
            str6 = str3;
        }
        return sendOrderRequest.copy(str7, d4, i5, i10, i6, str5, d3, str6, (i4 & 256) != 0 ? sendOrderRequest.uniqueId : str4);
    }

    static {
        int i = FlutterError + 73;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
