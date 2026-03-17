package br.com.xpinc.stock.management.position.ordertable.presentation;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.management.databinding.ViewPositionOrdertableItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/presentation/OrdinationViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/management/databinding/ViewPositionOrdertableItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/management/databinding/ViewPositionOrdertableItemBinding;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/management/databinding/ViewPositionOrdertableItemBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/management/databinding/ViewPositionOrdertableItemBinding;", "FlutterError", "Landroid/view/View;", "Landroid/view/View;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrdinationViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewPositionOrdertableItemBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final View ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrdinationViewHolder(ViewPositionOrdertableItemBinding viewPositionOrdertableItemBinding) {
        super(viewPositionOrdertableItemBinding.IsEnabledMessage);
        Intrinsics.checkNotNullParameter(viewPositionOrdertableItemBinding, "");
        this.FlutterError = viewPositionOrdertableItemBinding;
        ConstraintLayout constraintLayout = viewPositionOrdertableItemBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        this.ColorUtilsCompanion = constraintLayout;
    }

    public final ViewPositionOrdertableItemBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ViewPositionOrdertableItemBinding viewPositionOrdertableItemBinding = this.FlutterError;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewPositionOrdertableItemBinding;
    }
}
