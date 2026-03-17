package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Side;", "", "<init>", "(Ljava/lang/String;I)V", "BUY", "SELL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Side {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Side[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final Side BUY = new Side("BUY", 0);
    public static final Side SELL = new Side("SELL", 1);

    private Side(String str, int i) {
    }

    static {
        Side[] sideArr$values = $values();
        $VALUES = sideArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sideArr$values);
        int i = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static Side valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Side) Enum.valueOf(Side.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Side[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Side[] sideArr = (Side[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return sideArr;
    }

    public static EnumEntries<Side> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<Side> enumEntries = $ENTRIES;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ Side[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Side[] sideArr = {BUY, SELL};
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return sideArr;
    }
}
