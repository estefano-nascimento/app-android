package br.com.xpinc.widgets.tabbar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.widgets.tabbar.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewDependencyBottomSheetBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 68 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ViewDependencyBottomSheetBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaButton somaButton, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.ToggleMessage = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessage = somaTextView2;
        this.ColorUtils = somaTextView3;
    }

    public static ViewDependencyBottomSheetBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ViewDependencyBottomSheetBinding viewDependencyBottomSheetBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return viewDependencyBottomSheetBindingFlutterError;
    }

    private static ViewDependencyBottomSheetBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtils;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
        if (somaTextView != null) {
            i2 = R.id.ColorUtilsCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView != null) {
                i2 = R.id.IsEnabledMessage;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
                if (somaButton != null) {
                    int i3 = WakelockPlusApi + 7;
                    WakelockPlusApiCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    i2 = R.id.ToggleMessageCompanion;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        int i5 = WakelockPlusApi + 11;
                        WakelockPlusApiCompanion = i5 % 128;
                        if (i5 % 2 == 0) {
                            throw null;
                        }
                        i2 = R.id.Messages_gKt;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView3 != null) {
                            ViewDependencyBottomSheetBinding viewDependencyBottomSheetBinding = new ViewDependencyBottomSheetBinding((ConstraintLayout) view, somaTextView, appCompatImageView, somaButton, somaTextView2, somaTextView3);
                            int i6 = WakelockPlusApi + 49;
                            WakelockPlusApiCompanion = i6 % 128;
                            if (i6 % 2 != 0) {
                                return viewDependencyBottomSheetBinding;
                            }
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 97;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i2 + 105;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
