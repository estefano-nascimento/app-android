package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "PurchaseOrTransfer", "Change", "Withdraw"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixQrCodePurposeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixQrCodePurposeResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixQrCodePurposeResponse PurchaseOrTransfer = new PixQrCodePurposeResponse("PurchaseOrTransfer", 0);
    public static final PixQrCodePurposeResponse Change = new PixQrCodePurposeResponse("Change", 1);
    public static final PixQrCodePurposeResponse Withdraw = new PixQrCodePurposeResponse("Withdraw", 2);

    private PixQrCodePurposeResponse(String str, int i) {
    }

    static {
        PixQrCodePurposeResponse[] pixQrCodePurposeResponseArr$values = $values();
        $VALUES = pixQrCodePurposeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixQrCodePurposeResponseArr$values);
        int i = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static PixQrCodePurposeResponse valueOf(String str) {
        PixQrCodePurposeResponse pixQrCodePurposeResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            pixQrCodePurposeResponse = (PixQrCodePurposeResponse) Enum.valueOf(PixQrCodePurposeResponse.class, str);
            int i3 = 10 / 0;
        } else {
            pixQrCodePurposeResponse = (PixQrCodePurposeResponse) Enum.valueOf(PixQrCodePurposeResponse.class, str);
        }
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixQrCodePurposeResponse;
    }

    public static PixQrCodePurposeResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixQrCodePurposeResponse[] pixQrCodePurposeResponseArr = (PixQrCodePurposeResponse[]) $VALUES.clone();
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixQrCodePurposeResponseArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PixQrCodePurposeResponse> getEntries() {
        EnumEntries<PixQrCodePurposeResponse> enumEntries;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 22 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ PixQrCodePurposeResponse[] $values() {
        PixQrCodePurposeResponse[] pixQrCodePurposeResponseArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            pixQrCodePurposeResponseArr = new PixQrCodePurposeResponse[2];
            pixQrCodePurposeResponseArr[0] = Change;
            pixQrCodePurposeResponseArr[1] = PurchaseOrTransfer;
            pixQrCodePurposeResponseArr[3] = Withdraw;
        } else {
            pixQrCodePurposeResponseArr = new PixQrCodePurposeResponse[]{PurchaseOrTransfer, Change, Withdraw};
        }
        int i4 = i2 + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixQrCodePurposeResponseArr;
    }
}
