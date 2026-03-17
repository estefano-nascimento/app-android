package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.chart.listener.OnScrubEndListener;
import br.com.xp.components.chart.listener.OnScrubStartListener;
import br.com.xp.components.chart.multipleline.MultipleLineChartAdapter;
import br.com.xp.dynamic.component.XPDynamicLineChartView;
import br.com.xp.dynamic.component.XPDynamicMultipleLineChartView;
import br.com.xp.dynamic.data.model.LegendVO;
import br.com.xp.dynamic.data.model.MultipleChartItemVO;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.WealthLineChartVO;
import br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding;
import br.com.xp.dynamic.mapper.DynamicMapperKt;
import br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 N2\u00020\u0001:\u0002ONB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u000fJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u000fJ#\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u000fR\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@\"\u0004\bA\u0010BR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010FR6\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150G2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150G8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010M"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "ev", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "populateDateAdapter", "()V", "initChart", "", "value", "moveHighLight", "(F)V", "", "first", "second", "setHigthLightText", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "wealthLineChartVO", "setChartData", "(Lbr/com/xp/dynamic/data/model/WealthLineChartVO;)V", "notifyDateFilterError", "updateLegend", "Landroid/widget/TextView;", Promotion.ACTION_VIEW, "presentSubtitleIfIsNotBlankNorNull", "(Landroid/widget/TextView;Ljava/lang/String;)V", "updateArrow", "resetHeadersValue", "", "lastIndex", "I", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "scrubListener", "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", "setScrubListener", "(Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;)V", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "indexerChangeListener", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "getIndexerChangeListener", "()Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "setIndexerChangeListener", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;)V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "textSelectedListener", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "getTextSelectedListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "setTextSelectedListener", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;)V", "isTouchEnabled", "Z", "()Z", "setTouchEnabled", "(Z)V", "Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "Lbr/com/xp/dynamic/databinding/ViewProfitabilityMultipleChartBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewProfitabilityMultipleChartBinding;", "", "queryString", "Ljava/util/List;", "getQueryString", "()Ljava/util/List;", "setQueryString", "(Ljava/util/List;)V", "Companion", "OnIndexerChangeListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicMultipleLineChartView extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private ViewProfitabilityMultipleChartBinding binding;
    private OnIndexerChangeListener indexerChangeListener;
    private boolean isTouchEnabled;
    private int lastIndex;
    private List<String> queryString;
    private XPDynamicLineChartView.ScrubListener scrubListener;
    private SelectableTextViewRenderer.TextSelectedListener textSelectedListener;
    private WealthLineChartVO wealthLineChartVO;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "", "", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "options", "", "onIndexerChange", "(Ljava/util/List;)V", "onItemChosen", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnIndexerChangeListener {
        void onIndexerChange(List<OptionFilterVO> options);

        void onItemChosen(OptionFilterVO options);
    }

    public static final /* synthetic */ ViewProfitabilityMultipleChartBinding access$getBinding$p(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ViewProfitabilityMultipleChartBinding viewProfitabilityMultipleChartBinding = xPDynamicMultipleLineChartView.binding;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return viewProfitabilityMultipleChartBinding;
    }

    public static final /* synthetic */ int access$getLastIndex$p(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = xPDynamicMultipleLineChartView.lastIndex;
        int i6 = i2 + 107;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ WealthLineChartVO access$getWealthLineChartVO$p(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        WealthLineChartVO wealthLineChartVO = xPDynamicMultipleLineChartView.wealthLineChartVO;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return wealthLineChartVO;
    }

    public static final /* synthetic */ void access$moveHighLight(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, float f) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        xPDynamicMultipleLineChartView.moveHighLight(f);
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$resetHeadersValue(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        xPDynamicMultipleLineChartView.resetHeadersValue();
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void access$setHigthLightText(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        xPDynamicMultipleLineChartView.setHigthLightText(str, str2);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void access$setLastIndex$p(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        xPDynamicMultipleLineChartView.lastIndex = i;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i3 + 29;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicMultipleLineChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.lastIndex = -1;
        this.isTouchEnabled = true;
        this.queryString = CollectionsKt.arrayListOf("profit", "percent");
        ViewProfitabilityMultipleChartBinding viewProfitabilityMultipleChartBindingFlutterError = ViewProfitabilityMultipleChartBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        this.binding = viewProfitabilityMultipleChartBindingFlutterError;
        addView(viewProfitabilityMultipleChartBindingFlutterError.ColorUtils);
        RecyclerView recyclerView = this.binding.ColorUtilsCompanion;
        SelectableSimpleAdapter selectableSimpleAdapter = new SelectableSimpleAdapter();
        selectableSimpleAdapter.setOnItemClick(new Function2() { // from class: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Unit unitLambda$2$lambda$1 = XPDynamicMultipleLineChartView.lambda$2$lambda$1(this.f$0, ((Integer) obj).intValue(), (OptionFilterVO) obj2);
                if (i3 != 0) {
                    int i4 = 66 / 0;
                }
                return unitLambda$2$lambda$1;
            }
        });
        recyclerView.setAdapter(selectableSimpleAdapter);
        this.binding.ColorUtilsCompanion.setLayoutManager(new FlexboxLayoutManager(context));
        RecyclerView.LayoutManager layoutManager = this.binding.ColorUtilsCompanion.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "");
        ((FlexboxLayoutManager) layoutManager).setFlexDirection(0);
        RecyclerView.LayoutManager layoutManager2 = this.binding.ColorUtilsCompanion.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "");
        ((FlexboxLayoutManager) layoutManager2).setJustifyContent(3);
        initChart();
    }

    public final void setQueryString(List<String> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.queryString = list;
        WealthLineChartVO wealthLineChartVO = this.wealthLineChartVO;
        if (wealthLineChartVO != null) {
            int i4 = IsEnabledMessage + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            setChartData(wealthLineChartVO);
        }
    }

    static final Unit lambda$2$lambda$1(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, int i, OptionFilterVO optionFilterVO) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 37;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDynamicMultipleLineChartView, "");
            Intrinsics.checkNotNullParameter(optionFilterVO, "");
            SelectableTextViewRenderer.TextSelectedListener textSelectedListener = xPDynamicMultipleLineChartView.textSelectedListener;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPDynamicMultipleLineChartView, "");
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        SelectableTextViewRenderer.TextSelectedListener textSelectedListener2 = xPDynamicMultipleLineChartView.textSelectedListener;
        if (textSelectedListener2 != null) {
            textSelectedListener2.onTextSelected(optionFilterVO);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!this.isTouchEnabled) {
            return false;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        int i3 = IsEnabledMessage + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return zOnInterceptTouchEvent;
    }

    private final void populateDateAdapter() {
        WealthLineChartVO wealthLineChartVO;
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            wealthLineChartVO = this.wealthLineChartVO;
            int i4 = 36 / 0;
            if (wealthLineChartVO == null) {
                return;
            }
        } else {
            wealthLineChartVO = this.wealthLineChartVO;
            if (wealthLineChartVO == null) {
                return;
            }
        }
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        List<OptionFilterVO> filters = wealthLineChartVO.getFilters();
        if (filters != null) {
            RecyclerView.Adapter adapter = this.binding.ColorUtilsCompanion.getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((SelectableSimpleAdapter) adapter).setItems(filters);
        }
    }

    /* JADX INFO: renamed from: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView$initChart$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$initChart$3;", "Lbr/com/xp/components/chart/listener/OnScrubStartListener;", "", "onScrubStart", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass3 implements OnScrubStartListener {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        AnonymousClass3() {
        }

        private static final Unit onScrubStart$lambda$0(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicMultipleLineChartView, "");
            XPDynamicMultipleLineChartView.access$getBinding$p(xPDynamicMultipleLineChartView).FlutterError.animate().alpha(1.0f).start();
            Unit unit = Unit.INSTANCE;
            int i4 = ColorUtilsCompanion + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        @Override // br.com.xp.components.chart.listener.OnScrubStartListener
        public final void onScrubStart() {
            int i = 2 % 2;
            final XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView = XPDynamicMultipleLineChartView.this;
            KotlinExtensionsKt.runWithDelay$default(this, 300L, null, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView$initChart$3$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 97;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView2 = xPDynamicMultipleLineChartView;
                    if (i4 == 0) {
                        return XPDynamicMultipleLineChartView.AnonymousClass3.$r8$lambda$Ybz1mB8BRMZeTqdwbWiDbru4RmU(xPDynamicMultipleLineChartView2);
                    }
                    XPDynamicMultipleLineChartView.AnonymousClass3.$r8$lambda$Ybz1mB8BRMZeTqdwbWiDbru4RmU(xPDynamicMultipleLineChartView2);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }, 2, null);
            XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView2 = XPDynamicMultipleLineChartView.this;
            XPDynamicMultipleLineChartView.access$moveHighLight(xPDynamicMultipleLineChartView2, XPDynamicMultipleLineChartView.access$getBinding$p(xPDynamicMultipleLineChartView2).IsEnabledMessage.ICustomTabsService());
            XPDynamicLineChartView.ScrubListener scrubListener = XPDynamicMultipleLineChartView.this.getScrubListener();
            if (scrubListener != null) {
                int i2 = ColorUtilsCompanion + 9;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                scrubListener.onScrubStart();
                int i4 = FlutterError + 11;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        public static /* synthetic */ Unit $r8$lambda$Ybz1mB8BRMZeTqdwbWiDbru4RmU(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitOnScrubStart$lambda$0 = onScrubStart$lambda$0(xPDynamicMultipleLineChartView);
            int i4 = ColorUtilsCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unitOnScrubStart$lambda$0;
        }
    }

    /* JADX INFO: renamed from: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView$initChart$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$initChart$4;", "Lbr/com/xp/components/chart/listener/OnScrubEndListener;", "", "onScrubEnd", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass4 implements OnScrubEndListener {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        AnonymousClass4() {
        }

        private static final Unit onScrubEnd$lambda$0(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicMultipleLineChartView, "");
            XPDynamicMultipleLineChartView.access$getBinding$p(xPDynamicMultipleLineChartView).FlutterError.animate().alpha(0.0f).start();
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        @Override // br.com.xp.components.chart.listener.OnScrubEndListener
        public final void onScrubEnd() {
            int i = 2 % 2;
            final XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView = XPDynamicMultipleLineChartView.this;
            KotlinExtensionsKt.runWithDelay$default(this, 300L, null, new Function0() { // from class: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView$initChart$4$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 21;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$X2Kd5C1B8zxflyAmPlq8lczHGG0 = XPDynamicMultipleLineChartView.AnonymousClass4.$r8$lambda$X2Kd5C1B8zxflyAmPlq8lczHGG0(xPDynamicMultipleLineChartView);
                    int i5 = ColorUtils + 53;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$X2Kd5C1B8zxflyAmPlq8lczHGG0;
                }
            }, 2, null);
            XPDynamicMultipleLineChartView.access$resetHeadersValue(XPDynamicMultipleLineChartView.this);
            XPDynamicLineChartView.ScrubListener scrubListener = XPDynamicMultipleLineChartView.this.getScrubListener();
            if (scrubListener != null) {
                int i2 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                scrubListener.onScrubEnd();
                if (i3 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        public static /* synthetic */ Unit $r8$lambda$X2Kd5C1B8zxflyAmPlq8lczHGG0(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return onScrubEnd$lambda$0(xPDynamicMultipleLineChartView);
            }
            onScrubEnd$lambda$0(xPDynamicMultipleLineChartView);
            throw null;
        }
    }

    private static final void initChart$lambda$5(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPDynamicMultipleLineChartView, "");
        WealthLineChartVO wealthLineChartVO = xPDynamicMultipleLineChartView.wealthLineChartVO;
        if (wealthLineChartVO != null && wealthLineChartVO.getIndexers().size() > 1) {
            int i2 = IsEnabledMessage + 89;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            OnIndexerChangeListener onIndexerChangeListener = xPDynamicMultipleLineChartView.indexerChangeListener;
            if (i4 == 0) {
                throw null;
            }
            if (onIndexerChangeListener != null) {
                int i5 = i3 + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                onIndexerChangeListener.onIndexerChange(wealthLineChartVO.getIndexers());
                int i7 = FlutterError + 43;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        int i9 = IsEnabledMessage + 77;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void initChart() {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.initChart():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004a A[PHI: r1
      0x004a: PHI (r1v9 float) = (r1v8 float), (r1v19 float) binds: [B:8:0x0048, B:5:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void moveHighLight(float r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.FlutterError
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2d
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r1 = r4.binding
            android.widget.TextView r1 = r1.FlutterError
            int r1 = r1.getWidth()
            int r1 = r1 % r0
            float r1 = (float) r1
            int r2 = r4.getWidth()
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r3 = r4.binding
            android.widget.TextView r3 = r3.FlutterError
            int r3 = r3.getWidth()
            int r3 = r3 % 5
            int r2 = r2 << r3
            float r2 = (float) r2
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 > 0) goto L75
            goto L4a
        L2d:
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r1 = r4.binding
            android.widget.TextView r1 = r1.FlutterError
            int r1 = r1.getWidth()
            int r1 = r1 / r0
            float r1 = (float) r1
            int r2 = r4.getWidth()
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r3 = r4.binding
            android.widget.TextView r3 = r3.FlutterError
            int r3 = r3.getWidth()
            int r3 = r3 / r0
            int r2 = r2 - r3
            float r2 = (float) r2
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 > 0) goto L75
        L4a:
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r2 = r4.binding
            android.widget.TextView r2 = r2.FlutterError
            int r2 = r2.getWidth()
            int r2 = r2 / r0
            float r2 = (float) r2
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 < 0) goto L75
            int r2 = br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.FlutterError
            int r2 = r2 + 71
            int r3 = r2 % 128
            br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.IsEnabledMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L6c
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r0 = r4.binding
            android.widget.TextView r0 = r0.FlutterError
            float r5 = r5 + r1
            r0.setX(r5)
            return
        L6c:
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r0 = r4.binding
            android.widget.TextView r0 = r0.FlutterError
            float r5 = r5 - r1
            r0.setX(r5)
            return
        L75:
            int r1 = r4.getWidth()
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r2 = r4.binding
            android.widget.TextView r2 = r2.FlutterError
            int r2 = r2.getWidth()
            int r2 = r2 / r0
            int r1 = r1 - r2
            float r0 = (float) r1
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto L9e
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r5 = r4.binding
            android.widget.TextView r5 = r5.FlutterError
            int r0 = r4.getWidth()
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r1 = r4.binding
            android.widget.TextView r1 = r1.FlutterError
            int r1 = r1.getWidth()
            int r0 = r0 - r1
            float r0 = (float) r0
            r5.setX(r0)
            return
        L9e:
            br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding r5 = r4.binding
            android.widget.TextView r5 = r5.FlutterError
            r0 = 0
            r5.setX(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.component.XPDynamicMultipleLineChartView.moveHighLight(float):void");
    }

    private final void setHigthLightText(String first, String second) {
        int i = 2 % 2;
        TextView textView = this.binding.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(first);
        sb.append(" → ");
        sb.append(second);
        textView.setText(sb.toString());
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setChartData(WealthLineChartVO wealthLineChartVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(wealthLineChartVO, "");
        this.wealthLineChartVO = wealthLineChartVO;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : this.queryString) {
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            List<MultipleChartItemVO> chart = wealthLineChartVO.getCharts().get(i2).getChart();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(chart, 10));
            Iterator<T> it = chart.iterator();
            while (it.hasNext()) {
                int i3 = IsEnabledMessage + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object objIsEnabledMessageCompanion = DynamicMapperKt.IsEnabledMessageCompanion((MultipleChartItemVO) it.next(), str);
                Intrinsics.checkNotNull(objIsEnabledMessageCompanion);
                arrayList2.add(Float.valueOf(((Number) objIsEnabledMessageCompanion).floatValue()));
            }
            arrayList.add(CollectionsKt.toFloatArray(arrayList2));
            i2++;
        }
        MultipleLineChartAdapter multipleAdapter = this.binding.IsEnabledMessage.getMultipleAdapter();
        Object obj2 = null;
        if (multipleAdapter != null) {
            int i5 = FlutterError + 45;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                multipleAdapter.IsEnabledMessage(arrayList);
                throw null;
            }
            multipleAdapter.IsEnabledMessage(arrayList);
        }
        resetHeadersValue();
        populateDateAdapter();
        updateArrow();
        updateLegend();
        int i6 = IsEnabledMessage + 19;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public final void notifyDateFilterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView.Adapter adapter = this.binding.ColorUtilsCompanion.getAdapter();
        Object obj = null;
        if (adapter != null) {
            int i4 = FlutterError + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            adapter.notifyDataSetChanged();
            if (i5 != 0) {
                throw null;
            }
        }
        int i6 = FlutterError + 77;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void updateLegend() {
        LegendVO legend;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WealthLineChartVO wealthLineChartVO = this.wealthLineChartVO;
        if (wealthLineChartVO == null || (legend = wealthLineChartVO.getLegend()) == null) {
            this.binding.WakelockPlusApiCompanion.setVisibility(8);
            this.binding.WakelockPlusApi.setVisibility(8);
            return;
        }
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            presentSubtitleIfIsNotBlankNorNull(this.binding.WakelockPlusApiCompanion, legend.getTitle());
            presentSubtitleIfIsNotBlankNorNull(this.binding.WakelockPlusApi, legend.getLegend());
        } else {
            presentSubtitleIfIsNotBlankNorNull(this.binding.WakelockPlusApiCompanion, legend.getTitle());
            presentSubtitleIfIsNotBlankNorNull(this.binding.WakelockPlusApi, legend.getLegend());
            int i5 = 20 / 0;
        }
    }

    private final void presentSubtitleIfIsNotBlankNorNull(TextView view, String value) {
        int i = 2 % 2;
        Unit unit = null;
        if (!KotlinExtensionsKt.ColorUtilsCompanion(value)) {
            int i2 = IsEnabledMessage + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            value = null;
        }
        if (value != null) {
            if (view != null) {
                view.setText(value);
            }
            if (view != null) {
                int i4 = IsEnabledMessage + 13;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{view}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                unit = Unit.INSTANCE;
                int i6 = FlutterError + 55;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            if (unit != null) {
                return;
            }
        }
        if (view != null) {
            int i8 = IsEnabledMessage + 17;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            ExtentionsKt.FlutterError(view);
            if (i9 != 0) {
                Unit unit2 = Unit.INSTANCE;
            } else {
                Unit unit3 = Unit.INSTANCE;
                int i10 = 27 / 0;
            }
        }
    }

    private final void updateArrow() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        WealthLineChartVO wealthLineChartVO = this.wealthLineChartVO;
        if (wealthLineChartVO != null) {
            Intrinsics.checkNotNull(wealthLineChartVO);
            if (wealthLineChartVO.getIndexers().size() > 1) {
                int i3 = FlutterError + 31;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    this.binding.ToggleMessageCompanion.showArrow();
                    return;
                } else {
                    this.binding.ToggleMessageCompanion.showArrow();
                    obj.hashCode();
                    throw null;
                }
            }
        }
        this.binding.ToggleMessageCompanion.removeArrow();
    }

    private final void resetHeadersValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WealthLineChartVO wealthLineChartVO = this.wealthLineChartVO;
        if (wealthLineChartVO != null) {
            int i4 = 0;
            for (Object obj : this.queryString) {
                if (i4 < 0) {
                    int i5 = FlutterError + 23;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                View childAt = this.binding.IsEnabledMessageCompanion.getChildAt(i4);
                if (childAt instanceof XPDynamicChartHeader) {
                    XPDynamicChartHeader xPDynamicChartHeader = (XPDynamicChartHeader) childAt;
                    xPDynamicChartHeader.setHeader(wealthLineChartVO.getCharts().get(i4).getTitle());
                    xPDynamicChartHeader.setValue(DynamicMapperKt.ColorUtilsCompanion(wealthLineChartVO.getCharts().get(i4), str));
                    xPDynamicChartHeader.setAdditionallyValue(wealthLineChartVO.getCharts().get(i4).getIndex());
                }
                i4++;
            }
            int i7 = 0;
            for (Object obj2 : wealthLineChartVO.getCharts()) {
                if (i7 < 0) {
                    int i8 = FlutterError + 19;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    CollectionsKt.throwIndexOverflow();
                }
                if (i7 > this.queryString.size() - 1) {
                    this.binding.IsEnabledMessageCompanion.getChildAt(i7).setVisibility(8);
                } else {
                    this.binding.IsEnabledMessageCompanion.getChildAt(i7).setVisibility(0);
                }
                i7++;
            }
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$Companion;", "", "<init>", "()V", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;", Promotion.ACTION_VIEW, "Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "onScrubbed", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;Lbr/com/xp/dynamic/component/XPDynamicLineChartView$ScrubListener;)V", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "onIndexerChangeListener", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;)V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "onTextSelectedListener", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;)V", "Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "wealthLineChartVO", "setChartData", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;Lbr/com/xp/dynamic/data/model/WealthLineChartVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @BindingAdapter({"onScrubbed"})
        @JvmStatic
        public final void onScrubbed(XPDynamicMultipleLineChartView view, XPDynamicLineChartView.ScrubListener listener) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(listener, "");
                view.setScrubListener(listener);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(listener, "");
            view.setScrubListener(listener);
            int i3 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }

        @BindingAdapter({"onIndexerChangeListener"})
        @JvmStatic
        public final void onIndexerChangeListener(XPDynamicMultipleLineChartView view, OnIndexerChangeListener listener) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(listener, "");
                view.setIndexerChangeListener(listener);
            } else {
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(listener, "");
                view.setIndexerChangeListener(listener);
                throw null;
            }
        }

        @BindingAdapter({"onTextSelectedListener"})
        @JvmStatic
        public final void onTextSelectedListener(XPDynamicMultipleLineChartView view, SelectableTextViewRenderer.TextSelectedListener listener) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(listener, "");
            view.setTextSelectedListener(listener);
            int i4 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @BindingAdapter({"setChartData"})
        @JvmStatic
        public final void setChartData(XPDynamicMultipleLineChartView view, WealthLineChartVO wealthLineChartVO) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(wealthLineChartVO, "");
            view.setChartData(wealthLineChartVO);
            int i4 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setTouchEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.isTouchEnabled = z;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
    }

    public final void setTextSelectedListener(SelectableTextViewRenderer.TextSelectedListener textSelectedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.textSelectedListener = textSelectedListener;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setScrubListener(XPDynamicLineChartView.ScrubListener scrubListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.scrubListener = scrubListener;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
    }

    public final void setIndexerChangeListener(OnIndexerChangeListener onIndexerChangeListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.indexerChangeListener = onIndexerChangeListener;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final boolean isTouchEnabled() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.isTouchEnabled;
            int i4 = 78 / 0;
        } else {
            z = this.isTouchEnabled;
        }
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final SelectableTextViewRenderer.TextSelectedListener getTextSelectedListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SelectableTextViewRenderer.TextSelectedListener textSelectedListener = this.textSelectedListener;
        int i5 = i2 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return textSelectedListener;
    }

    public final XPDynamicLineChartView.ScrubListener getScrubListener() {
        XPDynamicLineChartView.ScrubListener scrubListener;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            scrubListener = this.scrubListener;
            int i4 = 23 / 0;
        } else {
            scrubListener = this.scrubListener;
        }
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return scrubListener;
        }
        throw null;
    }

    public final List<String> getQueryString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.queryString;
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final OnIndexerChangeListener getIndexerChangeListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.indexerChangeListener;
        }
        throw null;
    }

    @BindingAdapter({"setChartData"})
    @JvmStatic
    public static final void setChartData(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, WealthLineChartVO wealthLineChartVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.setChartData(xPDynamicMultipleLineChartView, wealthLineChartVO);
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @BindingAdapter({"onTextSelectedListener"})
    @JvmStatic
    public static final void onTextSelectedListener(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, SelectableTextViewRenderer.TextSelectedListener textSelectedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        INSTANCE.onTextSelectedListener(xPDynamicMultipleLineChartView, textSelectedListener);
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
    }

    @BindingAdapter({"onScrubbed"})
    @JvmStatic
    public static final void onScrubbed(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, XPDynamicLineChartView.ScrubListener scrubListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.onScrubbed(xPDynamicMultipleLineChartView, scrubListener);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        INSTANCE.onScrubbed(xPDynamicMultipleLineChartView, scrubListener);
        int i3 = FlutterError + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @BindingAdapter({"onIndexerChangeListener"})
    @JvmStatic
    public static final void onIndexerChangeListener(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, OnIndexerChangeListener onIndexerChangeListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.onIndexerChangeListener(xPDynamicMultipleLineChartView, onIndexerChangeListener);
            int i3 = 72 / 0;
        } else {
            INSTANCE.onIndexerChangeListener(xPDynamicMultipleLineChartView, onIndexerChangeListener);
        }
        int i4 = IsEnabledMessage + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$initChart$--V, reason: not valid java name */
    private static /* synthetic */ void m154instrumented$0$initChart$V(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                initChart$lambda$5(xPDynamicMultipleLineChartView, view);
                Callback.onClick_exit();
            } else {
                initChart$lambda$5(xPDynamicMultipleLineChartView, view);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 43;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$bk4OzgppfVxMrGZoFvBqurFzr2k(XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m154instrumented$0$initChart$V(xPDynamicMultipleLineChartView, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
