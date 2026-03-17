package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixKeyStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Claim", "NeedTwoFactor", "Created"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixKeyStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixKeyStatus[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixKeyStatus Claim = new PixKeyStatus("Claim", 0);
    public static final PixKeyStatus NeedTwoFactor = new PixKeyStatus("NeedTwoFactor", 1);
    public static final PixKeyStatus Created = new PixKeyStatus("Created", 2);

    private PixKeyStatus(String str, int i) {
    }

    static {
        PixKeyStatus[] pixKeyStatusArr$values = $values();
        $VALUES = pixKeyStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixKeyStatusArr$values);
        int i = IsEnabledMessage + 89;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 49 / 0;
        }
    }

    public static PixKeyStatus valueOf(String str) {
        PixKeyStatus pixKeyStatus;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            pixKeyStatus = (PixKeyStatus) Enum.valueOf(PixKeyStatus.class, str);
            int i3 = 4 / 0;
        } else {
            pixKeyStatus = (PixKeyStatus) Enum.valueOf(PixKeyStatus.class, str);
        }
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return pixKeyStatus;
    }

    public static PixKeyStatus[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixKeyStatus[] pixKeyStatusArr = (PixKeyStatus[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixKeyStatusArr;
    }

    public static EnumEntries<PixKeyStatus> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        EnumEntries<PixKeyStatus> enumEntries = $ENTRIES;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return enumEntries;
        }
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ PixKeyStatus[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PixKeyStatus[] pixKeyStatusArr = {Claim, NeedTwoFactor, Created};
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixKeyStatusArr;
    }
}
