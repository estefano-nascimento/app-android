package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionTitlteValueLayoutBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = Messages_gKt + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 8 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private AcquisitionTitlteValueLayoutBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, ConstraintLayout constraintLayout2, SomaTextView somaTextView2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.FlutterError = somaTextView2;
    }

    public static AcquisitionTitlteValueLayoutBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 57;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ToggleMessage;
            z = true;
        } else {
            i = R.layout.ToggleMessage;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        AcquisitionTitlteValueLayoutBinding acquisitionTitlteValueLayoutBindingFlutterError = FlutterError(viewInflate);
        int i4 = Messages_gKt + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTitlteValueLayoutBindingFlutterError;
    }

    private static AcquisitionTitlteValueLayoutBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.WakelockPlusApiCompanioncodec2;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            int i3 = Messages_gKt + 123;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ICustomTabsCallback;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = WakelockPlusApi + 7;
                Messages_gKt = i5 % 128;
                if (i5 % 2 != 0) {
                    i2 = R.id.ICustomTabsCallbackDefault;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                    if (constraintLayout != null) {
                        i2 = R.id.ICustomTabsCallbackStub;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView2 != null) {
                            return new AcquisitionTitlteValueLayoutBinding((ConstraintLayout) view, appCompatImageView, somaTextView, constraintLayout, somaTextView2);
                        }
                    }
                } else {
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 107;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
