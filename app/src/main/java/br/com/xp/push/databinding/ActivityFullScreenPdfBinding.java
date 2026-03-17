package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.push.R;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityFullScreenPdfBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final ProgressBar ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final Button IsEnabledMessage;
    public final PDFView IsEnabledMessageCompanion;
    public final TextView ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ActivityFullScreenPdfBinding(ConstraintLayout constraintLayout, Button button, ImageView imageView, ConstraintLayout constraintLayout2, PDFView pDFView, ProgressBar progressBar, TextView textView) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = button;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = constraintLayout2;
        this.IsEnabledMessageCompanion = pDFView;
        this.ColorUtils = progressBar;
        this.ToggleMessage = textView;
    }

    public static ActivityFullScreenPdfBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityFullScreenPdfBinding activityFullScreenPdfBindingFlutterError = FlutterError(layoutInflater);
        int i4 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return activityFullScreenPdfBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityFullScreenPdfBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        return IsEnabledMessage(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
    }

    private static ActivityFullScreenPdfBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanion;
        Button button = (Button) ViewBindings.findChildViewById(view, i4);
        if (button != null) {
            int i5 = Messages_gKt + 7;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.ToggleMessageCompanion;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i4 = R.id.IEngagementSignalsCallback;
                PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i4);
                if (pDFView != null) {
                    i4 = R.id.ICustomTabsServiceStubProxy;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i4);
                    if (progressBar != null) {
                        i4 = R.id.INotificationSideChannelDefault;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                        if (textView != null) {
                            return new ActivityFullScreenPdfBinding(constraintLayout, button, imageView, constraintLayout, pDFView, progressBar, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i5 = i3 + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
