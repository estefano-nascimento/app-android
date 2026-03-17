package br.com.xpinc.financeui.bankcontacts.detail.presentation.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "", "<init>", "(Ljava/lang/String;I)V", "Header", "ContactCell", "PixCell", "ChangeLimitCell"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactAccountCellTypesEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BankContactAccountCellTypesEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final BankContactAccountCellTypesEnum Header = new BankContactAccountCellTypesEnum("Header", 0);
    public static final BankContactAccountCellTypesEnum ContactCell = new BankContactAccountCellTypesEnum("ContactCell", 1);
    public static final BankContactAccountCellTypesEnum PixCell = new BankContactAccountCellTypesEnum("PixCell", 2);
    public static final BankContactAccountCellTypesEnum ChangeLimitCell = new BankContactAccountCellTypesEnum("ChangeLimitCell", 3);

    private BankContactAccountCellTypesEnum(String str, int i) {
    }

    static {
        BankContactAccountCellTypesEnum[] bankContactAccountCellTypesEnumArr$values = $values();
        $VALUES = bankContactAccountCellTypesEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bankContactAccountCellTypesEnumArr$values);
        int i = IsEnabledMessageCompanion + 15;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static BankContactAccountCellTypesEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (BankContactAccountCellTypesEnum) Enum.valueOf(BankContactAccountCellTypesEnum.class, str);
        }
        int i3 = 66 / 0;
        return (BankContactAccountCellTypesEnum) Enum.valueOf(BankContactAccountCellTypesEnum.class, str);
    }

    public static BankContactAccountCellTypesEnum[] values() {
        BankContactAccountCellTypesEnum[] bankContactAccountCellTypesEnumArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            bankContactAccountCellTypesEnumArr = (BankContactAccountCellTypesEnum[]) $VALUES.clone();
            int i3 = 19 / 0;
        } else {
            bankContactAccountCellTypesEnumArr = (BankContactAccountCellTypesEnum[]) $VALUES.clone();
        }
        int i4 = IsEnabledMessage + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactAccountCellTypesEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<BankContactAccountCellTypesEnum> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<BankContactAccountCellTypesEnum> enumEntries = $ENTRIES;
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ BankContactAccountCellTypesEnum[] $values() {
        BankContactAccountCellTypesEnum[] bankContactAccountCellTypesEnumArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            bankContactAccountCellTypesEnumArr = new BankContactAccountCellTypesEnum[4];
            bankContactAccountCellTypesEnumArr[1] = Header;
            bankContactAccountCellTypesEnumArr[1] = ContactCell;
            bankContactAccountCellTypesEnumArr[4] = PixCell;
            bankContactAccountCellTypesEnumArr[5] = ChangeLimitCell;
        } else {
            bankContactAccountCellTypesEnumArr = new BankContactAccountCellTypesEnum[]{Header, ContactCell, PixCell, ChangeLimitCell};
        }
        int i4 = i2 + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bankContactAccountCellTypesEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
