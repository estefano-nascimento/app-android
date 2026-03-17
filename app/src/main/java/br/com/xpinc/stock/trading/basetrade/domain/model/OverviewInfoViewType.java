package br.com.xpinc.stock.trading.basetrade.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/stock/trading/basetrade/domain/model/OverviewInfoViewType;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "MARGIN_LOAN", "SELL_OPERATION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverviewInfoViewType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OverviewInfoViewType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final OverviewInfoViewType UNDEFINED = new OverviewInfoViewType("UNDEFINED", 0);
    public static final OverviewInfoViewType MARGIN_LOAN = new OverviewInfoViewType("MARGIN_LOAN", 1);
    public static final OverviewInfoViewType SELL_OPERATION = new OverviewInfoViewType("SELL_OPERATION", 2);

    private OverviewInfoViewType(String str, int i) {
    }

    static {
        OverviewInfoViewType[] overviewInfoViewTypeArr$values = $values();
        $VALUES = overviewInfoViewTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(overviewInfoViewTypeArr$values);
        int i = IsEnabledMessage + 89;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static OverviewInfoViewType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OverviewInfoViewType overviewInfoViewType = (OverviewInfoViewType) Enum.valueOf(OverviewInfoViewType.class, str);
        int i4 = ColorUtilsCompanion + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return overviewInfoViewType;
    }

    public static OverviewInfoViewType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (OverviewInfoViewType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<OverviewInfoViewType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ OverviewInfoViewType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new OverviewInfoViewType[]{UNDEFINED, MARGIN_LOAN, SELL_OPERATION};
        }
        OverviewInfoViewType[] overviewInfoViewTypeArr = new OverviewInfoViewType[3];
        overviewInfoViewTypeArr[1] = UNDEFINED;
        overviewInfoViewTypeArr[0] = MARGIN_LOAN;
        overviewInfoViewTypeArr[4] = SELL_OPERATION;
        return overviewInfoViewTypeArr;
    }
}
