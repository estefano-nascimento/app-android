package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/viewbinding/ViewBinding;", "binding", "<init>", "(Landroidx/viewbinding/ViewBinding;)V", "Landroidx/viewbinding/ViewBinding;", "getBinding", "()Landroidx/viewbinding/ViewBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioCircleChartHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final ViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCircleChartHolder(ViewBinding viewBinding) {
        super(viewBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewBinding, "");
        this.binding = viewBinding;
    }

    public final ViewBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewBinding viewBinding = this.binding;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return viewBinding;
    }
}
