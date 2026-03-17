package br.com.xpinc.finance.navigations.model.directdebit.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "Unknown", "Processing", "Active", "Unactive"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Status extends Enum<Status> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Status[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static final Map<Integer, Status> map;
    public static final Status Unknown = new Status("Unknown", 0);
    public static final Status Processing = new Status("Processing", 1);
    public static final Status Active = new Status("Active", 2);
    public static final Status Unactive = new Status("Unactive", 3);

    private Status(String str, int i) {
        super(str, i);
    }

    static {
        int i = 0;
        Status[] statusArr$values = $values();
        $VALUES = statusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
        INSTANCE = new Companion(null);
        Status[] statusArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(statusArrValues.length), 16));
        int length = statusArrValues.length;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 2 % 2;
        while (i < length) {
            Status status = statusArrValues[i];
            linkedHashMap.put(Integer.valueOf(status.ordinal()), status);
            i++;
            int i5 = ColorUtils + 79;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        map = linkedHashMap;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status$Companion;", "", "<init>", "()V", "", "", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/Status;", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static Status valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Status status = (Status) Enum.valueOf(Status.class, str);
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return status;
    }

    public static Status[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Status[] statusArr = (Status[]) $VALUES.clone();
        int i4 = FlutterError + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return statusArr;
    }

    public static EnumEntries<Status> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<Status> enumEntries = $ENTRIES;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return enumEntries;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Map<Integer, Status> map2 = map;
        int i5 = i3 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return map2;
    }

    private static final /* synthetic */ Status[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return new Status[]{Unknown, Processing, Active, Unactive};
        }
        Status[] statusArr = new Status[5];
        statusArr[1] = Unknown;
        statusArr[0] = Processing;
        statusArr[3] = Active;
        statusArr[2] = Unactive;
        return statusArr;
    }
}
