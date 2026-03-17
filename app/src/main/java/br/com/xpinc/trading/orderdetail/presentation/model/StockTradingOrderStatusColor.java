package br.com.xpinc.trading.orderdetail.presentation.model;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import com.xpinc.soma.core.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderStatusColor;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getColor", "()I", "I", "Companion", "PENDING", "REJECTED", "CANCELED", "EXECUTED", "WAITING", "REJECTED_BY_CLIENT", Card.EXPIRED}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderStatusColor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTradingOrderStatusColor[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final int id;
    public static final StockTradingOrderStatusColor PENDING = new StockTradingOrderStatusColor("PENDING", 0, 1);
    public static final StockTradingOrderStatusColor REJECTED = new StockTradingOrderStatusColor("REJECTED", 1, 2);
    public static final StockTradingOrderStatusColor CANCELED = new StockTradingOrderStatusColor("CANCELED", 2, 3);
    public static final StockTradingOrderStatusColor EXECUTED = new StockTradingOrderStatusColor("EXECUTED", 3, 4);
    public static final StockTradingOrderStatusColor WAITING = new StockTradingOrderStatusColor("WAITING", 4, 5);
    public static final StockTradingOrderStatusColor REJECTED_BY_CLIENT = new StockTradingOrderStatusColor("REJECTED_BY_CLIENT", 5, 6);
    public static final StockTradingOrderStatusColor EXPIRED = new StockTradingOrderStatusColor(Card.EXPIRED, 6, 7);

    private StockTradingOrderStatusColor(String str, int i, int i2) {
        this.id = i2;
    }

    public static final /* synthetic */ int access$getId$p(StockTradingOrderStatusColor stockTradingOrderStatusColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = stockTradingOrderStatusColor.id;
        int i6 = i2 + 119;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    static {
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr$values = $values();
        $VALUES = stockTradingOrderStatusColorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTradingOrderStatusColorArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 51;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderStatusColor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getColor() {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i2 == 1) {
            return R.color.FlutterError;
        }
        int i3 = ColorUtils + 67;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0 ? i2 == 2 : i2 == 2) {
            return R.color.IsEnabledMessage;
        }
        int i4 = R.color.ColorUtilsCompanion;
        int i5 = ColorUtils + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static StockTradingOrderStatusColor valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderStatusColor stockTradingOrderStatusColor = (StockTradingOrderStatusColor) Enum.valueOf(StockTradingOrderStatusColor.class, str);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingOrderStatusColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingOrderStatusColor[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr = (StockTradingOrderStatusColor[]) $VALUES.clone();
        int i4 = ColorUtils + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingOrderStatusColorArr;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StockTradingOrderStatusColor.values().length];
            try {
                iArr[StockTradingOrderStatusColor.EXPIRED.ordinal()] = 1;
                int i = ColorUtilsCompanion + 123;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockTradingOrderStatusColor.CANCELED.ordinal()] = 2;
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<StockTradingOrderStatusColor> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ StockTradingOrderStatusColor[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTradingOrderStatusColor[] stockTradingOrderStatusColorArr = {PENDING, REJECTED, CANCELED, EXECUTED, WAITING, REJECTED_BY_CLIENT, EXPIRED};
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderStatusColorArr;
        }
        throw null;
    }
}
