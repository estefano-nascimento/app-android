package br.com.xpinc.acquisition.components.model.types;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionErrorEnum;", "", "<init>", "(Ljava/lang/String;I)V", "CUSTOM", "DEFAULT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionErrorEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionErrorEnum[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final AcquisitionErrorEnum CUSTOM = new AcquisitionErrorEnum("CUSTOM", 0);
    public static final AcquisitionErrorEnum DEFAULT = new AcquisitionErrorEnum("DEFAULT", 1);

    private AcquisitionErrorEnum(String str, int i) {
    }

    static {
        AcquisitionErrorEnum[] acquisitionErrorEnumArr$values = $values();
        $VALUES = acquisitionErrorEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionErrorEnumArr$values);
        int i = IsEnabledMessageCompanion + 111;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static AcquisitionErrorEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorEnum acquisitionErrorEnum = (AcquisitionErrorEnum) Enum.valueOf(AcquisitionErrorEnum.class, str);
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionErrorEnum;
        }
        throw null;
    }

    public static AcquisitionErrorEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (AcquisitionErrorEnum[]) $VALUES.clone();
        }
        int i3 = 2 / 0;
        return (AcquisitionErrorEnum[]) $VALUES.clone();
    }

    public static EnumEntries<AcquisitionErrorEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionErrorEnum> enumEntries = $ENTRIES;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionErrorEnum[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionErrorEnum[] acquisitionErrorEnumArr = {CUSTOM, DEFAULT};
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionErrorEnumArr;
    }
}
