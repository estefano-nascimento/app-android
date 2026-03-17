package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductDetailSectionHeaderView;
import br.com.xp.dynamic.data.model.ProductDetailSectionHeaderVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailSectionHeaderBinding;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailSectionHeaderViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailSectionHeaderViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "control", "<init>", "(Lbr/com/xp/dynamic/domain/ActionControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailSectionHeaderViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailSectionHeaderViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "getControl", "()Lbr/com/xp/dynamic/domain/ActionControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailSectionHeaderViewRenderer extends ViewRenderer<ProductDetailSectionHeaderViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ActionControl control;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailSectionHeaderViewRenderer(ActionControl actionControl) {
        super(DynamicComponent.PRODUCTDETAILSECTIONHEADER.getType());
        Intrinsics.checkNotNullParameter(actionControl, "");
        this.control = actionControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDetailSectionHeaderViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProductDetailSectionHeaderViewHolder productDetailSectionHeaderViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return productDetailSectionHeaderViewHolderCreateViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDetailSectionHeaderViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ProductDetailSectionHeaderViewHolder productDetailSectionHeaderViewHolder = new ProductDetailSectionHeaderViewHolder(new XPDynamicProductDetailSectionHeaderView(context, null, 2, null));
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return productDetailSectionHeaderViewHolder;
    }

    public final void bindView(SimpleVO model, ProductDetailSectionHeaderViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicProductDetailSectionHeaderBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDetailSectionHeaderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailSectionHeaderVO");
        }
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        binding.IsEnabledMessage((ProductDetailSectionHeaderVO) objConvertValue);
        holder.getItem().getBinding().ColorUtilsCompanion(this.control);
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
    }

    public final ActionControl getControl() {
        ActionControl actionControl;
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            actionControl = this.control;
            int i4 = 7 / 0;
        } else {
            actionControl = this.control;
        }
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return actionControl;
        }
        throw null;
    }
}
