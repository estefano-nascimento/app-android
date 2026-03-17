package br.com.xpinc.plugin.device_network;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/plugin/device_network/ConnectionTypesEnum;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ToggleMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConnectionTypesEnum {
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final ConnectionTypesEnum FlutterError = new ConnectionTypesEnum("NONE", 0);
    public static final ConnectionTypesEnum ToggleMessageCompanion = new ConnectionTypesEnum("WIFI", 1);
    public static final ConnectionTypesEnum ColorUtils = new ConnectionTypesEnum("ETHERNET", 2);
    public static final ConnectionTypesEnum ColorUtilsCompanion = new ConnectionTypesEnum("MOBILE", 3);
    public static final ConnectionTypesEnum WakelockPlusApiCompanion = new ConnectionTypesEnum("VPN", 4);
    public static final ConnectionTypesEnum IsEnabledMessageCompanion = new ConnectionTypesEnum("BLUETOOTH", 5);
    public static final ConnectionTypesEnum IsEnabledMessage = new ConnectionTypesEnum("UNKNOWN", 6);
    private static final /* synthetic */ ConnectionTypesEnum[] Messages_gKt = ColorUtilsCompanion();

    private ConnectionTypesEnum(String str, int i) {
    }

    static {
        int i = ArtificialStackFrames + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public static ConnectionTypesEnum[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConnectionTypesEnum[] connectionTypesEnumArr = (ConnectionTypesEnum[]) Messages_gKt.clone();
        int i4 = ToggleMessage + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return connectionTypesEnumArr;
    }

    public static ConnectionTypesEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConnectionTypesEnum connectionTypesEnum = (ConnectionTypesEnum) Enum.valueOf(ConnectionTypesEnum.class, str);
        int i4 = ToggleMessage + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return connectionTypesEnum;
    }

    private static final /* synthetic */ ConnectionTypesEnum[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 99;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConnectionTypesEnum[] connectionTypesEnumArr = {FlutterError, ToggleMessageCompanion, ColorUtils, ColorUtilsCompanion, WakelockPlusApiCompanion, IsEnabledMessageCompanion, IsEnabledMessage};
        int i5 = i2 + 125;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return connectionTypesEnumArr;
        }
        throw null;
    }
}
