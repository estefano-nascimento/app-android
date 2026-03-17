package br.com.xpinc.credit.rotativeloan.presentation.payment.resume.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000e\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter$RealEstateTrackingDetailsProposalDetailViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "", "p1", "FlutterError", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter$RealEstateTrackingDetailsProposalDetailViewHolder;", "", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter$RealEstateTrackingDetailsProposalDetailViewHolder;I)V", "RealEstateTrackingDetailsProposalDetailViewHolder", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanResumeAdapter extends ListAdapter<RotativeLoanPaymentResumeModel.DataList, RealEstateTrackingDetailsProposalDetailViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((RealEstateTrackingDetailsProposalDetailViewHolder) viewHolder, i);
        int i5 = FlutterError + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        RealEstateTrackingDetailsProposalDetailViewHolder realEstateTrackingDetailsProposalDetailViewHolderFlutterError = FlutterError(viewGroup);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = FlutterError + 35;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return realEstateTrackingDetailsProposalDetailViewHolderFlutterError;
    }

    public RotativeLoanResumeAdapter() {
        super(new ItemDiff());
    }

    private static RealEstateTrackingDetailsProposalDetailViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanPaymentResumeDetailItemBinding rotativeLoanPaymentResumeDetailItemBindingColorUtilsCompanion = RotativeLoanPaymentResumeDetailItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanPaymentResumeDetailItemBindingColorUtilsCompanion, "");
        RealEstateTrackingDetailsProposalDetailViewHolder realEstateTrackingDetailsProposalDetailViewHolder = new RealEstateTrackingDetailsProposalDetailViewHolder(rotativeLoanPaymentResumeDetailItemBindingColorUtilsCompanion);
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return realEstateTrackingDetailsProposalDetailViewHolder;
        }
        throw null;
    }

    private void FlutterError(RealEstateTrackingDetailsProposalDetailViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.ColorUtilsCompanion((RotativeLoanPaymentResumeModel.DataList) obj);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        p0.ColorUtilsCompanion((RotativeLoanPaymentResumeModel.DataList) obj2);
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter$RealEstateTrackingDetailsProposalDetailViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentResumeDetailItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentResumeDetailItemBinding;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;)V", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentResumeDetailItemBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RealEstateTrackingDetailsProposalDetailViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final RotativeLoanPaymentResumeDetailItemBinding FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RealEstateTrackingDetailsProposalDetailViewHolder(RotativeLoanPaymentResumeDetailItemBinding rotativeLoanPaymentResumeDetailItemBinding) {
            super(rotativeLoanPaymentResumeDetailItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeDetailItemBinding, "");
            this.FlutterError = rotativeLoanPaymentResumeDetailItemBinding;
        }

        public final void ColorUtilsCompanion(RotativeLoanPaymentResumeModel.DataList p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            RotativeLoanPaymentResumeDetailItemBinding rotativeLoanPaymentResumeDetailItemBinding = this.FlutterError;
            int i4 = 0;
            rotativeLoanPaymentResumeDetailItemBinding.IsEnabledMessageCompanion.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getLabel(), new Style[0]));
            rotativeLoanPaymentResumeDetailItemBinding.FlutterError.setText(StyleTextExtensionKt.IsEnabledMessage(p0.getValue(), new Style[0]));
            View view = rotativeLoanPaymentResumeDetailItemBinding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(view, "");
            if (!p0.getHasDivisor()) {
                int i5 = ColorUtilsCompanion + 47;
                int i6 = i5 % 128;
                IsEnabledMessage = i6;
                int i7 = i5 % 2;
                int i8 = i6 + 87;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                i4 = 8;
            }
            view.setVisibility(i4);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/resume/adapter/RotativeLoanResumeAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel$DataList;)Z", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanPaymentResumeModel.DataList> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanPaymentResumeModel.DataList dataList, RotativeLoanPaymentResumeModel.DataList dataList2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zFlutterError = FlutterError(dataList, dataList2);
            int i4 = ColorUtils + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zFlutterError;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanPaymentResumeModel.DataList dataList, RotativeLoanPaymentResumeModel.DataList dataList2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(dataList, dataList2);
            int i4 = FlutterError + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return zColorUtils;
        }

        private static boolean ColorUtils(RotativeLoanPaymentResumeModel.DataList p0, RotativeLoanPaymentResumeModel.DataList p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() == p1.hashCode()) {
                return true;
            }
            int i4 = ColorUtils + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        private static boolean FlutterError(RotativeLoanPaymentResumeModel.DataList p0, RotativeLoanPaymentResumeModel.DataList p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                return Intrinsics.areEqual(p0, p1);
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i3 = 37 / 0;
            return zAreEqual;
        }
    }
}
