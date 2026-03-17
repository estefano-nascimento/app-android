package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Scheduled", "Error"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptStatusType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixReceiptStatusType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    public static final PixReceiptStatusType Success = new PixReceiptStatusType("Success", 0);
    public static final PixReceiptStatusType Scheduled = new PixReceiptStatusType("Scheduled", 1);
    public static final PixReceiptStatusType Error = new PixReceiptStatusType("Error", 2);

    private PixReceiptStatusType(String str, int i) {
    }

    static {
        PixReceiptStatusType[] pixReceiptStatusTypeArr$values = $values();
        $VALUES = pixReceiptStatusTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixReceiptStatusTypeArr$values);
        int i = FlutterError + 27;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static PixReceiptStatusType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptStatusType pixReceiptStatusType = (PixReceiptStatusType) Enum.valueOf(PixReceiptStatusType.class, str);
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptStatusType;
    }

    public static PixReceiptStatusType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PixReceiptStatusType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PixReceiptStatusType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<PixReceiptStatusType> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ PixReceiptStatusType[] $values() {
        PixReceiptStatusType[] pixReceiptStatusTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            pixReceiptStatusTypeArr = new PixReceiptStatusType[3];
            pixReceiptStatusTypeArr[0] = Success;
            pixReceiptStatusTypeArr[1] = Scheduled;
            pixReceiptStatusTypeArr[5] = Error;
        } else {
            pixReceiptStatusTypeArr = new PixReceiptStatusType[]{Success, Scheduled, Error};
        }
        int i4 = i2 + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pixReceiptStatusTypeArr;
        }
        throw null;
    }
}
