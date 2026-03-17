package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.databinding.ViewPortfolioPreviewItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;", "clickListener", "<init>", "(Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponent", "()Lbr/com/xp/dynamic/domain/DynamicComponent;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;", "getClickListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PortfolioPreviewViewRenderer extends ViewRenderer<PortfolioPreviewViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final PortfolioPreviewListener clickListener;
    private final DynamicComponent dynamicComponent;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioPreviewViewRenderer(DynamicComponent dynamicComponent, PortfolioPreviewListener portfolioPreviewListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            portfolioPreviewListener = null;
        }
        this(dynamicComponent, portfolioPreviewListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PortfolioPreviewViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PortfolioPreviewViewHolder portfolioPreviewViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return portfolioPreviewViewHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewViewRenderer(DynamicComponent dynamicComponent, PortfolioPreviewListener portfolioPreviewListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.dynamicComponent = dynamicComponent;
        this.clickListener = portfolioPreviewListener;
    }

    private static final void bindView$lambda$0(PortfolioPreviewViewRenderer portfolioPreviewViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioPreviewViewRenderer, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        PortfolioPreviewListener portfolioPreviewListener = portfolioPreviewViewRenderer.clickListener;
        if (portfolioPreviewListener != null) {
            Intrinsics.checkNotNull(view);
            portfolioPreviewListener.onPortfolioPreviewClickListener(simpleVO, 0, view);
            int i4 = FlutterError + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public PortfolioPreviewViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewPortfolioPreviewItemBinding viewPortfolioPreviewItemBindingColorUtils = ViewPortfolioPreviewItemBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewPortfolioPreviewItemBindingColorUtils, "");
        PortfolioPreviewViewHolder portfolioPreviewViewHolder = new PortfolioPreviewViewHolder(viewPortfolioPreviewItemBindingColorUtils);
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioPreviewViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void bindView(final SimpleVO model, PortfolioPreviewViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthPreviewVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthPreviewVO");
        }
        WealthPreviewVO wealthPreviewVO = (WealthPreviewVO) objConvertValue;
        holder.getBinding().ColorUtilsCompanion.setText(wealthPreviewVO.getTitle());
        holder.getBinding().ColorUtils().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.PortfolioPreviewViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioPreviewViewRenderer portfolioPreviewViewRenderer = this.f$0;
                if (i4 == 0) {
                    PortfolioPreviewViewRenderer.$r8$lambda$a8buCBijJrUGXsBOBpLx5amqHJk(portfolioPreviewViewRenderer, model, view);
                } else {
                    PortfolioPreviewViewRenderer.$r8$lambda$a8buCBijJrUGXsBOBpLx5amqHJk(portfolioPreviewViewRenderer, model, view);
                    int i5 = 26 / 0;
                }
            }
        });
        if (wealthPreviewVO.getFilters() != null && wealthPreviewVO.getFilters().size() > 1) {
            int i2 = IsEnabledMessageCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            holder.getBinding().ColorUtils.setVisibility(0);
            int i4 = IsEnabledMessageCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        TextView textView = holder.getBinding().IsEnabledMessage;
        ArrayList<OptionFilterVO> filters = wealthPreviewVO.getFilters();
        ArrayList arrayList = new ArrayList();
        if (filters != null) {
            int i6 = FlutterError + 23;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Iterator<T> it = filters.iterator();
            while (it.hasNext()) {
                arrayList.add(new ObjectMapper().convertValue(it.next(), OptionFilterVO.class));
            }
        }
        textView.setText(((OptionFilterVO) arrayList.get(0)).getTitle());
        PortfolioPreviewViewRenderer portfolioPreviewViewRenderer = this;
        if (isHidden) {
            portfolioPreviewViewRenderer.hide();
        } else {
            portfolioPreviewViewRenderer.show();
        }
    }

    public final DynamicComponent getDynamicComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DynamicComponent dynamicComponent = this.dynamicComponent;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return dynamicComponent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final PortfolioPreviewListener getClickListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PortfolioPreviewListener portfolioPreviewListener = this.clickListener;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return portfolioPreviewListener;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-PortfolioPreviewViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m183x3e245308(PortfolioPreviewViewRenderer portfolioPreviewViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(portfolioPreviewViewRenderer, simpleVO, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$a8buCBijJrUGXsBOBpLx5amqHJk(PortfolioPreviewViewRenderer portfolioPreviewViewRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m183x3e245308(portfolioPreviewViewRenderer, simpleVO, view);
        int i4 = FlutterError + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
