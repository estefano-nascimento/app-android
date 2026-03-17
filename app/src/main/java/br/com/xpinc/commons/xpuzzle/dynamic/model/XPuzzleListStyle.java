package br.com.xpinc.commons.xpuzzle.dynamic.model;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "", "", "orientation", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrientation", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle$ListOrientation;", "getOrientationType", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle$ListOrientation;", "orientationType", "ListOrientation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPuzzleListStyle {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String orientation;

    public XPuzzleListStyle(@JsonProperty("orientation") String str) {
        this.orientation = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPuzzleListStyle(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 3;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                int i4 = 84 / 0;
            }
            int i5 = i3 + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleListStyle$ListOrientation;", "", "<init>", "(Ljava/lang/String;I)V", "VERTICAL", "HORIZONTAL"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ListOrientation extends Enum<ListOrientation> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ListOrientation[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final ListOrientation VERTICAL = new ListOrientation("VERTICAL", 0);
        public static final ListOrientation HORIZONTAL = new ListOrientation("HORIZONTAL", 1);

        private ListOrientation(String str, int i) {
            super(str, i);
        }

        static {
            ListOrientation[] listOrientationArr$values = $values();
            $VALUES = listOrientationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(listOrientationArr$values);
            int i = ColorUtils + 11;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        public static ListOrientation valueOf(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (ListOrientation) Enum.valueOf(ListOrientation.class, str);
            }
            throw null;
        }

        public static ListOrientation[] values() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ListOrientation[] listOrientationArr = (ListOrientation[]) $VALUES.clone();
            int i4 = FlutterError + 37;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return listOrientationArr;
        }

        public static EnumEntries<ListOrientation> getEntries() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            EnumEntries<ListOrientation> enumEntries = $ENTRIES;
            int i5 = i2 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return enumEntries;
        }

        private static final /* synthetic */ ListOrientation[] $values() {
            ListOrientation[] listOrientationArr;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 69;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                listOrientationArr = new ListOrientation[5];
                listOrientationArr[0] = VERTICAL;
                listOrientationArr[1] = HORIZONTAL;
            } else {
                listOrientationArr = new ListOrientation[]{VERTICAL, HORIZONTAL};
            }
            int i4 = i2 + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return listOrientationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final ListOrientation getOrientationType() {
        ListOrientation listOrientation;
        int i = 2 % 2;
        String str = this.orientation;
        ListOrientation listOrientation2 = ListOrientation.VERTICAL;
        ListOrientation[] listOrientationArrValues = ListOrientation.values();
        int length = listOrientationArrValues.length;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                listOrientation = null;
                break;
            }
            listOrientation = listOrientationArrValues[i4];
            if (StringsKt.equals(listOrientation.name(), str, true)) {
                break;
            }
            int i5 = FlutterError + 35;
            IsEnabledMessage = i5 % 128;
            i4 = i5 % 2 == 0 ? i4 + 72 : i4 + 1;
        }
        ListOrientation listOrientation3 = listOrientation;
        if (listOrientation3 != null) {
            listOrientation2 = listOrientation3;
        }
        return listOrientation2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orientation;
        StringBuilder sb = new StringBuilder("XPuzzleListStyle(orientation=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 101;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.orientation;
        if (str != null) {
            return str.hashCode();
        }
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    public final String getOrientation() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orientation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof XPuzzleListStyle))) {
            return Intrinsics.areEqual(this.orientation, ((XPuzzleListStyle) other).orientation);
        }
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final XPuzzleListStyle copy(@JsonProperty("orientation") String orientation) {
        int i = 2 % 2;
        XPuzzleListStyle xPuzzleListStyle = new XPuzzleListStyle(orientation);
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xPuzzleListStyle;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.orientation;
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return str;
    }

    public static /* synthetic */ XPuzzleListStyle copy$default(XPuzzleListStyle xPuzzleListStyle, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = xPuzzleListStyle.orientation;
            if (i6 == 0) {
                int i7 = 18 / 0;
            }
        }
        return xPuzzleListStyle.copy(str);
    }

    public XPuzzleListStyle() {
        this(null, 1, null);
    }
}
