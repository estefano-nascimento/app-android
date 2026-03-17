package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanActivationTermsTermsOfUseBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final SomaToolbar ColorUtils;
    public final NestedScrollView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaButton IsEnabledMessage;
    public final WebView IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutColorUtils = ColorUtils();
            int i3 = 80 / 0;
        } else {
            constraintLayoutColorUtils = ColorUtils();
        }
        int i4 = ToggleMessageCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ActivityRotativeLoanActivationTermsTermsOfUseBinding(ConstraintLayout constraintLayout, SomaButton somaButton, ConstraintLayout constraintLayout2, NestedScrollView nestedScrollView, WebView webView, SomaToolbar somaToolbar) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.FlutterError = constraintLayout2;
        this.ColorUtilsCompanion = nestedScrollView;
        this.IsEnabledMessageCompanion = webView;
        this.ColorUtils = somaToolbar;
    }

    public static ActivityRotativeLoanActivationTermsTermsOfUseBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(layoutInflater);
        }
        FlutterError(layoutInflater);
        throw null;
    }

    private static ActivityRotativeLoanActivationTermsTermsOfUseBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 61;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils;
    }

    private static ActivityRotativeLoanActivationTermsTermsOfUseBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = ToggleMessageCompanion + 41;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ITrustedWebActivityCallback_Parcel;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
            if (constraintLayout != null) {
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i2);
                if (nestedScrollView != null) {
                    int i5 = ToggleMessageCompanion + 57;
                    ToggleMessage = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplApi23;
                    WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
                    if (webView != null) {
                        int i7 = ToggleMessage + 29;
                        ToggleMessageCompanion = i7 % 128;
                        int i8 = i7 % 2;
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                        SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                        if (somaToolbar != null) {
                            ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding = new ActivityRotativeLoanActivationTermsTermsOfUseBinding((ConstraintLayout) view, somaButton, constraintLayout, nestedScrollView, webView, somaToolbar);
                            int i9 = ToggleMessage + 111;
                            ToggleMessageCompanion = i9 % 128;
                            int i10 = i9 % 2;
                            return activityRotativeLoanActivationTermsTermsOfUseBinding;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i3 + 11;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
