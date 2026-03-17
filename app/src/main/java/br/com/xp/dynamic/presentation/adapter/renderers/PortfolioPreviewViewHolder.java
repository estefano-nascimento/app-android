package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewPortfolioPreviewItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioPreviewViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewPortfolioPreviewItemBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewPortfolioPreviewItemBinding;)V", "Lbr/com/xp/dynamic/databinding/ViewPortfolioPreviewItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewPortfolioPreviewItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioPreviewViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ViewPortfolioPreviewItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioPreviewViewHolder(ViewPortfolioPreviewItemBinding viewPortfolioPreviewItemBinding) {
        super(viewPortfolioPreviewItemBinding.ColorUtils());
        Intrinsics.checkNotNullParameter(viewPortfolioPreviewItemBinding, "");
        this.binding = viewPortfolioPreviewItemBinding;
    }

    public final ViewPortfolioPreviewItemBinding getBinding() {
        ViewPortfolioPreviewItemBinding viewPortfolioPreviewItemBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            viewPortfolioPreviewItemBinding = this.binding;
            int i4 = 88 / 0;
        } else {
            viewPortfolioPreviewItemBinding = this.binding;
        }
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewPortfolioPreviewItemBinding;
    }
}
