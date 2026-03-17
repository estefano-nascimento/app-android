package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityUserStatusBinding extends ViewDataBinding {
    public final LinearLayout ArtificialStackFrames;
    public final SomaDialog ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaToolbar CoroutineDebuggingKt;
    public final SomaFeedback FlutterError;
    public final SomaDialog ICustomTabsCallback;
    public final SomaDialog ICustomTabsCallbackDefault;
    public final SomaDialog IsEnabledMessage;
    public final SomaDialog IsEnabledMessageCompanion;
    public final SomaFeedback Messages_gKt;
    public final SomaFeedback ToggleMessage;
    public final SomaFeedback ToggleMessageCompanion;
    public final SomaFeedback WakelockPlusApi;
    public final LinearLayout WakelockPlusApiCodec;
    public final SomaFeedback WakelockPlusApiCompanion;
    public final LinearLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final LinearLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final LinearLayout WakelockPlusApiCompanioncodec2;
    public final LinearLayout _BOUNDARY;

    @Bindable
    protected UserStatusViewModel _CREATION;

    public abstract void FlutterError(UserStatusViewModel userStatusViewModel);

    protected ActivityUserStatusBinding(Object obj, View view, SomaDialog somaDialog, SomaDialog somaDialog2, SomaDialog somaDialog3, LinkText linkText, SomaFeedback somaFeedback, SomaFeedback somaFeedback2, SomaFeedback somaFeedback3, SomaFeedback somaFeedback4, SomaFeedback somaFeedback5, SomaFeedback somaFeedback6, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, SomaDialog somaDialog4, SomaDialog somaDialog5, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.ColorUtils = somaDialog;
        this.IsEnabledMessage = somaDialog2;
        this.IsEnabledMessageCompanion = somaDialog3;
        this.ColorUtilsCompanion = linkText;
        this.FlutterError = somaFeedback;
        this.WakelockPlusApiCompanion = somaFeedback2;
        this.ToggleMessage = somaFeedback3;
        this.Messages_gKt = somaFeedback4;
        this.WakelockPlusApi = somaFeedback5;
        this.ToggleMessageCompanion = somaFeedback6;
        this.WakelockPlusApiCompanioncodec2 = linearLayout;
        this.WakelockPlusApiCodec = linearLayout2;
        this.ArtificialStackFrames = linearLayout3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = linearLayout4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = linearLayout5;
        this._BOUNDARY = linearLayout6;
        this.ICustomTabsCallback = somaDialog4;
        this.ICustomTabsCallbackDefault = somaDialog5;
        this.CoroutineDebuggingKt = somaToolbar;
    }
}
