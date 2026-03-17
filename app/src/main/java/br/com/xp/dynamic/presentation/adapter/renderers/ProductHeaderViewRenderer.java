package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.ProductHeaderDescriptionVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewProductHeaderItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderViewHolder;", "<init>", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ProductHeaderViewRenderer extends ViewRenderer<ProductHeaderViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductHeaderViewHolder) viewHolder, z, i);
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
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductHeaderViewHolder productHeaderViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return productHeaderViewHolderCreateViewHolder;
        }
        throw null;
    }

    public ProductHeaderViewRenderer() {
        super(DynamicComponent.PRODUCTHEADERDESCRIPTION.getType());
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public ProductHeaderViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewProductHeaderItemBinding viewProductHeaderItemBindingIsEnabledMessage = ViewProductHeaderItemBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewProductHeaderItemBindingIsEnabledMessage, "");
        ProductHeaderViewHolder productHeaderViewHolder = new ProductHeaderViewHolder(viewProductHeaderItemBindingIsEnabledMessage);
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return productHeaderViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public void bindView(SimpleVO model, ProductHeaderViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductHeaderDescriptionVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductHeaderDescriptionVO");
        }
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        ProductHeaderDescriptionVO productHeaderDescriptionVO = (ProductHeaderDescriptionVO) objConvertValue;
        if (i2 % 2 != 0) {
            holder.getBinding().ColorUtils.setText(productHeaderDescriptionVO.getTitle());
            holder.getBinding().IsEnabledMessageCompanion.setText(productHeaderDescriptionVO.getValue());
        } else {
            holder.getBinding().ColorUtils.setText(productHeaderDescriptionVO.getTitle());
            holder.getBinding().IsEnabledMessageCompanion.setText(productHeaderDescriptionVO.getValue());
            int i3 = 88 / 0;
        }
    }
}
