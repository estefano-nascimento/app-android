package br.com.xpinc.antifraud.common.log.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/antifraud/common/log/model/AntifraudEventTypeEnum;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "ANALYTICS", "ERROR", "RX", "FATAL_ERROR"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudEventTypeEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AntifraudEventTypeEnum[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public static final AntifraudEventTypeEnum INFO = new AntifraudEventTypeEnum("INFO", 0);
    public static final AntifraudEventTypeEnum ANALYTICS = new AntifraudEventTypeEnum("ANALYTICS", 1);
    public static final AntifraudEventTypeEnum ERROR = new AntifraudEventTypeEnum("ERROR", 2);
    public static final AntifraudEventTypeEnum RX = new AntifraudEventTypeEnum("RX", 3);
    public static final AntifraudEventTypeEnum FATAL_ERROR = new AntifraudEventTypeEnum("FATAL_ERROR", 4);

    private AntifraudEventTypeEnum(String str, int i) {
    }

    static {
        AntifraudEventTypeEnum[] antifraudEventTypeEnumArr$values = $values();
        $VALUES = antifraudEventTypeEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(antifraudEventTypeEnumArr$values);
        int i = ColorUtils + 71;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static AntifraudEventTypeEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntifraudEventTypeEnum) Enum.valueOf(AntifraudEventTypeEnum.class, str);
        }
        int i3 = 5 / 0;
        return (AntifraudEventTypeEnum) Enum.valueOf(AntifraudEventTypeEnum.class, str);
    }

    public static AntifraudEventTypeEnum[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (AntifraudEventTypeEnum[]) $VALUES.clone();
        }
        throw null;
    }

    public static EnumEntries<AntifraudEventTypeEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ AntifraudEventTypeEnum[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return new AntifraudEventTypeEnum[]{INFO, ANALYTICS, ERROR, RX, FATAL_ERROR};
        }
        AntifraudEventTypeEnum[] antifraudEventTypeEnumArr = new AntifraudEventTypeEnum[4];
        antifraudEventTypeEnumArr[1] = INFO;
        antifraudEventTypeEnumArr[0] = ANALYTICS;
        antifraudEventTypeEnumArr[4] = ERROR;
        antifraudEventTypeEnumArr[2] = RX;
        antifraudEventTypeEnumArr[2] = FATAL_ERROR;
        return antifraudEventTypeEnumArr;
    }
}
