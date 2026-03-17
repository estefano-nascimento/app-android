package br.com.xpinc.credit.component.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.adapter.viewholder.CardItemBodyViewHolder;
import br.com.xpinc.credit.component.data.model.CardInfo;
import br.com.xpinc.credit.component.databinding.ViewContractItemBodyBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/component/adapter/CardItemBodyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyViewHolder;", "", "Lbr/com/xpinc/credit/component/data/model/CardInfo;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyViewHolder;", "", "FlutterError", "(Lbr/com/xpinc/credit/component/adapter/viewholder/CardItemBodyViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardItemBodyAdapter extends RecyclerView.Adapter<CardItemBodyViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<List<CardInfo>> FlutterError;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((CardItemBodyViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        CardItemBodyViewHolder cardItemBodyViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 == 0) {
            throw null;
        }
        int i5 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return cardItemBodyViewHolderIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardItemBodyAdapter(List<? extends List<CardInfo>> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.FlutterError = list;
    }

    private static CardItemBodyViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ViewContractItemBodyBinding viewContractItemBodyBindingColorUtils = ViewContractItemBodyBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(viewContractItemBodyBindingColorUtils, "");
        CardItemBodyViewHolder cardItemBodyViewHolder = new CardItemBodyViewHolder(viewContractItemBodyBindingColorUtils);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return cardItemBodyViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void FlutterError(CardItemBodyViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.ColorUtilsCompanion(this.FlutterError.get(p1));
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }
}
