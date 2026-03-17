package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaAssetCardStampDescriptionViewBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final ImageView ColorUtils;
    private final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaAssetCardStampDescriptionViewBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView) {
        this.FlutterError = linearLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = somaTextView;
    }

    public static SomaAssetCardStampDescriptionViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        SomaAssetCardStampDescriptionViewBinding somaAssetCardStampDescriptionViewBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.ToggleMessageCompanion : R.layout.ToggleMessageCompanion, viewGroup, false));
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return somaAssetCardStampDescriptionViewBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static SomaAssetCardStampDescriptionViewBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ArtificialStackFrames;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                SomaAssetCardStampDescriptionViewBinding somaAssetCardStampDescriptionViewBinding = new SomaAssetCardStampDescriptionViewBinding((LinearLayout) view, imageView, somaTextView);
                int i5 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return somaAssetCardStampDescriptionViewBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
