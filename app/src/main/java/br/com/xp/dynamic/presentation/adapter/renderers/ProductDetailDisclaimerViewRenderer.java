package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductDisclaimerView;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBinding;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailDisclaimerViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailDisclaimerViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "actionControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailDisclaimerViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailDisclaimerViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "getActionControl", "()Lbr/com/xp/dynamic/domain/ActionControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailDisclaimerViewRenderer extends ViewRenderer<ProductDetailDisclaimerViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ActionControl actionControl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailDisclaimerViewRenderer(ActionControl actionControl) {
        super(DynamicComponent.PRODUCTDETAILDISCLAIMER.getType());
        Intrinsics.checkNotNullParameter(actionControl, "");
        this.actionControl = actionControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDetailDisclaimerViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductDetailDisclaimerViewHolder productDetailDisclaimerViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return productDetailDisclaimerViewHolderCreateViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDetailDisclaimerViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Object obj = null;
        ProductDetailDisclaimerViewHolder productDetailDisclaimerViewHolder = new ProductDetailDisclaimerViewHolder(new XPDynamicProductDisclaimerView(context, null, 2, null));
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return productDetailDisclaimerViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, ProductDetailDisclaimerViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicProductDisclaimerBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDetailDisclaimerVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO");
        }
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        binding.FlutterError((ProductDetailDisclaimerVO) objConvertValue);
        holder.getItem().getBinding().IsEnabledMessage(this.actionControl);
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ActionControl getActionControl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ActionControl actionControl = this.actionControl;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return actionControl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
