package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicBookTradingItemStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicBookItemTradingView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicBookTradingItemStockBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicBookTradingItemStockBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicBookItemTradingView extends LinearLayout {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewDynamicBookTradingItemStockBinding FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicBookItemTradingView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.FlutterError = (ViewDynamicBookTradingItemStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.IsEnabledMessageCompanion, this, true);
    }
}
