package br.com.xpinc.pix.pix_service.model;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Approved", "Rejected", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, "Scheduled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixStatementStatusResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixStatementStatusResponse[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixStatementStatusResponse Approved = new PixStatementStatusResponse("Approved", 0);
    public static final PixStatementStatusResponse Rejected = new PixStatementStatusResponse("Rejected", 1);
    public static final PixStatementStatusResponse Pending = new PixStatementStatusResponse(AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, 2);
    public static final PixStatementStatusResponse Scheduled = new PixStatementStatusResponse("Scheduled", 3);

    private PixStatementStatusResponse(String str, int i) {
    }

    static {
        PixStatementStatusResponse[] pixStatementStatusResponseArr$values = $values();
        $VALUES = pixStatementStatusResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixStatementStatusResponseArr$values);
        int i = FlutterError + 45;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static PixStatementStatusResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixStatementStatusResponse pixStatementStatusResponse = (PixStatementStatusResponse) Enum.valueOf(PixStatementStatusResponse.class, str);
        int i4 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixStatementStatusResponse;
    }

    public static PixStatementStatusResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PixStatementStatusResponse[]) $VALUES.clone();
        }
        int i3 = 13 / 0;
        return (PixStatementStatusResponse[]) $VALUES.clone();
    }

    public static EnumEntries<PixStatementStatusResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PixStatementStatusResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixStatementStatusResponse[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PixStatementStatusResponse[] pixStatementStatusResponseArr = {Approved, Rejected, Pending, Scheduled};
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return pixStatementStatusResponseArr;
        }
        throw null;
    }
}
