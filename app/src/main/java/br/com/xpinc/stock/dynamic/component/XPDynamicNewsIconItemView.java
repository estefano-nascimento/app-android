package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsIconItemStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicNewsIconItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsIconItemStockBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsIconItemStockBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsIconItemStockBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicNewsIconItemView extends ConstraintLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewDynamicNewsIconItemStockBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicNewsIconItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.ColorUtils = (ViewDynamicNewsIconItemStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApi, this, true);
    }

    public final ViewDynamicNewsIconItemStockBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
