package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.CircleChartVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ItemCircleChartBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BasePortfolioCircleChartRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;", "clickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;)V", "Landroid/view/ViewGroup;", "parent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;ZI)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioCircleChartRenderer extends BasePortfolioCircleChartRenderer {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioCircleChartRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtils + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                int i4 = 77 / 0;
            }
            int i5 = i3 + 27;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            portfolioCircleChartListener = null;
        }
        this(context, dynamicComponent, portfolioCircleChartListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PortfolioCircleChartHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PortfolioCircleChartHolder portfolioCircleChartHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return portfolioCircleChartHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCircleChartRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener) {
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
        ItemCircleChartBinding itemCircleChartBindingIsEnabledMessageCompanion = ItemCircleChartBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCircleChartBindingIsEnabledMessageCompanion, "");
        PortfolioCircleChartHolder portfolioCircleChartHolder = new PortfolioCircleChartHolder(itemCircleChartBindingIsEnabledMessageCompanion);
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioCircleChartHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void bindView$lambda$0(PortfolioCircleChartRenderer portfolioCircleChartRenderer, CircleChartVO circleChartVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioCircleChartRenderer, "");
        Intrinsics.checkNotNullParameter(circleChartVO, "");
        PortfolioCircleChartListener clickListener$dynamic_ricoRelease = portfolioCircleChartRenderer.getClickListener$dynamic_ricoRelease();
        if (clickListener$dynamic_ricoRelease != null) {
            int i4 = IsEnabledMessage + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            clickListener$dynamic_ricoRelease.onPortfolioCircleChartClickListener(circleChartVO);
            if (i5 == 0) {
                int i6 = 26 / 0;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer
    public final void bindView(SimpleVO model, PortfolioCircleChartHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        super.bindView(model, holder, isHidden, position);
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) CircleChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CircleChartVO");
        }
        final CircleChartVO circleChartVO = (CircleChartVO) objConvertValue;
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.PortfolioCircleChartRenderer$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortfolioCircleChartRenderer portfolioCircleChartRenderer = this.f$0;
                if (i4 != 0) {
                    PortfolioCircleChartRenderer.m181$r8$lambda$YLhsB5uPj47mFmCBsGiwCJmB9E(portfolioCircleChartRenderer, circleChartVO, view);
                } else {
                    PortfolioCircleChartRenderer.m181$r8$lambda$YLhsB5uPj47mFmCBsGiwCJmB9E(portfolioCircleChartRenderer, circleChartVO, view);
                    int i5 = 88 / 0;
                }
            }
        });
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-PortfolioCircleChartHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m182x3bb1fe07(PortfolioCircleChartRenderer portfolioCircleChartRenderer, CircleChartVO circleChartVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(portfolioCircleChartRenderer, circleChartVO, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$YLhsB5uPj47mF-mCBsGiwCJmB9E, reason: not valid java name */
    public static /* synthetic */ void m181$r8$lambda$YLhsB5uPj47mFmCBsGiwCJmB9E(PortfolioCircleChartRenderer portfolioCircleChartRenderer, CircleChartVO circleChartVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m182x3bb1fe07(portfolioCircleChartRenderer, circleChartVO, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
