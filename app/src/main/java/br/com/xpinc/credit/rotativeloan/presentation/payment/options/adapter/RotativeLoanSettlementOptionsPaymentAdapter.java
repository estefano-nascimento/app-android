package br.com.xpinc.credit.rotativeloan.presentation.payment.options.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentOptionsItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B'\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R,\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentViewHolder;", "Lkotlin/Function3;", "", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentViewHolder;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentViewHolder;I)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function3;", "ItemDiff"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanSettlementOptionsPaymentAdapter extends ListAdapter<RotativeLoanPaymentOptionsModel.PaymentOptionItem, RotativeLoanSettlementOptionsPaymentViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function3<String, String, String, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((RotativeLoanSettlementOptionsPaymentViewHolder) viewHolder, i);
        int i5 = IsEnabledMessageCompanion + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanSettlementOptionsPaymentViewHolder rotativeLoanSettlementOptionsPaymentViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = IsEnabledMessageCompanion + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return rotativeLoanSettlementOptionsPaymentViewHolderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanSettlementOptionsPaymentAdapter(Function3<? super String, ? super String, ? super String, Unit> function3) {
        super(new ItemDiff());
        Intrinsics.checkNotNullParameter(function3, "");
        this.IsEnabledMessageCompanion = function3;
    }

    private RotativeLoanSettlementOptionsPaymentViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RotativeLoanPaymentOptionsItemBinding rotativeLoanPaymentOptionsItemBindingIsEnabledMessageCompanion = RotativeLoanPaymentOptionsItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        Intrinsics.checkNotNullExpressionValue(rotativeLoanPaymentOptionsItemBindingIsEnabledMessageCompanion, "");
        RotativeLoanSettlementOptionsPaymentViewHolder rotativeLoanSettlementOptionsPaymentViewHolder = new RotativeLoanSettlementOptionsPaymentViewHolder(rotativeLoanPaymentOptionsItemBindingIsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
        return rotativeLoanSettlementOptionsPaymentViewHolder;
    }

    private void FlutterError(RotativeLoanSettlementOptionsPaymentViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        p0.ColorUtilsCompanion((RotativeLoanPaymentOptionsModel.PaymentOptionItem) obj);
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentAdapter$ItemDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;)Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class ItemDiff extends DiffUtil.ItemCallback<RotativeLoanPaymentOptionsModel.PaymentOptionItem> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem, RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean zIsEnabledMessage = IsEnabledMessage(paymentOptionItem, paymentOptionItem2);
            int i4 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 43 / 0;
            }
            return zIsEnabledMessage;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem, RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i2 % 128;
            RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem3 = paymentOptionItem;
            RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem4 = paymentOptionItem2;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(paymentOptionItem3, paymentOptionItem4);
            }
            IsEnabledMessageCompanion(paymentOptionItem3, paymentOptionItem4);
            throw null;
        }

        private static boolean IsEnabledMessageCompanion(RotativeLoanPaymentOptionsModel.PaymentOptionItem p0, RotativeLoanPaymentOptionsModel.PaymentOptionItem p1) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() == p1.hashCode()) {
                int i2 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                z = false;
            }
            int i4 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 70 / 0;
            }
            return z;
        }

        private static boolean IsEnabledMessage(RotativeLoanPaymentOptionsModel.PaymentOptionItem p0, RotativeLoanPaymentOptionsModel.PaymentOptionItem p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i4 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return zAreEqual;
        }
    }
}
