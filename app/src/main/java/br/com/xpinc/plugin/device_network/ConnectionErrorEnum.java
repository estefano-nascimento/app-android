package br.com.xpinc.plugin.device_network;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/plugin/device_network/ConnectionErrorEnum;", "", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ConnectionErrorEnum {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    public static final ConnectionErrorEnum IsEnabledMessage = new ConnectionErrorEnum("ERROR");
    private static final /* synthetic */ ConnectionErrorEnum[] FlutterError = IsEnabledMessage();

    private ConnectionErrorEnum(String str) {
    }

    static {
        int i = ColorUtils + 77;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static ConnectionErrorEnum[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConnectionErrorEnum[] connectionErrorEnumArr = (ConnectionErrorEnum[]) FlutterError.clone();
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return connectionErrorEnumArr;
    }

    public static ConnectionErrorEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConnectionErrorEnum connectionErrorEnum = (ConnectionErrorEnum) Enum.valueOf(ConnectionErrorEnum.class, str);
        if (i3 != 0) {
            return connectionErrorEnum;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ ConnectionErrorEnum[] IsEnabledMessage() {
        ConnectionErrorEnum[] connectionErrorEnumArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            connectionErrorEnumArr = new ConnectionErrorEnum[0];
            connectionErrorEnumArr[0] = IsEnabledMessage;
        } else {
            connectionErrorEnumArr = new ConnectionErrorEnum[]{IsEnabledMessage};
        }
        int i4 = i3 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return connectionErrorEnumArr;
    }
}
