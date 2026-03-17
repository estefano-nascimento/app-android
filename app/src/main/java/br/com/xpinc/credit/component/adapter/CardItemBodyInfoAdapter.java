package br.com.xpinc.credit.component.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.adapter.viewholder.CardItemBodyInfoViewHolder;
import br.com.xpinc.credit.component.data.model.CardInfo;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyInfoBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/CardItemBodyInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyInfoViewHolder;", "", "Lbr/com/xpinc/credit/component/data/model/CardInfo;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyInfoViewHolder;", "", "(Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyInfoViewHolder;I)V", "getItemCount", "()I", "ColorUtils", "Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemBodyInfoAdapter extends RecyclerView.Adapter<CardItemBodyInfoViewHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<CardInfo> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((CardItemBodyInfoViewHolder) viewHolder, i);
        int i5 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        CardItemBodyInfoViewHolder cardItemBodyInfoViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return cardItemBodyInfoViewHolderColorUtilsCompanion;
    }

    public CardItemBodyInfoAdapter(List<CardInfo> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
    }

    private static CardItemBodyInfoViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewContractItemBodyInfoBinding viewContractItemBodyInfoBindingIsEnabledMessage = ViewContractItemBodyInfoBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewContractItemBodyInfoBindingIsEnabledMessage, "");
        CardItemBodyInfoViewHolder cardItemBodyInfoViewHolder = new CardItemBodyInfoViewHolder(viewContractItemBodyInfoBindingIsEnabledMessage);
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return cardItemBodyInfoViewHolder;
        }
        throw null;
    }

    private void ColorUtilsCompanion(CardItemBodyInfoViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.FlutterError(this.IsEnabledMessage.get(p1));
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.size();
        }
        int i3 = 37 / 0;
        return this.IsEnabledMessage.size();
    }
}
