package br.com.xpinc.security.antifraud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntiFraudEventType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudEventType {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static final /* synthetic */ AntiFraudEventType[] ColorUtilsCompanion;
    private static int FlutterError = 0;
    public static final AntiFraudEventType IsEnabledMessage = new AntiFraudEventType("LoggingEvent", 0);
    public static final AntiFraudEventType IsEnabledMessageCompanion = new AntiFraudEventType("LoggingAnalytics", 1);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    private AntiFraudEventType(String str, int i) {
    }

    static {
        AntiFraudEventType[] antiFraudEventTypeArrIsEnabledMessage = IsEnabledMessage();
        ColorUtilsCompanion = antiFraudEventTypeArrIsEnabledMessage;
        ColorUtils = EnumEntriesKt.enumEntries(antiFraudEventTypeArrIsEnabledMessage);
        int i = Messages_gKt + 119;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static AntiFraudEventType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (AntiFraudEventType) Enum.valueOf(AntiFraudEventType.class, str);
        }
        throw null;
    }

    public static AntiFraudEventType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntiFraudEventType[]) ColorUtilsCompanion.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AntiFraudEventType[] IsEnabledMessage() {
        AntiFraudEventType[] antiFraudEventTypeArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            antiFraudEventTypeArr = new AntiFraudEventType[5];
            antiFraudEventTypeArr[0] = IsEnabledMessage;
            antiFraudEventTypeArr[1] = IsEnabledMessageCompanion;
        } else {
            antiFraudEventTypeArr = new AntiFraudEventType[]{IsEnabledMessage, IsEnabledMessageCompanion};
        }
        int i4 = i3 + 59;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return antiFraudEventTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
