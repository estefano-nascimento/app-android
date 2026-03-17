package br.com.xpinc.antifraud.common.log;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/EventType;", "", "<init>", "(Ljava/lang/String;I)V", "Messages_gKt", "IsEnabledMessage", "ColorUtils", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "WakelockPlusApi", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventType {
    private static int ArtificialStackFrames = 0;
    private static final /* synthetic */ EventType[] ToggleMessage;
    private static int WakelockPlusApiCodec = 1;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public static final EventType Messages_gKt = new EventType("SCREEN_VIEW", 0);
    public static final EventType IsEnabledMessage = new EventType("ANALYTICS_EVENT", 1);
    public static final EventType ColorUtils = new EventType("ON_CLICK", 2);
    public static final EventType ToggleMessageCompanion = new EventType("ON_OPEN", 3);
    public static final EventType IsEnabledMessageCompanion = new EventType("ON_CLOSE", 4);
    public static final EventType WakelockPlusApi = new EventType("RX", 5);
    public static final EventType ColorUtilsCompanion = new EventType("INFO", 6);
    public static final EventType FlutterError = new EventType("ERROR", 7);

    private EventType(String str, int i) {
    }

    static {
        EventType[] eventTypeArrColorUtils = ColorUtils();
        ToggleMessage = eventTypeArrColorUtils;
        WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(eventTypeArrColorUtils);
        int i = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public static EventType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        EventType eventType = (EventType) Enum.valueOf(EventType.class, str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return eventType;
    }

    public static EventType[] values() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EventType[] eventTypeArr = (EventType[]) ToggleMessage.clone();
        int i3 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return eventTypeArr;
    }

    private static final /* synthetic */ EventType[] ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 31;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        EventType[] eventTypeArr = {Messages_gKt, IsEnabledMessage, ColorUtils, ToggleMessageCompanion, IsEnabledMessageCompanion, WakelockPlusApi, ColorUtilsCompanion, FlutterError};
        int i5 = i2 + 55;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return eventTypeArr;
    }
}
