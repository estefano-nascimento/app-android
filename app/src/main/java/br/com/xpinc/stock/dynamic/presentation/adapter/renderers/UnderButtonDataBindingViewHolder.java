package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPUnderButtonDataBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPUnderButtonDataBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPUnderButtonDataBinding;)V", "FlutterError", "Lbr/com/xpinc/stock/dynamic/component/XPUnderButtonDataBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/dynamic/component/XPUnderButtonDataBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnderButtonDataBindingViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XPUnderButtonDataBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderButtonDataBindingViewHolder(XPUnderButtonDataBinding xPUnderButtonDataBinding) {
        super(xPUnderButtonDataBinding);
        Intrinsics.checkNotNullParameter(xPUnderButtonDataBinding, "");
        this.ColorUtils = xPUnderButtonDataBinding;
    }

    public final XPUnderButtonDataBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPUnderButtonDataBinding xPUnderButtonDataBinding = this.ColorUtils;
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xPUnderButtonDataBinding;
    }
}
