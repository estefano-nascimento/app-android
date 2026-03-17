package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionIconValueViewBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final SomaTextView ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 58 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private AcquisitionIconValueViewBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static AcquisitionIconValueViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionIconValueViewBinding acquisitionIconValueViewBindingFlutterError = FlutterError(viewInflate);
        int i4 = ColorUtils + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionIconValueViewBindingFlutterError;
    }

    private static AcquisitionIconValueViewBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.WakelockPlusApiCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
            if (appCompatImageView != null) {
                int i4 = IsEnabledMessage + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.WakelockPlusApi;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    return new AcquisitionIconValueViewBinding((LinearLayout) view, appCompatImageView, somaTextView);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.FlutterError;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return linearLayout;
    }
}
