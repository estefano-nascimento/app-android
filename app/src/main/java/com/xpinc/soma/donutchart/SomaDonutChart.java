package com.xpinc.soma.donutchart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import br.com.xp.xpcharts.chart.donut.DonutBaseLineStyle;
import br.com.xp.xpcharts.chart.donut.DonutChartItem;
import br.com.xp.xpcharts.chart.donut.DonutLineCap;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.donutchart.databinding.ViewSomaDonutChartBinding;
import com.xpinc.soma.donutchart.model.SomaDonutSegment;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\n\u0018\u0000 W2\u00020\u0001:\u0001WB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R*\u0010+\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R*\u0010.\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R*\u00101\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u00103\"\u0004\b4\u00105R*\u00106\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0015\u001a\u0004\b7\u00103\"\u0004\b8\u00105R*\u0010:\u001a\u0002092\u0006\u0010\u001a\u001a\u0002098\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R*\u0010A\u001a\u00020@2\u0006\u0010\u001a\u001a\u00020@8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020H0G8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010IR\"\u0010J\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0015\u001a\u0004\bK\u00103\"\u0004\bL\u00105R6\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060M2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060M8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010\u001c\u001a\u0004\bU\u0010\u001e\"\u0004\bV\u0010 "}, d2 = {"Lcom/xpinc/soma/donutchart/SomaDonutChart;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "FlutterError", "(Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;)I", "", "IsEnabledMessage", "(Ljava/lang/String;)I", "ColorUtils", "I", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaDonutChartBinding;", "Lcom/xpinc/soma/donutchart/databinding/ViewSomaDonutChartBinding;", "ColorUtilsCompanion", "", "value", "segments", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "setSegments", "(Ljava/util/List;)V", "", "baseLineWidth", CoreConstants.Wrapper.Type.FLUTTER, "getBaseLineWidth", "()F", "setBaseLineWidth", "(F)V", "lineWidth", "getLineWidth", "setLineWidth", "axisOffset", "getAxisOffset", "setAxisOffset", "chartMargin", "getChartMargin", "setChartMargin", "baseLineColor", "getBaseLineColor", "()I", "setBaseLineColor", "(I)V", "chartBackgroundColor", "getChartBackgroundColor", "setChartBackgroundColor", "Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "baseLineStyle", "Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "getBaseLineStyle", "()Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;", "setBaseLineStyle", "(Lbr/com/xp/xpcharts/chart/donut/DonutBaseLineStyle;)V", "Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "lineCap", "Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "getLineCap", "()Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;", "setLineCap", "(Lbr/com/xp/xpcharts/chart/donut/DonutLineCap;)V", "Ljava/util/ArrayList;", "Lbr/com/xp/xpcharts/chart/donut/DonutChartItem;", "Ljava/util/ArrayList;", "fallbackLineColor", "getFallbackLineColor", "setFallbackLineColor", "", "colorPalette", "[Ljava/lang/Integer;", "getColorPalette", "()[Ljava/lang/Integer;", "setColorPalette", "([Ljava/lang/Integer;)V", "colorSequence", "getColorSequence", "setColorSequence", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDonutChart extends LinearLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewSomaDonutChartBinding ColorUtilsCompanion;
    private final ArrayList<DonutChartItem> IsEnabledMessageCompanion;
    private float axisOffset;
    private int baseLineColor;
    private DonutBaseLineStyle baseLineStyle;
    private float baseLineWidth;
    private int chartBackgroundColor;
    private float chartMargin;
    private Integer[] colorPalette;
    private List<Integer> colorSequence;
    private int fallbackLineColor;
    private DonutLineCap lineCap;
    private float lineWidth;
    private List<SomaDonutSegment> segments;

    public /* synthetic */ SomaDonutChart(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaDonutChart(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = i2;
        ViewSomaDonutChartBinding viewSomaDonutChartBindingColorUtils = ViewSomaDonutChartBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaDonutChartBindingColorUtils, "");
        this.ColorUtilsCompanion = viewSomaDonutChartBindingColorUtils;
        this.segments = CollectionsKt.emptyList();
        this.baseLineWidth = ContextExtensionKt.IsEnabledMessage(context, R.dimen.ColorUtilsCompanion);
        this.lineWidth = ContextExtensionKt.IsEnabledMessage(context, R.dimen.ColorUtilsCompanion);
        this.axisOffset = 90.0f;
        this.baseLineStyle = DonutBaseLineStyle.IsEnabledMessage;
        this.lineCap = DonutLineCap.FlutterError;
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.colorPalette = new Integer[0];
        this.colorSequence = CollectionsKt.emptyList();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatTransportControlsApi23, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBaseLineColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi21, this.baseLineColor));
        this.fallbackLineColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatToken1, this.fallbackLineColor);
        setChartBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi181, this.chartBackgroundColor));
        setBaseLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplBase, this.baseLineWidth));
        setLineWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatToken, this.lineWidth));
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, 0);
        DonutBaseLineStyle.Companion companion = DonutBaseLineStyle.INSTANCE;
        setBaseLineStyle(DonutBaseLineStyle.Companion.IsEnabledMessageCompanion(i3));
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ParcelableVolumeInfo, 0);
        DonutLineCap.Companion companion2 = DonutLineCap.INSTANCE;
        setLineCap(DonutLineCap.Companion.ColorUtils(i4));
        setChartMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatResultReceiverWrapper1, this.chartMargin));
        setAxisOffset(typedArrayObtainStyledAttributes.getFloat(R.styleable.MediaSessionCompatMediaSessionImplApi19, this.axisOffset));
        setColorPalette(new Integer[]{Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi28)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatOnActiveChangeListener)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplBaseCommand)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatRegistrationCallbackHandler)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatRegistrationCallback)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatQueueItemApi21Impl)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatQueueItem)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatQueueItem1)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatResultReceiverWrapper)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi22)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplApi29)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplBaseMessageHandler)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplBaseMediaSessionStub)), Integer.valueOf(AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.MediaSessionCompatMediaSessionImplBase1))});
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setSegments(List<SomaDonutSegment> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.segments = list;
        IsEnabledMessageCompanion();
    }

    public final void setBaseLineWidth(float f) {
        this.baseLineWidth = f;
        this.ColorUtilsCompanion.IsEnabledMessage.setBaseLineWidth(f);
    }

    public final void setLineWidth(float f) {
        this.lineWidth = f;
        this.ColorUtilsCompanion.IsEnabledMessage.setLineWidth(f);
    }

    public final void setAxisOffset(float f) {
        this.axisOffset = f;
        this.ColorUtilsCompanion.IsEnabledMessage.setAxisOffset(f);
    }

    public final void setChartMargin(float f) {
        this.chartMargin = f;
        this.ColorUtilsCompanion.IsEnabledMessage.setPadding(f);
    }

    public final void setBaseLineColor(int i) {
        this.baseLineColor = i;
        this.ColorUtilsCompanion.IsEnabledMessage.setBaseLineColor(i);
    }

    public final void setChartBackgroundColor(int i) {
        this.chartBackgroundColor = i;
        this.ColorUtilsCompanion.IsEnabledMessage.setChartBackgroundColor(i);
    }

    public final void setBaseLineStyle(DonutBaseLineStyle donutBaseLineStyle) {
        Intrinsics.checkNotNullParameter(donutBaseLineStyle, "");
        this.baseLineStyle = donutBaseLineStyle;
        this.ColorUtilsCompanion.IsEnabledMessage.setBaseLineStyle(this.baseLineStyle);
    }

    public final void setLineCap(DonutLineCap donutLineCap) {
        Intrinsics.checkNotNullParameter(donutLineCap, "");
        this.lineCap = donutLineCap;
        this.ColorUtilsCompanion.IsEnabledMessage.setLineCap(donutLineCap);
    }

    public final void setColorPalette(Integer[] numArr) {
        Intrinsics.checkNotNullParameter(numArr, "");
        this.colorPalette = numArr;
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        String color;
        String colorRef;
        this.IsEnabledMessageCompanion.clear();
        List<Integer> listColorUtilsCompanion = SomaDonutChartColorPaletteKt.ColorUtilsCompanion(this.segments.size(), this.colorPalette);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listColorUtilsCompanion, 10));
        int i = 0;
        int i2 = 0;
        for (Object obj : listColorUtilsCompanion) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            SomaDonutSegment somaDonutSegment = (SomaDonutSegment) CollectionsKt.getOrNull(this.segments, i2);
            if (somaDonutSegment != null && (((color = somaDonutSegment.getColor()) != null && !StringsKt.isBlank(color)) || (((colorRef = somaDonutSegment.getColorRef()) != null && !StringsKt.isBlank(colorRef)) || somaDonutSegment.getColorRes() != null))) {
                iIntValue = FlutterError(this.segments.get(i2));
            }
            arrayList.add(Integer.valueOf(iIntValue));
            i2++;
        }
        ArrayList arrayList2 = arrayList;
        this.colorSequence = arrayList2;
        for (Object obj2 : this.segments) {
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SomaDonutSegment somaDonutSegment2 = (SomaDonutSegment) obj2;
            Integer num = (Integer) CollectionsKt.getOrNull(arrayList2, i);
            this.IsEnabledMessageCompanion.add(new DonutChartItem(num != null ? num.intValue() : FlutterError(somaDonutSegment2), somaDonutSegment2.getStart(), somaDonutSegment2.getEnd()));
            i++;
        }
        this.ColorUtilsCompanion.IsEnabledMessage.setAdapter(this.IsEnabledMessageCompanion);
    }

    private final int FlutterError(SomaDonutSegment p0) {
        Integer colorRes = p0.getColorRes();
        if (colorRes == null) {
            String colorRef = p0.getColorRef();
            colorRes = colorRef != null ? Integer.valueOf(IsEnabledMessage(colorRef)) : null;
            if (colorRes == null) {
                String color = p0.getColor();
                Integer numValueOf = color != null ? Integer.valueOf(Color.parseColor(color)) : null;
                return numValueOf != null ? numValueOf.intValue() : this.fallbackLineColor;
            }
        }
        return colorRes.intValue();
    }

    private final int IsEnabledMessage(String p0) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        return ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context2, p0));
    }

    public final void setFallbackLineColor(int i) {
        this.fallbackLineColor = i;
    }

    public final void setColorSequence(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.colorSequence = list;
    }

    public final List<SomaDonutSegment> getSegments() {
        return this.segments;
    }

    public final float getLineWidth() {
        return this.lineWidth;
    }

    public final DonutLineCap getLineCap() {
        return this.lineCap;
    }

    public final int getFallbackLineColor() {
        return this.fallbackLineColor;
    }

    public final List<Integer> getColorSequence() {
        return this.colorSequence;
    }

    public final Integer[] getColorPalette() {
        return this.colorPalette;
    }

    public final float getChartMargin() {
        return this.chartMargin;
    }

    public final int getChartBackgroundColor() {
        return this.chartBackgroundColor;
    }

    public final float getBaseLineWidth() {
        return this.baseLineWidth;
    }

    public final DonutBaseLineStyle getBaseLineStyle() {
        return this.baseLineStyle;
    }

    public final int getBaseLineColor() {
        return this.baseLineColor;
    }

    public final float getAxisOffset() {
        return this.axisOffset;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChart(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaDonutChart(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
