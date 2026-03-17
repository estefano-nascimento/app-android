package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicValueLinkedAccountItemView;
import br.com.xp.dynamic.data.model.LinkedAccountItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ValueLinkedAccountItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ValueLinkedAccountItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;", "listenerValueLinked", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ValueLinkedAccountItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ValueLinkedAccountItemViewHolder;", "getMinHeight", "()I", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicValueLinkedAccountItemView$BalanceItemClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ValueLinkedAccountItemViewRenderer extends ViewRenderer<ValueLinkedAccountItemViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Context context;
    private final XPDynamicValueLinkedAccountItemView.BalanceItemClickListener listenerValueLinked;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ValueLinkedAccountItemViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtilsCompanion + 117;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ValueLinkedAccountItemViewHolder valueLinkedAccountItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return valueLinkedAccountItemViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ValueLinkedAccountItemViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicValueLinkedAccountItemView.BalanceItemClickListener balanceItemClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(balanceItemClickListener, "");
        this.context = context;
        this.listenerValueLinked = balanceItemClickListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ValueLinkedAccountItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Object obj = null;
        ValueLinkedAccountItemViewHolder valueLinkedAccountItemViewHolder = new ValueLinkedAccountItemViewHolder(new XPDynamicValueLinkedAccountItemView(this.context, null));
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return valueLinkedAccountItemViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, ValueLinkedAccountItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        XPDynamicValueLinkedAccountItemView itemValueLinked = holder.getItemValueLinked();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) LinkedAccountItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.LinkedAccountItemVO");
        }
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        LinkedAccountItemVO linkedAccountItemVO = (LinkedAccountItemVO) objConvertValue;
        if (i2 % 2 != 0) {
            itemValueLinked.setLinkedAccountVO(linkedAccountItemVO);
            holder.getItemValueLinked().setListenerValue(this.listenerValueLinked);
            throw null;
        }
        itemValueLinked.setLinkedAccountVO(linkedAccountItemVO);
        holder.getItemValueLinked().setListenerValue(this.listenerValueLinked);
        int i3 = ColorUtilsCompanion + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final int getMinHeight() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 80;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return context;
        }
        throw null;
    }
}
