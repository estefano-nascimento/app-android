package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.XPUnderButton;
import br.com.xp.productoperations.R;
import com.github.barteksc.pdfviewer.PDFView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentInvestmentFlowPdfTermBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final TextView ColorUtils;
    public final XPUnderButton ColorUtilsCompanion;
    public final PDFView FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final SomaButton WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentInvestmentFlowPdfTermBinding(ConstraintLayout constraintLayout, XPUnderButton xPUnderButton, LinearLayout linearLayout, PDFView pDFView, ProgressBar progressBar, TextView textView, SomaButton somaButton) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtilsCompanion = xPUnderButton;
        this.IsEnabledMessageCompanion = linearLayout;
        this.FlutterError = pDFView;
        this.IsEnabledMessage = progressBar;
        this.ColorUtils = textView;
        this.WakelockPlusApi = somaButton;
    }

    public static FragmentInvestmentFlowPdfTermBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 43;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1;
            z = false;
        }
        return ColorUtils(layoutInflater.inflate(i, viewGroup, z));
    }

    private static FragmentInvestmentFlowPdfTermBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessageCompanion;
        XPUnderButton xPUnderButton = (XPUnderButton) ViewBindings.findChildViewById(view, i2);
        if (xPUnderButton != null) {
            int i3 = Messages_gKt + 53;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ICustomTabsCallbackStub;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.INotificationSideChannelStub;
                PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i2);
                if (pDFView != null) {
                    i2 = R.id.AudioAttributesCompatParcelizer;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                    if (progressBar != null) {
                        int i5 = ToggleMessageCompanion + 19;
                        Messages_gKt = i5 % 128;
                        int i6 = i5 % 2;
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView != null) {
                            int i7 = Messages_gKt + 97;
                            ToggleMessageCompanion = i7 % 128;
                            Object obj = null;
                            if (i7 % 2 == 0) {
                                throw null;
                            }
                            i2 = R.id.MediaMetadataCompat1;
                            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
                            if (somaButton != null) {
                                FragmentInvestmentFlowPdfTermBinding fragmentInvestmentFlowPdfTermBinding = new FragmentInvestmentFlowPdfTermBinding((ConstraintLayout) view, xPUnderButton, linearLayout, pDFView, progressBar, textView, somaButton);
                                int i8 = Messages_gKt + 67;
                                ToggleMessageCompanion = i8 % 128;
                                if (i8 % 2 != 0) {
                                    return fragmentInvestmentFlowPdfTermBinding;
                                }
                                obj.hashCode();
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i3 + 9;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
