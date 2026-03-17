package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.controllers.SomaPageControl;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityRedemptionDeflectorSuccessBinding extends ViewDataBinding {
    public final LinearLayout ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final SomaCellItemView ColorUtilsCompanion;
    public final ConstraintLayout CoroutineDebuggingKt;
    public final SomaCellItemView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaPageControl IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    @Bindable
    protected SuccessDeflectorViewModel WakelockPlusApiCodec;
    public final SomaFeedback WakelockPlusApiCompanion;
    public final RecyclerView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ShimmerFrameLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final LinkText WakelockPlusApiCompanioncodec2;
    public final SomaToolbar _BOUNDARY;

    public abstract void ColorUtils(SuccessDeflectorViewModel successDeflectorViewModel);

    protected ActivityRedemptionDeflectorSuccessBinding(Object obj, View view, SomaPageControl somaPageControl, SomaButton somaButton, SomaCellItemView somaCellItemView, SomaCellItemView somaCellItemView2, SomaTextView somaTextView, SomaTextView somaTextView2, View view2, View view3, SomaFeedback somaFeedback, SomaTextView somaTextView3, LinearLayout linearLayout, LinkText linkText, RecyclerView recyclerView, ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaPageControl;
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = somaCellItemView;
        this.FlutterError = somaCellItemView2;
        this.IsEnabledMessage = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.ToggleMessageCompanion = view2;
        this.ToggleMessage = view3;
        this.WakelockPlusApiCompanion = somaFeedback;
        this.Messages_gKt = somaTextView3;
        this.ArtificialStackFrames = linearLayout;
        this.WakelockPlusApiCompanioncodec2 = linkText;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = recyclerView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = shimmerFrameLayout;
        this.CoroutineDebuggingKt = constraintLayout;
        this._BOUNDARY = somaToolbar;
    }
}
