package br.com.xpinc.plugin.xpscanner.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.plugin.xpscanner.R;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;

/* JADX INFO: loaded from: classes2.dex */
public final class XpscannerCustomQrcodeReaderBinding implements ViewBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;
    public final Guideline ColorUtils;
    public final ImageButton ColorUtilsCompanion;
    public final Button FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final ImageButton IsEnabledMessageCompanion;
    public final ConstraintLayout Messages_gKt;
    public final ViewfinderView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final BarcodeView WakelockPlusApi;
    public final Guideline WakelockPlusApiCompanion;
    private final View WakelockPlusApiCompanionExternalSyntheticLambda1;

    private XpscannerCustomQrcodeReaderBinding(View view, LinearLayout linearLayout, ImageButton imageButton, ImageButton imageButton2, Button button, Guideline guideline, Guideline guideline2, TextView textView, ConstraintLayout constraintLayout, BarcodeView barcodeView, ViewfinderView viewfinderView) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = view;
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = imageButton;
        this.ColorUtilsCompanion = imageButton2;
        this.FlutterError = button;
        this.ColorUtils = guideline;
        this.WakelockPlusApiCompanion = guideline2;
        this.ToggleMessageCompanion = textView;
        this.Messages_gKt = constraintLayout;
        this.WakelockPlusApi = barcodeView;
        this.ToggleMessage = viewfinderView;
    }

    public static XpscannerCustomQrcodeReaderBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtilsCompanion;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
            if (linearLayout != null) {
                int i4 = WakelockPlusApiCodec + 61;
                ArtificialStackFrames = i4 % 128;
                if (i4 % 2 == 0) {
                    i3 = R.id.FlutterError;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i3);
                    if (imageButton != null) {
                        i3 = R.id.IsEnabledMessage;
                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i3);
                        if (imageButton2 != null) {
                            i3 = R.id.IsEnabledMessageCompanion;
                            Button button = (Button) ViewBindings.findChildViewById(view, i3);
                            if (button != null) {
                                int i5 = ArtificialStackFrames + 53;
                                WakelockPlusApiCodec = i5 % 128;
                                if (i5 % 2 != 0) {
                                    i3 = R.id.ToggleMessageCompanion;
                                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i3);
                                    if (guideline != null) {
                                        i3 = R.id.ToggleMessage;
                                        Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(view, i3);
                                        if (guideline2 != null) {
                                            i3 = R.id.WakelockPlusApi;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                                            if (textView != null) {
                                                i3 = R.id.WakelockPlusApiCompanion;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i3);
                                                if (constraintLayout != null) {
                                                    i3 = R.id.WakelockPlusApiCodec;
                                                    BarcodeView barcodeView = (BarcodeView) ViewBindings.findChildViewById(view, i3);
                                                    if (barcodeView != null) {
                                                        i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                                        ViewfinderView viewfinderView = (ViewfinderView) ViewBindings.findChildViewById(view, i3);
                                                        if (viewfinderView != null) {
                                                            return new XpscannerCustomQrcodeReaderBinding(view, linearLayout, imageButton, imageButton2, button, guideline, guideline2, textView, constraintLayout, barcodeView, viewfinderView);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    throw null;
                                }
                            }
                        }
                    }
                } else {
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        throw null;
    }
}
