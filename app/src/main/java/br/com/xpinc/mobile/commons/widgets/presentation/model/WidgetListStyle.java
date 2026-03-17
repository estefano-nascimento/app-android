package br.com.xpinc.mobile.commons.widgets.presentation.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u001a\u001a\u00020\u00178G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;", "", "", "orientation", "expandableStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrientation", "getExpandableStyle", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ListOrientation;", "getOrientationType", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ListOrientation;", "orientationType", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ExpandableStyle;", "getExpandableType", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ExpandableStyle;", "expandableType", "ListOrientation", "ExpandableStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetListStyle {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String expandableStyle;
    private final String orientation;

    public WidgetListStyle(@JsonProperty("orientation") String str, @JsonProperty("expandableStyle") String str2) {
        this.orientation = str;
        this.expandableStyle = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetListStyle(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 125;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ListOrientation;", "", "<init>", "(Ljava/lang/String;I)V", "VERTICAL", "HORIZONTAL"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListOrientation extends Enum<ListOrientation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ListOrientation[] $VALUES;
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final ListOrientation VERTICAL = new ListOrientation("VERTICAL", 0);
        public static final ListOrientation HORIZONTAL = new ListOrientation("HORIZONTAL", 1);

        private ListOrientation(String str, int i) {
            super(str, i);
        }

        static {
            ListOrientation[] listOrientationArr$values = $values();
            $VALUES = listOrientationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(listOrientationArr$values);
            int i = FlutterError + 43;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        public static ListOrientation valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ListOrientation listOrientation = (ListOrientation) Enum.valueOf(ListOrientation.class, str);
            int i3 = IsEnabledMessage + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 58 / 0;
            }
            return listOrientation;
        }

        public static ListOrientation[] values() {
            ListOrientation[] listOrientationArr;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                listOrientationArr = (ListOrientation[]) $VALUES.clone();
                int i3 = 52 / 0;
            } else {
                listOrientationArr = (ListOrientation[]) $VALUES.clone();
            }
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return listOrientationArr;
            }
            throw null;
        }

        public static EnumEntries<ListOrientation> getEntries() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            EnumEntries<ListOrientation> enumEntries = $ENTRIES;
            int i4 = i3 + 59;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return enumEntries;
            }
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ ListOrientation[] $values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return new ListOrientation[]{VERTICAL, HORIZONTAL};
            }
            ListOrientation[] listOrientationArr = new ListOrientation[4];
            listOrientationArr[1] = VERTICAL;
            listOrientationArr[1] = HORIZONTAL;
            return listOrientationArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle$ExpandableStyle;", "", "<init>", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ExpandableStyle extends Enum<ExpandableStyle> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExpandableStyle[] $VALUES;
        private static int ColorUtils = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final ExpandableStyle EXPANDED = new ExpandableStyle("EXPANDED", 0);
        public static final ExpandableStyle COLLAPSED = new ExpandableStyle("COLLAPSED", 1);

        private ExpandableStyle(String str, int i) {
            super(str, i);
        }

        static {
            ExpandableStyle[] expandableStyleArr$values = $values();
            $VALUES = expandableStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(expandableStyleArr$values);
            int i = ColorUtils + 55;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }

        public static ExpandableStyle valueOf(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ExpandableStyle expandableStyle = (ExpandableStyle) Enum.valueOf(ExpandableStyle.class, str);
            int i4 = FlutterError + 45;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return expandableStyle;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static ExpandableStyle[] values() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (ExpandableStyle[]) $VALUES.clone();
            }
            throw null;
        }

        public static EnumEntries<ExpandableStyle> getEntries() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            EnumEntries<ExpandableStyle> enumEntries = $ENTRIES;
            if (i3 == 0) {
                int i4 = 34 / 0;
            }
            return enumEntries;
        }

        private static final /* synthetic */ ExpandableStyle[] $values() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return new ExpandableStyle[]{EXPANDED, COLLAPSED};
            }
            ExpandableStyle[] expandableStyleArr = new ExpandableStyle[3];
            expandableStyleArr[0] = EXPANDED;
            expandableStyleArr[0] = COLLAPSED;
            return expandableStyleArr;
        }
    }

    public final ListOrientation getOrientationType() {
        String str;
        ListOrientation listOrientation;
        ListOrientation[] listOrientationArrValues;
        int length;
        int i;
        ListOrientation listOrientation2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.orientation;
            listOrientation = ListOrientation.VERTICAL;
            listOrientationArrValues = ListOrientation.values();
            length = listOrientationArrValues.length;
            i = 1;
        } else {
            str = this.orientation;
            listOrientation = ListOrientation.VERTICAL;
            listOrientationArrValues = ListOrientation.values();
            length = listOrientationArrValues.length;
            i = 0;
        }
        while (true) {
            if (i >= length) {
                int i4 = IsEnabledMessage + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                listOrientation2 = null;
                break;
            }
            listOrientation2 = listOrientationArrValues[i];
            if (StringsKt.equals(listOrientation2.name(), str, true)) {
                break;
            }
            i++;
        }
        ListOrientation listOrientation3 = listOrientation2;
        if (listOrientation3 != null) {
            listOrientation = listOrientation3;
        }
        return listOrientation;
    }

    public final ExpandableStyle getExpandableType() {
        ExpandableStyle expandableStyle;
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.expandableStyle;
        ExpandableStyle expandableStyle2 = ExpandableStyle.COLLAPSED;
        ExpandableStyle[] expandableStyleArrValues = ExpandableStyle.values();
        int length = expandableStyleArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                expandableStyle = null;
                break;
            }
            expandableStyle = expandableStyleArrValues[i4];
            if (!(!StringsKt.equals(expandableStyle.name(), str, true))) {
                break;
            }
            int i5 = FlutterError + 73;
            IsEnabledMessage = i5 % 128;
            i4 = i5 % 2 == 0 ? i4 + 9 : i4 + 1;
        }
        ExpandableStyle expandableStyle3 = expandableStyle;
        if (expandableStyle3 == null) {
            int i6 = FlutterError + 7;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            expandableStyle2 = expandableStyle3;
        }
        return expandableStyle2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orientation;
        String str2 = this.expandableStyle;
        StringBuilder sb = new StringBuilder("WidgetListStyle(orientation=");
        sb.append(str);
        sb.append(", expandableStyle=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int iHashCode2 = 0;
        if (i2 % 2 == 0) {
            str = this.orientation;
            iHashCode = 1;
            if (str != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        } else {
            str = this.orientation;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        }
        String str2 = this.expandableStyle;
        if (str2 != null) {
            int i3 = FlutterError + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                str2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode = str2.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getOrientation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.orientation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpandableStyle() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.expandableStyle;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof WidgetListStyle)) {
            int i4 = FlutterError + 119;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 55;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        WidgetListStyle widgetListStyle = (WidgetListStyle) other;
        if (!Intrinsics.areEqual(this.orientation, widgetListStyle.orientation)) {
            return false;
        }
        if (Intrinsics.areEqual(this.expandableStyle, widgetListStyle.expandableStyle)) {
            return true;
        }
        int i9 = IsEnabledMessage + 59;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final WidgetListStyle copy(@JsonProperty("orientation") String orientation, @JsonProperty("expandableStyle") String expandableStyle) {
        int i = 2 % 2;
        WidgetListStyle widgetListStyle = new WidgetListStyle(orientation, expandableStyle);
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return widgetListStyle;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.expandableStyle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.orientation;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return str;
    }

    public static /* synthetic */ WidgetListStyle copy$default(WidgetListStyle widgetListStyle, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = widgetListStyle.orientation;
        }
        if ((i & 2) != 0) {
            str2 = widgetListStyle.expandableStyle;
            int i5 = i3 + 57;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        return widgetListStyle.copy(str, str2);
    }

    public WidgetListStyle() {
        this(null, null, 3, null);
    }
}
