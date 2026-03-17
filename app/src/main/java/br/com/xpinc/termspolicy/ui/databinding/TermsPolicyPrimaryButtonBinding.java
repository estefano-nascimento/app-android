package br.com.xpinc.termspolicy.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.termspolicy.ui.R;

/* JADX INFO: loaded from: classes9.dex */
public final class TermsPolicyPrimaryButtonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final FrameLayout ColorUtilsCompanion;
    public final ProgressBar FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final Button IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private TermsPolicyPrimaryButtonBinding(FrameLayout frameLayout, Button button, FrameLayout frameLayout2, ProgressBar progressBar) {
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessageCompanion = button;
        this.IsEnabledMessage = frameLayout2;
        this.FlutterError = progressBar;
    }

    public static TermsPolicyPrimaryButtonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyPrimaryButtonBinding termsPolicyPrimaryButtonBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ColorUtils + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyPrimaryButtonBindingFlutterError;
    }

    private static TermsPolicyPrimaryButtonBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        TermsPolicyPrimaryButtonBinding termsPolicyPrimaryButtonBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return termsPolicyPrimaryButtonBindingColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private static TermsPolicyPrimaryButtonBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        Button button = (Button) ViewBindings.findChildViewById(view, i4);
        if (button != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            int i5 = R.id.ToggleMessage;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i5);
            if (progressBar != null) {
                TermsPolicyPrimaryButtonBinding termsPolicyPrimaryButtonBinding = new TermsPolicyPrimaryButtonBinding(frameLayout, button, frameLayout, progressBar);
                int i6 = WakelockPlusApiCompanion + 37;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return termsPolicyPrimaryButtonBinding;
            }
            i4 = i5;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private FrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
