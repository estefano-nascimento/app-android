package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "", "<init>", "(Ljava/lang/String;I)V", "Key", "BankAccount", "StaticQRCode", "DynamicQRCode", "Devolution", "Undefined"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaymentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaymentType[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final PaymentType Key = new PaymentType("Key", 0);
    public static final PaymentType BankAccount = new PaymentType("BankAccount", 1);
    public static final PaymentType StaticQRCode = new PaymentType("StaticQRCode", 2);
    public static final PaymentType DynamicQRCode = new PaymentType("DynamicQRCode", 3);
    public static final PaymentType Devolution = new PaymentType("Devolution", 4);
    public static final PaymentType Undefined = new PaymentType("Undefined", 5);

    private PaymentType(String str, int i) {
    }

    static {
        PaymentType[] paymentTypeArr$values = $values();
        $VALUES = paymentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentTypeArr$values);
        int i = FlutterError + 101;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static PaymentType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (PaymentType) Enum.valueOf(PaymentType.class, str);
        }
        throw null;
    }

    public static PaymentType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PaymentType[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<PaymentType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ PaymentType[] $values() {
        PaymentType[] paymentTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            paymentTypeArr = new PaymentType[93];
            paymentTypeArr[1] = Key;
            paymentTypeArr[0] = BankAccount;
            paymentTypeArr[5] = StaticQRCode;
            paymentTypeArr[3] = DynamicQRCode;
            paymentTypeArr[4] = Devolution;
            paymentTypeArr[5] = Undefined;
        } else {
            paymentTypeArr = new PaymentType[]{Key, BankAccount, StaticQRCode, DynamicQRCode, Devolution, Undefined};
        }
        int i4 = i2 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return paymentTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
