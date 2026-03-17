package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicOptionsFilterView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionsFilterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView;", Promotion.ACTION_VIEW, "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView;)V", "Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView;", "getView", "()Lbr/com/xp/dynamic/component/XPDynamicOptionsFilterView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final XPDynamicOptionsFilterView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionsFilterViewHolder(XPDynamicOptionsFilterView xPDynamicOptionsFilterView) {
        super(xPDynamicOptionsFilterView);
        Intrinsics.checkNotNullParameter(xPDynamicOptionsFilterView, "");
        this.view = xPDynamicOptionsFilterView;
    }

    public final XPDynamicOptionsFilterView getView() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        XPDynamicOptionsFilterView xPDynamicOptionsFilterView = this.view;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return xPDynamicOptionsFilterView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
