package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ItemCircleChartBigBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartBigRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BasePortfolioCircleChartRenderer;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;", "clickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;)V", "Landroid/view/ViewGroup;", "parent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioCircleChartBigRenderer extends BasePortfolioCircleChartRenderer {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioCircleChartBigRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            portfolioCircleChartListener = null;
        }
        this(context, dynamicComponent, portfolioCircleChartListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.BasePortfolioCircleChartRenderer, br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PortfolioCircleChartHolder portfolioCircleChartHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return portfolioCircleChartHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCircleChartBigRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener) {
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
        ItemCircleChartBigBinding itemCircleChartBigBindingFlutterError = ItemCircleChartBigBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCircleChartBigBindingFlutterError, "");
        PortfolioCircleChartHolder portfolioCircleChartHolder = new PortfolioCircleChartHolder(itemCircleChartBigBindingFlutterError);
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return portfolioCircleChartHolder;
    }
}
