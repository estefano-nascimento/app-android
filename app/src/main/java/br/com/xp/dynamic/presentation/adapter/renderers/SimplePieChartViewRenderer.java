package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimplePieChartItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartViewHolder;", "getMinHeight", "()I", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimplePieChartViewRenderer extends ViewRenderer<SimplePieChartViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Context context;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (SimplePieChartViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SimplePieChartViewHolder simplePieChartViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return simplePieChartViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplePieChartViewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final SimplePieChartViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicSimplePieChartBinding viewDynamicSimplePieChartBindingColorUtils = ViewDynamicSimplePieChartBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicSimplePieChartBindingColorUtils, "");
        SimplePieChartViewHolder simplePieChartViewHolder = new SimplePieChartViewHolder(viewDynamicSimplePieChartBindingColorUtils);
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return simplePieChartViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, SimplePieChartViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) SimplePieChartItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.SimplePieChartItemVO");
        }
        SimplePieChartItemVO simplePieChartItemVO = (SimplePieChartItemVO) objConvertValue;
        holder.getBinding().ColorUtilsCompanion.setPercent(simplePieChartItemVO.getBigChartValue());
        holder.getBinding().ColorUtilsCompanion.setPaintColor(simplePieChartItemVO.getBigChartColor());
        holder.getBinding().IsEnabledMessage.setPercent(simplePieChartItemVO.getSmallChartValue());
        holder.getBinding().IsEnabledMessage.setPaintColor(simplePieChartItemVO.getSmallChartColor());
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        holder.getBinding().IsEnabledMessage.animate().scaleX(1.0f).setDuration(400L).setInterpolator(decelerateInterpolator).start();
        holder.getBinding().IsEnabledMessage.animate().scaleY(1.0f).setDuration(400L).setInterpolator(decelerateInterpolator).start();
        holder.getBinding().ColorUtilsCompanion.animate().scaleX(1.0f).setDuration(400L).setInterpolator(decelerateInterpolator).start();
        holder.getBinding().ColorUtilsCompanion.animate().scaleY(1.0f).setDuration(400L).setInterpolator(decelerateInterpolator).start();
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final int getMinHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 154;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.context;
        if (i3 != 0) {
            int i4 = 11 / 0;
        }
        return context;
    }
}
