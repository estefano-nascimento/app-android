package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivitySignupBinding extends ViewDataBinding {
    public final SomaTextView ArtificialStackFrames;
    public final ViewSignupResultBinding ColorUtils;
    public final LinearLayoutCompat ColorUtilsCompanion;
    public final LinearLayoutCompat FlutterError;
    public final LinearLayoutCompat IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    public final LinearLayoutCompat Messages_gKt;
    public final SomaToolbar ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final SomaDialog WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaTextView WakelockPlusApiCompanioncodec2;

    protected ActivitySignupBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, ViewSignupResultBinding viewSignupResultBinding, LinearLayoutCompat linearLayoutCompat, LinearLayoutCompat linearLayoutCompat2, LinearLayoutCompat linearLayoutCompat3, LinearLayoutCompat linearLayoutCompat4, SomaTextView somaTextView, SomaTextView somaTextView2, SomaDialog somaDialog, SomaToolbar somaToolbar, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, ViewFlipper viewFlipper) {
        super(obj, view, 1);
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.ColorUtils = viewSignupResultBinding;
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.FlutterError = linearLayoutCompat2;
        this.IsEnabledMessage = linearLayoutCompat3;
        this.Messages_gKt = linearLayoutCompat4;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
        this.WakelockPlusApiCompanion = somaDialog;
        this.ToggleMessage = somaToolbar;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView3;
        this.WakelockPlusApiCodec = somaTextView4;
        this.ArtificialStackFrames = somaTextView5;
        this.WakelockPlusApiCompanioncodec2 = somaTextView6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = viewFlipper;
    }
}
