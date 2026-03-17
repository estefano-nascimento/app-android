package br.com.xpinc.finance.loading.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/loading/domain/model/FinanceNavigationEnum;", "", "<init>", "(Ljava/lang/String;I)V", "DIGITAL_ACCOUNT_HOME", "INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME", "BIOMETRY_INCENTIVE", "BIOMETRY_PENDING", "BIOMETRY_INELIGIBLE", "FLUTTER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceNavigationEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FinanceNavigationEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public static final FinanceNavigationEnum DIGITAL_ACCOUNT_HOME = new FinanceNavigationEnum("DIGITAL_ACCOUNT_HOME", 0);
    public static final FinanceNavigationEnum INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME = new FinanceNavigationEnum("INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME", 1);
    public static final FinanceNavigationEnum BIOMETRY_INCENTIVE = new FinanceNavigationEnum("BIOMETRY_INCENTIVE", 2);
    public static final FinanceNavigationEnum BIOMETRY_PENDING = new FinanceNavigationEnum("BIOMETRY_PENDING", 3);
    public static final FinanceNavigationEnum BIOMETRY_INELIGIBLE = new FinanceNavigationEnum("BIOMETRY_INELIGIBLE", 4);
    public static final FinanceNavigationEnum FLUTTER = new FinanceNavigationEnum("FLUTTER", 5);

    private FinanceNavigationEnum(String str, int i) {
    }

    static {
        FinanceNavigationEnum[] financeNavigationEnumArr$values = $values();
        $VALUES = financeNavigationEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(financeNavigationEnumArr$values);
        int i = FlutterError + 93;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 33 / 0;
        }
    }

    public static FinanceNavigationEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationEnum financeNavigationEnum = (FinanceNavigationEnum) Enum.valueOf(FinanceNavigationEnum.class, str);
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return financeNavigationEnum;
    }

    public static FinanceNavigationEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (FinanceNavigationEnum[]) $VALUES.clone();
        }
        int i3 = 19 / 0;
        return (FinanceNavigationEnum[]) $VALUES.clone();
    }

    public static EnumEntries<FinanceNavigationEnum> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<FinanceNavigationEnum> enumEntries = $ENTRIES;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ FinanceNavigationEnum[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FinanceNavigationEnum[] financeNavigationEnumArr = {DIGITAL_ACCOUNT_HOME, INVESTMENT_ACCOUNT_WITHOUT_ACTIVATION_HOME, BIOMETRY_INCENTIVE, BIOMETRY_PENDING, BIOMETRY_INELIGIBLE, FLUTTER};
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return financeNavigationEnumArr;
        }
        throw null;
    }
}
