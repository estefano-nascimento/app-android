package br.com.xpinc.stock.trading.order.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderLoadingBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final CardView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final CardView IsEnabledMessage;
    public final ShimmerFrameLayout IsEnabledMessageCompanion;
    private final ShimmerFrameLayout Messages_gKt;
    public final CardView ToggleMessage;
    public final CardView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        return shimmerFrameLayoutFlutterError;
    }

    private StockTradingOrderLoadingBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6) {
        this.Messages_gKt = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = shimmerFrameLayout2;
        this.FlutterError = cardView;
        this.ColorUtilsCompanion = cardView2;
        this.IsEnabledMessage = cardView3;
        this.ColorUtils = cardView4;
        this.ToggleMessage = cardView5;
        this.WakelockPlusApi = cardView6;
    }

    public static StockTradingOrderLoadingBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        int i2 = R.id.ITrustedWebActivityCallbackStubProxy;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i2);
        if (cardView != null) {
            int i3 = WakelockPlusApiCompanion + 35;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ITrustedWebActivityCallback_Parcel;
            CardView cardView2 = (CardView) ViewBindings.findChildViewById(view, i2);
            if (cardView2 != null) {
                int i5 = WakelockPlusApiCompanion + 91;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.ITrustedWebActivityService;
                CardView cardView3 = (CardView) ViewBindings.findChildViewById(view, i2);
                if (cardView3 != null) {
                    i2 = R.id.INotificationSideChannel;
                    CardView cardView4 = (CardView) ViewBindings.findChildViewById(view, i2);
                    if (cardView4 != null) {
                        i2 = R.id.INotificationSideChannelDefault;
                        CardView cardView5 = (CardView) ViewBindings.findChildViewById(view, i2);
                        if (cardView5 != null) {
                            i2 = R.id.ITrustedWebActivityServiceStubProxy;
                            CardView cardView6 = (CardView) ViewBindings.findChildViewById(view, i2);
                            if (cardView6 != null) {
                                StockTradingOrderLoadingBinding stockTradingOrderLoadingBinding = new StockTradingOrderLoadingBinding(shimmerFrameLayout, shimmerFrameLayout, cardView, cardView2, cardView3, cardView4, cardView5, cardView6);
                                int i7 = WakelockPlusApiCompanion + 103;
                                ToggleMessageCompanion = i7 % 128;
                                if (i7 % 2 != 0) {
                                    int i8 = 5 / 0;
                                }
                                return stockTradingOrderLoadingBinding;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = this.Messages_gKt;
        int i4 = i3 + 75;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayout;
    }
}
