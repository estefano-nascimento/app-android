package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.push.R;
import com.github.barteksc.pdfviewer.PDFView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentPdfViewBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ConstraintLayout ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final PDFView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final SomaButton Messages_gKt;
    public final TextView ToggleMessage;
    public final ProgressBar ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentPdfViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, SomaButton somaButton3, ImageView imageView, PDFView pDFView, ProgressBar progressBar, ImageView imageView2, TextView textView, TextView textView2, SomaButton somaButton4) {
        this.ArtificialStackFrames = constraintLayout;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.IsEnabledMessageCompanion = somaButton3;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = pDFView;
        this.ToggleMessageCompanion = progressBar;
        this.WakelockPlusApi = imageView2;
        this.WakelockPlusApiCompanion = textView;
        this.ToggleMessage = textView2;
        this.Messages_gKt = somaButton4;
    }

    public static FragmentPdfViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FragmentPdfViewBinding fragmentPdfViewBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return fragmentPdfViewBindingFlutterError;
    }

    private static FragmentPdfViewBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            i4 = R.id.ColorUtilsCompanion;
            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i4);
            if (somaButton2 != null) {
                i4 = R.id.WakelockPlusApi;
                SomaButton somaButton3 = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton3 != null) {
                    i4 = R.id.CoroutineDebuggingKt;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                    if (imageView != null) {
                        int i5 = WakelockPlusApiCodec + 119;
                        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                        Object obj = null;
                        if (i5 % 2 == 0) {
                            i4 = R.id.IEngagementSignalsCallback;
                            PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i4);
                            if (pDFView != null) {
                                i4 = R.id.ICustomTabsServiceStubProxy;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i4);
                                if (progressBar != null) {
                                    i4 = R.id.IEngagementSignalsCallbackStubProxy;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i4);
                                    if (imageView2 != null) {
                                        i4 = R.id.ITrustedWebActivityCallback_Parcel;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                                        if (textView != null) {
                                            i4 = R.id.INotificationSideChannelDefault;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                                            if (textView2 != null) {
                                                int i6 = WakelockPlusApiCodec + 43;
                                                WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                                                if (i6 % 2 == 0) {
                                                    i4 = R.id.read;
                                                    SomaButton somaButton4 = (SomaButton) ViewBindings.findChildViewById(view, i4);
                                                    if (somaButton4 != null) {
                                                        return new FragmentPdfViewBinding((ConstraintLayout) view, somaButton, somaButton2, somaButton3, imageView, pDFView, progressBar, imageView2, textView, textView2, somaButton4);
                                                    }
                                                } else {
                                                    throw null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            obj.hashCode();
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ArtificialStackFrames;
        int i4 = i3 + 27;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
