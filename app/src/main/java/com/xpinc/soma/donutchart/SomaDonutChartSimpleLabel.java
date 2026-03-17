package com.xpinc.soma.donutchart;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.donutchart.databinding.SomaDonutChartSimpleLabelBinding;
import com.xpinc.soma.donutchart.model.SomaDonutSegment;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u0013R*\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR*\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR*\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u000f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010'\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u000f\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010+\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R6\u00103\u001a\b\u0012\u0004\u0012\u000202012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u000202018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108"}, d2 = {"Lcom/xpinc/soma/donutchart/SomaDonutChartSimpleLabel;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "FlutterError", "Landroid/util/AttributeSet;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtils", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutChartSimpleLabelBinding;", "Lcom/xpinc/soma/donutchart/databinding/SomaDonutChartSimpleLabelBinding;", "", "value", "chartBaseLineWidth", CoreConstants.Wrapper.Type.FLUTTER, "getChartBaseLineWidth", "()F", "setChartBaseLineWidth", "(F)V", "chartLineWidth", "getChartLineWidth", "setChartLineWidth", "chartMargin", "getChartMargin", "setChartMargin", "chartBaseLineColor", "getChartBaseLineColor", "()I", "setChartBaseLineColor", "(I)V", "labelTextColor", "getLabelTextColor", "setLabelTextColor", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "", "Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "segments", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "setSegments", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDonutChartSimpleLabel extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaDonutChartSimpleLabelBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AttributeSet ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private int chartBaseLineColor;
    private float chartBaseLineWidth;
    private float chartLineWidth;
    private float chartMargin;
    private String label;
    private int labelTextColor;
    private List<SomaDonutSegment> segments;

    public /* synthetic */ SomaDonutChartSimpleLabel(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaDonutChartSimpleLabel(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = attributeSet;
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
        SomaDonutChartSimpleLabelBinding somaDonutChartSimpleLabelBindingIsEnabledMessageCompanion = SomaDonutChartSimpleLabelBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaDonutChartSimpleLabelBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = somaDonutChartSimpleLabelBindingIsEnabledMessageCompanion;
        this.label = "";
        this.segments = CollectionsKt.emptyList();
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallbackCallbackHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setChartBaseLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, this.chartBaseLineWidth));
        setChartLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi18, this.chartLineWidth));
        setChartMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi191, this.chartMargin));
        setChartBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, this.chartBaseLineColor));
        setLabelTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImpl, this.labelTextColor));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat1);
        setLabel(string == null ? this.label : string);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setChartBaseLineWidth(float f) {
        this.chartBaseLineWidth = f;
        this.IsEnabledMessageCompanion.FlutterError.setBaseLineWidth(f);
    }

    public final void setChartLineWidth(float f) {
        this.chartLineWidth = f;
        this.IsEnabledMessageCompanion.FlutterError.setLineWidth(f);
    }

    public final void setChartMargin(float f) {
        this.chartMargin = f;
        this.IsEnabledMessageCompanion.FlutterError.setChartMargin(f);
    }

    public final void setChartBaseLineColor(int i) {
        this.chartBaseLineColor = i;
        this.IsEnabledMessageCompanion.FlutterError.setBaseLineColor(i);
    }

    public final void setLabelTextColor(int i) {
        this.labelTextColor = i;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(i);
    }

    public final void setLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(str);
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayout, false, false, this.label, 3);
    }

    public final void setSegments(List<SomaDonutSegment> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.segments = list;
        this.IsEnabledMessageCompanion.FlutterError.setSegments(list);
    }

    public final List<SomaDonutSegment> getSegments() {
        return this.segments;
    }

    public final int getLabelTextColor() {
        return this.labelTextColor;
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getChartMargin() {
        return this.chartMargin;
    }

    public final float getChartLineWidth() {
        return this.chartLineWidth;
    }

    public final float getChartBaseLineWidth() {
        return this.chartBaseLineWidth;
    }

    public final int getChartBaseLineColor() {
        return this.chartBaseLineColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChartSimpleLabel(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChartSimpleLabel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChartSimpleLabel(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
