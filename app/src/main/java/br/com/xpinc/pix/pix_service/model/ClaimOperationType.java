package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ClaimOperationType;", "", "<init>", "(Ljava/lang/String;I)V", "Ownership", "Portability"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClaimOperationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClaimOperationType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final ClaimOperationType Ownership = new ClaimOperationType("Ownership", 0);
    public static final ClaimOperationType Portability = new ClaimOperationType("Portability", 1);

    private ClaimOperationType(String str, int i) {
    }

    static {
        ClaimOperationType[] claimOperationTypeArr$values = $values();
        $VALUES = claimOperationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(claimOperationTypeArr$values);
        int i = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static ClaimOperationType valueOf(String str) {
        ClaimOperationType claimOperationType;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            claimOperationType = (ClaimOperationType) Enum.valueOf(ClaimOperationType.class, str);
            int i3 = 3 / 0;
        } else {
            claimOperationType = (ClaimOperationType) Enum.valueOf(ClaimOperationType.class, str);
        }
        int i4 = ColorUtils + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return claimOperationType;
    }

    public static ClaimOperationType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ClaimOperationType[] claimOperationTypeArr = (ClaimOperationType[]) $VALUES.clone();
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return claimOperationTypeArr;
    }

    public static EnumEntries<ClaimOperationType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ ClaimOperationType[] $values() {
        ClaimOperationType[] claimOperationTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            claimOperationTypeArr = new ClaimOperationType[4];
            claimOperationTypeArr[1] = Ownership;
            claimOperationTypeArr[1] = Portability;
        } else {
            claimOperationTypeArr = new ClaimOperationType[]{Ownership, Portability};
        }
        int i4 = i2 + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return claimOperationTypeArr;
    }
}
