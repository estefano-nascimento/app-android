package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaAssetCardActionHeaderViewBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final View ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaAssetCardTitleView IsEnabledMessageCompanion;

    private SomaAssetCardActionHeaderViewBinding(View view, LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView, SomaAssetCardTitleView somaAssetCardTitleView) {
        this.ColorUtils = view;
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = linearLayout2;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaAssetCardTitleView;
    }

    public static SomaAssetCardActionHeaderViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup);
        SomaAssetCardActionHeaderViewBinding somaAssetCardActionHeaderViewBindingFlutterError = FlutterError(viewGroup);
        int i4 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardActionHeaderViewBindingFlutterError;
    }

    private static SomaAssetCardActionHeaderViewBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            int i3 = Messages_gKt + 89;
            WakelockPlusApiCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            i2 = R.id.FlutterError;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout2 != null) {
                int i4 = Messages_gKt + 3;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                i2 = R.id.IsEnabledMessage;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    i2 = R.id.WakelockPlusApiCompanioncodec2;
                    SomaAssetCardTitleView somaAssetCardTitleView = (SomaAssetCardTitleView) ViewBindings.findChildViewById(view, i2);
                    if (somaAssetCardTitleView != null) {
                        SomaAssetCardActionHeaderViewBinding somaAssetCardActionHeaderViewBinding = new SomaAssetCardActionHeaderViewBinding(view, linearLayout, linearLayout2, somaTextView, somaAssetCardTitleView);
                        int i5 = Messages_gKt + 41;
                        WakelockPlusApiCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            return somaAssetCardActionHeaderViewBinding;
                        }
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
