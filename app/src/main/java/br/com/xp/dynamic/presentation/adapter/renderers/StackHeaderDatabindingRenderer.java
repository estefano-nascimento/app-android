package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicStackHeaderDatabindingItemView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.StackHeaderItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBinding;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderDatabindingRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderDatabindingItemHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "actionControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderDatabindingItemHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderDatabindingItemHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StackHeaderDatabindingRenderer extends ViewRenderer<StackHeaderDatabindingItemHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ActionControl actionControl;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (StackHeaderDatabindingItemHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StackHeaderDatabindingItemHolder stackHeaderDatabindingItemHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stackHeaderDatabindingItemHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHeaderDatabindingRenderer(ActionControl actionControl) {
        super(DynamicComponent.HEADERITEM.getType());
        Intrinsics.checkNotNullParameter(actionControl, "");
        this.actionControl = actionControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final StackHeaderDatabindingItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StackHeaderDatabindingItemHolder stackHeaderDatabindingItemHolder = new StackHeaderDatabindingItemHolder(new XPDynamicStackHeaderDatabindingItemView(context, null));
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return stackHeaderDatabindingItemHolder;
    }

    public final void bindView(SimpleVO model, StackHeaderDatabindingItemHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicWealthHeaderStackDatabindingItemBinding binding = holder.getView().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) StackHeaderItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.StackHeaderItemVO");
        }
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        StackHeaderItemVO stackHeaderItemVO = (StackHeaderItemVO) objConvertValue;
        if (i2 % 2 != 0) {
            binding.IsEnabledMessage(stackHeaderItemVO);
            holder.getView().getBinding().ColorUtilsCompanion(this.actionControl);
        } else {
            binding.IsEnabledMessage(stackHeaderItemVO);
            holder.getView().getBinding().ColorUtilsCompanion(this.actionControl);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
