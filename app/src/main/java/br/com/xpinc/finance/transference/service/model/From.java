package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/From;", "", "<init>", "(Ljava/lang/String;I)V", "INVESTMENT_ACCOUNT", "DIGITAL_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class From {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ From[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final From INVESTMENT_ACCOUNT = new From("INVESTMENT_ACCOUNT", 0);
    public static final From DIGITAL_ACCOUNT = new From("DIGITAL_ACCOUNT", 1);

    private From(String str, int i) {
    }

    static {
        From[] fromArr$values = $values();
        $VALUES = fromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fromArr$values);
        int i = FlutterError + 73;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static From valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (From) Enum.valueOf(From.class, str);
        }
        int i3 = 47 / 0;
        return (From) Enum.valueOf(From.class, str);
    }

    public static From[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        From[] fromArr = (From[]) $VALUES.clone();
        int i3 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return fromArr;
    }

    public static EnumEntries<From> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<From> enumEntries = $ENTRIES;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ From[] $values() {
        From[] fromArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            fromArr = new From[5];
            fromArr[0] = INVESTMENT_ACCOUNT;
            fromArr[1] = DIGITAL_ACCOUNT;
        } else {
            fromArr = new From[]{INVESTMENT_ACCOUNT, DIGITAL_ACCOUNT};
        }
        int i4 = i3 + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fromArr;
    }
}
