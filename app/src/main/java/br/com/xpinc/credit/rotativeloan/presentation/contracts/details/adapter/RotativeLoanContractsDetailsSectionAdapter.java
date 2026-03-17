package br.com.xpinc.credit.rotativeloan.presentation.contracts.details.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsDetailsSectionItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\f2\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter$RotativeLoanContractsDetailsSectionViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter$RotativeLoanContractsDetailsSectionViewHolder;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter$RotativeLoanContractsDetailsSectionViewHolder;I)V", "RotativeLoanContractsDetailsSectionViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsDetailsSectionAdapter extends ListAdapter<RotativeLoanContractsDetailsModel.ItemModel, RotativeLoanContractsDetailsSectionViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((RotativeLoanContractsDetailsSectionViewHolder) viewHolder, i);
        int i5 = FlutterError + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanContractsDetailsSectionViewHolder rotativeLoanContractsDetailsSectionViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = FlutterError + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanContractsDetailsSectionViewHolderIsEnabledMessage;
    }

    public RotativeLoanContractsDetailsSectionAdapter() {
        super(new ItemDiff());
    }

    private RotativeLoanContractsDetailsSectionViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanContractsDetailsSectionItemBinding rotativeLoanContractsDetailsSectionItemBindingIsEnabledMessage = RotativeLoanContractsDetailsSectionItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanContractsDetailsSectionItemBindingIsEnabledMessage, "");
        RotativeLoanContractsDetailsSectionViewHolder rotativeLoanContractsDetailsSectionViewHolder = new RotativeLoanContractsDetailsSectionViewHolder(this, rotativeLoanContractsDetailsSectionItemBindingIsEnabledMessage);
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsDetailsSectionViewHolder;
    }

    private void IsEnabledMessageCompanion(RotativeLoanContractsDetailsSectionViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.IsEnabledMessageCompanion((RotativeLoanContractsDetailsModel.ItemModel) obj, p1, getItemCount());
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        p0.IsEnabledMessageCompanion((RotativeLoanContractsDetailsModel.ItemModel) obj2, p1, getItemCount());
        throw null;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter$RotativeLoanContractsDetailsSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsDetailsSectionItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter;Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsDetailsSectionItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "", "p1", "p2", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;II)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsDetailsSectionItemBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class RotativeLoanContractsDetailsSectionViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int FlutterError;
        final /* synthetic */ RotativeLoanContractsDetailsSectionAdapter IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final RotativeLoanContractsDetailsSectionItemBinding IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RotativeLoanContractsDetailsSectionViewHolder(RotativeLoanContractsDetailsSectionAdapter rotativeLoanContractsDetailsSectionAdapter, RotativeLoanContractsDetailsSectionItemBinding rotativeLoanContractsDetailsSectionItemBinding) {
            super(rotativeLoanContractsDetailsSectionItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsSectionItemBinding, "");
            this.IsEnabledMessage = rotativeLoanContractsDetailsSectionAdapter;
            this.IsEnabledMessage = rotativeLoanContractsDetailsSectionItemBinding;
        }

        public final void IsEnabledMessageCompanion(RotativeLoanContractsDetailsModel.ItemModel p0, int p1, int p2) {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            RotativeLoanContractsDetailsSectionItemBinding rotativeLoanContractsDetailsSectionItemBinding = this.IsEnabledMessage;
            rotativeLoanContractsDetailsSectionItemBinding.IsEnabledMessage.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getLabel(), new Style[0]));
            rotativeLoanContractsDetailsSectionItemBinding.ColorUtils.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getValue(), new Style[0]));
            View view = rotativeLoanContractsDetailsSectionItemBinding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(view, "");
            if (p0.getHasDivisor()) {
                i = 0;
            } else {
                int i5 = FlutterError + 53;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                i = 8;
            }
            view.setVisibility(i);
            ConstraintLayout constraintLayoutColorUtilsCompanion = rotativeLoanContractsDetailsSectionItemBinding.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayoutColorUtilsCompanion, false, false, rotativeLoanContractsDetailsSectionItemBinding.ColorUtilsCompanion().getContext().getString(R.string.IsEnabledMessage, p0.getLabel(), p0.getValue(), Integer.valueOf(p1 + 1), Integer.valueOf(p2)), 3);
            int i7 = ColorUtils + 107;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/details/adapter/RotativeLoanContractsDetailsSectionAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel$ItemModel;)Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanContractsDetailsModel.ItemModel> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanContractsDetailsModel.ItemModel itemModel, RotativeLoanContractsDetailsModel.ItemModel itemModel2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            boolean zFlutterError = FlutterError(itemModel, itemModel2);
            int i4 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return zFlutterError;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanContractsDetailsModel.ItemModel itemModel, RotativeLoanContractsDetailsModel.ItemModel itemModel2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i2 % 128;
            RotativeLoanContractsDetailsModel.ItemModel itemModel3 = itemModel;
            RotativeLoanContractsDetailsModel.ItemModel itemModel4 = itemModel2;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(itemModel3, itemModel4);
            }
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(itemModel3, itemModel4);
            int i3 = 61 / 0;
            return zIsEnabledMessageCompanion;
        }

        private static boolean IsEnabledMessageCompanion(RotativeLoanContractsDetailsModel.ItemModel p0, RotativeLoanContractsDetailsModel.ItemModel p1) {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() == p1.hashCode()) {
                int i4 = IsEnabledMessageCompanion + 29;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            int i6 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return z;
        }

        private static boolean FlutterError(RotativeLoanContractsDetailsModel.ItemModel p0, RotativeLoanContractsDetailsModel.ItemModel p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return zAreEqual;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
