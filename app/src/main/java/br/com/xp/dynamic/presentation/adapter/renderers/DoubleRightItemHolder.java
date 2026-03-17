package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicDoubleRightItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/DoubleRightItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicDoubleRightItemBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicDoubleRightItemBinding;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicDoubleRightItemBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicDoubleRightItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DoubleRightItemHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ViewDynamicDoubleRightItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleRightItemHolder(ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBinding) {
        super(viewDynamicDoubleRightItemBinding.ColorUtilsCompanion());
        Intrinsics.checkNotNullParameter(viewDynamicDoubleRightItemBinding, "");
        this.binding = viewDynamicDoubleRightItemBinding;
    }

    public final ViewDynamicDoubleRightItemBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBinding = this.binding;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return viewDynamicDoubleRightItemBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
