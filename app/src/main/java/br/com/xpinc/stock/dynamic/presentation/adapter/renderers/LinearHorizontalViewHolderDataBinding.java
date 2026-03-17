package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/LinearHorizontalViewHolderDataBinding;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding;", "FlutterError", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinearHorizontalViewHolderDataBinding extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XPLinearHorizontalViewRendererDataBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearHorizontalViewHolderDataBinding(XPLinearHorizontalViewRendererDataBinding xPLinearHorizontalViewRendererDataBinding) {
        super(xPLinearHorizontalViewRendererDataBinding);
        Intrinsics.checkNotNullParameter(xPLinearHorizontalViewRendererDataBinding, "");
        this.ColorUtils = xPLinearHorizontalViewRendererDataBinding;
    }

    public final XPLinearHorizontalViewRendererDataBinding FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        XPLinearHorizontalViewRendererDataBinding xPLinearHorizontalViewRendererDataBinding = this.ColorUtils;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return xPLinearHorizontalViewRendererDataBinding;
        }
        throw null;
    }
}
