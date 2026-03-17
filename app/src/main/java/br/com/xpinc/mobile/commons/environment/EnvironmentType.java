package br.com.xpinc.mobile.commons.environment;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/environment/EnvironmentType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnvironmentType {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static final /* synthetic */ EnvironmentType[] ToggleMessageCompanion;
    private static final /* synthetic */ EnumEntries WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public static final EnvironmentType ColorUtils = new EnvironmentType("PROD", 0);
    public static final EnvironmentType ColorUtilsCompanion = new EnvironmentType("HML", 1);
    public static final EnvironmentType IsEnabledMessage = new EnvironmentType("DEV", 2);
    public static final EnvironmentType FlutterError = new EnvironmentType("MOCK", 3);
    public static final EnvironmentType IsEnabledMessageCompanion = new EnvironmentType("MOCK_LOCAL", 4);

    private EnvironmentType(String str, int i) {
    }

    static {
        EnvironmentType[] environmentTypeArrColorUtils = ColorUtils();
        ToggleMessageCompanion = environmentTypeArrColorUtils;
        WakelockPlusApi = EnumEntriesKt.enumEntries(environmentTypeArrColorUtils);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static EnvironmentType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        EnvironmentType environmentType = (EnvironmentType) Enum.valueOf(EnvironmentType.class, str);
        int i4 = Messages_gKt + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return environmentType;
    }

    public static EnvironmentType[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EnvironmentType[] environmentTypeArr = (EnvironmentType[]) ToggleMessageCompanion.clone();
        int i3 = ToggleMessage + 69;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 44 / 0;
        }
        return environmentTypeArr;
    }

    private static final /* synthetic */ EnvironmentType[] ColorUtils() {
        EnvironmentType[] environmentTypeArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            environmentTypeArr = new EnvironmentType[5];
            environmentTypeArr[0] = ColorUtils;
            environmentTypeArr[0] = ColorUtilsCompanion;
            environmentTypeArr[4] = IsEnabledMessage;
            environmentTypeArr[3] = FlutterError;
            environmentTypeArr[2] = IsEnabledMessageCompanion;
        } else {
            environmentTypeArr = new EnvironmentType[]{ColorUtils, ColorUtilsCompanion, IsEnabledMessage, FlutterError, IsEnabledMessageCompanion};
        }
        int i4 = i3 + 25;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return environmentTypeArr;
    }
}
