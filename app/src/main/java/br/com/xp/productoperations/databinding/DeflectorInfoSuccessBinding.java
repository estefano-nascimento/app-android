package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class DeflectorInfoSuccessBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DeflectorInfoSuccessBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static DeflectorInfoSuccessBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DeflectorInfoSuccessBinding deflectorInfoSuccessBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return deflectorInfoSuccessBindingColorUtils;
    }

    private static DeflectorInfoSuccessBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.MediaBrowserCompatCallbackHandler;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            int i3 = FlutterError + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompat;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView2 != null) {
                DeflectorInfoSuccessBinding deflectorInfoSuccessBinding = new DeflectorInfoSuccessBinding((ConstraintLayout) view, somaTextView, somaTextView2);
                int i5 = FlutterError + 11;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return deflectorInfoSuccessBinding;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
