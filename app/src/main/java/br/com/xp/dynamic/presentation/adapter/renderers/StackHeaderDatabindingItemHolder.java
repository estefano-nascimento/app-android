package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicStackHeaderDatabindingItemView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderDatabindingItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicStackHeaderDatabindingItemView;", Promotion.ACTION_VIEW, "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicStackHeaderDatabindingItemView;)V", "Lbr/com/xp/dynamic/component/XPDynamicStackHeaderDatabindingItemView;", "getView", "()Lbr/com/xp/dynamic/component/XPDynamicStackHeaderDatabindingItemView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StackHeaderDatabindingItemHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final XPDynamicStackHeaderDatabindingItemView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHeaderDatabindingItemHolder(XPDynamicStackHeaderDatabindingItemView xPDynamicStackHeaderDatabindingItemView) {
        super(xPDynamicStackHeaderDatabindingItemView);
        Intrinsics.checkNotNullParameter(xPDynamicStackHeaderDatabindingItemView, "");
        this.view = xPDynamicStackHeaderDatabindingItemView;
    }

    public final XPDynamicStackHeaderDatabindingItemView getView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        XPDynamicStackHeaderDatabindingItemView xPDynamicStackHeaderDatabindingItemView = this.view;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return xPDynamicStackHeaderDatabindingItemView;
    }
}
