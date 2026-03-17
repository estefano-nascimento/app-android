package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xp.dynamic.component.XPDynamicProductHeaderPositionDataBindingView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthProductHeaderVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductHeaderPositionBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderPositionDataBindingViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderPositionDataBindingViewHolder;", "<init>", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderPositionDataBindingViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductHeaderPositionDataBindingViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductHeaderPositionDataBindingViewRenderer extends ViewRenderer<ProductHeaderPositionDataBindingViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public ProductHeaderPositionDataBindingViewRenderer() {
        super(DynamicComponent.WEALTHPRODUCTHEADER.getType());
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductHeaderPositionDataBindingViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 83 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductHeaderPositionDataBindingViewHolder productHeaderPositionDataBindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return productHeaderPositionDataBindingViewHolderCreateViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductHeaderPositionDataBindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Object obj = null;
        ProductHeaderPositionDataBindingViewHolder productHeaderPositionDataBindingViewHolder = new ProductHeaderPositionDataBindingViewHolder(new XPDynamicProductHeaderPositionDataBindingView(context, null, 2, null));
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return productHeaderPositionDataBindingViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, ProductHeaderPositionDataBindingViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        XPDynamicProductHeaderPositionDataBindingView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthProductHeaderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthProductHeaderVO");
        }
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        WealthProductHeaderVO wealthProductHeaderVO = (WealthProductHeaderVO) objConvertValue;
        if (i2 % 2 != 0) {
            item.getBinding().IsEnabledMessageCompanion(wealthProductHeaderVO);
            ViewDynamicProductHeaderPositionBinding binding = item.getBinding();
            Object context = holder.getItem().getContext();
            Intrinsics.checkNotNull(context, "");
            binding.setLifecycleOwner((LifecycleOwner) context);
            return;
        }
        item.getBinding().IsEnabledMessageCompanion(wealthProductHeaderVO);
        ViewDynamicProductHeaderPositionBinding binding2 = item.getBinding();
        Object context2 = holder.getItem().getContext();
        Intrinsics.checkNotNull(context2, "");
        binding2.setLifecycleOwner((LifecycleOwner) context2);
        throw null;
    }
}
