package br.com.xpinc.global.quickaccess.data.service.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "", "", "label", "", "Lbr/com/xpinc/global/quickaccess/data/service/model/ShortcutVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickAccessVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<ShortcutVO> items;
    private final String label;

    public QuickAccessVO(@JsonProperty("label") String str, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<ShortcutVO> list) {
        this.label = str;
        this.items = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuickAccessVO(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
            int i5 = ColorUtils + 101;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
        }
        this(str, list);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        List<ShortcutVO> list = this.items;
        StringBuilder sb = new StringBuilder("QuickAccessVO(label=");
        sb.append(str);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 60 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        List<ShortcutVO> list = this.items;
        if (list != null) {
            iHashCode2 = list.hashCode();
            int i7 = FlutterError + 31;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<ShortcutVO> getItems() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<ShortcutVO> list = this.items;
        int i4 = i3 + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickAccessVO)) {
            return false;
        }
        QuickAccessVO quickAccessVO = (QuickAccessVO) other;
        if (Intrinsics.areEqual(this.label, quickAccessVO.label)) {
            return Intrinsics.areEqual(this.items, quickAccessVO.items);
        }
        int i3 = FlutterError + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final QuickAccessVO copy(@JsonProperty("label") String label, @JsonProperty(FirebaseAnalytics.Param.ITEMS) List<ShortcutVO> items) {
        int i = 2 % 2;
        QuickAccessVO quickAccessVO = new QuickAccessVO(label, items);
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessVO;
    }

    public final List<ShortcutVO> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<ShortcutVO> list = this.items;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.label;
            int i4 = 9 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuickAccessVO copy$default(QuickAccessVO quickAccessVO, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 115;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = quickAccessVO.label;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 59;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                List<ShortcutVO> list2 = quickAccessVO.items;
                throw null;
            }
            list = quickAccessVO.items;
        }
        QuickAccessVO quickAccessVOCopy = quickAccessVO.copy(str, list);
        int i6 = FlutterError + 25;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 40 / 0;
        }
        return quickAccessVOCopy;
    }

    public QuickAccessVO() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
