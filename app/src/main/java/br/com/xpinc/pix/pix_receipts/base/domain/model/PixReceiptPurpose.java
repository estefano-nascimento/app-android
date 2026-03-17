package br.com.xpinc.pix.pix_receipts.base.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceiptPurpose;", "", "<init>", "(Ljava/lang/String;I)V", "PurchaseOrTransfer", "Change", "Withdraw"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptPurpose {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixReceiptPurpose[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixReceiptPurpose PurchaseOrTransfer = new PixReceiptPurpose("PurchaseOrTransfer", 0);
    public static final PixReceiptPurpose Change = new PixReceiptPurpose("Change", 1);
    public static final PixReceiptPurpose Withdraw = new PixReceiptPurpose("Withdraw", 2);

    private PixReceiptPurpose(String str, int i) {
    }

    static {
        PixReceiptPurpose[] pixReceiptPurposeArr$values = $values();
        $VALUES = pixReceiptPurposeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixReceiptPurposeArr$values);
        int i = ColorUtilsCompanion + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static PixReceiptPurpose valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptPurpose pixReceiptPurpose = (PixReceiptPurpose) Enum.valueOf(PixReceiptPurpose.class, str);
        int i4 = IsEnabledMessageCompanion + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptPurpose;
    }

    public static PixReceiptPurpose[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptPurpose[] pixReceiptPurposeArr = (PixReceiptPurpose[]) $VALUES.clone();
        int i4 = ColorUtils + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptPurposeArr;
    }

    public static EnumEntries<PixReceiptPurpose> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PixReceiptPurpose> enumEntries = $ENTRIES;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixReceiptPurpose[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new PixReceiptPurpose[]{PurchaseOrTransfer, Change, Withdraw};
        }
        PixReceiptPurpose[] pixReceiptPurposeArr = new PixReceiptPurpose[4];
        pixReceiptPurposeArr[0] = PurchaseOrTransfer;
        pixReceiptPurposeArr[1] = Change;
        pixReceiptPurposeArr[2] = Withdraw;
        return pixReceiptPurposeArr;
    }
}
