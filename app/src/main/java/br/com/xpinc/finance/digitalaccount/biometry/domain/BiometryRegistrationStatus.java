package br.com.xpinc.finance.digitalaccount.biometry.domain;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationStatus {
    private static final /* synthetic */ BiometryRegistrationStatus[] ColorUtilsCompanion;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    public static final BiometryRegistrationStatus IsEnabledMessage = new BiometryRegistrationStatus(AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, 0);
    public static final BiometryRegistrationStatus FlutterError = new BiometryRegistrationStatus("Blocked", 1);
    public static final BiometryRegistrationStatus ColorUtils = new BiometryRegistrationStatus("Eligible", 2);

    private BiometryRegistrationStatus(String str, int i) {
    }

    static {
        BiometryRegistrationStatus[] biometryRegistrationStatusArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        ColorUtilsCompanion = biometryRegistrationStatusArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(biometryRegistrationStatusArrIsEnabledMessageCompanion);
        int i = ToggleMessageCompanion + 89;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static BiometryRegistrationStatus valueOf(String str) {
        BiometryRegistrationStatus biometryRegistrationStatus;
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            biometryRegistrationStatus = (BiometryRegistrationStatus) Enum.valueOf(BiometryRegistrationStatus.class, str);
            int i3 = 8 / 0;
        } else {
            biometryRegistrationStatus = (BiometryRegistrationStatus) Enum.valueOf(BiometryRegistrationStatus.class, str);
        }
        int i4 = Messages_gKt + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return biometryRegistrationStatus;
    }

    public static BiometryRegistrationStatus[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (BiometryRegistrationStatus[]) ColorUtilsCompanion.clone();
        }
        int i3 = 96 / 0;
        return (BiometryRegistrationStatus[]) ColorUtilsCompanion.clone();
    }

    private static final /* synthetic */ BiometryRegistrationStatus[] IsEnabledMessageCompanion() {
        BiometryRegistrationStatus[] biometryRegistrationStatusArr;
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            biometryRegistrationStatusArr = new BiometryRegistrationStatus[4];
            biometryRegistrationStatusArr[1] = IsEnabledMessage;
            biometryRegistrationStatusArr[1] = FlutterError;
            biometryRegistrationStatusArr[4] = ColorUtils;
        } else {
            biometryRegistrationStatusArr = new BiometryRegistrationStatus[]{IsEnabledMessage, FlutterError, ColorUtils};
        }
        int i4 = i3 + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return biometryRegistrationStatusArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
