package br.com.xpinc.stock.trading.settings.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "simpleTrading", "marketTrading", "termTrading", "stopTrading", "turboTrading"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockTypeEnum[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String value;
    public static final StockTypeEnum simpleTrading = new StockTypeEnum("simpleTrading", 0, "simpleTrading");
    public static final StockTypeEnum marketTrading = new StockTypeEnum("marketTrading", 1, "marketTrading");
    public static final StockTypeEnum termTrading = new StockTypeEnum("termTrading", 2, "termTrading");
    public static final StockTypeEnum stopTrading = new StockTypeEnum("stopTrading", 3, "stopTrading");
    public static final StockTypeEnum turboTrading = new StockTypeEnum("turboTrading", 4, "turboTrading");

    private StockTypeEnum(String str, int i, String str2) {
        this.value = str2;
    }

    static {
        StockTypeEnum[] stockTypeEnumArr$values = $values();
        $VALUES = stockTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockTypeEnumArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 3;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/settings/domain/model/StockTypeEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockTypeEnum ColorUtilsCompanion(String p0) {
            StockTypeEnum[] stockTypeEnumArrValues;
            int length;
            int i;
            StockTypeEnum stockTypeEnum;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 81;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                stockTypeEnumArrValues = StockTypeEnum.values();
                length = stockTypeEnumArrValues.length;
                i = 1;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                stockTypeEnumArrValues = StockTypeEnum.values();
                length = stockTypeEnumArrValues.length;
                i = 0;
            }
            while (true) {
                if (i >= length) {
                    stockTypeEnum = null;
                    break;
                }
                int i4 = IsEnabledMessage + 79;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                stockTypeEnum = stockTypeEnumArrValues[i];
                if (Intrinsics.areEqual(stockTypeEnum.getValue(), p0)) {
                    break;
                }
                i++;
            }
            if (stockTypeEnum != null) {
                return stockTypeEnum;
            }
            int i6 = ColorUtils + 125;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return StockTypeEnum.marketTrading;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static StockTypeEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockTypeEnum stockTypeEnum = (StockTypeEnum) Enum.valueOf(StockTypeEnum.class, str);
        int i3 = FlutterError + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return stockTypeEnum;
        }
        obj.hashCode();
        throw null;
    }

    public static StockTypeEnum[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTypeEnum[] stockTypeEnumArr = (StockTypeEnum[]) $VALUES.clone();
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTypeEnumArr;
        }
        throw null;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.value;
            int i4 = 50 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<StockTypeEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EnumEntries<StockTypeEnum> enumEntries = $ENTRIES;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ StockTypeEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockTypeEnum[] stockTypeEnumArr = {simpleTrading, marketTrading, termTrading, stopTrading, turboTrading};
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTypeEnumArr;
        }
        throw null;
    }
}
