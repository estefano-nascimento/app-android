package br.com.xpinc.plugin.digital_wallet.model;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/plugin/digital_wallet/model/WalletEnum;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "APPLE_PAY", "GOOGLE_PAY", "SAMSUNG_PAY"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WalletEnum {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String value;
    public static final WalletEnum APPLE_PAY = new WalletEnum("APPLE_PAY", 0, "ApplePay");
    public static final WalletEnum GOOGLE_PAY = new WalletEnum("GOOGLE_PAY", 1, "GooglePay");
    public static final WalletEnum SAMSUNG_PAY = new WalletEnum("SAMSUNG_PAY", 2, "SamsungPay");
    private static final /* synthetic */ WalletEnum[] $VALUES = $values();

    private WalletEnum(String str, int i, String str2) {
        this.value = str2;
    }

    static {
        int i = ColorUtilsCompanion + 23;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 73 / 0;
        }
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static WalletEnum[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        WalletEnum[] walletEnumArr = (WalletEnum[]) $VALUES.clone();
        int i3 = FlutterError + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return walletEnumArr;
        }
        obj.hashCode();
        throw null;
    }

    public static WalletEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WalletEnum walletEnum = (WalletEnum) Enum.valueOf(WalletEnum.class, str);
        if (i3 != 0) {
            return walletEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ WalletEnum[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new WalletEnum[]{APPLE_PAY, GOOGLE_PAY, SAMSUNG_PAY};
        }
        WalletEnum[] walletEnumArr = new WalletEnum[3];
        walletEnumArr[0] = APPLE_PAY;
        walletEnumArr[1] = GOOGLE_PAY;
        walletEnumArr[5] = SAMSUNG_PAY;
        return walletEnumArr;
    }
}
