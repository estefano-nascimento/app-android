package br.com.xpinc.commons.biometric.domain;

import com.google.firebase.messaging.Constants;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/commons/biometric/domain/Errors;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "WakelockPlusApiCompanion", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Errors {
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static final /* synthetic */ Errors[] ToggleMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    public static final Errors ColorUtilsCompanion = new Errors("ERROR", 0, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
    public static final Errors FlutterError = new Errors("SYSTEM", 1, "system");
    public static final Errors ColorUtils = new Errors(Card.EXPIRED, 2, "expired");
    public static final Errors IsEnabledMessageCompanion = new Errors("INVALID_DATA", 3, "invalidData");

    private Errors(String str, int i, String str2) {
        this.IsEnabledMessage = str2;
    }

    static {
        Errors[] errorsArrColorUtils = ColorUtils();
        ToggleMessage = errorsArrColorUtils;
        IsEnabledMessage = EnumEntriesKt.enumEntries(errorsArrColorUtils);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static Errors valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Errors errors = (Errors) Enum.valueOf(Errors.class, str);
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return errors;
    }

    public static Errors[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return (Errors[]) ToggleMessage.clone();
        }
        int i3 = 19 / 0;
        return (Errors[]) ToggleMessage.clone();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 91;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 85;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final /* synthetic */ Errors[] ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return new Errors[]{ColorUtilsCompanion, FlutterError, ColorUtils, IsEnabledMessageCompanion};
        }
        Errors[] errorsArr = new Errors[2];
        errorsArr[0] = ColorUtilsCompanion;
        errorsArr[0] = FlutterError;
        errorsArr[5] = ColorUtils;
        errorsArr[4] = IsEnabledMessageCompanion;
        return errorsArr;
    }
}
