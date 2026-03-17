package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBinding;
import br.com.xp.dynamic.domain.ChartEventsControl;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartDatabindingView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartDatabindingBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewWealthBarChartDatabindingBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewWealthBarChartDatabindingBinding;", "Lbr/com/xp/dynamic/domain/ChartEventsControl;", "scrubListener", "Lbr/com/xp/dynamic/domain/ChartEventsControl;", "getScrubListener", "()Lbr/com/xp/dynamic/domain/ChartEventsControl;", "setScrubListener", "(Lbr/com/xp/dynamic/domain/ChartEventsControl;)V", "", "selectedIndex", "Ljava/lang/Integer;", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;", "adapter", "Lbr/com/xp/dynamic/presentation/adapter/DynamicAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicWealthBarChartDatabindingView extends LinearLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private DynamicAdapter adapter;
    private final ViewWealthBarChartDatabindingBinding binding;
    private ChartEventsControl scrubListener;
    private Integer selectedIndex;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicWealthBarChartDatabindingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(ContextExtensionKt.ColorUtils(context), R.layout.MediaBrowserCompatMediaBrowserImplApi26, this, true);
        Intrinsics.checkNotNullExpressionValue(viewDataBindingInflate, "");
        ViewWealthBarChartDatabindingBinding viewWealthBarChartDatabindingBinding = (ViewWealthBarChartDatabindingBinding) viewDataBindingInflate;
        this.binding = viewWealthBarChartDatabindingBinding;
        DynamicAdapter dynamicAdapter = new DynamicAdapter();
        this.adapter = dynamicAdapter;
        dynamicAdapter.registerRenderer(new StatisticDetailRenderer(null, 1, 0 == true ? 1 : 0));
        DynamicAdapter dynamicAdapter2 = this.adapter;
        if (dynamicAdapter2 != null) {
            dynamicAdapter2.registerRenderer(new StackHeaderItemRenderer(DynamicComponent.HEADERITEM, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i = 2 % 2;
                    int i2 = ColorUtils + 125;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    Unit unit$r8$lambda$NPx2sEs1TRQXBEKtPg3QQvR372E = XPDynamicWealthBarChartDatabindingView.$r8$lambda$NPx2sEs1TRQXBEKtPg3QQvR372E(this.f$0);
                    int i4 = FlutterError + 45;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        return unit$r8$lambda$NPx2sEs1TRQXBEKtPg3QQvR372E;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }));
            int i = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        viewWealthBarChartDatabindingBinding.IsEnabledMessage.setScrubListener(new XPBarChart.OnScrubListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubListener
            public final void onScrubbed(Integer num) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 19;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicWealthBarChartDatabindingView.$r8$lambda$hno1eSKpU3c6vopP7rfP8OwFhLE(this.f$0, num);
                int i7 = ColorUtils + 29;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
            }
        });
        viewWealthBarChartDatabindingBinding.IsEnabledMessage.setScrubStartListener(new XPBarChart.OnScrubStartListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            public final void onScrubStart() {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicWealthBarChartDatabindingView.$r8$lambda$KCyClcGzBzojGrlC5kiLw8U8Ci0(this.f$0);
                int i7 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        viewWealthBarChartDatabindingBinding.IsEnabledMessage.setScrubEndListener(new XPBarChart.OnScrubEndListener() { // from class: br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // br.com.xp.components.chart.bar.XPBarChart.OnScrubEndListener
            public final void onScrubEnd() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicWealthBarChartDatabindingView.$r8$lambda$hSyPW4C7GZcgiFiW9bFOk5Pu4wo(this.f$0);
                int i7 = ColorUtils + 3;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 26 / 0;
                }
            }
        });
        viewWealthBarChartDatabindingBinding.ColorUtilsCompanion(this.adapter);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit _init_$lambda$0(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartDatabindingView, "");
        ChartEventsControl chartEventsControl = xPDynamicWealthBarChartDatabindingView.scrubListener;
        if (chartEventsControl != null) {
            chartEventsControl.onScrubEnd();
        }
        xPDynamicWealthBarChartDatabindingView.binding.IsEnabledMessage.IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void _init_$lambda$3(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView, Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartDatabindingView, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartDatabindingView, "");
        if (num != null) {
            ChartEventsControl chartEventsControl = xPDynamicWealthBarChartDatabindingView.scrubListener;
            if (chartEventsControl != null) {
                chartEventsControl.onScrubMove();
                int i3 = IsEnabledMessageCompanion + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            WealthBarChartVO wealthBarChartVOColorUtils = xPDynamicWealthBarChartDatabindingView.binding.ColorUtils();
            if (wealthBarChartVOColorUtils != null) {
                int i5 = IsEnabledMessageCompanion + 13;
                int i6 = i5 % 128;
                ColorUtilsCompanion = i6;
                int i7 = i5 % 2;
                DynamicAdapter dynamicAdapter = xPDynamicWealthBarChartDatabindingView.adapter;
                if (dynamicAdapter != null) {
                    int i8 = i6 + 63;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    Dynamic.DefaultImpls.setViewObjectDiff$default(dynamicAdapter, wealthBarChartVOColorUtils.getChart().get(num.intValue()).getDetail(), false, 2, null);
                }
            }
            xPDynamicWealthBarChartDatabindingView.selectedIndex = num;
        }
    }

    private static final void _init_$lambda$4(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicWealthBarChartDatabindingView, "");
        ChartEventsControl chartEventsControl = xPDynamicWealthBarChartDatabindingView.scrubListener;
        if (chartEventsControl != null) {
            chartEventsControl.onScrubStart();
        }
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void _init_$lambda$6(br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            br.com.xp.dynamic.domain.ChartEventsControl r1 = r5.scrubListener
            if (r1 == 0) goto Lf
            r1.onScrubEnd()
        Lf:
            r1 = 0
            r5.selectedIndex = r1
            br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBinding r2 = r5.binding
            br.com.xp.dynamic.data.model.WealthBarChartVO r2 = r2.ColorUtils()
            if (r2 == 0) goto L39
            int r3 = br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView.IsEnabledMessageCompanion
            int r3 = r3 + 9
            int r4 = r3 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            r4 = 0
            br.com.xp.dynamic.presentation.adapter.DynamicAdapter r5 = r5.adapter
            if (r3 == 0) goto L2e
            r3 = 12
            int r3 = r3 / r4
            if (r5 == 0) goto L39
            goto L30
        L2e:
            if (r5 == 0) goto L39
        L30:
            br.com.xp.dynamic.presentation.adapter.Dynamic r5 = (br.com.xp.dynamic.presentation.adapter.Dynamic) r5
            java.util.List r2 = r2.getDetail()
            br.com.xp.dynamic.presentation.adapter.Dynamic.DefaultImpls.setViewObjectDiff$default(r5, r2, r4, r0, r1)
        L39:
            int r5 = br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView.IsEnabledMessageCompanion
            int r5 = r5 + 47
            int r2 = r5 % 128
            br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView.ColorUtilsCompanion = r2
            int r5 = r5 % r0
            if (r5 != 0) goto L45
            return
        L45:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView._init_$lambda$6(br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView):void");
    }

    public final void setScrubListener(ChartEventsControl chartEventsControl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.scrubListener = chartEventsControl;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final ChartEventsControl getScrubListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ChartEventsControl chartEventsControl = this.scrubListener;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return chartEventsControl;
    }

    public final ViewWealthBarChartDatabindingBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ViewWealthBarChartDatabindingBinding viewWealthBarChartDatabindingBinding = this.binding;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return viewWealthBarChartDatabindingBinding;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$hno1eSKpU3c6vopP7rfP8OwFhLE(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        _init_$lambda$3(xPDynamicWealthBarChartDatabindingView, num);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$hSyPW4C7GZcgiFiW9bFOk5Pu4wo(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        _init_$lambda$6(xPDynamicWealthBarChartDatabindingView);
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$NPx2sEs1TRQXBEKtPg3QQvR372E(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return _init_$lambda$0(xPDynamicWealthBarChartDatabindingView);
        }
        _init_$lambda$0(xPDynamicWealthBarChartDatabindingView);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$KCyClcGzBzojGrlC5kiLw8U8Ci0(XPDynamicWealthBarChartDatabindingView xPDynamicWealthBarChartDatabindingView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        _init_$lambda$4(xPDynamicWealthBarChartDatabindingView);
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
    }
}
