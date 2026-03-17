package br.com.xpinc.mobile.filters.category.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/model/PeriodType;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL", "FINAL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PeriodType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PeriodType[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PeriodType INITIAL = new PeriodType("INITIAL", 0);
    public static final PeriodType FINAL = new PeriodType("FINAL", 1);

    private PeriodType(String str, int i) {
    }

    static {
        PeriodType[] periodTypeArr$values = $values();
        $VALUES = periodTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(periodTypeArr$values);
        int i = IsEnabledMessage + 23;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static PeriodType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        PeriodType periodType = (PeriodType) Enum.valueOf(PeriodType.class, str);
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return periodType;
    }

    public static PeriodType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PeriodType[] periodTypeArr = (PeriodType[]) $VALUES.clone();
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return periodTypeArr;
    }

    public static EnumEntries<PeriodType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PeriodType> enumEntries = $ENTRIES;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PeriodType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        PeriodType[] periodTypeArr = i2 % 2 == 0 ? new PeriodType[]{FINAL, INITIAL} : new PeriodType[]{INITIAL, FINAL};
        int i4 = i3 + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return periodTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
