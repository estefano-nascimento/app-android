package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/LimitType;", "", "<init>", "(Ljava/lang/String;I)V", "Undefined", "Day", "NonBusinessDay", "Night", "NightBeneficiary", "NightMyAccounts", "DayWithdraw", "NightWithdraw", "NightJuridicPerson", "Beneficiary"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LimitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LimitType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    public static final LimitType Undefined = new LimitType("Undefined", 0);
    public static final LimitType Day = new LimitType("Day", 1);
    public static final LimitType NonBusinessDay = new LimitType("NonBusinessDay", 2);
    public static final LimitType Night = new LimitType("Night", 3);
    public static final LimitType NightBeneficiary = new LimitType("NightBeneficiary", 4);
    public static final LimitType NightMyAccounts = new LimitType("NightMyAccounts", 5);
    public static final LimitType DayWithdraw = new LimitType("DayWithdraw", 6);
    public static final LimitType NightWithdraw = new LimitType("NightWithdraw", 7);
    public static final LimitType NightJuridicPerson = new LimitType("NightJuridicPerson", 8);
    public static final LimitType Beneficiary = new LimitType("Beneficiary", 9);

    private LimitType(String str, int i) {
    }

    static {
        LimitType[] limitTypeArr$values = $values();
        $VALUES = limitTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(limitTypeArr$values);
        int i = FlutterError + 11;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static LimitType valueOf(String str) {
        LimitType limitType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            limitType = (LimitType) Enum.valueOf(LimitType.class, str);
            int i3 = 75 / 0;
        } else {
            limitType = (LimitType) Enum.valueOf(LimitType.class, str);
        }
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return limitType;
    }

    public static LimitType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LimitType[] limitTypeArr = (LimitType[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return limitTypeArr;
    }

    public static EnumEntries<LimitType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<LimitType> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ LimitType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LimitType[] limitTypeArr = {Undefined, Day, NonBusinessDay, Night, NightBeneficiary, NightMyAccounts, DayWithdraw, NightWithdraw, NightJuridicPerson, Beneficiary};
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return limitTypeArr;
    }
}
