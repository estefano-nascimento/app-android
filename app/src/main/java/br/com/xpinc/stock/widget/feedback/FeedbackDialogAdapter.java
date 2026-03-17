package br.com.xpinc.stock.widget.feedback;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.databinding.ItemFeedbackViewBinding;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0011J#\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0007\u001a\u00020\u000b2\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\fR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter$ItemHolder;", "Landroid/view/ViewGroup;", "p0", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter$ItemHolder;", "getItemCount", "()I", "", "(Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter$ItemHolder;I)V", "", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "IsEnabledMessage", "Ljava/util/List;", "ItemHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackDialogAdapter extends RecyclerView.Adapter<ItemHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public List<FeedbackInfo> IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((ItemHolder) viewHolder, i);
        int i5 = ColorUtils + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ItemHolder itemHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i5 = ColorUtils + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return itemHolderColorUtilsCompanion;
    }

    private ItemHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemFeedbackViewBinding itemFeedbackViewBindingIsEnabledMessage = ItemFeedbackViewBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(itemFeedbackViewBindingIsEnabledMessage, "");
        ItemHolder itemHolder = new ItemHolder(this, itemFeedbackViewBindingIsEnabledMessage);
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return itemHolder;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.size();
            throw null;
        }
        int size = this.IsEnabledMessage.size();
        int i3 = ColorUtilsCompanion + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    private void ColorUtilsCompanion(ItemHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FeedbackInfo feedbackInfo = this.IsEnabledMessage.get(p1);
        p0.IsEnabledMessageCompanion().IsEnabledMessageCompanion.setText(feedbackInfo.getKey());
        p0.IsEnabledMessageCompanion().ColorUtilsCompanion.setText(feedbackInfo.getValue());
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/widget/feedback/FeedbackDialogAdapter;Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/widget/databinding/ItemFeedbackViewBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ItemHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final ItemFeedbackViewBinding ColorUtilsCompanion;
        final /* synthetic */ FeedbackDialogAdapter FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemHolder(FeedbackDialogAdapter feedbackDialogAdapter, ItemFeedbackViewBinding itemFeedbackViewBinding) {
            super(itemFeedbackViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemFeedbackViewBinding, "");
            this.FlutterError = feedbackDialogAdapter;
            this.ColorUtilsCompanion = itemFeedbackViewBinding;
        }

        public final ItemFeedbackViewBinding IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ItemFeedbackViewBinding itemFeedbackViewBinding = this.ColorUtilsCompanion;
            int i5 = i2 + 31;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 44 / 0;
            }
            return itemFeedbackViewBinding;
        }
    }
}
