package br.com.xpinc.stock.trading.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentStockOrderLoadingStateBinding extends ViewDataBinding {
    public final ShimmerFrameLayout FlutterError;
    public final View IsEnabledMessageCompanion;

    protected FragmentStockOrderLoadingStateBinding(Object obj, View view, ShimmerFrameLayout shimmerFrameLayout, View view2) {
        super(obj, view, 0);
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = view2;
    }
}
