package br.com.xpinc.financecomponenents.biometric.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/model/AntiFraudEventType;", "", "<init>", "(Ljava/lang/String;I)V", "LoggingEvent", "LoggingAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntiFraudEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AntiFraudEventType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final AntiFraudEventType LoggingEvent = new AntiFraudEventType("LoggingEvent", 0);
    public static final AntiFraudEventType LoggingAnalytics = new AntiFraudEventType("LoggingAnalytics", 1);

    private AntiFraudEventType(String str, int i) {
    }

    static {
        AntiFraudEventType[] antiFraudEventTypeArr$values = $values();
        $VALUES = antiFraudEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(antiFraudEventTypeArr$values);
        int i = FlutterError + 23;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntiFraudEventType valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntiFraudEventType antiFraudEventType = (AntiFraudEventType) Enum.valueOf(AntiFraudEventType.class, str);
        int i4 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return antiFraudEventType;
    }

    public static AntiFraudEventType[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntiFraudEventType[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<AntiFraudEventType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<AntiFraudEventType> enumEntries = $ENTRIES;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ AntiFraudEventType[] $values() {
        AntiFraudEventType[] antiFraudEventTypeArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            antiFraudEventTypeArr = new AntiFraudEventType[3];
            antiFraudEventTypeArr[1] = LoggingEvent;
            antiFraudEventTypeArr[1] = LoggingAnalytics;
        } else {
            antiFraudEventTypeArr = new AntiFraudEventType[]{LoggingEvent, LoggingAnalytics};
        }
        int i4 = i2 + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antiFraudEventTypeArr;
    }
}
