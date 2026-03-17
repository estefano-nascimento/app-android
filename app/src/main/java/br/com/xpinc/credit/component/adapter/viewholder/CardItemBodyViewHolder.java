package br.com.xpinc.credit.component.adapter.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.adapter.CardItemBodyInfoAdapter;
import br.com.xpinc.credit.component.data.model.CardInfo;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyBinding;)V", "", "Lbr/com/xpinc/credit/component/data/model/CardInfo;", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "FlutterError", "Lbr/com/xpinc/credit/component/databinding/ViewContractItemBodyBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemBodyViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewContractItemBodyBinding IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardItemBodyViewHolder(ViewContractItemBodyBinding viewContractItemBodyBinding) {
        super(viewContractItemBodyBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewContractItemBodyBinding, "");
        this.IsEnabledMessageCompanion = viewContractItemBodyBinding;
    }

    public final void ColorUtilsCompanion(List<CardInfo> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage.setAdapter(new CardItemBodyInfoAdapter(p0));
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
