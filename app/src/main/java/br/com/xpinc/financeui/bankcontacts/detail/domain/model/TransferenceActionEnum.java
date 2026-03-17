package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceActionEnum;", "", "<init>", "(Ljava/lang/String;I)V", "NAVIGATE", "SHOW_SHEET_WITH_OPTIONS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceActionEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferenceActionEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final TransferenceActionEnum NAVIGATE = new TransferenceActionEnum("NAVIGATE", 0);
    public static final TransferenceActionEnum SHOW_SHEET_WITH_OPTIONS = new TransferenceActionEnum("SHOW_SHEET_WITH_OPTIONS", 1);

    private TransferenceActionEnum(String str, int i) {
    }

    static {
        TransferenceActionEnum[] transferenceActionEnumArr$values = $values();
        $VALUES = transferenceActionEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transferenceActionEnumArr$values);
        int i = ColorUtils + 53;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static TransferenceActionEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferenceActionEnum transferenceActionEnum = (TransferenceActionEnum) Enum.valueOf(TransferenceActionEnum.class, str);
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceActionEnum;
        }
        throw null;
    }

    public static TransferenceActionEnum[] values() {
        TransferenceActionEnum[] transferenceActionEnumArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            transferenceActionEnumArr = (TransferenceActionEnum[]) $VALUES.clone();
            int i3 = 56 / 0;
        } else {
            transferenceActionEnumArr = (TransferenceActionEnum[]) $VALUES.clone();
        }
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceActionEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<TransferenceActionEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        EnumEntries<TransferenceActionEnum> enumEntries = $ENTRIES;
        int i4 = i3 + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ TransferenceActionEnum[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new TransferenceActionEnum[]{NAVIGATE, SHOW_SHEET_WITH_OPTIONS};
        }
        TransferenceActionEnum[] transferenceActionEnumArr = new TransferenceActionEnum[5];
        transferenceActionEnumArr[1] = NAVIGATE;
        transferenceActionEnumArr[1] = SHOW_SHEET_WITH_OPTIONS;
        return transferenceActionEnumArr;
    }
}
