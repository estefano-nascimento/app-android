package br.com.xp.main.v2.main.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainState {
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    private static int Messages_gKt = 0;
    private static final /* synthetic */ MainState[] ToggleMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public static final MainState IsEnabledMessage = new MainState("ShowNavigation", 0);
    public static final MainState ColorUtils = new MainState("InitAppsFlyer", 1);
    public static final MainState IsEnabledMessageCompanion = new MainState("WelcomePJ", 2);
    public static final MainState FlutterError = new MainState("DoLogout", 3);

    private MainState(String str, int i) {
    }

    static {
        MainState[] mainStateArrFlutterError = FlutterError();
        ToggleMessage = mainStateArrFlutterError;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(mainStateArrFlutterError);
        int i = ToggleMessageCompanion + 53;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static MainState valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MainState mainState = (MainState) Enum.valueOf(MainState.class, str);
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return mainState;
        }
        throw null;
    }

    public static MainState[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MainState[] mainStateArr = (MainState[]) ToggleMessage.clone();
        int i4 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mainStateArr;
    }

    private static final /* synthetic */ MainState[] FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        MainState[] mainStateArr = {IsEnabledMessage, ColorUtils, IsEnabledMessageCompanion, FlutterError};
        int i5 = i3 + 77;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return mainStateArr;
    }
}
