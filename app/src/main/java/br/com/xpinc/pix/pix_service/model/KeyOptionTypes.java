package br.com.xpinc.pix.pix_service.model;

import com.samsung.android.sdk.samsungpay.v2.card.IdvVerifyInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/KeyOptionTypes;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "EVP", "CPF", "CNPJ", "PHONE", IdvVerifyInfo.IDV_TYPE_EMAIL}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeyOptionTypes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ KeyOptionTypes[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final KeyOptionTypes UNDEFINED = new KeyOptionTypes("UNDEFINED", 0);
    public static final KeyOptionTypes EVP = new KeyOptionTypes("EVP", 1);
    public static final KeyOptionTypes CPF = new KeyOptionTypes("CPF", 2);
    public static final KeyOptionTypes CNPJ = new KeyOptionTypes("CNPJ", 3);
    public static final KeyOptionTypes PHONE = new KeyOptionTypes("PHONE", 4);
    public static final KeyOptionTypes EMAIL = new KeyOptionTypes(IdvVerifyInfo.IDV_TYPE_EMAIL, 5);

    private KeyOptionTypes(String str, int i) {
    }

    static {
        KeyOptionTypes[] keyOptionTypesArr$values = $values();
        $VALUES = keyOptionTypesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(keyOptionTypesArr$values);
        int i = IsEnabledMessage + 3;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static KeyOptionTypes valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (KeyOptionTypes) Enum.valueOf(KeyOptionTypes.class, str);
        }
        throw null;
    }

    public static KeyOptionTypes[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        KeyOptionTypes[] keyOptionTypesArr = (KeyOptionTypes[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return keyOptionTypesArr;
    }

    public static EnumEntries<KeyOptionTypes> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<KeyOptionTypes> enumEntries = $ENTRIES;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ KeyOptionTypes[] $values() {
        KeyOptionTypes[] keyOptionTypesArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            keyOptionTypesArr = new KeyOptionTypes[44];
            keyOptionTypesArr[1] = UNDEFINED;
            keyOptionTypesArr[0] = EVP;
            keyOptionTypesArr[3] = CPF;
            keyOptionTypesArr[4] = CNPJ;
            keyOptionTypesArr[3] = PHONE;
            keyOptionTypesArr[5] = EMAIL;
        } else {
            keyOptionTypesArr = new KeyOptionTypes[]{UNDEFINED, EVP, CPF, CNPJ, PHONE, EMAIL};
        }
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return keyOptionTypesArr;
    }
}
