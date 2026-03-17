package br.com.xpinc.finance.navigations.deeplinks.transference.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/model/BankContactsLobbyType;", "", "<init>", "(Ljava/lang/String;I)V", "PIX_LOBBY", "TRANSFERENCE_LOBBY"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsLobbyType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BankContactsLobbyType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final BankContactsLobbyType PIX_LOBBY = new BankContactsLobbyType("PIX_LOBBY", 0);
    public static final BankContactsLobbyType TRANSFERENCE_LOBBY = new BankContactsLobbyType("TRANSFERENCE_LOBBY", 1);

    private BankContactsLobbyType(String str, int i) {
    }

    static {
        BankContactsLobbyType[] bankContactsLobbyTypeArr$values = $values();
        $VALUES = bankContactsLobbyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bankContactsLobbyTypeArr$values);
        int i = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static BankContactsLobbyType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactsLobbyType bankContactsLobbyType = (BankContactsLobbyType) Enum.valueOf(BankContactsLobbyType.class, str);
        int i4 = ColorUtils + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bankContactsLobbyType;
    }

    public static BankContactsLobbyType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (BankContactsLobbyType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<BankContactsLobbyType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<BankContactsLobbyType> enumEntries = $ENTRIES;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ BankContactsLobbyType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return new BankContactsLobbyType[]{PIX_LOBBY, TRANSFERENCE_LOBBY};
        }
        BankContactsLobbyType[] bankContactsLobbyTypeArr = new BankContactsLobbyType[4];
        bankContactsLobbyTypeArr[1] = PIX_LOBBY;
        bankContactsLobbyTypeArr[0] = TRANSFERENCE_LOBBY;
        return bankContactsLobbyTypeArr;
    }
}
