package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterViewDataBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolderDataBinding;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterViewDataBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterViewDataBinding;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterViewDataBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterViewDataBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterViewHolderDataBinding extends RecyclerView.ViewHolder {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XPDynamicOptionsFilterViewDataBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionsFilterViewHolderDataBinding(XPDynamicOptionsFilterViewDataBinding xPDynamicOptionsFilterViewDataBinding) {
        super(xPDynamicOptionsFilterViewDataBinding);
        Intrinsics.checkNotNullParameter(xPDynamicOptionsFilterViewDataBinding, "");
        this.ColorUtils = xPDynamicOptionsFilterViewDataBinding;
    }

    public final XPDynamicOptionsFilterViewDataBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        XPDynamicOptionsFilterViewDataBinding xPDynamicOptionsFilterViewDataBinding = this.ColorUtils;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return xPDynamicOptionsFilterViewDataBinding;
    }
}
