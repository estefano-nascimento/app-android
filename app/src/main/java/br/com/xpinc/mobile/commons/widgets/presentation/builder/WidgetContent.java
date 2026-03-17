package br.com.xpinc.mobile.commons.widgets.presentation.builder;

import br.com.xpinc.mobile.commons.widgets.domain.model.AnalyticsContextualModel;
import br.com.xpinc.mobile.commons.widgets.domain.model.WidgetVO;
import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\t\u001a\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;", "", "", "position", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "widget", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "boundaries", "", "parent", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;", "analyticsContext", "<init>", "(ILbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;)V", "component1", "()I", "component2", "()Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "component3", "()Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "component4", "()Ljava/lang/String;", "component5", "()Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;", "copy", "(ILbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;)Lbr/com/xpinc/mobile/commons/widgets/presentation/builder/WidgetContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getPosition", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetVO;", "getWidget", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "getBoundaries", "Ljava/lang/String;", "getParent", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/AnalyticsContextualModel;", "getAnalyticsContext"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WidgetContent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final AnalyticsContextualModel analyticsContext;
    private final WidgetBounds boundaries;
    private final String parent;
    private final int position;
    private final WidgetVO widget;

    public WidgetContent(@JsonProperty("position") int i, @JsonProperty("widget") WidgetVO widgetVO, @JsonProperty("boundaries") WidgetBounds widgetBounds, @JsonProperty("parent") String str, @JsonProperty("analyticsContext") AnalyticsContextualModel analyticsContextualModel) {
        Intrinsics.checkNotNullParameter(widgetVO, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.position = i;
        this.widget = widgetVO;
        this.boundaries = widgetBounds;
        this.parent = str;
        this.analyticsContext = analyticsContextualModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetContent(int i, WidgetVO widgetVO, WidgetBounds widgetBounds, String str, AnalyticsContextualModel analyticsContextualModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        WidgetBounds widgetBounds2;
        String str2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtilsCompanion + 19;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            i3 = -1;
        } else {
            i3 = i;
        }
        WidgetVO widgetVO2 = (i2 & 2) != 0 ? new WidgetVO(null, null, null, null, null, null, null, 127, null) : widgetVO;
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 117;
            int i6 = i5 % 128;
            ColorUtils = i6;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i7 = i6 + 117;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 / 4;
            } else {
                int i9 = 2 % 2;
            }
            widgetBounds2 = null;
        } else {
            widgetBounds2 = widgetBounds;
        }
        if ((i2 & 8) != 0) {
            int i10 = ColorUtils + 13;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            str2 = "";
        } else {
            str2 = str;
        }
        this(i3, widgetVO2, widgetBounds2, str2, (i2 & 16) == 0 ? analyticsContextualModel : null);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.position;
        WidgetVO widgetVO = this.widget;
        WidgetBounds widgetBounds = this.boundaries;
        String str = this.parent;
        AnalyticsContextualModel analyticsContextualModel = this.analyticsContext;
        StringBuilder sb = new StringBuilder("WidgetContent(position=");
        sb.append(i2);
        sb.append(", widget=");
        sb.append(widgetVO);
        sb.append(", boundaries=");
        sb.append(widgetBounds);
        sb.append(", parent=");
        sb.append(str);
        sb.append(", analyticsContext=");
        sb.append(analyticsContextualModel);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.position;
        int iHashCode2 = this.widget.hashCode();
        WidgetBounds widgetBounds = this.boundaries;
        if (widgetBounds == null) {
            int i5 = ColorUtils + 7;
            ColorUtilsCompanion = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = widgetBounds.hashCode();
        }
        int iHashCode3 = this.parent.hashCode();
        AnalyticsContextualModel analyticsContextualModel = this.analyticsContext;
        return (((((((i4 * 31) + iHashCode2) * 31) + iHashCode) * 31) + iHashCode3) * 31) + (analyticsContextualModel != null ? analyticsContextualModel.hashCode() : 0);
    }

    public final WidgetVO getWidget() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        WidgetVO widgetVO = this.widget;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return widgetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getPosition() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.position;
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getParent() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.parent;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final WidgetBounds getBoundaries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        WidgetBounds widgetBounds = this.boundaries;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return widgetBounds;
        }
        throw null;
    }

    public final AnalyticsContextualModel getAnalyticsContext() {
        AnalyticsContextualModel analyticsContextualModel;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            analyticsContextualModel = this.analyticsContext;
            int i4 = 41 / 0;
        } else {
            analyticsContextualModel = this.analyticsContext;
        }
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsContextualModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetContent)) {
            int i5 = i2 + 83;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        WidgetContent widgetContent = (WidgetContent) other;
        Object obj = null;
        if (this.position != widgetContent.position) {
            int i7 = i2 + 67;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i2 + 109;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.widget, widgetContent.widget)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.boundaries, widgetContent.boundaries)) {
            int i10 = ColorUtils + 103;
            ColorUtilsCompanion = i10 % 128;
            return i10 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.parent, widgetContent.parent) || !Intrinsics.areEqual(this.analyticsContext, widgetContent.analyticsContext)) {
            return false;
        }
        int i11 = ColorUtilsCompanion + 87;
        ColorUtils = i11 % 128;
        if (i11 % 2 != 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final WidgetContent copy(@JsonProperty("position") int position, @JsonProperty("widget") WidgetVO widget, @JsonProperty("boundaries") WidgetBounds boundaries, @JsonProperty("parent") String parent, @JsonProperty("analyticsContext") AnalyticsContextualModel analyticsContext) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(widget, "");
        Intrinsics.checkNotNullParameter(parent, "");
        WidgetContent widgetContent = new WidgetContent(position, widget, boundaries, parent, analyticsContext);
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return widgetContent;
    }

    public final AnalyticsContextualModel component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analyticsContext;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.parent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final WidgetBounds component3() {
        WidgetBounds widgetBounds;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            widgetBounds = this.boundaries;
            int i4 = 69 / 0;
        } else {
            widgetBounds = this.boundaries;
        }
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return widgetBounds;
    }

    public final WidgetVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        WidgetVO widgetVO = this.widget;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return widgetVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.position;
            int i5 = 83 / 0;
        } else {
            i = this.position;
        }
        int i6 = i4 + 5;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public static /* synthetic */ WidgetContent copy$default(WidgetContent widgetContent, int i, WidgetVO widgetVO, WidgetBounds widgetBounds, String str, AnalyticsContextualModel analyticsContextualModel, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = widgetContent.position;
        }
        int i4 = i;
        if ((i2 & 2) != 0) {
            int i5 = ColorUtils + 79;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            widgetVO = widgetContent.widget;
            if (i6 != 0) {
                int i7 = 23 / 0;
            }
        }
        WidgetVO widgetVO2 = widgetVO;
        if ((i2 & 4) != 0) {
            widgetBounds = widgetContent.boundaries;
        }
        WidgetBounds widgetBounds2 = widgetBounds;
        if ((i2 & 8) != 0) {
            str = widgetContent.parent;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            int i8 = ColorUtils + 17;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            analyticsContextualModel = widgetContent.analyticsContext;
        }
        WidgetContent widgetContentCopy = widgetContent.copy(i4, widgetVO2, widgetBounds2, str2, analyticsContextualModel);
        int i10 = ColorUtils + 53;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return widgetContentCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public WidgetContent() {
        this(0, null, null, null, null, 31, null);
    }
}
