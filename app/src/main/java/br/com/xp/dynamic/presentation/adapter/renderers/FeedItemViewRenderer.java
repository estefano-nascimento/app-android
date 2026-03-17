package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicFeedItemView;
import br.com.xp.dynamic.data.model.FeedItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicFeedItemBinding;
import br.com.xp.dynamic.domain.ActionFeedControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/FeedItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/FeedItemViewHolder;", "Lbr/com/xp/dynamic/domain/ActionFeedControl;", "actionFeedControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionFeedControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/FeedItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/FeedItemViewHolder;", "Lbr/com/xp/dynamic/domain/ActionFeedControl;", "getActionFeedControl", "()Lbr/com/xp/dynamic/domain/ActionFeedControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedItemViewRenderer extends ViewRenderer<FeedItemViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ActionFeedControl actionFeedControl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedItemViewRenderer(ActionFeedControl actionFeedControl) {
        super(DynamicComponent.FEEDITEM.getType());
        Intrinsics.checkNotNullParameter(actionFeedControl, "");
        this.actionFeedControl = actionFeedControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (FeedItemViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FeedItemViewHolder feedItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            return feedItemViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final FeedItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        FeedItemViewHolder feedItemViewHolder = new FeedItemViewHolder(new XPDynamicFeedItemView(context, null, 2, null));
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return feedItemViewHolder;
    }

    public final void bindView(SimpleVO model, FeedItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicFeedItemBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) FeedItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.FeedItemVO");
        }
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        binding.IsEnabledMessageCompanion((FeedItemVO) objConvertValue);
        holder.getItem().getBinding().ColorUtils(this.actionFeedControl);
        int i4 = IsEnabledMessage + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ActionFeedControl getActionFeedControl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ActionFeedControl actionFeedControl = this.actionFeedControl;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return actionFeedControl;
    }
}
