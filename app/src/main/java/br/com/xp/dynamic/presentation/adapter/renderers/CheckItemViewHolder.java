package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicCheckItemView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/CheckItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicCheckItemView;", Promotion.ACTION_VIEW, "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicCheckItemView;)V", "Lbr/com/xp/dynamic/component/XPDynamicCheckItemView;", "getView", "()Lbr/com/xp/dynamic/component/XPDynamicCheckItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CheckItemViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPDynamicCheckItemView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckItemViewHolder(XPDynamicCheckItemView xPDynamicCheckItemView) {
        super(xPDynamicCheckItemView);
        Intrinsics.checkNotNullParameter(xPDynamicCheckItemView, "");
        this.view = xPDynamicCheckItemView;
    }

    public final XPDynamicCheckItemView getView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XPDynamicCheckItemView xPDynamicCheckItemView = this.view;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return xPDynamicCheckItemView;
    }
}
