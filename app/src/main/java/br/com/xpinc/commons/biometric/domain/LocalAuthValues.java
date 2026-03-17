package br.com.xpinc.commons.biometric.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/commons/biometric/domain/LocalAuthValues;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "ToggleMessage", "Ljava/lang/String;", "ColorUtils", "ToggleMessageCompanion", "I", "FlutterError", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalAuthValues {
    private static int ArtificialStackFrames = 1;
    private static final /* synthetic */ LocalAuthValues[] ColorUtils;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;
    public static final LocalAuthValues IsEnabledMessage = new LocalAuthValues("BIOMETRIC", 0, "biometric", 15);
    public static final LocalAuthValues ColorUtilsCompanion = new LocalAuthValues("UNAVAILABLE", 1, "unavailable", -1);
    public static final LocalAuthValues FlutterError = new LocalAuthValues("DISABLED", 2, "disabled", -1);

    private LocalAuthValues(String str, int i, String str2, int i2) {
        this.ColorUtils = str2;
        this.FlutterError = i2;
    }

    static {
        LocalAuthValues[] localAuthValuesArrFlutterError = FlutterError();
        ColorUtils = localAuthValuesArrFlutterError;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(localAuthValuesArrFlutterError);
        int i = ArtificialStackFrames + 37;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static LocalAuthValues valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthValues localAuthValues = (LocalAuthValues) Enum.valueOf(LocalAuthValues.class, str);
        int i4 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return localAuthValues;
    }

    public static LocalAuthValues[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthValues[] localAuthValuesArr = (LocalAuthValues[]) ColorUtils.clone();
        int i4 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return localAuthValuesArr;
    }

    private static final /* synthetic */ LocalAuthValues[] FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new LocalAuthValues[]{IsEnabledMessage, ColorUtilsCompanion, FlutterError};
        }
        LocalAuthValues[] localAuthValuesArr = new LocalAuthValues[2];
        localAuthValuesArr[1] = IsEnabledMessage;
        localAuthValuesArr[1] = ColorUtilsCompanion;
        localAuthValuesArr[2] = FlutterError;
        return localAuthValuesArr;
    }
}
