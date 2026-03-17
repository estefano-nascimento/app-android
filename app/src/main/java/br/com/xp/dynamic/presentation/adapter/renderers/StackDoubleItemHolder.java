package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicStackDoubleItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StackDoubleItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicStackDoubleItemBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicStackDoubleItemBinding;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicStackDoubleItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicStackDoubleItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StackDoubleItemHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ViewDynamicStackDoubleItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackDoubleItemHolder(ViewDynamicStackDoubleItemBinding viewDynamicStackDoubleItemBinding) {
        super(viewDynamicStackDoubleItemBinding.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(viewDynamicStackDoubleItemBinding, "");
        this.binding = viewDynamicStackDoubleItemBinding;
    }

    public final ViewDynamicStackDoubleItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ViewDynamicStackDoubleItemBinding viewDynamicStackDoubleItemBinding = this.binding;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicStackDoubleItemBinding;
    }
}
