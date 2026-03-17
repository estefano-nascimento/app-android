package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.xp.components.chart.bar.BarChartAdapter;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.data.model.BarChartItemVO;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.databinding.ViewWealthBarChartBinding;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import br.com.xp.dynamic.presentation.adapter.renderers.DoubleRightRenderer;
import br.com.xp.dynamic.presentation.adapter.renderers.StackDoubleItemRenderer;
import br.com.xp.shared.extensions.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "initChart", "()V", "Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "wealthBarChartVO", "setChartData", "(Lbr/com/xp/dynamic/data/model/WealthBarChartVO;)V", "", "selectedIndex", "Ljava/lang/Integer;", "", "isHidden", "Z", "data", "Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartBinding;", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "scrubListener", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "setScrubListener", "(Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;)V", "ChartActionListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicWealthBarChartView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private ViewWealthBarChartBinding binding;
    private WealthBarChartVO data;
    private boolean isHidden;
    private ChartActionListener scrubListener;
    private Integer selectedIndex;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "", "", "onScrubStart", "()V", "onScrubMove", "onScrubEnd"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ChartActionListener {
        void onScrubEnd();

        void onScrubMove();

        void onScrubStart();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicWealthBarChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.isHidden = true;
        ViewWealthBarChartBinding viewWealthBarChartBindingColorUtilsCompanion = ViewWealthBarChartBinding.ColorUtilsCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewWealthBarChartBindingColorUtilsCompanion;
        addView(viewWealthBarChartBindingColorUtilsCompanion.ColorUtilsCompanion);
    }

    private static final void initChart$lambda$7$lambda$2(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO, Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartView, "");
        Intrinsics.checkNotNullParameter(dynamicAdapter, "");
        Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
        if (num != null) {
            ChartActionListener chartActionListener = xPDynamicWealthBarChartView.scrubListener;
            if (chartActionListener != null) {
                int i4 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    chartActionListener.onScrubMove();
                    int i5 = 48 / 0;
                } else {
                    chartActionListener.onScrubMove();
                }
                int i6 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            dynamicAdapter.setViewObjectDiff(wealthBarChartVO.getChart().get(num.intValue()).getDetail(), xPDynamicWealthBarChartView.isHidden);
            xPDynamicWealthBarChartView.selectedIndex = num;
        }
    }

    private static final void initChart$lambda$7$lambda$3(XPDynamicWealthBarChartView xPDynamicWealthBarChartView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartView, "");
            ChartActionListener chartActionListener = xPDynamicWealthBarChartView.scrubListener;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartView, "");
        ChartActionListener chartActionListener2 = xPDynamicWealthBarChartView.scrubListener;
        if (chartActionListener2 != null) {
            chartActionListener2.onScrubStart();
            int i3 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1
      0x002d: PHI (r1v5 br.com.xp.dynamic.component.XPDynamicWealthBarChartView$ChartActionListener) = 
      (r1v4 br.com.xp.dynamic.component.XPDynamicWealthBarChartView$ChartActionListener)
      (r1v9 br.com.xp.dynamic.component.XPDynamicWealthBarChartView$ChartActionListener)
     binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void initChart$lambda$7$lambda$4(br.com.xp.dynamic.component.XPDynamicWealthBarChartView r3, br.com.xp.dynamic.presentation.adapter.DynamicAdapter r4, br.com.xp.dynamic.data.model.WealthBarChartVO r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicWealthBarChartView.ColorUtilsCompanion
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartView.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xp.dynamic.component.XPDynamicWealthBarChartView$ChartActionListener r1 = r3.scrubListener
            r2 = 0
            int r2 = r2 / r2
            if (r1 == 0) goto L39
            goto L2d
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            br.com.xp.dynamic.component.XPDynamicWealthBarChartView$ChartActionListener r1 = r3.scrubListener
            if (r1 == 0) goto L39
        L2d:
            r1.onScrubEnd()
            int r1 = br.com.xp.dynamic.component.XPDynamicWealthBarChartView.IsEnabledMessage
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartView.ColorUtilsCompanion = r2
            int r1 = r1 % r0
        L39:
            r0 = 0
            r3.selectedIndex = r0
            java.util.List r5 = r5.getDetail()
            boolean r3 = r3.isHidden
            r4.setViewObjectDiff(r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicWealthBarChartView.initChart$lambda$7$lambda$4(br.com.xp.dynamic.component.XPDynamicWealthBarChartView, br.com.xp.dynamic.presentation.adapter.DynamicAdapter, br.com.xp.dynamic.data.model.WealthBarChartVO):void");
    }

    private static final Unit initChart$lambda$7$lambda$5(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartView, "");
        Intrinsics.checkNotNullParameter(dynamicAdapter, "");
        Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
        ChartActionListener chartActionListener = xPDynamicWealthBarChartView.scrubListener;
        if (chartActionListener != null) {
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            chartActionListener.onScrubEnd();
        }
        Object obj = null;
        xPDynamicWealthBarChartView.selectedIndex = null;
        dynamicAdapter.setViewObjectDiff(wealthBarChartVO.getDetail(), xPDynamicWealthBarChartView.isHidden);
        xPDynamicWealthBarChartView.binding.FlutterError.IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i6 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit initChart$lambda$7$lambda$6(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartView, "");
        Intrinsics.checkNotNullParameter(dynamicAdapter, "");
        Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
        xPDynamicWealthBarChartView.isHidden = false;
        dynamicAdapter.clear();
        if (xPDynamicWealthBarChartView.selectedIndex != null) {
            List<BarChartItemVO> chart = wealthBarChartVO.getChart();
            Integer num = xPDynamicWealthBarChartView.selectedIndex;
            Intrinsics.checkNotNull(num);
            dynamicAdapter.setViewObject(chart.get(num.intValue()).getDetail(), xPDynamicWealthBarChartView.isHidden);
        } else {
            dynamicAdapter.setViewObject(wealthBarChartVO.getDetail(), xPDynamicWealthBarChartView.isHidden);
        }
        dynamicAdapter.notifyDataSetChanged();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void initChart() {
        int i = 2 % 2;
        final DynamicAdapter dynamicAdapter = new DynamicAdapter();
        final WealthBarChartVO wealthBarChartVO = this.data;
        if (wealthBarChartVO != null) {
            this.binding.FlutterError.setAdapter(new BarChartAdapter(XPDynamicWealthBarChartViewKt.access$toBarChartItem(wealthBarChartVO.getChart())));
            this.binding.FlutterError.setScrubListener(new XPBarChart.OnScrubListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartView$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubListener
                public final void onScrubbed(Integer num) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 41;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 != 0) {
                        XPDynamicWealthBarChartView.$r8$lambda$BbYbY8eVwjY0Ti3JM6xmEwJmMuM(this.f$0, dynamicAdapter, wealthBarChartVO, num);
                        throw null;
                    }
                    XPDynamicWealthBarChartView.$r8$lambda$BbYbY8eVwjY0Ti3JM6xmEwJmMuM(this.f$0, dynamicAdapter, wealthBarChartVO, num);
                    int i4 = IsEnabledMessageCompanion + 69;
                    FlutterError = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 41 / 0;
                    }
                }
            });
            this.binding.FlutterError.setScrubStartListener(new XPBarChart.OnScrubStartListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartView$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                public final void onScrubStart() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 47;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        XPDynamicWealthBarChartView.$r8$lambda$qz4prGd41aDIxQUR7M2B9nWMw1M(this.f$0);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    XPDynamicWealthBarChartView.$r8$lambda$qz4prGd41aDIxQUR7M2B9nWMw1M(this.f$0);
                    int i4 = IsEnabledMessage + 89;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 59 / 0;
                    }
                }
            });
            this.binding.FlutterError.setScrubEndListener(new XPBarChart.OnScrubEndListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartView$$ExternalSyntheticLambda2
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubEndListener
                public final void onScrubEnd() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 123;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    XPDynamicWealthBarChartView.$r8$lambda$SHvU1ZHAI3Yz2hSeYKaRBhQQrvU(this.f$0, dynamicAdapter, wealthBarChartVO);
                    int i5 = IsEnabledMessage + 91;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            dynamicAdapter.registerRenderer(new StackDoubleItemRenderer(context, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartView$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 15;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$eTeRazhTLNFrIspDe4kihY7dbOo = XPDynamicWealthBarChartView.$r8$lambda$eTeRazhTLNFrIspDe4kihY7dbOo(this.f$0, dynamicAdapter, wealthBarChartVO);
                    int i5 = IsEnabledMessageCompanion + 43;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$eTeRazhTLNFrIspDe4kihY7dbOo;
                }
            }));
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            dynamicAdapter.registerRenderer(new DoubleRightRenderer(context2, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartView$$ExternalSyntheticLambda4
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 9;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    XPDynamicWealthBarChartView xPDynamicWealthBarChartView = this.f$0;
                    if (i4 == 0) {
                        return XPDynamicWealthBarChartView.$r8$lambda$8z2qVTBdZv2ciJZM1WUR9w9BxJM(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
                    }
                    int i5 = 95 / 0;
                    return XPDynamicWealthBarChartView.$r8$lambda$8z2qVTBdZv2ciJZM1WUR9w9BxJM(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
                }
            }));
            this.binding.ColorUtilsCompanion.getLayoutTransition().enableTransitionType(4);
            this.binding.IsEnabledMessage.setLayoutManager(new LinearLayoutManager(getContext()));
            this.binding.IsEnabledMessage.setAdapter(dynamicAdapter);
            dynamicAdapter.setViewObject(wealthBarChartVO.getDetail(), this.isHidden);
            dynamicAdapter.notifyDataSetChanged();
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
    }

    public final void setChartData(WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
        this.data = wealthBarChartVO;
        initChart();
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScrubListener(ChartActionListener chartActionListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.scrubListener = chartActionListener;
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
    }

    public final ChartActionListener getScrubListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ChartActionListener chartActionListener = this.scrubListener;
        int i4 = i3 + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return chartActionListener;
    }

    public static /* synthetic */ void $r8$lambda$qz4prGd41aDIxQUR7M2B9nWMw1M(XPDynamicWealthBarChartView xPDynamicWealthBarChartView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        initChart$lambda$7$lambda$3(xPDynamicWealthBarChartView);
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$eTeRazhTLNFrIspDe4kihY7dbOo(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            initChart$lambda$7$lambda$5(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
            throw null;
        }
        Unit unitInitChart$lambda$7$lambda$5 = initChart$lambda$7$lambda$5(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
        int i3 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unitInitChart$lambda$7$lambda$5;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$SHvU1ZHAI3Yz2hSeYKaRBhQQrvU(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        initChart$lambda$7$lambda$4(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$BbYbY8eVwjY0Ti3JM6xmEwJmMuM(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        initChart$lambda$7$lambda$2(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO, num);
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$8z2qVTBdZv2ciJZM1WUR9w9BxJM(XPDynamicWealthBarChartView xPDynamicWealthBarChartView, DynamicAdapter dynamicAdapter, WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return initChart$lambda$7$lambda$6(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
        }
        initChart$lambda$7$lambda$6(xPDynamicWealthBarChartView, dynamicAdapter, wealthBarChartVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
