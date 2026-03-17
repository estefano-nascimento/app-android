package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPUnderButtonDataBinding;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.ClickControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;", "Lbr/com/xp/dynamic/domain/ClickControl;", "control", "", "shouldShow", "<init>", "(Lbr/com/xp/dynamic/domain/ClickControl;Z)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;", "Lbr/com/xp/dynamic/domain/ClickControl;", "getControl", "()Lbr/com/xp/dynamic/domain/ClickControl;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnderButtonDataBindingViewRenderer extends ViewRenderer<UnderButtonDataBindingViewHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ClickControl control;
    private final boolean shouldShow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderButtonDataBindingViewRenderer(ClickControl clickControl, boolean z) {
        super(DynamicComponent.UNDERLINEBUTTON.getType());
        Intrinsics.checkNotNullParameter(clickControl, "");
        this.control = clickControl;
        this.shouldShow = z;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (UnderButtonDataBindingViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            int i5 = 41 / 0;
        }
        int i6 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        UnderButtonDataBindingViewHolder underButtonDataBindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return underButtonDataBindingViewHolderCreateViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, UnderButtonDataBindingViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItem().getBinding().FlutterError(model);
        holder.getItem().getBinding().IsEnabledMessage(this.control);
        if (this.shouldShow) {
            int i2 = IsEnabledMessage + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            holder.getItem().getBinding().ColorUtils.setVisibility(0);
            return;
        }
        holder.getItem().getBinding().ColorUtils.setVisibility(8);
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final UnderButtonDataBindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        UnderButtonDataBindingViewHolder underButtonDataBindingViewHolder = new UnderButtonDataBindingViewHolder(new XPUnderButtonDataBinding(context, null, 2, null));
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return underButtonDataBindingViewHolder;
    }

    public final ClickControl getControl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ClickControl clickControl = this.control;
        int i4 = i2 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return clickControl;
    }
}
