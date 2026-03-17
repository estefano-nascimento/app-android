package br.com.xpinc.stock.analysis.assetlist.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.analysis.assetlist.R;
import br.com.xpinc.stock.analysis.assetlist.databinding.StockAssetsListItemBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u000f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/view/StockAssetsListItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "param", "", "setShimmer", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;)V", "FlutterError", "()V", "Lbr/com/xpinc/stock/analysis/assetlist/databinding/StockAssetsListItemBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/assetlist/databinding/StockAssetsListItemBinding;", "()Lbr/com/xpinc/stock/analysis/assetlist/databinding/StockAssetsListItemBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockAssetsListItemView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final StockAssetsListItemBinding FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockAssetsListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.FlutterError = (StockAssetsListItemBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.IsEnabledMessage, this, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockAssetsListItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 13;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 121;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 % 4;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void setShimmer(Shimmer param) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessageCompanion(param);
        int i4 = FlutterError + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage();
        int i3 = FlutterError + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public final StockAssetsListItemBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        StockAssetsListItemBinding stockAssetsListItemBinding = this.FlutterError;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return stockAssetsListItemBinding;
    }
}
