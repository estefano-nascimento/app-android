package br.com.xpinc.stock.exchange.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/SignalRConnectionState;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECTING", "CONNECTED", "DISCONNECTED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignalRConnectionState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignalRConnectionState[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public static final SignalRConnectionState CONNECTING = new SignalRConnectionState("CONNECTING", 0);
    public static final SignalRConnectionState CONNECTED = new SignalRConnectionState("CONNECTED", 1);
    public static final SignalRConnectionState DISCONNECTED = new SignalRConnectionState("DISCONNECTED", 2);

    private SignalRConnectionState(String str, int i) {
    }

    static {
        SignalRConnectionState[] signalRConnectionStateArr$values = $values();
        $VALUES = signalRConnectionStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(signalRConnectionStateArr$values);
        int i = ColorUtils + 99;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SignalRConnectionState valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignalRConnectionState signalRConnectionState = (SignalRConnectionState) Enum.valueOf(SignalRConnectionState.class, str);
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return signalRConnectionState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SignalRConnectionState[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (SignalRConnectionState[]) $VALUES.clone();
        }
        int i3 = 56 / 0;
        return (SignalRConnectionState[]) $VALUES.clone();
    }

    public static EnumEntries<SignalRConnectionState> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<SignalRConnectionState> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ SignalRConnectionState[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SignalRConnectionState[] signalRConnectionStateArr = {CONNECTING, CONNECTED, DISCONNECTED};
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return signalRConnectionStateArr;
    }
}
