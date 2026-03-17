package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class StockAssetsListItemBinding extends ViewDataBinding {
    public final CardView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ShimmerFrameLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    public final View WakelockPlusApiCompanionExternalSyntheticLambda0;

    protected StockAssetsListItemBinding(Object obj, View view, CardView cardView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, View view2) {
        super(obj, view, 0);
        this.ColorUtils = cardView;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.ColorUtilsCompanion = appCompatImageView2;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
        this.WakelockPlusApiCompanion = somaTextView4;
        this.ToggleMessage = somaTextView5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = view2;
    }
}
