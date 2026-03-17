package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionPreviewWithButtonView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionPreviewWithButtonView;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionPreviewWithButtonView;)V", "ColorUtils", "Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionPreviewWithButtonView;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionPreviewWithButtonView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionPreviewWithButtonViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final XPDynamicOptionPreviewWithButtonView ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionPreviewWithButtonViewHolder(XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView) {
        super(xPDynamicOptionPreviewWithButtonView);
        Intrinsics.checkNotNullParameter(xPDynamicOptionPreviewWithButtonView, "");
        this.ColorUtilsCompanion = xPDynamicOptionPreviewWithButtonView;
    }

    public final XPDynamicOptionPreviewWithButtonView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        XPDynamicOptionPreviewWithButtonView xPDynamicOptionPreviewWithButtonView = this.ColorUtilsCompanion;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xPDynamicOptionPreviewWithButtonView;
    }
}
