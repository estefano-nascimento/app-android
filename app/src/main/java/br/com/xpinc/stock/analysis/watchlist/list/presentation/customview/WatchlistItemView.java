package br.com.xpinc.stock.analysis.watchlist.list.presentation.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ViewItemStockWatchlistBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0011\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/customview/WatchlistItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "param", "", "setShimmer", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;)V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;", "endListener", "setShimmerEndListener", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/ShimmerDrawable$EndListener;)V", "IsEnabledMessage", "()V", "Lbr/com/xpinc/stock/analysis/databinding/ViewItemStockWatchlistBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/databinding/ViewItemStockWatchlistBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/databinding/ViewItemStockWatchlistBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistItemView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewItemStockWatchlistBinding IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchlistItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.IsEnabledMessage = (ViewItemStockWatchlistBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.WakelockPlusApiCodec, this, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistItemView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 55;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 84 / 0;
            }
            int i5 = i2 + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 2;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void setShimmer(Shimmer param) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.WakelockPlusApi.IsEnabledMessageCompanion(param);
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setShimmerEndListener(ShimmerDrawable.EndListener endListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(endListener, "");
            this.IsEnabledMessage.WakelockPlusApi.setShimmerEndListener(endListener);
        } else {
            Intrinsics.checkNotNullParameter(endListener, "");
            this.IsEnabledMessage.WakelockPlusApi.setShimmerEndListener(endListener);
            throw null;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.WakelockPlusApi.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.WakelockPlusApi.IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final ViewItemStockWatchlistBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ViewItemStockWatchlistBinding viewItemStockWatchlistBinding = this.IsEnabledMessage;
        int i5 = i2 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return viewItemStockWatchlistBinding;
        }
        throw null;
    }
}
