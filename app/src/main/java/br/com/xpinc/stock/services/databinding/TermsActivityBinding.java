package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;

/* JADX INFO: loaded from: classes4.dex */
public final class TermsActivityBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final LinearLayout ColorUtils;
    public final FeedbackStateLayoutIncludeBinding ColorUtilsCompanion;
    public final WebView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final NestedScrollView IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final SomaProgressView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private TermsActivityBinding(ConstraintLayout constraintLayout, SomaButton somaButton, WebView webView, NestedScrollView nestedScrollView, FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBinding, LinearLayout linearLayout, SomaProgressView somaProgressView) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.FlutterError = webView;
        this.IsEnabledMessageCompanion = nestedScrollView;
        this.ColorUtilsCompanion = feedbackStateLayoutIncludeBinding;
        this.ColorUtils = linearLayout;
        this.WakelockPlusApi = somaProgressView;
    }

    public static TermsActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsActivityBinding termsActivityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        int i5 = ToggleMessageCompanion + 99;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return termsActivityBindingIsEnabledMessage;
    }

    private static TermsActivityBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        ToggleMessage = i2 % 128;
        Object obj = null;
        TermsActivityBinding termsActivityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.ArtificialStackFrames : R.layout.ArtificialStackFrames, (ViewGroup) null, false));
        int i3 = ToggleMessage + 89;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return termsActivityBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static TermsActivityBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.ToggleMessage;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
        if (somaButton != null) {
            i3 = R.id.ArtificialStackFrames;
            WebView webView = (WebView) ViewBindings.findChildViewById(view, i3);
            if (webView != null) {
                int i4 = ToggleMessage + 53;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                i3 = R.id.WakelockPlusApiCompanioncodec2;
                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i3);
                if (nestedScrollView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id._BOUNDARY))) != null) {
                    FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBindingIsEnabledMessage = FeedbackStateLayoutIncludeBinding.IsEnabledMessage(viewFindChildViewById);
                    i3 = R.id.ICustomTabsCallbackStub;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
                    if (linearLayout != null) {
                        i3 = R.id.IPostMessageServiceDefault;
                        SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i3);
                        if (somaProgressView != null) {
                            TermsActivityBinding termsActivityBinding = new TermsActivityBinding((ConstraintLayout) view, somaButton, webView, nestedScrollView, feedbackStateLayoutIncludeBindingIsEnabledMessage, linearLayout, somaProgressView);
                            int i5 = ToggleMessage + 37;
                            ToggleMessageCompanion = i5 % 128;
                            if (i5 % 2 != 0) {
                                int i6 = 5 / 0;
                            }
                            return termsActivityBinding;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i3 + 93;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
