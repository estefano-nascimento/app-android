package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xp.dynamic.component.XPDynamicLineChartView;
import br.com.xp.dynamic.component.XPDynamicMultipleLineChartView;
import br.com.xp.dynamic.component.XPMultipleLineChartDataBinding;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthLineChartVO;
import br.com.xp.dynamic.databinding.ViewDynamicMultipleLineChartDataBindingBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010(R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/MultipleLineChartDataBindingViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/MultipleLineChartDataBindingViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "textSelectedListener", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "indexerChangeListener", "Lkotlin/Function1;", "Lbr/com/xp/dynamic/data/model/WealthLineChartVO;", "", "onScrubInteration", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/MultipleLineChartDataBindingViewHolder;ZI)V", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;", Promotion.ACTION_VIEW, "", "", "queryStringList", "changeQueryStringIfNeeded", "(Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView;Ljava/util/List;)V", SearchIntents.EXTRA_QUERY, "onUpdateQueryString", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/MultipleLineChartDataBindingViewHolder;", "failedToApplyProfitabilityFilter", "()V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SelectableTextViewRenderer$TextSelectedListener;", "Lbr/com/xp/dynamic/component/XPDynamicMultipleLineChartView$OnIndexerChangeListener;", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/MultipleLineChartDataBindingViewHolder;", "queryString", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultipleLineChartDataBindingViewRenderer extends ViewRenderer<MultipleLineChartDataBindingViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private MultipleLineChartDataBindingViewHolder holder;
    private final XPDynamicMultipleLineChartView.OnIndexerChangeListener indexerChangeListener;
    private Function1<? super WealthLineChartVO, Unit> onScrubInteration;
    private List<String> queryString;
    private final SelectableTextViewRenderer.TextSelectedListener textSelectedListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultipleLineChartDataBindingViewRenderer(SelectableTextViewRenderer.TextSelectedListener textSelectedListener, XPDynamicMultipleLineChartView.OnIndexerChangeListener onIndexerChangeListener, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 1;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
            int i4 = 2 % 2;
            textSelectedListener = null;
        }
        onIndexerChangeListener = (i & 2) != 0 ? null : onIndexerChangeListener;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function1 = null;
        }
        this(textSelectedListener, onIndexerChangeListener, function1);
    }

    public static final /* synthetic */ Function1 access$getOnScrubInteration$p(MultipleLineChartDataBindingViewRenderer multipleLineChartDataBindingViewRenderer) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Function1<? super WealthLineChartVO, Unit> function1 = multipleLineChartDataBindingViewRenderer.onScrubInteration;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return function1;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (MultipleLineChartDataBindingViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MultipleLineChartDataBindingViewHolder multipleLineChartDataBindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return multipleLineChartDataBindingViewHolderCreateViewHolder;
    }

    public MultipleLineChartDataBindingViewRenderer(SelectableTextViewRenderer.TextSelectedListener textSelectedListener, XPDynamicMultipleLineChartView.OnIndexerChangeListener onIndexerChangeListener, Function1<? super WealthLineChartVO, Unit> function1) {
        super(DynamicComponent.WEALTHLINECHART.getType());
        this.textSelectedListener = textSelectedListener;
        this.indexerChangeListener = onIndexerChangeListener;
        this.onScrubInteration = function1;
        this.queryString = new ArrayList();
    }

    private final void changeQueryStringIfNeeded(XPDynamicMultipleLineChartView view, List<String> queryStringList) {
        int i = 2 % 2;
        if (this.queryString.isEmpty()) {
            int i2 = ColorUtils + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.queryString = queryStringList;
        }
        view.setQueryString(this.queryString);
        int i4 = ColorUtils + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void onUpdateQueryString(List<String> query) {
        XPMultipleLineChartDataBinding item;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(query, "");
        this.queryString = query;
        MultipleLineChartDataBindingViewHolder multipleLineChartDataBindingViewHolder = this.holder;
        if (multipleLineChartDataBindingViewHolder == null || (item = multipleLineChartDataBindingViewHolder.getItem()) == null) {
            return;
        }
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicMultipleLineChartDataBindingBinding binding = item.getBinding();
        if (i3 != 0) {
            int i4 = 19 / 0;
            if (binding == null) {
                return;
            }
        } else if (binding == null) {
            return;
        }
        int i5 = IsEnabledMessage + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView = binding.IsEnabledMessage;
        if (xPDynamicMultipleLineChartView != null) {
            xPDynamicMultipleLineChartView.setQueryString(query);
            int i7 = ColorUtils + 5;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final MultipleLineChartDataBindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        MultipleLineChartDataBindingViewHolder multipleLineChartDataBindingViewHolder = new MultipleLineChartDataBindingViewHolder(new XPMultipleLineChartDataBinding(context, null, 2, null));
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return multipleLineChartDataBindingViewHolder;
    }

    public final void failedToApplyProfitabilityFilter() {
        int i = 2 % 2;
        MultipleLineChartDataBindingViewHolder multipleLineChartDataBindingViewHolder = this.holder;
        if (multipleLineChartDataBindingViewHolder != null) {
            int i2 = IsEnabledMessage + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            XPMultipleLineChartDataBinding item = multipleLineChartDataBindingViewHolder.getItem();
            if (i3 == 0) {
                int i4 = 33 / 0;
                if (item == null) {
                    return;
                }
            } else if (item == null) {
                return;
            }
            ViewDynamicMultipleLineChartDataBindingBinding binding = item.getBinding();
            if (binding != null) {
                int i5 = ColorUtils + 37;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView = binding.IsEnabledMessage;
                if (i6 != 0) {
                    int i7 = 2 / 0;
                    if (xPDynamicMultipleLineChartView == null) {
                        return;
                    }
                } else if (xPDynamicMultipleLineChartView == null) {
                    return;
                }
                xPDynamicMultipleLineChartView.notifyDateFilterError();
            }
        }
    }

    public final void bindView(SimpleVO model, final MultipleLineChartDataBindingViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthLineChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthLineChartVO");
        }
        WealthLineChartVO wealthLineChartVO = (WealthLineChartVO) objConvertValue;
        XPDynamicMultipleLineChartView xPDynamicMultipleLineChartView = holder.getItem().getBinding().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(xPDynamicMultipleLineChartView, "");
        changeQueryStringIfNeeded(xPDynamicMultipleLineChartView, wealthLineChartVO.getQueryStringList());
        holder.getItem().getBinding().IsEnabledMessageCompanion(wealthLineChartVO);
        holder.getItem().getBinding().ColorUtilsCompanion(this.textSelectedListener);
        holder.getItem().getBinding().IsEnabledMessage(this.indexerChangeListener);
        ViewDynamicMultipleLineChartDataBindingBinding binding = holder.getItem().getBinding();
        Object context = holder.getItem().getContext();
        Intrinsics.checkNotNull(context, "");
        binding.setLifecycleOwner((LifecycleOwner) context);
        this.holder = holder;
        holder.getItem().getBinding().IsEnabledMessage.setScrubListener(new XPDynamicLineChartView.ScrubListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.MultipleLineChartDataBindingViewRenderer.bindView.1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xp.dynamic.component.XPDynamicLineChartView.ScrubListener
            public final void onScrubStart() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    MultipleLineChartDataBindingViewRenderer.access$getOnScrubInteration$p(MultipleLineChartDataBindingViewRenderer.this);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Function1 function1Access$getOnScrubInteration$p = MultipleLineChartDataBindingViewRenderer.access$getOnScrubInteration$p(MultipleLineChartDataBindingViewRenderer.this);
                if (function1Access$getOnScrubInteration$p != null) {
                    WealthLineChartVO wealthLineChartVOFlutterError = holder.getItem().getBinding().FlutterError();
                    Intrinsics.checkNotNull(wealthLineChartVOFlutterError, "");
                    function1Access$getOnScrubInteration$p.invoke(wealthLineChartVOFlutterError);
                    int i4 = FlutterError + 95;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                }
            }

            @Override // br.com.xp.dynamic.component.XPDynamicLineChartView.ScrubListener
            public final void onScrubMove() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // br.com.xp.dynamic.component.XPDynamicLineChartView.ScrubListener
            public final void onScrubEnd() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
    }

    public MultipleLineChartDataBindingViewRenderer() {
        this(null, null, null, 7, null);
    }
}
