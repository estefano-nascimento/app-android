package br.com.xpinc.xp.local.auth.domain;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0011j\u0002\b\u0010j\u0002\b\n"}, d2 = {"Lbr/com/xpinc/xp/local/auth/domain/LocalAuthValues;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "I", "FlutterError", "()I", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LocalAuthValues {
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    public static final LocalAuthValues IsEnabledMessageCompanion = new LocalAuthValues("BIOMETRIC", 0, "biometric", 15);
    public static final LocalAuthValues IsEnabledMessage = new LocalAuthValues("UNAVAILABLE", 1, "unavailable", -1);
    public static final LocalAuthValues ColorUtilsCompanion = new LocalAuthValues("DISABLED", 2, "disabled", -1);
    private static final /* synthetic */ LocalAuthValues[] FlutterError = ColorUtils();

    private LocalAuthValues(String str, int i, String str2, int i2) {
        this.ColorUtils = str2;
        this.IsEnabledMessage = i2;
    }

    static {
        int i = WakelockPlusApi + 79;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final int FlutterError() {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 109;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        if (i3 % 2 == 0) {
            i = this.IsEnabledMessage;
            int i5 = 6 / 0;
        } else {
            i = this.IsEnabledMessage;
        }
        int i6 = i4 + 55;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public static LocalAuthValues[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        LocalAuthValues[] localAuthValuesArr = (LocalAuthValues[]) FlutterError.clone();
        int i3 = ToggleMessage + 87;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return localAuthValuesArr;
    }

    public static LocalAuthValues valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthValues localAuthValues = (LocalAuthValues) Enum.valueOf(LocalAuthValues.class, str);
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return localAuthValues;
    }

    private static final /* synthetic */ LocalAuthValues[] ColorUtils() {
        LocalAuthValues[] localAuthValuesArr;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 13;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            localAuthValuesArr = new LocalAuthValues[3];
            localAuthValuesArr[1] = IsEnabledMessageCompanion;
            localAuthValuesArr[0] = IsEnabledMessage;
            localAuthValuesArr[3] = ColorUtilsCompanion;
        } else {
            localAuthValuesArr = new LocalAuthValues[]{IsEnabledMessageCompanion, IsEnabledMessage, ColorUtilsCompanion};
        }
        int i4 = i2 + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return localAuthValuesArr;
        }
        throw null;
    }
}
