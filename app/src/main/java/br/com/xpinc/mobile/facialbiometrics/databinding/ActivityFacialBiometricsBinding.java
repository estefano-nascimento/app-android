package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.camera.view.PreviewView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityFacialBiometricsBinding extends ViewDataBinding {
    public final ImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaXpFeedbackMessageView FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final SomaTextView ToggleMessage;

    @Bindable
    protected FacialBiometricsViewModel ToggleMessageCompanion;
    public final SomaLoadingButton WakelockPlusApi;
    public final ViewFlipper WakelockPlusApiCodec;
    public final PreviewView WakelockPlusApiCompanion;

    public abstract void ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel);

    protected ActivityFacialBiometricsBinding(Object obj, View view, ImageView imageView, SomaButton somaButton, ImageView imageView2, ImageView imageView3, SomaXpFeedbackMessageView somaXpFeedbackMessageView, SomaLoadingButton somaLoadingButton, LinearLayout linearLayout, SomaTextView somaTextView, PreviewView previewView, ViewFlipper viewFlipper) {
        super(obj, view, 5);
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtils = imageView2;
        this.IsEnabledMessage = imageView3;
        this.FlutterError = somaXpFeedbackMessageView;
        this.WakelockPlusApi = somaLoadingButton;
        this.Messages_gKt = linearLayout;
        this.ToggleMessage = somaTextView;
        this.WakelockPlusApiCompanion = previewView;
        this.WakelockPlusApiCodec = viewFlipper;
    }
}
