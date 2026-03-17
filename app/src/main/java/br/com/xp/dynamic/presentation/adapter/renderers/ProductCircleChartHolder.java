package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ItemCircleChartProductBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductCircleChartHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ItemCircleChartProductBinding;", "binding", "<init>", "(Lbr/com/xp/dynamic/databinding/ItemCircleChartProductBinding;)V", "Lbr/com/xp/dynamic/databinding/ItemCircleChartProductBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ItemCircleChartProductBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductCircleChartHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ItemCircleChartProductBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductCircleChartHolder(ItemCircleChartProductBinding itemCircleChartProductBinding) {
        super(itemCircleChartProductBinding.ColorUtilsCompanion());
        Intrinsics.checkNotNullParameter(itemCircleChartProductBinding, "");
        this.binding = itemCircleChartProductBinding;
    }

    public final ItemCircleChartProductBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        ItemCircleChartProductBinding itemCircleChartProductBinding = this.binding;
        int i4 = i2 + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return itemCircleChartProductBinding;
        }
        obj.hashCode();
        throw null;
    }
}
