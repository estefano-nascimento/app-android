package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionsFilterVmStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicOptionsFilterViewDataBinding;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterVmStockBinding;", "binding", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterVmStockBinding;", "getBinding", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterVmStockBinding;", "setBinding", "(Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicOptionsFilterVmStockBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicOptionsFilterViewDataBinding extends LinearLayout {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private ViewDynamicOptionsFilterVmStockBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicOptionsFilterViewDataBinding(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.binding = (ViewDynamicOptionsFilterVmStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, this, true);
    }

    public final void setBinding(ViewDynamicOptionsFilterVmStockBinding viewDynamicOptionsFilterVmStockBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicOptionsFilterVmStockBinding, "");
        this.binding = viewDynamicOptionsFilterVmStockBinding;
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    public final ViewDynamicOptionsFilterVmStockBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicOptionsFilterVmStockBinding viewDynamicOptionsFilterVmStockBinding = this.binding;
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return viewDynamicOptionsFilterVmStockBinding;
    }
}
