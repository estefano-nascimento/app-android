package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartBinding;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimplePieChartViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final ViewDynamicSimplePieChartBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplePieChartViewHolder(ViewDynamicSimplePieChartBinding viewDynamicSimplePieChartBinding) {
        super(viewDynamicSimplePieChartBinding.IsEnabledMessageCompanion());
        Intrinsics.checkNotNullParameter(viewDynamicSimplePieChartBinding, "");
        this.binding = viewDynamicSimplePieChartBinding;
    }

    public final ViewDynamicSimplePieChartBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ViewDynamicSimplePieChartBinding viewDynamicSimplePieChartBinding = this.binding;
        int i4 = i3 + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicSimplePieChartBinding;
        }
        throw null;
    }
}
