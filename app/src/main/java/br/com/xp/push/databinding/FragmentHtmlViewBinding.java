package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.TermWebView;
import br.com.xp.push.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentHtmlViewBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout ArtificialStackFrames;
    public final ProgressBar ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final SomaButton IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final TermWebView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private FragmentHtmlViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, ProgressBar progressBar, SomaTextView somaTextView, TextView textView, TextView textView2, SomaTextView somaTextView2, TermWebView termWebView) {
        this.ArtificialStackFrames = constraintLayout;
        this.FlutterError = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtils = progressBar;
        this.WakelockPlusApi = somaTextView;
        this.WakelockPlusApiCompanion = textView;
        this.ToggleMessageCompanion = textView2;
        this.ToggleMessage = somaTextView2;
        this.Messages_gKt = termWebView;
    }

    public static FragmentHtmlViewBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FragmentHtmlViewBinding fragmentHtmlViewBindingFlutterError = FlutterError(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentHtmlViewBindingFlutterError;
        }
        throw null;
    }

    private static FragmentHtmlViewBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FragmentHtmlViewBinding fragmentHtmlViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.ToggleMessageCompanion, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return fragmentHtmlViewBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[PHI: r2
      0x008c: PHI (r2v14 android.widget.TextView) = (r2v13 android.widget.TextView), (r2v22 android.widget.TextView) binds: [B:27:0x0096, B:24:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.buttons.SomaButton) = (r2v2 com.xpinc.soma.buttons.SomaButton), (r2v24 com.xpinc.soma.buttons.SomaButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.push.databinding.FragmentHtmlViewBinding IsEnabledMessageCompanion(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.FragmentHtmlViewBinding.IsEnabledMessageCompanion(android.view.View):br.com.xp.push.databinding.FragmentHtmlViewBinding");
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ArtificialStackFrames;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return constraintLayout;
    }
}
