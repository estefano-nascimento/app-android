package br.com.xpinc.pix.pix_receipts.base.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Success", "Scheduled", "Error"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixReceiptStatus[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public static final PixReceiptStatus Success = new PixReceiptStatus("Success", 0);
    public static final PixReceiptStatus Scheduled = new PixReceiptStatus("Scheduled", 1);
    public static final PixReceiptStatus Error = new PixReceiptStatus("Error", 2);

    private PixReceiptStatus(String str, int i) {
    }

    static {
        PixReceiptStatus[] pixReceiptStatusArr$values = $values();
        $VALUES = pixReceiptStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixReceiptStatusArr$values);
        int i = ColorUtilsCompanion + 107;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static PixReceiptStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptStatus pixReceiptStatus = (PixReceiptStatus) Enum.valueOf(PixReceiptStatus.class, str);
        int i4 = FlutterError + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptStatus;
    }

    public static PixReceiptStatus[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (PixReceiptStatus[]) $VALUES.clone();
        }
        int i3 = 11 / 0;
        return (PixReceiptStatus[]) $VALUES.clone();
    }

    public static EnumEntries<PixReceiptStatus> getEntries() {
        EnumEntries<PixReceiptStatus> enumEntries;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 88 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ PixReceiptStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixReceiptStatus[] pixReceiptStatusArr = {Success, Scheduled, Error};
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixReceiptStatusArr;
    }
}
