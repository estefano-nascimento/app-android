package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Withdraw", "Change"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixPlaceTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixPlaceTypeResponse[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final PixPlaceTypeResponse Withdraw = new PixPlaceTypeResponse("Withdraw", 0);
    public static final PixPlaceTypeResponse Change = new PixPlaceTypeResponse("Change", 1);

    private PixPlaceTypeResponse(String str, int i) {
    }

    static {
        PixPlaceTypeResponse[] pixPlaceTypeResponseArr$values = $values();
        $VALUES = pixPlaceTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixPlaceTypeResponseArr$values);
        int i = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 84 / 0;
        }
    }

    public static PixPlaceTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        PixPlaceTypeResponse pixPlaceTypeResponse = (PixPlaceTypeResponse) Enum.valueOf(PixPlaceTypeResponse.class, str);
        int i3 = IsEnabledMessage + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pixPlaceTypeResponse;
    }

    public static PixPlaceTypeResponse[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixPlaceTypeResponse[] pixPlaceTypeResponseArr = (PixPlaceTypeResponse[]) $VALUES.clone();
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return pixPlaceTypeResponseArr;
    }

    public static EnumEntries<PixPlaceTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<PixPlaceTypeResponse> enumEntries = $ENTRIES;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixPlaceTypeResponse[] $values() {
        PixPlaceTypeResponse[] pixPlaceTypeResponseArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            pixPlaceTypeResponseArr = new PixPlaceTypeResponse[3];
            pixPlaceTypeResponseArr[0] = Withdraw;
            pixPlaceTypeResponseArr[0] = Change;
        } else {
            pixPlaceTypeResponseArr = new PixPlaceTypeResponse[]{Withdraw, Change};
        }
        int i4 = i2 + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixPlaceTypeResponseArr;
    }
}
