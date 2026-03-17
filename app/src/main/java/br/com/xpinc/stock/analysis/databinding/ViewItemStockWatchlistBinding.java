package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewItemStockWatchlistBinding extends ViewDataBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static int _CREATION;
    public final SomaTextView ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final View ICustomTabsCallback;
    public final FrameLayout IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    @Bindable
    protected ExchangeItemVO Messages_gKt;
    public final AppCompatImageView ToggleMessage;

    @Bindable
    protected ActionControl ToggleMessageCompanion;
    public final ShimmerFrameLayout WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final ConstraintLayout WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaTextView WakelockPlusApiCompanioncodec2;

    public abstract void ColorUtils(ExchangeItemVO exchangeItemVO);

    public abstract void FlutterError(ActionControl actionControl);

    protected ViewItemStockWatchlistBinding(Object obj, View view, SomaButton somaButton, SomaButton somaButton2, CardView cardView, FrameLayout frameLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, View view2) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
        this.FlutterError = cardView;
        this.IsEnabledMessage = frameLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.WakelockPlusApiCompanion = constraintLayout;
        this.WakelockPlusApi = shimmerFrameLayout;
        this.ToggleMessage = appCompatImageView2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView2;
        this.ArtificialStackFrames = somaTextView3;
        this.WakelockPlusApiCompanioncodec2 = somaTextView4;
        this.WakelockPlusApiCodec = somaTextView5;
        this.ICustomTabsCallback = view2;
    }

    public final ExchangeItemVO FlutterError() {
        int i = 2 % 2;
        int i2 = _CREATION + 47;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        ExchangeItemVO exchangeItemVO = this.Messages_gKt;
        int i5 = i3 + 109;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return exchangeItemVO;
    }
}
