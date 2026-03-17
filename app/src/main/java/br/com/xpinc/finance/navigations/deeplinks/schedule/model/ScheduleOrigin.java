package br.com.xpinc.finance.navigations.deeplinks.schedule.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/schedule/model/ScheduleOrigin;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "FROM_INVESTMENT_ACCOUNT", "FROM_DIGITAL_ACCOUNT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScheduleOrigin extends Enum<ScheduleOrigin> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScheduleOrigin[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private static final Map<String, ScheduleOrigin> map;
    private final String value;
    public static final ScheduleOrigin FROM_INVESTMENT_ACCOUNT = new ScheduleOrigin("FROM_INVESTMENT_ACCOUNT", 0, "102");
    public static final ScheduleOrigin FROM_DIGITAL_ACCOUNT = new ScheduleOrigin("FROM_DIGITAL_ACCOUNT", 1, "348");

    private ScheduleOrigin(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    static {
        ScheduleOrigin[] scheduleOriginArr$values = $values();
        $VALUES = scheduleOriginArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scheduleOriginArr$values);
        INSTANCE = new Companion(null);
        ScheduleOrigin[] scheduleOriginArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(scheduleOriginArrValues.length), 16));
        int i = ColorUtils + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
        int i3 = 2 % 2;
        for (ScheduleOrigin scheduleOrigin : scheduleOriginArrValues) {
            int i4 = ColorUtils + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            linkedHashMap.put(scheduleOrigin.value, scheduleOrigin);
        }
        map = linkedHashMap;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/schedule/model/ScheduleOrigin$Companion;", "", "<init>", "()V", "", "", "Lbr/com/xpinc/finance/navigations/deeplinks/schedule/model/ScheduleOrigin;", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ScheduleOrigin valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (ScheduleOrigin) Enum.valueOf(ScheduleOrigin.class, str);
        }
        throw null;
    }

    public static ScheduleOrigin[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ScheduleOrigin[] scheduleOriginArr = (ScheduleOrigin[]) $VALUES.clone();
        int i4 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return scheduleOriginArr;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<ScheduleOrigin> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<ScheduleOrigin> enumEntries = $ENTRIES;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<String, ScheduleOrigin> map2 = map;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return map2;
        }
        throw null;
    }

    private static final /* synthetic */ ScheduleOrigin[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ScheduleOrigin[] scheduleOriginArr = {FROM_INVESTMENT_ACCOUNT, FROM_DIGITAL_ACCOUNT};
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return scheduleOriginArr;
    }
}
