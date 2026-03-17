package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityFeedbackBinding extends ViewDataBinding {
    public final ImageView ColorUtils;

    @Bindable
    protected FeedbackActivityViewModel ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final SomaFeedback IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaToolbar ToggleMessage;
    public final SomaDialog ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    public abstract void ColorUtils(FeedbackActivityViewModel feedbackActivityViewModel);

    protected ActivityFeedbackBinding(Object obj, View view, SomaFeedback somaFeedback, ImageView imageView, SomaLoadingButton somaLoadingButton, SomaButton somaButton, SomaDialog somaDialog, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaFeedback;
        this.ColorUtils = imageView;
        this.FlutterError = somaLoadingButton;
        this.IsEnabledMessageCompanion = somaButton;
        this.ToggleMessageCompanion = somaDialog;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.ToggleMessage = somaToolbar;
    }
}
