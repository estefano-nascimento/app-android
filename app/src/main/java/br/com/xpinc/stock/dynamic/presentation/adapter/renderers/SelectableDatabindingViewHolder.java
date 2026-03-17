package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicSelectableDatabindingTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/SelectableDatabindingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicSelectableDatabindingTextView;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicSelectableDatabindingTextView;)V", "FlutterError", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicSelectableDatabindingTextView;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicSelectableDatabindingTextView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableDatabindingViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final XPDynamicSelectableDatabindingTextView FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableDatabindingViewHolder(XPDynamicSelectableDatabindingTextView xPDynamicSelectableDatabindingTextView) {
        super(xPDynamicSelectableDatabindingTextView);
        Intrinsics.checkNotNullParameter(xPDynamicSelectableDatabindingTextView, "");
        this.FlutterError = xPDynamicSelectableDatabindingTextView;
    }

    public final XPDynamicSelectableDatabindingTextView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        XPDynamicSelectableDatabindingTextView xPDynamicSelectableDatabindingTextView = this.FlutterError;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return xPDynamicSelectableDatabindingTextView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
