package br.com.xpinc.financecomponenents;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/financecomponenents/ScreenState;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenState {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ ScreenState[] IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public static final ScreenState ColorUtilsCompanion = new ScreenState("UI", 0);
    public static final ScreenState FlutterError = new ScreenState("LOADING", 1);
    public static final ScreenState IsEnabledMessageCompanion = new ScreenState("ERROR", 2);

    private ScreenState(String str, int i) {
    }

    static {
        ScreenState[] screenStateArrColorUtilsCompanion = ColorUtilsCompanion();
        IsEnabledMessage = screenStateArrColorUtilsCompanion;
        ColorUtils = EnumEntriesKt.enumEntries(screenStateArrColorUtilsCompanion);
        int i = ToggleMessageCompanion + 121;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static ScreenState valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ScreenState screenState = (ScreenState) Enum.valueOf(ScreenState.class, str);
        int i4 = ToggleMessage + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return screenState;
        }
        throw null;
    }

    public static ScreenState[] values() {
        ScreenState[] screenStateArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            screenStateArr = (ScreenState[]) IsEnabledMessage.clone();
            int i3 = 41 / 0;
        } else {
            screenStateArr = (ScreenState[]) IsEnabledMessage.clone();
        }
        int i4 = ToggleMessage + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return screenStateArr;
    }

    private static final /* synthetic */ ScreenState[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return new ScreenState[]{ColorUtilsCompanion, FlutterError, IsEnabledMessageCompanion};
        }
        ScreenState[] screenStateArr = new ScreenState[5];
        screenStateArr[0] = ColorUtilsCompanion;
        screenStateArr[1] = FlutterError;
        screenStateArr[4] = IsEnabledMessageCompanion;
        return screenStateArr;
    }
}
