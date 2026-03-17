package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class TradingCountCardLoadingBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final CardView ColorUtils;
    private final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutColorUtils;
    }

    private TradingCountCardLoadingBinding(ShimmerFrameLayout shimmerFrameLayout, CardView cardView) {
        this.FlutterError = shimmerFrameLayout;
        this.ColorUtils = cardView;
    }

    public static TradingCountCardLoadingBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IMediaSession;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i4);
        if (cardView != null) {
            TradingCountCardLoadingBinding tradingCountCardLoadingBinding = new TradingCountCardLoadingBinding((ShimmerFrameLayout) view, cardView);
            int i5 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return tradingCountCardLoadingBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
