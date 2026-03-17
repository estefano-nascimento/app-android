package br.com.xpinc.acquisition.widgets.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.widgets.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class PdfViewerErrorBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    private final LinearLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PdfViewerErrorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, LinearLayout linearLayout3) {
        this.Messages_gKt = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaTextView;
        this.ColorUtils = somaTextView2;
        this.IsEnabledMessageCompanion = linearLayout3;
    }

    public static PdfViewerErrorBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i4 = R.id.IsEnabledMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                int i5 = ToggleMessage + 15;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                i4 = R.id.FlutterError;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    i4 = R.id.WakelockPlusApi;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                    if (linearLayout2 != null) {
                        return new PdfViewerErrorBinding(linearLayout, linearLayout, imageView, somaTextView, somaTextView2, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.Messages_gKt;
        int i4 = i3 + 91;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayout;
        }
        throw null;
    }
}
