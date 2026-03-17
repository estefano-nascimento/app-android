package br.com.xpinc.acquisition.commons.statuscode;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/acquisition/commons/statuscode/HttpStatusCode;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApiCompanion", "I", "ColorUtils", "Companion", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HttpStatusCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static final /* synthetic */ HttpStatusCode[] Messages_gKt;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    public static final HttpStatusCode ColorUtils = new HttpStatusCode("UNPROCESSABLE_CONTENT", 0, 422);
    public static final HttpStatusCode ColorUtilsCompanion = new HttpStatusCode("NOT_ACCEPTABLE", 1, WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED);
    public static final HttpStatusCode IsEnabledMessage = new HttpStatusCode("UNAUTHORIZED", 2, 401);
    public static final HttpStatusCode FlutterError = new HttpStatusCode("UNKNOWN", 3, 0);

    private HttpStatusCode(String str, int i, int i2) {
        this.ColorUtils = i2;
    }

    static {
        HttpStatusCode[] httpStatusCodeArrFlutterError = FlutterError();
        Messages_gKt = httpStatusCodeArrFlutterError;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(httpStatusCodeArrFlutterError);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/commons/statuscode/HttpStatusCode$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static HttpStatusCode valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        HttpStatusCode httpStatusCode = (HttpStatusCode) Enum.valueOf(HttpStatusCode.class, str);
        int i4 = ToggleMessageCompanion + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return httpStatusCode;
    }

    public static HttpStatusCode[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        HttpStatusCode[] httpStatusCodeArr = (HttpStatusCode[]) Messages_gKt.clone();
        int i4 = ToggleMessage + 69;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
        return httpStatusCodeArr;
    }

    private static final /* synthetic */ HttpStatusCode[] FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return new HttpStatusCode[]{ColorUtils, ColorUtilsCompanion, IsEnabledMessage, FlutterError};
        }
        HttpStatusCode[] httpStatusCodeArr = new HttpStatusCode[4];
        httpStatusCodeArr[1] = ColorUtils;
        httpStatusCodeArr[0] = ColorUtilsCompanion;
        httpStatusCodeArr[2] = IsEnabledMessage;
        httpStatusCodeArr[5] = FlutterError;
        return httpStatusCodeArr;
    }
}
