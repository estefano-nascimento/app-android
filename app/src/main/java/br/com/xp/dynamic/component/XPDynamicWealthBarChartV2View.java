package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.xp.components.chart.bar.BarChartAdapter;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.databinding.ViewWealthBarChartBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.Dynamic;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import br.com.xp.dynamic.presentation.adapter.renderers.StackHeaderItemRenderer;
import br.com.xp.dynamic.presentation.adapter.renderers.StatisticDetailRenderer;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001#B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\""}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "initChart", "()V", "Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "wealthBarChartVO", "setChartData", "(Lbr/com/xp/dynamic/data/model/WealthBarChartVO;)V", "", "selectedIndex", "Ljava/lang/Integer;", "data", "Lbr/com/xp/dynamic/data/model/WealthBarChartVO;", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartBinding;", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View$ChartActionListener;", "scrubListener", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View$ChartActionListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View$ChartActionListener;", "setScrubListener", "(Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View$ChartActionListener;)V", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "dynamicAdapter", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "getDynamicAdapter", "()Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "ChartActionListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicWealthBarChartV2View extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private ViewWealthBarChartBinding binding;
    private WealthBarChartVO data;
    private final DynamicAdapter dynamicAdapter;
    private ChartActionListener scrubListener;
    private Integer selectedIndex;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartV2View$ChartActionListener;", "", "", "onScrubStart", "()V", "onScrubMove", "onScrubEnd"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ChartActionListener {
        void onScrubEnd();

        void onScrubMove();

        void onScrubStart();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicWealthBarChartV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewWealthBarChartBinding viewWealthBarChartBindingColorUtilsCompanion = ViewWealthBarChartBinding.ColorUtilsCompanion(ContextExtensionKt.ColorUtils(context));
        this.binding = viewWealthBarChartBindingColorUtilsCompanion;
        addView(viewWealthBarChartBindingColorUtilsCompanion.ColorUtilsCompanion);
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        this.dynamicAdapter = dynamicAdapter;
        this.binding.ColorUtilsCompanion.getLayoutTransition().enableTransitionType(4);
        this.binding.IsEnabledMessage.setLayoutManager(new LinearLayoutManager(context));
        this.binding.IsEnabledMessage.setAdapter(dynamicAdapter);
        this.binding.FlutterError.setScrubListener(new XPBarChart.OnScrubListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubListener
            public final void onScrubbed(Integer num) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicWealthBarChartV2View.$r8$lambda$e1cZ9EKaVhVF2zLvjtdiuY7Uves(this.f$0, num);
                int i4 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 77 / 0;
                }
            }
        });
        this.binding.FlutterError.setScrubStartListener(new XPBarChart.OnScrubStartListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            public final void onScrubStart() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicWealthBarChartV2View.$r8$lambda$gNkUQOOwDrHnV7nqBDRnmK7azXo(this.f$0);
                if (i3 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.binding.FlutterError.setScrubEndListener(new XPBarChart.OnScrubEndListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubEndListener
            public final void onScrubEnd() {
                int i = 2 % 2;
                int i2 = ColorUtils + 59;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                XPDynamicWealthBarChartV2View.m162$r8$lambda$n9uyMeX29tKn3oj6sFLRrmFMuw(this.f$0);
                int i4 = ColorUtils + 7;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        dynamicAdapter.registerRenderer(new StackHeaderItemRenderer(DynamicComponent.HEADERITEM, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    XPDynamicWealthBarChartV2View.$r8$lambda$4v8d_Xsd7W0eQgzMctbMnwHaBQQ(this.f$0);
                    obj.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$4v8d_Xsd7W0eQgzMctbMnwHaBQQ = XPDynamicWealthBarChartV2View.$r8$lambda$4v8d_Xsd7W0eQgzMctbMnwHaBQQ(this.f$0);
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return unit$r8$lambda$4v8d_Xsd7W0eQgzMctbMnwHaBQQ;
                }
                throw null;
            }
        }));
        dynamicAdapter.registerRenderer(new StatisticDetailRenderer(new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Unit unitM163$r8$lambda$oDdK3aDU36oweBKy8ELsRoAfmo = XPDynamicWealthBarChartV2View.m163$r8$lambda$oDdK3aDU36oweBKy8ELsRoAfmo(this.f$0);
                int i4 = IsEnabledMessage + 69;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitM163$r8$lambda$oDdK3aDU36oweBKy8ELsRoAfmo;
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f A[PHI: r1 r7
      0x002f: PHI (r1v6 br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$ChartActionListener) = 
      (r1v5 br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$ChartActionListener)
      (r1v12 br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$ChartActionListener)
     binds: [B:10:0x002d, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r7v3 int) = (r7v2 int), (r7v7 int) binds: [B:10:0x002d, B:7:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void _init_$lambda$2(br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View r6, java.lang.Integer r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            if (r7 == 0) goto L6d
            int r1 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L25
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$ChartActionListener r1 = r6.scrubListener
            r4 = 85
            int r4 = r4 / r2
            if (r1 == 0) goto L45
            goto L2f
        L25:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View$ChartActionListener r1 = r6.scrubListener
            if (r1 == 0) goto L45
        L2f:
            int r4 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion
            int r4 = r4 + 29
            int r5 = r4 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L3e
            r1.onScrubMove()
            goto L45
        L3e:
            r1.onScrubMove()
            r3.hashCode()
            throw r3
        L45:
            br.com.xp.dynamic.data.model.WealthBarChartVO r1 = r6.data
            if (r1 == 0) goto L67
            int r4 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils
            int r4 = r4 + 69
            int r5 = r4 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r4 = r6.dynamicAdapter
            br.com.xp.dynamic.presentation.adapter.Dynamic r4 = (br.com.xp.dynamic.presentation.adapter.Dynamic) r4
            java.util.List r1 = r1.getChart()
            java.lang.Object r1 = r1.get(r7)
            br.com.xp.dynamic.data.model.BarChartItemVO r1 = (br.com.xp.dynamic.data.model.BarChartItemVO) r1
            java.util.List r1 = r1.getDetail()
            br.com.xp.dynamic.presentation.adapter.Dynamic.DefaultImpls.setViewObjectDiff$default(r4, r1, r2, r0, r3)
        L67:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.selectedIndex = r7
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View._init_$lambda$2(br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View, java.lang.Integer):void");
    }

    private static final void _init_$lambda$3(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartV2View, "");
            ChartActionListener chartActionListener = xPDynamicWealthBarChartV2View.scrubListener;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartV2View, "");
        ChartActionListener chartActionListener2 = xPDynamicWealthBarChartV2View.scrubListener;
        if (chartActionListener2 != null) {
            chartActionListener2.onScrubStart();
            int i3 = ColorUtils + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final void _init_$lambda$5(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartV2View, "");
        ChartActionListener chartActionListener = xPDynamicWealthBarChartV2View.scrubListener;
        Object obj = null;
        if (chartActionListener != null) {
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                chartActionListener.onScrubEnd();
                obj.hashCode();
                throw null;
            }
            chartActionListener.onScrubEnd();
        }
        xPDynamicWealthBarChartV2View.selectedIndex = null;
        WealthBarChartVO wealthBarChartVO = xPDynamicWealthBarChartV2View.data;
        if (wealthBarChartVO != null) {
            Dynamic.DefaultImpls.setViewObjectDiff$default(xPDynamicWealthBarChartV2View.dynamicAdapter, wealthBarChartVO.getDetail(), false, 2, null);
        }
        int i3 = ColorUtils + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit _init_$lambda$7(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartV2View, "");
            ChartActionListener chartActionListener = xPDynamicWealthBarChartV2View.scrubListener;
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartV2View, "");
        ChartActionListener chartActionListener2 = xPDynamicWealthBarChartV2View.scrubListener;
        if (chartActionListener2 != null) {
            chartActionListener2.onScrubEnd();
        }
        xPDynamicWealthBarChartV2View.selectedIndex = null;
        WealthBarChartVO wealthBarChartVO = xPDynamicWealthBarChartV2View.data;
        if (wealthBarChartVO != null) {
            Dynamic.DefaultImpls.setViewObjectDiff$default(xPDynamicWealthBarChartV2View.dynamicAdapter, wealthBarChartVO.getDetail(), false, 2, null);
            int i3 = ColorUtils + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        xPDynamicWealthBarChartV2View.binding.FlutterError.IsEnabledMessage();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1
      0x002d: PHI (r1v6 br.com.xp.dynamic.data.model.WealthBarChartVO) = (r1v5 br.com.xp.dynamic.data.model.WealthBarChartVO), (r1v18 br.com.xp.dynamic.data.model.WealthBarChartVO) binds: [B:8:0x002b, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit _init_$lambda$9(br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r1 = r6.dynamicAdapter
            r1.clear()
            br.com.xp.dynamic.data.model.WealthBarChartVO r1 = r6.data
            r2 = 24
            int r2 = r2 / r3
            if (r1 == 0) goto L95
            goto L2d
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r1 = r6.dynamicAdapter
            r1.clear()
            br.com.xp.dynamic.data.model.WealthBarChartVO r1 = r6.data
            if (r1 == 0) goto L95
        L2d:
            java.lang.Integer r2 = r6.selectedIndex
            r4 = 0
            if (r2 == 0) goto L7c
            int r2 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils
            int r2 = r2 + 41
            int r5 = r2 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L5d
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r2 = r6.dynamicAdapter
            br.com.xp.dynamic.presentation.adapter.Dynamic r2 = (br.com.xp.dynamic.presentation.adapter.Dynamic) r2
            java.util.List r1 = r1.getChart()
            java.lang.Integer r5 = r6.selectedIndex
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.intValue()
            java.lang.Object r1 = r1.get(r5)
            br.com.xp.dynamic.data.model.BarChartItemVO r1 = (br.com.xp.dynamic.data.model.BarChartItemVO) r1
            java.util.List r1 = r1.getDetail()
            r5 = 4
            br.com.xp.dynamic.presentation.adapter.Dynamic.DefaultImpls.setViewObject$default(r2, r1, r3, r5, r4)
            goto L87
        L5d:
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r2 = r6.dynamicAdapter
            br.com.xp.dynamic.presentation.adapter.Dynamic r2 = (br.com.xp.dynamic.presentation.adapter.Dynamic) r2
            java.util.List r1 = r1.getChart()
            java.lang.Integer r5 = r6.selectedIndex
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            int r5 = r5.intValue()
            java.lang.Object r1 = r1.get(r5)
            br.com.xp.dynamic.data.model.BarChartItemVO r1 = (br.com.xp.dynamic.data.model.BarChartItemVO) r1
            java.util.List r1 = r1.getDetail()
            br.com.xp.dynamic.presentation.adapter.Dynamic.DefaultImpls.setViewObject$default(r2, r1, r3, r0, r4)
            goto L87
        L7c:
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r2 = r6.dynamicAdapter
            br.com.xp.dynamic.presentation.adapter.Dynamic r2 = (br.com.xp.dynamic.presentation.adapter.Dynamic) r2
            java.util.List r1 = r1.getDetail()
            br.com.xp.dynamic.presentation.adapter.Dynamic.DefaultImpls.setViewObject$default(r2, r1, r3, r0, r4)
        L87:
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r6 = r6.dynamicAdapter
            r6.notifyDataSetChanged()
            int r6 = br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.ColorUtils
            int r6 = r6 + 81
            int r1 = r6 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
        L95:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View._init_$lambda$9(br.com.xp.dynamic.component.XPDynamicWealthBarChartV2View):kotlin.Unit");
    }

    private final void initChart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        WealthBarChartVO wealthBarChartVO = this.data;
        if (wealthBarChartVO != null) {
            this.binding.FlutterError.setAdapter(new BarChartAdapter(XPDynamicWealthBarChartV2ViewKt.access$toBarChartItem(wealthBarChartVO.getChart())));
            this.dynamicAdapter.clear();
            Dynamic.DefaultImpls.setViewObject$default(this.dynamicAdapter, wealthBarChartVO.getDetail(), false, 2, null);
            this.dynamicAdapter.notifyDataSetChanged();
            int i3 = ColorUtils + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setChartData(WealthBarChartVO wealthBarChartVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
            this.data = wealthBarChartVO;
            initChart();
            int i3 = 66 / 0;
        } else {
            Intrinsics.checkNotNullParameter(wealthBarChartVO, "");
            this.data = wealthBarChartVO;
            initChart();
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setScrubListener(ChartActionListener chartActionListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.scrubListener = chartActionListener;
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
    }

    public final ChartActionListener getScrubListener() {
        ChartActionListener chartActionListener;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            chartActionListener = this.scrubListener;
            int i4 = 13 / 0;
        } else {
            chartActionListener = this.scrubListener;
        }
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return chartActionListener;
    }

    public final DynamicAdapter getDynamicAdapter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        DynamicAdapter dynamicAdapter = this.dynamicAdapter;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return dynamicAdapter;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$oDdK3aDU36oweBKy8ELsRoAfm-o, reason: not valid java name */
    public static /* synthetic */ Unit m163$r8$lambda$oDdK3aDU36oweBKy8ELsRoAfmo(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return _init_$lambda$9(xPDynamicWealthBarChartV2View);
        }
        _init_$lambda$9(xPDynamicWealthBarChartV2View);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$n9uyMeX29-tKn3oj6sFLRrmFMuw, reason: not valid java name */
    public static /* synthetic */ void m162$r8$lambda$n9uyMeX29tKn3oj6sFLRrmFMuw(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        _init_$lambda$5(xPDynamicWealthBarChartV2View);
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$gNkUQOOwDrHnV7nqBDRnmK7azXo(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        _init_$lambda$3(xPDynamicWealthBarChartV2View);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$e1cZ9EKaVhVF2zLvjtdiuY7Uves(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        _init_$lambda$2(xPDynamicWealthBarChartV2View, num);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$4v8d_Xsd7W0eQgzMctbMnwHaBQQ(XPDynamicWealthBarChartV2View xPDynamicWealthBarChartV2View) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_init_$lambda$7 = _init_$lambda$7(xPDynamicWealthBarChartV2View);
        int i4 = ColorUtils + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit_init_$lambda$7;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
