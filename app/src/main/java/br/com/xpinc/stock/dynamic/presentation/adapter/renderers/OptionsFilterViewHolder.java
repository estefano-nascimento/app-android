package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView;)V", "FlutterError", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterView;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XPDynamicOptionsFilterView IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionsFilterViewHolder(XPDynamicOptionsFilterView xPDynamicOptionsFilterView) {
        super(xPDynamicOptionsFilterView);
        Intrinsics.checkNotNullParameter(xPDynamicOptionsFilterView, "");
        this.IsEnabledMessageCompanion = xPDynamicOptionsFilterView;
    }

    public final XPDynamicOptionsFilterView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        XPDynamicOptionsFilterView xPDynamicOptionsFilterView = this.IsEnabledMessageCompanion;
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xPDynamicOptionsFilterView;
    }
}
