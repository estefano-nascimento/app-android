package br.com.xpinc.antifraud;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/antifraud/CanEnrollMfaFailStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CanEnrollMfaFailStatus {
    private static final /* synthetic */ CanEnrollMfaFailStatus[] Messages_gKt;
    private static final /* synthetic */ EnumEntries ToggleMessage;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public static final CanEnrollMfaFailStatus ColorUtilsCompanion = new CanEnrollMfaFailStatus("GENERIC", 0);
    public static final CanEnrollMfaFailStatus FlutterError = new CanEnrollMfaFailStatus(Card.ACTIVE, 1);
    public static final CanEnrollMfaFailStatus ColorUtils = new CanEnrollMfaFailStatus("NOT_ELIGIBLE", 2);
    public static final CanEnrollMfaFailStatus IsEnabledMessageCompanion = new CanEnrollMfaFailStatus("DENIED", 3);
    public static final CanEnrollMfaFailStatus IsEnabledMessage = new CanEnrollMfaFailStatus("PENDING", 4);

    private CanEnrollMfaFailStatus(String str, int i) {
    }

    static {
        CanEnrollMfaFailStatus[] canEnrollMfaFailStatusArrIsEnabledMessage = IsEnabledMessage();
        Messages_gKt = canEnrollMfaFailStatusArrIsEnabledMessage;
        ToggleMessage = EnumEntriesKt.enumEntries(canEnrollMfaFailStatusArrIsEnabledMessage);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static CanEnrollMfaFailStatus valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CanEnrollMfaFailStatus canEnrollMfaFailStatus = (CanEnrollMfaFailStatus) Enum.valueOf(CanEnrollMfaFailStatus.class, str);
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return canEnrollMfaFailStatus;
    }

    public static CanEnrollMfaFailStatus[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        CanEnrollMfaFailStatus[] canEnrollMfaFailStatusArr = (CanEnrollMfaFailStatus[]) Messages_gKt.clone();
        int i4 = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return canEnrollMfaFailStatusArr;
    }

    private static final /* synthetic */ CanEnrollMfaFailStatus[] IsEnabledMessage() {
        CanEnrollMfaFailStatus[] canEnrollMfaFailStatusArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 21;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            canEnrollMfaFailStatusArr = new CanEnrollMfaFailStatus[2];
            canEnrollMfaFailStatusArr[0] = FlutterError;
            canEnrollMfaFailStatusArr[1] = ColorUtilsCompanion;
            canEnrollMfaFailStatusArr[5] = ColorUtils;
            canEnrollMfaFailStatusArr[2] = IsEnabledMessageCompanion;
            canEnrollMfaFailStatusArr[5] = IsEnabledMessage;
        } else {
            canEnrollMfaFailStatusArr = new CanEnrollMfaFailStatus[]{ColorUtilsCompanion, FlutterError, ColorUtils, IsEnabledMessageCompanion, IsEnabledMessage};
        }
        int i4 = i2 + 115;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return canEnrollMfaFailStatusArr;
        }
        throw null;
    }
}
