package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductAssetDetailHeader;
import br.com.xp.dynamic.data.model.ProductDetailHeaderVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailHeaderBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductAssetDetailHeaderViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductAssetDetailHeaderViewHolder;", "<init>", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductAssetDetailHeaderViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductAssetDetailHeaderViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductAssetDetailHeaderViewRenderer extends ViewRenderer<ProductAssetDetailHeaderViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public ProductAssetDetailHeaderViewRenderer() {
        super(DynamicComponent.PRODUCTDETAILHEADER.getType());
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductAssetDetailHeaderViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ProductAssetDetailHeaderViewHolder productAssetDetailHeaderViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return productAssetDetailHeaderViewHolderCreateViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductAssetDetailHeaderViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ProductAssetDetailHeaderViewHolder productAssetDetailHeaderViewHolder = new ProductAssetDetailHeaderViewHolder(new XPDynamicProductAssetDetailHeader(context, null, 2, null));
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return productAssetDetailHeaderViewHolder;
    }

    public final void bindView(SimpleVO model, ProductAssetDetailHeaderViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicProductDetailHeaderBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDetailHeaderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailHeaderVO");
        }
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        ProductDetailHeaderVO productDetailHeaderVO = (ProductDetailHeaderVO) objConvertValue;
        if (i2 % 2 == 0) {
            binding.ColorUtils(productDetailHeaderVO);
            throw null;
        }
        binding.ColorUtils(productDetailHeaderVO);
        int i3 = ColorUtils + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
