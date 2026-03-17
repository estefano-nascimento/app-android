package br.com.xpinc.xp.local.auth.domain;

import com.google.firebase.messaging.Constants;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\nj\u0002\b\bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/xp/local/auth/domain/Errors;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ToggleMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Errors {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    public static final Errors IsEnabledMessage = new Errors("ERROR", 0, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
    public static final Errors IsEnabledMessageCompanion = new Errors("SYSTEM", 1, "system");
    public static final Errors ColorUtils = new Errors(Card.EXPIRED, 2, "expired");
    public static final Errors ColorUtilsCompanion = new Errors("INVALID_DATA", 3, "invalidData");
    private static final /* synthetic */ Errors[] FlutterError = ColorUtilsCompanion();

    private Errors(String str, int i, String str2) {
        this.IsEnabledMessageCompanion = str2;
    }

    static {
        int i = ToggleMessageCompanion + 63;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 73;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 41;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static Errors[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Errors[] errorsArr = (Errors[]) FlutterError.clone();
        int i4 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return errorsArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Errors valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Errors errors = (Errors) Enum.valueOf(Errors.class, str);
        int i4 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return errors;
        }
        throw null;
    }

    private static final /* synthetic */ Errors[] ColorUtilsCompanion() {
        Errors[] errorsArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 89;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            errorsArr = new Errors[5];
            errorsArr[1] = IsEnabledMessage;
            errorsArr[1] = IsEnabledMessageCompanion;
            errorsArr[4] = ColorUtils;
            errorsArr[2] = ColorUtilsCompanion;
        } else {
            errorsArr = new Errors[]{IsEnabledMessage, IsEnabledMessageCompanion, ColorUtils, ColorUtilsCompanion};
        }
        int i4 = i2 + 97;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return errorsArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
