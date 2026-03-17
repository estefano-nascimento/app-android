package br.com.xpinc.mobile.commons.pdfviewer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.commons.pdfviewer.R;
import com.github.barteksc.pdfviewer.PDFView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityPdfviewerV2Binding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final LayoutIncomePermissionErrorBinding ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final PDFView IsEnabledMessageCompanion;
    public final ProgressBar Messages_gKt;
    public final SomaToolbar ToggleMessage;
    public final SomaProgressBar ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ActivityPdfviewerV2Binding(ConstraintLayout constraintLayout, SomaButton somaButton, ImageView imageView, ConstraintLayout constraintLayout2, LayoutIncomePermissionErrorBinding layoutIncomePermissionErrorBinding, PDFView pDFView, ProgressBar progressBar, SomaToolbar somaToolbar, SomaTextView somaTextView, SomaProgressBar somaProgressBar, ViewFlipper viewFlipper) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = layoutIncomePermissionErrorBinding;
        this.IsEnabledMessageCompanion = pDFView;
        this.Messages_gKt = progressBar;
        this.ToggleMessage = somaToolbar;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessageCompanion = somaProgressBar;
        this.WakelockPlusApi = viewFlipper;
    }

    public static ActivityPdfviewerV2Binding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ActivityPdfviewerV2Binding activityPdfviewerV2BindingColorUtils = ColorUtils(layoutInflater);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return activityPdfviewerV2BindingColorUtils;
        }
        throw null;
    }

    private static ActivityPdfviewerV2Binding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i2 % 128;
        ActivityPdfviewerV2Binding activityPdfviewerV2BindingColorUtils = ColorUtils(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i3 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return activityPdfviewerV2BindingColorUtils;
    }

    private static ActivityPdfviewerV2Binding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtilsCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            i2 = R.id.FlutterError;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                int i3 = ArtificialStackFrames + 39;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i2 = R.id.IsEnabledMessageCompanion;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById != null) {
                    LayoutIncomePermissionErrorBinding layoutIncomePermissionErrorBindingColorUtils = LayoutIncomePermissionErrorBinding.ColorUtils(viewFindChildViewById);
                    i2 = R.id.ToggleMessage;
                    PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i2);
                    if (pDFView != null) {
                        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
                        ArtificialStackFrames = i5 % 128;
                        Object obj = null;
                        if (i5 % 2 == 0) {
                            obj.hashCode();
                            throw null;
                        }
                        i2 = R.id.ToggleMessageCompanion;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i2);
                        if (progressBar != null) {
                            i2 = R.id.WakelockPlusApi;
                            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                            if (somaToolbar != null) {
                                int i6 = ArtificialStackFrames + 51;
                                WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                                int i7 = i6 % 2;
                                i2 = R.id.WakelockPlusApiCompanion;
                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                if (somaTextView != null) {
                                    i2 = R.id.ArtificialStackFrames;
                                    SomaProgressBar somaProgressBar = (SomaProgressBar) ViewBindings.findChildViewById(view, i2);
                                    if (somaProgressBar != null) {
                                        i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                        ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i2);
                                        if (viewFlipper != null) {
                                            ActivityPdfviewerV2Binding activityPdfviewerV2Binding = new ActivityPdfviewerV2Binding(constraintLayout, somaButton, imageView, constraintLayout, layoutIncomePermissionErrorBindingColorUtils, pDFView, progressBar, somaToolbar, somaTextView, somaProgressBar, viewFlipper);
                                            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
                                            ArtificialStackFrames = i8 % 128;
                                            if (i8 % 2 != 0) {
                                                return activityPdfviewerV2Binding;
                                            }
                                            obj.hashCode();
                                            throw null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
