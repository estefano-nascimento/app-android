package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter$RotativeLoanAutomaticPaymentViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter$RotativeLoanAutomaticPaymentViewHolder;", "", "(Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter$RotativeLoanAutomaticPaymentViewHolder;I)V", "RotativeLoanAutomaticPaymentViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentAdapter extends ListAdapter<RotativeLoanAutomaticPaymentModel.Item, RotativeLoanAutomaticPaymentViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils((RotativeLoanAutomaticPaymentViewHolder) viewHolder, i);
        if (i4 != 0) {
            int i5 = 53 / 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanAutomaticPaymentViewHolder rotativeLoanAutomaticPaymentViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = FlutterError + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanAutomaticPaymentViewHolderColorUtils;
    }

    public RotativeLoanAutomaticPaymentAdapter() {
        super(new ItemDiff());
    }

    private static RotativeLoanAutomaticPaymentViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanAutomaticPaymentItemBinding rotativeLoanAutomaticPaymentItemBindingColorUtilsCompanion = RotativeLoanAutomaticPaymentItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanAutomaticPaymentItemBindingColorUtilsCompanion, "");
        RotativeLoanAutomaticPaymentViewHolder rotativeLoanAutomaticPaymentViewHolder = new RotativeLoanAutomaticPaymentViewHolder(rotativeLoanAutomaticPaymentItemBindingColorUtilsCompanion);
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanAutomaticPaymentViewHolder;
    }

    private void ColorUtils(RotativeLoanAutomaticPaymentViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        p0.IsEnabledMessageCompanion((RotativeLoanAutomaticPaymentModel.Item) obj);
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter$RotativeLoanAutomaticPaymentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanAutomaticPaymentItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanAutomaticPaymentItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;)V", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanAutomaticPaymentItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RotativeLoanAutomaticPaymentViewHolder extends RecyclerView.ViewHolder {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final RotativeLoanAutomaticPaymentItemBinding ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanAutomaticPaymentViewHolder(RotativeLoanAutomaticPaymentItemBinding rotativeLoanAutomaticPaymentItemBinding) {
            super(rotativeLoanAutomaticPaymentItemBinding.IsEnabledMessageCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentItemBinding, "");
            this.ColorUtils = rotativeLoanAutomaticPaymentItemBinding;
        }

        public final void IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentModel.Item p0) {
            SomaCellImageType.TextOnly icon;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Context context = this.ColorUtils.IsEnabledMessage.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon());
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            SomaCell somaCell = this.ColorUtils.IsEnabledMessage;
            Context context2 = somaCell.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context2, p0.getIcon());
            if (iIsEnabledMessageCompanion != 0) {
                icon = new SomaCellImageType.Icon(iIsEnabledMessageCompanion, 0, null, 6, null);
                int i3 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            } else {
                icon = SomaCellImageType.TextOnly.INSTANCE;
            }
            CharSequence charSequence = null;
            somaCell.setSomaCellVO(new SomaCellVO(charSequence, p0.getDescription(), null, true, null, icon, null, 85, null));
            somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            somaCell.IsEnabledMessageCompanion();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Item;)Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanAutomaticPaymentModel.Item> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanAutomaticPaymentModel.Item item, RotativeLoanAutomaticPaymentModel.Item item2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(item, item2);
            int i4 = ColorUtils + 37;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 77 / 0;
            }
            return zColorUtils;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanAutomaticPaymentModel.Item item, RotativeLoanAutomaticPaymentModel.Item item2) {
            boolean zColorUtilsCompanion;
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            RotativeLoanAutomaticPaymentModel.Item item3 = item;
            RotativeLoanAutomaticPaymentModel.Item item4 = item2;
            if (i2 % 2 == 0) {
                zColorUtilsCompanion = ColorUtilsCompanion(item3, item4);
                int i3 = 61 / 0;
            } else {
                zColorUtilsCompanion = ColorUtilsCompanion(item3, item4);
            }
            int i4 = FlutterError + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return zColorUtilsCompanion;
        }

        private static boolean ColorUtilsCompanion(RotativeLoanAutomaticPaymentModel.Item p0, RotativeLoanAutomaticPaymentModel.Item p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                p0.hashCode();
                p1.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() == p1.hashCode()) {
                return true;
            }
            int i3 = FlutterError + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        private static boolean ColorUtils(RotativeLoanAutomaticPaymentModel.Item p0, RotativeLoanAutomaticPaymentModel.Item p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.areEqual(p0, p1);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i3 = ColorUtils + 17;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return zAreEqual;
            }
            throw null;
        }
    }
}
