package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionStatusResponseEnum;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOWED", "ALLOWED_DUPLICITY", "ALLOWED_DUPLICITY_SCHEDULE", "NOT_ALLOWED_BY_LIMIT", "UNDEFINED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixTransactionStatusResponseEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixTransactionStatusResponseEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    public static final PixTransactionStatusResponseEnum ALLOWED = new PixTransactionStatusResponseEnum("ALLOWED", 0);
    public static final PixTransactionStatusResponseEnum ALLOWED_DUPLICITY = new PixTransactionStatusResponseEnum("ALLOWED_DUPLICITY", 1);
    public static final PixTransactionStatusResponseEnum ALLOWED_DUPLICITY_SCHEDULE = new PixTransactionStatusResponseEnum("ALLOWED_DUPLICITY_SCHEDULE", 2);
    public static final PixTransactionStatusResponseEnum NOT_ALLOWED_BY_LIMIT = new PixTransactionStatusResponseEnum("NOT_ALLOWED_BY_LIMIT", 3);
    public static final PixTransactionStatusResponseEnum UNDEFINED = new PixTransactionStatusResponseEnum("UNDEFINED", 4);

    private PixTransactionStatusResponseEnum(String str, int i) {
    }

    static {
        PixTransactionStatusResponseEnum[] pixTransactionStatusResponseEnumArr$values = $values();
        $VALUES = pixTransactionStatusResponseEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixTransactionStatusResponseEnumArr$values);
        int i = IsEnabledMessage + 7;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixTransactionStatusResponseEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (PixTransactionStatusResponseEnum) Enum.valueOf(PixTransactionStatusResponseEnum.class, str);
        }
        throw null;
    }

    public static PixTransactionStatusResponseEnum[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (PixTransactionStatusResponseEnum[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PixTransactionStatusResponseEnum> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EnumEntries<PixTransactionStatusResponseEnum> enumEntries = $ENTRIES;
        int i4 = i3 + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PixTransactionStatusResponseEnum[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixTransactionStatusResponseEnum[] pixTransactionStatusResponseEnumArr = {ALLOWED, ALLOWED_DUPLICITY, ALLOWED_DUPLICITY_SCHEDULE, NOT_ALLOWED_BY_LIMIT, UNDEFINED};
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return pixTransactionStatusResponseEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
