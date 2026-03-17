package br.com.xpinc.finance.navigations.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/NavigationType;", "", "<init>", "(Ljava/lang/String;I)V", "BY_DEEPLINK", "BY_NAV_DIRECTION", "BY_ROUTE_FLUTTER"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NavigationType[] $VALUES;
    public static final NavigationType BY_DEEPLINK = new NavigationType("BY_DEEPLINK", 0);
    public static final NavigationType BY_NAV_DIRECTION = new NavigationType("BY_NAV_DIRECTION", 1);
    public static final NavigationType BY_ROUTE_FLUTTER = new NavigationType("BY_ROUTE_FLUTTER", 2);
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;

    private NavigationType(String str, int i) {
    }

    static {
        NavigationType[] navigationTypeArr$values = $values();
        $VALUES = navigationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(navigationTypeArr$values);
        int i = ColorUtils + 117;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static NavigationType valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (NavigationType) Enum.valueOf(NavigationType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static NavigationType[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        NavigationType[] navigationTypeArr = (NavigationType[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return navigationTypeArr;
    }

    public static EnumEntries<NavigationType> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<NavigationType> enumEntries = $ENTRIES;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ NavigationType[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        NavigationType[] navigationTypeArr = {BY_DEEPLINK, BY_NAV_DIRECTION, BY_ROUTE_FLUTTER};
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return navigationTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
