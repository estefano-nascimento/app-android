package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductDownloadsView;
import br.com.xp.dynamic.data.model.ProductDownloadsVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicProductDownloadsBinding;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDownloadsViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDownloadsViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "control", "<init>", "(Lbr/com/xp/dynamic/domain/ActionControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDownloadsViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDownloadsViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "getControl", "()Lbr/com/xp/dynamic/domain/ActionControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDownloadsViewRenderer extends ViewRenderer<ProductDownloadsViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ActionControl control;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDownloadsViewRenderer(ActionControl actionControl) {
        super(DynamicComponent.PRODUCTDOWNLOADS.getType());
        Intrinsics.checkNotNullParameter(actionControl, "");
        this.control = actionControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDownloadsViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProductDownloadsViewHolder productDownloadsViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            return productDownloadsViewHolderCreateViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDownloadsViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ProductDownloadsViewHolder productDownloadsViewHolder = new ProductDownloadsViewHolder(new XPDynamicProductDownloadsView(context, null, 2, null));
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return productDownloadsViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, ProductDownloadsViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicProductDownloadsBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDownloadsVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDownloadsVO");
        }
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        ProductDownloadsVO productDownloadsVO = (ProductDownloadsVO) objConvertValue;
        if (i2 % 2 == 0) {
            binding.FlutterError(productDownloadsVO);
            holder.getItem().getBinding().ColorUtilsCompanion(this.control);
            throw null;
        }
        binding.FlutterError(productDownloadsVO);
        holder.getItem().getBinding().ColorUtilsCompanion(this.control);
        int i3 = ColorUtilsCompanion + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final ActionControl getControl() {
        ActionControl actionControl;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            actionControl = this.control;
            int i4 = 79 / 0;
        } else {
            actionControl = this.control;
        }
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return actionControl;
    }
}
