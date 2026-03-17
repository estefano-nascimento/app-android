package br.com.xpinc.stock.dynamic.component;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsItemStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/dynamic/component/XPDynamicNewsItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsItemStockBinding;", "ColorUtils", "Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsItemStockBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/dynamic/databinding/ViewDynamicNewsItemStockBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicNewsItemView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ViewDynamicNewsItemStockBinding ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicNewsItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.ColorUtilsCompanion = (ViewDynamicNewsItemStockBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApiCompanion, this, true);
    }

    public final ViewDynamicNewsItemStockBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ViewDynamicNewsItemStockBinding viewDynamicNewsItemStockBinding = this.ColorUtilsCompanion;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewDynamicNewsItemStockBinding;
    }
}
