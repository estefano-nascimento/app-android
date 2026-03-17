package br.com.xp.dynamic.component;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xp.components.chart.adapter.SimpleChartAdapter;
import br.com.xp.components.chart.line.LineChartAdapter;
import br.com.xp.components.chart.line.LineChartView;
import br.com.xp.components.chart.listener.OnScrubEndListener;
import br.com.xp.components.chart.listener.OnScrubListener;
import br.com.xp.components.chart.listener.OnScrubStartListener;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ChartItem;
import br.com.xp.dynamic.data.model.LineChartVO;
import br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.robinhood.ticker.TickerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u0001:\u0002EFB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\fJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\n¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\n¢\u0006\u0004\b(\u0010\u001fJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\u001fJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u001fJ\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010\u001fJ\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\u001fJ\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\u001fJ\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010\u001fJ\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\u001fJ\r\u00100\u001a\u00020\n¢\u0006\u0004\b0\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00101R\"\u0010%\u001a\u00020$8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b%\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010'R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u00109R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u00109R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u00101R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010=R$\u0010?\u001a\u0004\u0018\u00010>8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "chartLineColor", "", "setCharLineColor", "(I)V", "", "valueText", "setValueText", "(Ljava/lang/String;)V", "", "value", "(Ljava/lang/Float;)V", "setAdditionalDataValue", "headerText", "setHeaderText", "valueTextColor", "setValueTextColor", "headerTextColor", "setHeaderTextColor", "getChartY", "()F", "getChartX", "initChart", "()V", "setLineChartAnimator", "setLineChartHeight", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/data/model/LineChartVO;", "data", "setChartData", "(Lbr/com/xp/dynamic/data/model/LineChartVO;)V", "prepareToAnimate", "animateText", "configureDottedLinePaint", "hideLinearChart", "hideOnlyText", "hideOnlyChart", "showLinearChart", "showOnlyText", "setChartVisible", "I", "Lbr/com/xp/dynamic/data/model/LineChartVO;", "getData", "()Lbr/com/xp/dynamic/data/model/LineChartVO;", "setData", "", "emptyArray", "[F", "Ljava/lang/String;", "lastIndex", "Lbr/com/xp/dynamic/databinding/ProfitabilityChartViewBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ProfitabilityChartViewBinding;", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "scrubListener", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "setScrubListener", "(Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;)V", "Companion", "ScrubListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicLineChartView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final int LINE_CHART_ANIMATION_DURATION = 350;
    public static final int MINIMUM_HEIGTH = 113;
    private ProfitabilityChartViewBinding binding;
    private int chartLineColor;
    public LineChartVO data;
    private float[] emptyArray;
    private String headerText;
    private int lastIndex;
    private ScrubListener scrubListener;
    private String valueText;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "", "", "onScrubStart", "()V", "onScrubEnd", "onScrubMove"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ScrubListener {
        void onScrubEnd();

        void onScrubMove();

        void onScrubStart();
    }

    public static final /* synthetic */ ProfitabilityChartViewBinding access$getBinding$p(XPDynamicLineChartView xPDynamicLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ProfitabilityChartViewBinding profitabilityChartViewBinding = xPDynamicLineChartView.binding;
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return profitabilityChartViewBinding;
    }

    public static final /* synthetic */ int access$getLastIndex$p(XPDynamicLineChartView xPDynamicLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = xPDynamicLineChartView.lastIndex;
        int i6 = i2 + 15;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static final /* synthetic */ void access$setLastIndex$p(XPDynamicLineChartView xPDynamicLineChartView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        Object obj = null;
        xPDynamicLineChartView.lastIndex = i;
        if (i5 != 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i3 + 83;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicLineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.chartLineColor = ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue();
        this.emptyArray = new float[]{-10.0f, -10.0f};
        this.lastIndex = -1;
        ProfitabilityChartViewBinding profitabilityChartViewBindingColorUtilsCompanion = ProfitabilityChartViewBinding.ColorUtilsCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = profitabilityChartViewBindingColorUtilsCompanion;
        addView(profitabilityChartViewBindingColorUtilsCompanion.IsEnabledMessage());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaBrowserCompatMediaBrowserImplBase, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.headerText = typedArrayObtainStyledAttributes.getString(R.styleable.AudioAttributesImplApi26Parcelizer);
        this.valueText = typedArrayObtainStyledAttributes.getString(R.styleable.IconCompatParcelizer);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.write, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.WakelockPlusApiCodec)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.AudioAttributesCompatParcelizer, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.FlutterError)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.INotificationSideChannel_Parcel, ((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        typedArrayObtainStyledAttributes.recycle();
        this.binding.WakelockPlusApi.setOutAnimation(context, R.anim.ColorUtils);
        this.binding.WakelockPlusApi.setInAnimation(context, R.anim.FlutterError);
        this.binding.ColorUtilsCompanion.setCharacterLists(TickerUtils.IsEnabledMessage());
        this.binding.ColorUtilsCompanion.setTypeface(Typeface.create("sans-serif-light", 0));
        setHeaderText(this.headerText);
        setValueText(this.valueText);
        setValueTextColor(color);
        setHeaderTextColor(color2);
        setCharLineColor(color3);
        initChart();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicLineChartView$Companion;", "", "<init>", "()V", "", "LINE_CHART_ANIMATION_DURATION", "I", "MINIMUM_HEIGTH"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final LineChartVO getData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        LineChartVO lineChartVO = this.data;
        Object obj = null;
        if (lineChartVO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 87;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return lineChartVO;
        }
        obj.hashCode();
        throw null;
    }

    private final void setCharLineColor(int chartLineColor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.chartLineColor = chartLineColor;
            invalidate();
            obj.hashCode();
            throw null;
        }
        this.chartLineColor = chartLineColor;
        invalidate();
        int i3 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setValueText(String valueText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (valueText != null) {
            this.binding.ColorUtilsCompanion.setText(valueText);
            int i4 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setValueText(Float value) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (value != null) {
            setValueText(KotlinExtensionsKt.ColorUtils(Float.valueOf(value.floatValue())));
        }
        int i3 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 66 / 0;
        }
    }

    public final void setAdditionalDataValue(String value) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        this.binding.IsEnabledMessage.setAdditionallyInformation(value);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setHeaderText(String headerText) {
        int i = 2 % 2;
        if (headerText != null) {
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.binding.IsEnabledMessageCompanion.setText(headerText);
            int i4 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 77 / 0;
        }
    }

    public final void setValueTextColor(int valueTextColor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.binding.ColorUtilsCompanion.setTextColor(valueTextColor);
            throw null;
        }
        this.binding.ColorUtilsCompanion.setTextColor(valueTextColor);
        int i3 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setHeaderTextColor(int headerTextColor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.binding.IsEnabledMessageCompanion.setTextColor(headerTextColor);
        int i4 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getChartY() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LineChartView lineChartView = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(lineChartView, "");
        float f = KotlinExtensionsKt.IsEnabledMessageCompanion((View) lineChartView).bottom;
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float getChartX() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        float width = this.binding.ColorUtils.getWidth() / Math.round(Resources.getSystem().getDisplayMetrics().density);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return width;
    }

    private final void initChart() {
        int i = 2 % 2;
        setLineChartAnimator();
        this.binding.ColorUtils.setAdapter(new LineChartAdapter());
        this.binding.ColorUtils.setLineWidth(getContext().getResources().getDimension(R.dimen.IsEnabledMessageCompanion));
        LineChartView lineChartView = this.binding.ColorUtils;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        lineChartView.setLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ToggleMessageCompanion)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        this.binding.ColorUtils.setScrubEnabled(true);
        this.binding.ColorUtils.setClipOnScrub(true);
        this.binding.ColorUtils.setScrubListener(new OnScrubListener() { // from class: br.com.xp.dynamic.component.XPDynamicLineChartView.initChart.1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xp.components.chart.listener.OnScrubListener
            public final void onScrubbed(int value) {
                int i2 = 2 % 2;
                if (value >= 0) {
                    int i3 = IsEnabledMessage + 5;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    XPDynamicLineChartView xPDynamicLineChartView = XPDynamicLineChartView.this;
                    xPDynamicLineChartView.setValueText(Float.valueOf(xPDynamicLineChartView.getData().getChart().get(value).getValue()));
                    XPDynamicLineChartView xPDynamicLineChartView2 = XPDynamicLineChartView.this;
                    xPDynamicLineChartView2.setHeaderText(xPDynamicLineChartView2.getData().getChart().get(value).getLabel());
                    XPDynamicLineChartView xPDynamicLineChartView3 = XPDynamicLineChartView.this;
                    xPDynamicLineChartView3.setAdditionalDataValue(xPDynamicLineChartView3.getData().getChart().get(value).getIndex());
                    ScrubListener scrubListener = XPDynamicLineChartView.this.getScrubListener();
                    if (scrubListener != null) {
                        scrubListener.onScrubMove();
                    }
                    if (value != XPDynamicLineChartView.access$getLastIndex$p(XPDynamicLineChartView.this)) {
                        int i5 = ColorUtils + 31;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        XPDynamicLineChartView.access$setLastIndex$p(XPDynamicLineChartView.this, value);
                        XPDynamicLineChartView.access$getBinding$p(XPDynamicLineChartView.this).ColorUtils.performHapticFeedback(1);
                        int i7 = ColorUtils + 67;
                        IsEnabledMessage = i7 % 128;
                        int i8 = i7 % 2;
                    }
                }
            }
        });
        this.binding.ColorUtils.setScrubStartListener(new OnScrubStartListener() { // from class: br.com.xp.dynamic.component.XPDynamicLineChartView.initChart.2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xp.components.chart.listener.OnScrubStartListener
            public final void onScrubStart() {
                int i2 = 2 % 2;
                ScrubListener scrubListener = XPDynamicLineChartView.this.getScrubListener();
                if (scrubListener != null) {
                    int i3 = IsEnabledMessage + 47;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    scrubListener.onScrubStart();
                    if (i4 != 0) {
                        throw null;
                    }
                    int i5 = IsEnabledMessage + 95;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        });
        this.binding.ColorUtils.setScrubEndListener(new OnScrubEndListener() { // from class: br.com.xp.dynamic.component.XPDynamicLineChartView.initChart.3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // br.com.xp.components.chart.listener.OnScrubEndListener
            public final void onScrubEnd() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                XPDynamicLineChartView xPDynamicLineChartView = XPDynamicLineChartView.this;
                xPDynamicLineChartView.setHeaderText(xPDynamicLineChartView.getData().getTitle());
                XPDynamicLineChartView xPDynamicLineChartView2 = XPDynamicLineChartView.this;
                xPDynamicLineChartView2.setValueText(Float.valueOf((float) xPDynamicLineChartView2.getData().getValue()));
                XPDynamicLineChartView xPDynamicLineChartView3 = XPDynamicLineChartView.this;
                xPDynamicLineChartView3.setAdditionalDataValue(xPDynamicLineChartView3.getData().getMonthlyIndex());
                ScrubListener scrubListener = XPDynamicLineChartView.this.getScrubListener();
                if (scrubListener != null) {
                    scrubListener.onScrubEnd();
                    int i5 = ColorUtilsCompanion + 19;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
        });
        this.binding.ColorUtils.setWillNotDraw(false);
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 52 / 0;
        }
    }

    public final void setLineChartAnimator() {
        int i = 2 % 2;
        MorphChartAnimator morphChartAnimator = new MorphChartAnimator();
        morphChartAnimator.setDuration(300L);
        this.binding.ColorUtils.setChartAnimator(morphChartAnimator);
        this.binding.ColorUtils.ICustomTabsService_Parcel();
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setLineChartHeight(int value) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.binding.ColorUtils.setHeight(value);
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = (int) (getResources().getDisplayMetrics().density * 113.0f);
        int i5 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final void setChartData(LineChartVO data) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        setData(data);
        this.valueText = KotlinExtensionsKt.ColorUtils(Float.valueOf((float) data.getValue()));
        setValueText(Float.valueOf((float) data.getValue()));
        setHeaderText(data.getTitle());
        setAdditionalDataValue(data.getMonthlyIndex());
        configureDottedLinePaint();
        SimpleChartAdapter adapter = this.binding.ColorUtils.getAdapter();
        LineChartAdapter lineChartAdapter = adapter instanceof LineChartAdapter ? (LineChartAdapter) adapter : null;
        if (lineChartAdapter != null) {
            List<ChartItem> chart = data.getChart();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chart, 10));
            Iterator<T> it = chart.iterator();
            while (it.hasNext()) {
                int i4 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
                    int i5 = 34 / 0;
                } else {
                    arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
                }
            }
            lineChartAdapter.ColorUtils(CollectionsKt.toFloatArray(arrayList));
        }
        hideOnlyChart();
    }

    public final void prepareToAnimate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.binding.ColorUtilsCompanion.setText(KotlinExtensionsKt.ColorUtils(Float.valueOf((float) (getData().getValue() * 0.8d))), false);
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void animateText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.binding.ColorUtilsCompanion.setText(KotlinExtensionsKt.ColorUtils(Float.valueOf((float) getData().getValue())));
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void configureDottedLinePaint() {
        int i = 2 % 2;
        List<ChartItem> chart = getData().getChart();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chart, 10));
        Iterator<T> it = chart.iterator();
        while (!(!it.hasNext())) {
            int i2 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
                int i3 = 0 / 0;
            } else {
                arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
            }
        }
        if (!XPDynamicLineChartViewKt.access$containsNegativeValue(CollectionsKt.toFloatArray(arrayList))) {
            LineChartView lineChartView = this.binding.ColorUtils;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            lineChartView.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            return;
        }
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            LineChartView lineChartView2 = this.binding.ColorUtils;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            lineChartView2.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            return;
        }
        LineChartView lineChartView3 = this.binding.ColorUtils;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        lineChartView3.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context3, Integer.valueOf(R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
        int i5 = 58 / 0;
    }

    public final void hideLinearChart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            hideOnlyText();
            hideOnlyChart();
            int i3 = 56 / 0;
        } else {
            hideOnlyText();
            hideOnlyChart();
        }
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void hideOnlyText() {
        ProfitabilityChartViewBinding profitabilityChartViewBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.binding.WakelockPlusApi.setDisplayedChild(0);
            profitabilityChartViewBinding = this.binding;
        } else {
            this.binding.WakelockPlusApi.setDisplayedChild(1);
            profitabilityChartViewBinding = this.binding;
        }
        profitabilityChartViewBinding.IsEnabledMessage.hide();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a4 A[PHI: r1
      0x00a4: PHI (r1v11 br.com.xp.components.chart.adapter.SimpleChartAdapter) = 
      (r1v8 br.com.xp.components.chart.adapter.SimpleChartAdapter)
      (r1v17 br.com.xp.components.chart.adapter.SimpleChartAdapter)
     binds: [B:8:0x00a0, B:5:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void hideOnlyChart() {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicLineChartView.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicLineChartView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L5c
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r13.binding
            br.com.xp.components.chart.line.LineChartView r1 = r1.ColorUtils
            android.content.Context r5 = r13.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            int r2 = br.com.xp.dynamic.R.color.ArtificialStackFrames
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r4] = r5
            r6[r3] = r2
            int r9 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r7 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r10 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r11 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            r8 = -583054264(0xffffffffdd3f4c48, float:-8.615295E17)
            r12 = 583054265(0x22c0b3b9, float:5.2231993E-18)
            java.lang.Object r2 = br.com.xp.shared.extensions.ContextExtensionKt.IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setBaseLineColor(r2)
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r13.binding
            br.com.xp.components.chart.line.LineChartView r1 = r1.ColorUtils
            br.com.xp.components.chart.adapter.SimpleChartAdapter r1 = r1.getAdapter()
            boolean r2 = r1 instanceof br.com.xp.components.chart.line.LineChartAdapter
            r5 = 35
            int r5 = r5 / r4
            if (r2 == r3) goto La4
            goto La2
        L5c:
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r13.binding
            br.com.xp.components.chart.line.LineChartView r1 = r1.ColorUtils
            android.content.Context r5 = r13.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            int r2 = br.com.xp.dynamic.R.color.ArtificialStackFrames
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r4] = r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6[r3] = r2
            int r9 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r7 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r10 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            int r11 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
            r8 = -583054264(0xffffffffdd3f4c48, float:-8.615295E17)
            r12 = 583054265(0x22c0b3b9, float:5.2231993E-18)
            java.lang.Object r2 = br.com.xp.shared.extensions.ContextExtensionKt.IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r1.setBaseLineColor(r2)
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r13.binding
            br.com.xp.components.chart.line.LineChartView r1 = r1.ColorUtils
            br.com.xp.components.chart.adapter.SimpleChartAdapter r1 = r1.getAdapter()
            boolean r2 = r1 instanceof br.com.xp.components.chart.line.LineChartAdapter
            if (r2 == r3) goto La4
        La2:
            r1 = 0
            goto Laf
        La4:
            br.com.xp.components.chart.line.LineChartAdapter r1 = (br.com.xp.components.chart.line.LineChartAdapter) r1
            int r2 = br.com.xp.dynamic.component.XPDynamicLineChartView.IsEnabledMessage
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xp.dynamic.component.XPDynamicLineChartView.ColorUtilsCompanion = r3
            int r2 = r2 % r0
        Laf:
            if (r1 == 0) goto Lbf
            int r2 = br.com.xp.dynamic.component.XPDynamicLineChartView.ColorUtilsCompanion
            int r2 = r2 + 57
            int r3 = r2 % 128
            br.com.xp.dynamic.component.XPDynamicLineChartView.IsEnabledMessage = r3
            int r2 = r2 % r0
            float[] r0 = r13.emptyArray
            r1.ColorUtilsCompanion(r0)
        Lbf:
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r0 = r13.binding
            br.com.xp.components.chart.line.LineChartView r0 = r0.ColorUtils
            r0.setScrubEnabled(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicLineChartView.hideOnlyChart():void");
    }

    public final void showLinearChart() {
        int i = 2 % 2;
        showOnlyText();
        List<ChartItem> chart = getData().getChart();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chart, 10));
        Iterator<T> it = chart.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                if (XPDynamicLineChartViewKt.access$containsNegativeValue(CollectionsKt.toFloatArray(arrayList))) {
                    LineChartView lineChartView = this.binding.ColorUtils;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    lineChartView.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                    int i2 = IsEnabledMessage + 29;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 4 % 4;
                    }
                } else {
                    LineChartView lineChartView2 = this.binding.ColorUtils;
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    lineChartView2.setBaseLineColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context2, Integer.valueOf(R.color.ArtificialStackFrames)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                }
                SimpleChartAdapter adapter = this.binding.ColorUtils.getAdapter();
                LineChartAdapter lineChartAdapter = adapter instanceof LineChartAdapter ? (LineChartAdapter) adapter : null;
                if (lineChartAdapter != null) {
                    List<ChartItem> chart2 = getData().getChart();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(chart2, 10));
                    Iterator<T> it2 = chart2.iterator();
                    while (it2.hasNext()) {
                        int i4 = ColorUtilsCompanion + 83;
                        IsEnabledMessage = i4 % 128;
                        if (i4 % 2 == 0) {
                            arrayList2.add(Float.valueOf(((ChartItem) it2.next()).getValue()));
                            obj.hashCode();
                            throw null;
                        }
                        arrayList2.add(Float.valueOf(((ChartItem) it2.next()).getValue()));
                    }
                    lineChartAdapter.IsEnabledMessage(CollectionsKt.toFloatArray(arrayList2));
                }
                this.binding.ColorUtils.setVisibility(0);
                this.binding.ColorUtils.setScrubEnabled(true);
                return;
            }
            int i5 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
                throw null;
            }
            arrayList.add(Float.valueOf(((ChartItem) it.next()).getValue()));
            int i6 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showOnlyText() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicLineChartView.IsEnabledMessage
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicLineChartView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r4.binding
            android.widget.ViewFlipper r1 = r1.WakelockPlusApi
            int r1 = r1.getDisplayedChild()
            r3 = 70
            int r3 = r3 / r2
            if (r1 == 0) goto L3b
            goto L27
        L1d:
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r4.binding
            android.widget.ViewFlipper r1 = r1.WakelockPlusApi
            int r1 = r1.getDisplayedChild()
            if (r1 == 0) goto L3b
        L27:
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r1 = r4.binding
            android.widget.ViewFlipper r1 = r1.WakelockPlusApi
            r1.setDisplayedChild(r2)
            int r1 = br.com.xp.dynamic.component.XPDynamicLineChartView.ColorUtilsCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicLineChartView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L3b
            int r0 = r0 % 4
        L3b:
            br.com.xp.dynamic.databinding.ProfitabilityChartViewBinding r0 = r4.binding
            br.com.xp.dynamic.component.XPAdditionallyInformationView r0 = r0.IsEnabledMessage
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicLineChartView.showOnlyText():void");
    }

    public final void setChartVisible() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.binding.ColorUtils.setVisibility(0);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScrubListener(ScrubListener scrubListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.scrubListener = scrubListener;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setData(LineChartVO lineChartVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(lineChartVO, "");
        this.data = lineChartVO;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        int i5 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final ScrubListener getScrubListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ScrubListener scrubListener = this.scrubListener;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return scrubListener;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 103;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
