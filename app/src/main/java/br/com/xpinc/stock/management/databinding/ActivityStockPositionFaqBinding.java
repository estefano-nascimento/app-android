package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityStockPositionFaqBinding extends ViewDataBinding {
    public final SomaTextView ArtificialStackFrames;
    public final SomaTextView ColorUtils;

    @Bindable
    protected StockPositionFaqViewModel ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaToolbar WakelockPlusApiCompanionExternalSyntheticLambda0;

    public abstract void ColorUtils(StockPositionFaqViewModel stockPositionFaqViewModel);

    protected ActivityStockPositionFaqBinding(Object obj, View view, View view2, View view3, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7, SomaTextView somaTextView8, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = view2;
        this.IsEnabledMessage = view3;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.WakelockPlusApi = somaTextView4;
        this.Messages_gKt = somaTextView5;
        this.ToggleMessageCompanion = somaTextView6;
        this.WakelockPlusApiCompanion = somaTextView7;
        this.ArtificialStackFrames = somaTextView8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaToolbar;
    }
}
