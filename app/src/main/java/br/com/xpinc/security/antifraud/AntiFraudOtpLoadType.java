package br.com.xpinc.security.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudOtpLoadType {
    private static int ColorUtils = 0;
    private static final /* synthetic */ AntiFraudOtpLoadType[] FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    public static final AntiFraudOtpLoadType IsEnabledMessageCompanion = new AntiFraudOtpLoadType("Current", 0);
    public static final AntiFraudOtpLoadType ColorUtilsCompanion = new AntiFraudOtpLoadType("WaitForNext", 1);

    private AntiFraudOtpLoadType(String str, int i) {
    }

    static {
        AntiFraudOtpLoadType[] antiFraudOtpLoadTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        FlutterError = antiFraudOtpLoadTypeArrColorUtilsCompanion;
        IsEnabledMessage = EnumEntriesKt.enumEntries(antiFraudOtpLoadTypeArrColorUtilsCompanion);
        int i = Messages_gKt + 71;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static AntiFraudOtpLoadType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntiFraudOtpLoadType antiFraudOtpLoadType = (AntiFraudOtpLoadType) Enum.valueOf(AntiFraudOtpLoadType.class, str);
        int i4 = ColorUtils + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antiFraudOtpLoadType;
    }

    public static AntiFraudOtpLoadType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntiFraudOtpLoadType[] antiFraudOtpLoadTypeArr = (AntiFraudOtpLoadType[]) FlutterError.clone();
        int i4 = ToggleMessageCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return antiFraudOtpLoadTypeArr;
    }

    private static final /* synthetic */ AntiFraudOtpLoadType[] ColorUtilsCompanion() {
        AntiFraudOtpLoadType[] antiFraudOtpLoadTypeArr;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            antiFraudOtpLoadTypeArr = new AntiFraudOtpLoadType[5];
            antiFraudOtpLoadTypeArr[1] = IsEnabledMessageCompanion;
            antiFraudOtpLoadTypeArr[1] = ColorUtilsCompanion;
        } else {
            antiFraudOtpLoadTypeArr = new AntiFraudOtpLoadType[]{IsEnabledMessageCompanion, ColorUtilsCompanion};
        }
        int i4 = i3 + 115;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return antiFraudOtpLoadTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
