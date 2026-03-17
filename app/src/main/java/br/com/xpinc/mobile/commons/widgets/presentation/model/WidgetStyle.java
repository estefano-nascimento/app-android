package br.com.xpinc.mobile.commons.widgets.presentation.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;", "", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;", "list", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "bounds", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "<init>", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;", "component2", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "component3", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetStyle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetListStyle;", "getList", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "getBounds", "Ljava/lang/String;", "getBackgroundColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetStyle {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String backgroundColor;
    private final WidgetBounds bounds;
    private final WidgetListStyle list;

    public WidgetStyle(@JsonProperty("list") WidgetListStyle widgetListStyle, @JsonProperty("bounds") WidgetBounds widgetBounds, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String str) {
        this.list = widgetListStyle;
        this.bounds = widgetBounds;
        this.backgroundColor = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetStyle(WidgetListStyle widgetListStyle, WidgetBounds widgetBounds, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            widgetListStyle = null;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            widgetBounds = null;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = null;
        }
        this(widgetListStyle, widgetBounds, str);
    }

    public final String toString() {
        int i = 2 % 2;
        WidgetListStyle widgetListStyle = this.list;
        WidgetBounds widgetBounds = this.bounds;
        String str = this.backgroundColor;
        StringBuilder sb = new StringBuilder("WidgetStyle(list=");
        sb.append(widgetListStyle);
        sb.append(", bounds=");
        sb.append(widgetBounds);
        sb.append(", backgroundColor=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        WidgetListStyle widgetListStyle = this.list;
        int iHashCode2 = 0;
        if (widgetListStyle == null) {
            int i2 = ColorUtilsCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = widgetListStyle.hashCode();
        }
        WidgetBounds widgetBounds = this.bounds;
        int iHashCode3 = widgetBounds == null ? 0 : widgetBounds.hashCode();
        String str = this.backgroundColor;
        if (str != null) {
            int i4 = FlutterError + 41;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str.hashCode();
                throw null;
            }
            iHashCode2 = str.hashCode();
        }
        return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
    }

    public final WidgetListStyle getList() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WidgetListStyle widgetListStyle = this.list;
        int i4 = i2 + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return widgetListStyle;
    }

    public final WidgetBounds getBounds() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WidgetBounds widgetBounds = this.bounds;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return widgetBounds;
    }

    public final String getBackgroundColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.backgroundColor;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetStyle)) {
            return false;
        }
        WidgetStyle widgetStyle = (WidgetStyle) other;
        if (Intrinsics.areEqual(this.list, widgetStyle.list)) {
            return !(Intrinsics.areEqual(this.bounds, widgetStyle.bounds) ^ true) && Intrinsics.areEqual(this.backgroundColor, widgetStyle.backgroundColor);
        }
        int i3 = ColorUtilsCompanion + 91;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 39;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final WidgetStyle copy(@JsonProperty("list") WidgetListStyle list, @JsonProperty("bounds") WidgetBounds bounds, @JsonProperty(TtmlNode.ATTR_TTS_BACKGROUND_COLOR) String backgroundColor) {
        int i = 2 % 2;
        WidgetStyle widgetStyle = new WidgetStyle(list, bounds, backgroundColor);
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return widgetStyle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.backgroundColor;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetBounds component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bounds;
        }
        throw null;
    }

    public final WidgetListStyle component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        WidgetListStyle widgetListStyle = this.list;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return widgetListStyle;
        }
        throw null;
    }

    public static /* synthetic */ WidgetStyle copy$default(WidgetStyle widgetStyle, WidgetListStyle widgetListStyle, WidgetBounds widgetBounds, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 49;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            widgetListStyle = widgetStyle.list;
        }
        if ((i & 2) != 0) {
            widgetBounds = widgetStyle.bounds;
            int i5 = i4 + 119;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 2;
            }
        }
        if ((i & 4) != 0) {
            int i7 = i4 + 103;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = widgetStyle.backgroundColor;
        }
        return widgetStyle.copy(widgetListStyle, widgetBounds, str);
    }

    public WidgetStyle() {
        this(null, null, null, 7, null);
    }
}
