package br.com.xpinc.stock.trading.order.presentation.model.mapper;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.xpinc.soma.core.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingOrderStatusColor;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getColor", "()I", "I", "Companion", "DEFAULT", "NEW", "PARTIALLY_FILLED", "FILLED", "CANCELED", "REPLACED", "PENDING_CANCEL", "STOPPED", "REJECTED", Card.SUSPENDED, "AGENDADA", "ACCEPTED_FOR_BIDDING", "PENDING_REPLACE", "ANULADA", "MODIFICACAO_AGENDADA", "CANCELAMENTO_AGENDADO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderStatusColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTradingOrderStatusColor[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int id;
    public static final StockTradingOrderStatusColor DEFAULT = new StockTradingOrderStatusColor("DEFAULT", 0, -1);
    public static final StockTradingOrderStatusColor NEW = new StockTradingOrderStatusColor("NEW", 1, 0);
    public static final StockTradingOrderStatusColor PARTIALLY_FILLED = new StockTradingOrderStatusColor("PARTIALLY_FILLED", 2, 1);
    public static final StockTradingOrderStatusColor FILLED = new StockTradingOrderStatusColor("FILLED", 3, 2);
    public static final StockTradingOrderStatusColor CANCELED = new StockTradingOrderStatusColor("CANCELED", 4, 4);
    public static final StockTradingOrderStatusColor REPLACED = new StockTradingOrderStatusColor("REPLACED", 5, 5);
    public static final StockTradingOrderStatusColor PENDING_CANCEL = new StockTradingOrderStatusColor("PENDING_CANCEL", 6, 6);
    public static final StockTradingOrderStatusColor STOPPED = new StockTradingOrderStatusColor("STOPPED", 7, 7);
    public static final StockTradingOrderStatusColor REJECTED = new StockTradingOrderStatusColor("REJECTED", 8, 8);
    public static final StockTradingOrderStatusColor SUSPENDED = new StockTradingOrderStatusColor(Card.SUSPENDED, 9, 9);
    public static final StockTradingOrderStatusColor AGENDADA = new StockTradingOrderStatusColor("AGENDADA", 10, 12);
    public static final StockTradingOrderStatusColor ACCEPTED_FOR_BIDDING = new StockTradingOrderStatusColor("ACCEPTED_FOR_BIDDING", 11, 13);
    public static final StockTradingOrderStatusColor PENDING_REPLACE = new StockTradingOrderStatusColor("PENDING_REPLACE", 12, 14);
    public static final StockTradingOrderStatusColor ANULADA = new StockTradingOrderStatusColor("ANULADA", 13, 15);
    public static final StockTradingOrderStatusColor MODIFICACAO_AGENDADA = new StockTradingOrderStatusColor("MODIFICACAO_AGENDADA", 14, 19);
    public static final StockTradingOrderStatusColor CANCELAMENTO_AGENDADO = new StockTradingOrderStatusColor("CANCELAMENTO_AGENDADO", 15, 20);

    private StockTradingOrderStatusColor(String str, int i, int i2) {
        this.id = i2;
    }

    public static final /* synthetic */ int access$getId$p(StockTradingOrderStatusColor stockTradingOrderStatusColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = stockTradingOrderStatusColor.id;
        int i6 = i2 + 109;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 42 / 0;
        }
        return i5;
    }

    static {
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr$values = $values();
        $VALUES = stockTradingOrderStatusColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTradingOrderStatusColorArr$values);
        INSTANCE = new Companion(null);
        int i = FlutterError + 63;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 12 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingOrderStatusColor$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingOrderStatusColor;", "ColorUtils", "(I)Lbr/com/xpinc/stock/trading/order/presentation/model/mapper/StockTradingOrderStatusColor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockTradingOrderStatusColor ColorUtils(int p0) {
            StockTradingOrderStatusColor[] stockTradingOrderStatusColorArrValues;
            int length;
            Object obj;
            StockTradingOrderStatusColor stockTradingOrderStatusColor;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = 0;
            if (i2 % 2 == 0) {
                stockTradingOrderStatusColorArrValues = StockTradingOrderStatusColor.values();
                length = stockTradingOrderStatusColorArrValues.length;
            } else {
                stockTradingOrderStatusColorArrValues = StockTradingOrderStatusColor.values();
                length = stockTradingOrderStatusColorArrValues.length;
            }
            while (true) {
                obj = null;
                if (i3 >= length) {
                    stockTradingOrderStatusColor = null;
                    break;
                }
                int i4 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                stockTradingOrderStatusColor = stockTradingOrderStatusColorArrValues[i3];
                if (StockTradingOrderStatusColor.access$getId$p(stockTradingOrderStatusColor) == p0) {
                    break;
                }
                int i6 = IsEnabledMessage;
                int i7 = i6 + 87;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                i3++;
                int i9 = i6 + 49;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
            if (stockTradingOrderStatusColor != null) {
                return stockTradingOrderStatusColor;
            }
            int i11 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                return StockTradingOrderStatusColor.DEFAULT;
            }
            StockTradingOrderStatusColor stockTradingOrderStatusColor2 = StockTradingOrderStatusColor.DEFAULT;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getColor() {
        int i;
        int i2;
        int i3 = 2 % 2;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
                i = R.color.FlutterError;
                i2 = IsEnabledMessageCompanion + 17;
                ColorUtilsCompanion = i2 % 128;
                break;
            case 4:
            case 5:
            case 6:
                return R.color.ColorUtils;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                i = R.color.IsEnabledMessage;
                i2 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i2 % 128;
                break;
            default:
                return R.color.ColorUtilsCompanion;
        }
        int i4 = i2 % 2;
        return i;
    }

    public static StockTradingOrderStatusColor valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (StockTradingOrderStatusColor) Enum.valueOf(StockTradingOrderStatusColor.class, str);
        }
        int i3 = 74 / 0;
        return (StockTradingOrderStatusColor) Enum.valueOf(StockTradingOrderStatusColor.class, str);
    }

    public static StockTradingOrderStatusColor[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr = (StockTradingOrderStatusColor[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderStatusColorArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[StockTradingOrderStatusColor.values().length];
            try {
                iArr[StockTradingOrderStatusColor.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockTradingOrderStatusColor.REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StockTradingOrderStatusColor.ANULADA.ordinal()] = 3;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StockTradingOrderStatusColor.NEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StockTradingOrderStatusColor.REPLACED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StockTradingOrderStatusColor.ACCEPTED_FOR_BIDDING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StockTradingOrderStatusColor.DEFAULT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StockTradingOrderStatusColor.SUSPENDED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StockTradingOrderStatusColor.AGENDADA.ordinal()] = 9;
                int i2 = 2 % 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StockTradingOrderStatusColor.CANCELED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StockTradingOrderStatusColor.PENDING_CANCEL.ordinal()] = 11;
                int i3 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StockTradingOrderStatusColor.PENDING_REPLACE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StockTradingOrderStatusColor.CANCELAMENTO_AGENDADO.ordinal()] = 13;
                int i5 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 4 % 2;
                } else {
                    int i7 = 2 % 2;
                }
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StockTradingOrderStatusColor.MODIFICACAO_AGENDADA.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<StockTradingOrderStatusColor> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ StockTradingOrderStatusColor[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr = {DEFAULT, NEW, PARTIALLY_FILLED, FILLED, CANCELED, REPLACED, PENDING_CANCEL, STOPPED, REJECTED, SUSPENDED, AGENDADA, ACCEPTED_FOR_BIDDING, PENDING_REPLACE, ANULADA, MODIFICACAO_AGENDADA, CANCELAMENTO_AGENDADO};
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return stockTradingOrderStatusColorArr;
    }
}
