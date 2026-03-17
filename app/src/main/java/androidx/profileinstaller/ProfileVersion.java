package androidx.profileinstaller;

import com.dynatrace.android.agent.Global;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class ProfileVersion {
    static final byte[] WakelockPlusApiCompanion = {48, 49, 53, 0};
    static final byte[] WakelockPlusApi = {48, 49, 48, 0};
    static final byte[] IsEnabledMessageCompanion = {48, 48, 57, 0};
    static final byte[] IsEnabledMessage = {48, 48, 53, 0};
    static final byte[] ColorUtils = {48, 48, 49, 0};
    static final byte[] FlutterError = {48, 48, 49, 0};
    static final byte[] ColorUtilsCompanion = {48, 48, 50, 0};

    private ProfileVersion() {
    }

    static String FlutterError(byte[] bArr) {
        return (Arrays.equals(bArr, ColorUtils) || Arrays.equals(bArr, IsEnabledMessage)) ? Global.COLON : "!";
    }
}
