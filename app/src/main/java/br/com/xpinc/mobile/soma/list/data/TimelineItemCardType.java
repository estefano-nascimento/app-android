package br.com.xpinc.mobile.soma.list.data;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimelineItemCardType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static final /* synthetic */ TimelineItemCardType[] Messages_gKt;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    public static final TimelineItemCardType ColorUtils = new TimelineItemCardType("PHYSICAL", 0);
    public static final TimelineItemCardType ColorUtilsCompanion = new TimelineItemCardType("VIRTUAL", 1);
    public static final TimelineItemCardType FlutterError = new TimelineItemCardType("ADDITIONAL", 2);
    public static final TimelineItemCardType IsEnabledMessage = new TimelineItemCardType("UNKNOWN", 3);

    private TimelineItemCardType(String str, int i) {
    }

    static {
        TimelineItemCardType[] timelineItemCardTypeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Messages_gKt = timelineItemCardTypeArrIsEnabledMessageCompanion;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(timelineItemCardTypeArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 7;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static TimelineItemCardType ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            try {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "");
                String upperCase = p0.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "");
                TimelineItemCardType timelineItemCardTypeValueOf = TimelineItemCardType.valueOf(upperCase);
                int i4 = FlutterError + 25;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return timelineItemCardTypeValueOf;
            } catch (Exception unused) {
                return TimelineItemCardType.IsEnabledMessage;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TimelineItemCardType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (TimelineItemCardType) Enum.valueOf(TimelineItemCardType.class, str);
        }
        throw null;
    }

    public static TimelineItemCardType[] values() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TimelineItemCardType[] timelineItemCardTypeArr = (TimelineItemCardType[]) Messages_gKt.clone();
        int i4 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return timelineItemCardTypeArr;
    }

    private static final /* synthetic */ TimelineItemCardType[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        TimelineItemCardType[] timelineItemCardTypeArr = {ColorUtils, ColorUtilsCompanion, FlutterError, IsEnabledMessage};
        int i5 = i3 + 69;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return timelineItemCardTypeArr;
    }
}
