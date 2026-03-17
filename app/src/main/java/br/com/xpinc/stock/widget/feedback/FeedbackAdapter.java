package br.com.xpinc.stock.widget.feedback;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.databinding.ItemFeedbackViewBinding;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter$ItemHolder;", "", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter$ItemHolder;", "getItemCount", "()I", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter$ItemHolder;I)V", "FlutterError", "Ljava/util/List;", "ItemHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackAdapter extends RecyclerView.Adapter<ItemHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<FeedbackInfo> ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((ItemHolder) viewHolder, i);
        int i5 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ItemHolder itemHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 != 0) {
            return itemHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FeedbackAdapter(List<FeedbackInfo> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
    }

    private ItemHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemFeedbackViewBinding itemFeedbackViewBindingIsEnabledMessage = ItemFeedbackViewBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(itemFeedbackViewBindingIsEnabledMessage, "");
        ItemHolder itemHolder = new ItemHolder(this, itemFeedbackViewBindingIsEnabledMessage);
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return itemHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private void IsEnabledMessage(ItemHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FeedbackInfo feedbackInfo = this.ColorUtilsCompanion.get(p1);
        p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setText(feedbackInfo.getKey());
        p0.IsEnabledMessageCompanion().ColorUtilsCompanion.setText(feedbackInfo.getValue());
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/widget/feedback/FeedbackAdapter;Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ItemHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ItemFeedbackViewBinding FlutterError;
        final /* synthetic */ FeedbackAdapter IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(FeedbackAdapter feedbackAdapter, ItemFeedbackViewBinding itemFeedbackViewBinding) {
            super(itemFeedbackViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemFeedbackViewBinding, "");
            this.IsEnabledMessage = feedbackAdapter;
            this.FlutterError = itemFeedbackViewBinding;
        }

        public final ItemFeedbackViewBinding IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            ItemFeedbackViewBinding itemFeedbackViewBinding = this.FlutterError;
            int i4 = i2 + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return itemFeedbackViewBinding;
        }
    }
}
