package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.databinding.ViewDynamicSingleCheckBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SingleCheckViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/databinding/ViewDynamicSingleCheckBinding;", "binding", "", "isAnswered", "<init>", "(Lbr/com/xp/dynamic/databinding/ViewDynamicSingleCheckBinding;Z)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicSingleCheckBinding;", "getBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicSingleCheckBinding;", "Z", "()Z", "setAnswered", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleCheckViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ViewDynamicSingleCheckBinding binding;
    private boolean isAnswered;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SingleCheckViewHolder(ViewDynamicSingleCheckBinding viewDynamicSingleCheckBinding, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z = false;
        }
        this(viewDynamicSingleCheckBinding, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCheckViewHolder(ViewDynamicSingleCheckBinding viewDynamicSingleCheckBinding, boolean z) {
        super(viewDynamicSingleCheckBinding.FlutterError());
        Intrinsics.checkNotNullParameter(viewDynamicSingleCheckBinding, "");
        this.binding = viewDynamicSingleCheckBinding;
        this.isAnswered = z;
    }

    public final void setAnswered(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.isAnswered = z;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
    }

    public final boolean isAnswered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isAnswered;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return z;
    }

    public final ViewDynamicSingleCheckBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ViewDynamicSingleCheckBinding viewDynamicSingleCheckBinding = this.binding;
        int i4 = i3 + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicSingleCheckBinding;
    }
}
