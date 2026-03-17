package br.com.xpinc.acquisition.components.inputvalue.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "", "<init>", "(Ljava/lang/String;I)V", "CEIL", "FLOOR"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionQuantityRoundType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionQuantityRoundType[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final AcquisitionQuantityRoundType CEIL = new AcquisitionQuantityRoundType("CEIL", 0);
    public static final AcquisitionQuantityRoundType FLOOR = new AcquisitionQuantityRoundType("FLOOR", 1);

    private AcquisitionQuantityRoundType(String str, int i) {
    }

    static {
        AcquisitionQuantityRoundType[] acquisitionQuantityRoundTypeArr$values = $values();
        $VALUES = acquisitionQuantityRoundTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionQuantityRoundTypeArr$values);
        int i = IsEnabledMessageCompanion + 115;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static AcquisitionQuantityRoundType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionQuantityRoundType acquisitionQuantityRoundType = (AcquisitionQuantityRoundType) Enum.valueOf(AcquisitionQuantityRoundType.class, str);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionQuantityRoundType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AcquisitionQuantityRoundType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionQuantityRoundType[] acquisitionQuantityRoundTypeArr = (AcquisitionQuantityRoundType[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionQuantityRoundTypeArr;
        }
        throw null;
    }

    public static EnumEntries<AcquisitionQuantityRoundType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionQuantityRoundType> enumEntries = $ENTRIES;
        int i5 = i2 + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionQuantityRoundType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionQuantityRoundType[] acquisitionQuantityRoundTypeArr = {CEIL, FLOOR};
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionQuantityRoundTypeArr;
    }
}
