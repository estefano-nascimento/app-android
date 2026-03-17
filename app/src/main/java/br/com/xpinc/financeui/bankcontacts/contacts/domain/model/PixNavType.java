package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/PixNavType;", "", "<init>", "(Ljava/lang/String;I)V", "Account", "Key"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixNavType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PixNavType[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final PixNavType Account = new PixNavType("Account", 0);
    public static final PixNavType Key = new PixNavType("Key", 1);

    private PixNavType(String str, int i) {
    }

    static {
        PixNavType[] pixNavTypeArr$values = $values();
        $VALUES = pixNavTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pixNavTypeArr$values);
        int i = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixNavType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixNavType pixNavType = (PixNavType) Enum.valueOf(PixNavType.class, str);
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return pixNavType;
    }

    public static PixNavType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixNavType[] pixNavTypeArr = (PixNavType[]) $VALUES.clone();
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixNavTypeArr;
    }

    public static EnumEntries<PixNavType> getEntries() {
        EnumEntries<PixNavType> enumEntries;
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            enumEntries = $ENTRIES;
            int i4 = 38 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ PixNavType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        PixNavType[] pixNavTypeArr = i3 % 2 == 0 ? new PixNavType[]{Account, Key} : new PixNavType[]{Account, Key};
        int i4 = i2 + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return pixNavTypeArr;
    }
}
