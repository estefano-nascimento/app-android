package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockAssetsListLoadingStateBinding extends ViewDataBinding {
    public final CardView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;
    public final CardView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;
    public final CardView Messages_gKt;
    public final CardView ToggleMessage;
    public final CardView ToggleMessageCompanion;
    public final CardView WakelockPlusApi;
    public final CardView WakelockPlusApiCompanion;
    public final CardView WakelockPlusApiCompanionExternalSyntheticLambda1;

    protected StockAssetsListLoadingStateBinding(Object obj, View view, ShimmerFrameLayout shimmerFrameLayout, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6, CardView cardView7, CardView cardView8, CardView cardView9, CardView cardView10) {
        super(obj, view, 0);
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessage = cardView;
        this.ColorUtilsCompanion = cardView2;
        this.ColorUtils = cardView3;
        this.IsEnabledMessageCompanion = cardView4;
        this.WakelockPlusApiCompanion = cardView5;
        this.ToggleMessageCompanion = cardView6;
        this.WakelockPlusApi = cardView7;
        this.ToggleMessage = cardView8;
        this.Messages_gKt = cardView9;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cardView10;
    }
}
