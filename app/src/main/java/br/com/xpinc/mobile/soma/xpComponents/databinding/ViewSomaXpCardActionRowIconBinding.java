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
public final class ViewSomaXpCardActionRowIconBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ToggleMessage + 117;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return linearLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ViewSomaXpCardActionRowIconBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = linearLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.IsEnabledMessage = appCompatImageView2;
        this.FlutterError = linearLayout2;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ViewSomaXpCardActionRowIconBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCardActionRowIconBinding viewSomaXpCardActionRowIconBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = ToggleMessage + 43;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpCardActionRowIconBindingIsEnabledMessageCompanion;
    }

    private static ViewSomaXpCardActionRowIconBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessage;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            int i3 = Messages_gKt + 83;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.WakelockPlusApi;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView2 != null) {
                int i5 = Messages_gKt + 111;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                LinearLayout linearLayout = (LinearLayout) view;
                i2 = R.id.ITrustedWebActivityCallbackDefault;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    i2 = R.id.IPostMessageServiceStub;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        ViewSomaXpCardActionRowIconBinding viewSomaXpCardActionRowIconBinding = new ViewSomaXpCardActionRowIconBinding(linearLayout, appCompatImageView, appCompatImageView2, linearLayout, somaTextView, somaTextView2);
                        int i7 = ToggleMessage + 83;
                        Messages_gKt = i7 % 128;
                        int i8 = i7 % 2;
                        return viewSomaXpCardActionRowIconBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        throw null;
    }
}
