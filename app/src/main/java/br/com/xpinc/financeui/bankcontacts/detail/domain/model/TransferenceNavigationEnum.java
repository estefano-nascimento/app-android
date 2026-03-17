package br.com.xpinc.financeui.bankcontacts.detail.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/domain/model/TransferenceNavigationEnum;", "", "<init>", "(Ljava/lang/String;I)V", "TO_TED", "TO_TEF", "TO_PIX"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceNavigationEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferenceNavigationEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final TransferenceNavigationEnum TO_TED = new TransferenceNavigationEnum("TO_TED", 0);
    public static final TransferenceNavigationEnum TO_TEF = new TransferenceNavigationEnum("TO_TEF", 1);
    public static final TransferenceNavigationEnum TO_PIX = new TransferenceNavigationEnum("TO_PIX", 2);

    private TransferenceNavigationEnum(String str, int i) {
    }

    static {
        TransferenceNavigationEnum[] transferenceNavigationEnumArr$values = $values();
        $VALUES = transferenceNavigationEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(transferenceNavigationEnumArr$values);
        int i = IsEnabledMessage + 121;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static TransferenceNavigationEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferenceNavigationEnum transferenceNavigationEnum = (TransferenceNavigationEnum) Enum.valueOf(TransferenceNavigationEnum.class, str);
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transferenceNavigationEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransferenceNavigationEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferenceNavigationEnum[] transferenceNavigationEnumArr = (TransferenceNavigationEnum[]) $VALUES.clone();
        int i4 = FlutterError + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return transferenceNavigationEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<TransferenceNavigationEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ TransferenceNavigationEnum[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TransferenceNavigationEnum[] transferenceNavigationEnumArr = {TO_TED, TO_TEF, TO_PIX};
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return transferenceNavigationEnumArr;
    }
}
