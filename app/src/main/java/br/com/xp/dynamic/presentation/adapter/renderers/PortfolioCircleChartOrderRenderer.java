package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.data.model.CircleChartOrderVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ItemCircleChartOrderBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartOrderRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BasePortfolioCircleChartRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;", "clickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;)V", "Landroid/view/ViewGroup;", "parent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;ZI)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioCircleChartOrderRenderer extends BasePortfolioCircleChartRenderer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioCircleChartOrderRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 95;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            portfolioCircleChartListener = null;
        }
        this(context, dynamicComponent, portfolioCircleChartListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PortfolioCircleChartHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PortfolioCircleChartHolder portfolioCircleChartHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            return portfolioCircleChartHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCircleChartOrderRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener) {
        super(context, dynamicComponent, portfolioCircleChartListener);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final PortfolioCircleChartHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ItemCircleChartOrderBinding itemCircleChartOrderBindingColorUtils = ItemCircleChartOrderBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCircleChartOrderBindingColorUtils, "");
        PortfolioCircleChartHolder portfolioCircleChartHolder = new PortfolioCircleChartHolder(itemCircleChartOrderBindingColorUtils);
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioCircleChartHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void bindView$lambda$1(PortfolioCircleChartOrderRenderer portfolioCircleChartOrderRenderer, CircleChartOrderVO circleChartOrderVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioCircleChartOrderRenderer, "");
        Intrinsics.checkNotNullParameter(circleChartOrderVO, "");
        PortfolioCircleChartListener clickListener$dynamic_ricoRelease = portfolioCircleChartOrderRenderer.getClickListener$dynamic_ricoRelease();
        if (clickListener$dynamic_ricoRelease != null) {
            clickListener$dynamic_ricoRelease.onPortfolioCircleChartClickListener(circleChartOrderVO);
            int i4 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 5;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer
    public final void bindView(SimpleVO model, PortfolioCircleChartHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        super.bindView(model, holder, isHidden, position);
        ViewBinding binding = holder.getBinding();
        Intrinsics.checkNotNull(binding, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) CircleChartOrderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CircleChartOrderVO");
        }
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        final CircleChartOrderVO circleChartOrderVO = (CircleChartOrderVO) objConvertValue;
        if (i2 % 2 != 0) {
            circleChartOrderVO.getOrderValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String orderValue = circleChartOrderVO.getOrderValue();
        if (orderValue != null) {
            ((ItemCircleChartOrderBinding) holder.getBinding()).ToggleMessageCompanion.setText(orderValue);
        }
        ((ItemCircleChartOrderBinding) holder.getBinding()).IsEnabledMessage().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.PortfolioCircleChartOrderRenderer$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                PortfolioCircleChartOrderRenderer.m179$r8$lambda$4mBTlWMPnJP4vslgB65LNRR74(this.f$0, circleChartOrderVO, view);
                int i6 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 37 / 0;
                }
            }
        });
        int i3 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-PortfolioCircleChartHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m180x3bb1fe07(PortfolioCircleChartOrderRenderer portfolioCircleChartOrderRenderer, CircleChartOrderVO circleChartOrderVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                bindView$lambda$1(portfolioCircleChartOrderRenderer, circleChartOrderVO, view);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            bindView$lambda$1(portfolioCircleChartOrderRenderer, circleChartOrderVO, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$4mBTlWMPnJP4vslgB65-LNRR7-4, reason: not valid java name */
    public static /* synthetic */ void m179$r8$lambda$4mBTlWMPnJP4vslgB65LNRR74(PortfolioCircleChartOrderRenderer portfolioCircleChartOrderRenderer, CircleChartOrderVO circleChartOrderVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m180x3bb1fe07(portfolioCircleChartOrderRenderer, circleChartOrderVO, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
