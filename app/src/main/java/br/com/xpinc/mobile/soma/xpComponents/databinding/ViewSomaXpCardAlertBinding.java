package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCardAlertBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final AppCompatImageView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = Messages_gKt + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return linearLayoutColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpCardAlertBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.FlutterError = linearLayout;
        this.ColorUtils = appCompatImageView;
        this.ColorUtilsCompanion = linearLayout2;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ViewSomaXpCardAlertBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCardAlertBinding viewSomaXpCardAlertBindingColorUtils = ColorUtils(viewInflate);
        int i4 = Messages_gKt + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return viewSomaXpCardAlertBindingColorUtils;
        }
        throw null;
    }

    private static ViewSomaXpCardAlertBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApi;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
        if (appCompatImageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i4 = R.id.ITrustedWebActivityCallbackDefault;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                i4 = R.id.IPostMessageServiceStub;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    ViewSomaXpCardAlertBinding viewSomaXpCardAlertBinding = new ViewSomaXpCardAlertBinding(linearLayout, appCompatImageView, linearLayout, somaTextView, somaTextView2);
                    int i5 = WakelockPlusApi + 109;
                    Messages_gKt = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 20 / 0;
                    }
                    return viewSomaXpCardAlertBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtils() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 83;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            linearLayout = this.FlutterError;
            int i4 = 19 / 0;
        } else {
            linearLayout = this.FlutterError;
        }
        int i5 = i2 + 15;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        throw null;
    }
}
