package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicStatisticsHeaderBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StatisticHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsHeaderBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsHeaderBinding;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsHeaderBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicStatisticsHeaderBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StatisticHeaderViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ViewDynamicStatisticsHeaderBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticHeaderViewHolder(ViewDynamicStatisticsHeaderBinding viewDynamicStatisticsHeaderBinding) {
        super(viewDynamicStatisticsHeaderBinding.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(viewDynamicStatisticsHeaderBinding, "");
        this.binding = viewDynamicStatisticsHeaderBinding;
    }

    public final ViewDynamicStatisticsHeaderBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.binding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
