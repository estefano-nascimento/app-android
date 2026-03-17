package br.com.xpinc.credit.rotativeloan.presentation.payment.options.adapter;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentOptionsItemBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR,\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentOptionsItemBinding;", "p0", "Lkotlin/Function3;", "", "", "p1", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentOptionsItemBinding;Lkotlin/jvm/functions/Function3;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel$PaymentOptionItem;)V", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanPaymentOptionsItemBinding;", "ColorUtils", "Lkotlin/jvm/functions/Function3;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanSettlementOptionsPaymentViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function3<String, String, String, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanPaymentOptionsItemBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanSettlementOptionsPaymentViewHolder(RotativeLoanPaymentOptionsItemBinding rotativeLoanPaymentOptionsItemBinding, Function3<? super String, ? super String, ? super String, Unit> function3) {
        super(rotativeLoanPaymentOptionsItemBinding.FlutterError());
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsItemBinding, "");
        Intrinsics.checkNotNullParameter(function3, "");
        this.ColorUtils = rotativeLoanPaymentOptionsItemBinding;
        this.IsEnabledMessage = function3;
    }

    private static final Unit IsEnabledMessage(RotativeLoanSettlementOptionsPaymentViewHolder rotativeLoanSettlementOptionsPaymentViewHolder, RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanSettlementOptionsPaymentViewHolder, "");
        Intrinsics.checkNotNullParameter(paymentOptionItem, "");
        rotativeLoanSettlementOptionsPaymentViewHolder.IsEnabledMessage.invoke(paymentOptionItem.getAction(), paymentOptionItem.getAnalyticsItemId(), paymentOptionItem.getTitle());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtilsCompanion(final RotativeLoanPaymentOptionsModel.PaymentOptionItem p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCell somaCell = this.ColorUtils.IsEnabledMessage;
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p0.getTitle(), new Style[0]);
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage2 = StyleTextExtensionKt.IsEnabledMessage(p0.getDescription(), new Style[0]);
        Context context = somaCell.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaCell.setSomaCellVO(new SomaCellVO(spannableStringBuilderIsEnabledMessage, spannableStringBuilderIsEnabledMessage2, null, true, new SomaCellControlType.ChevronRight(null, 1, null), new SomaCellImageType.Icon(ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon()), 0, null, 6, null), new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.adapter.RotativeLoanSettlementOptionsPaymentViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RotativeLoanSettlementOptionsPaymentViewHolder.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = RotativeLoanSettlementOptionsPaymentViewHolder.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0);
                int i4 = IsEnabledMessage + 27;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }, 4, null));
        somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCell.IsEnabledMessageCompanion();
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanSettlementOptionsPaymentViewHolder rotativeLoanSettlementOptionsPaymentViewHolder, RotativeLoanPaymentOptionsModel.PaymentOptionItem paymentOptionItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanSettlementOptionsPaymentViewHolder, paymentOptionItem);
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return unitIsEnabledMessage;
    }
}
