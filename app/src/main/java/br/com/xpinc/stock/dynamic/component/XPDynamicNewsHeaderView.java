package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsHeaderStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicNewsHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsHeaderStockBinding;", "ColorUtils", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsHeaderStockBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsHeaderStockBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicNewsHeaderView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ViewDynamicNewsHeaderStockBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicNewsHeaderView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.ColorUtils = (ViewDynamicNewsHeaderStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.Messages_gKt, this, true);
    }

    public final ViewDynamicNewsHeaderStockBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ViewDynamicNewsHeaderStockBinding viewDynamicNewsHeaderStockBinding = this.ColorUtils;
        int i4 = i3 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicNewsHeaderStockBinding;
        }
        obj.hashCode();
        throw null;
    }
}
