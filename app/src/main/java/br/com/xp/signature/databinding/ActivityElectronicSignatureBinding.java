package br.com.xp.signature.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.keyboard.view.KeyboardView;
import br.com.xp.signature.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaEditText;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityElectronicSignatureBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final KeyboardView ColorUtilsCompanion;
    public final SomaEditText FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final Toolbar ToggleMessageCompanion;
    public final AppCompatTextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ActivityElectronicSignatureBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, ConstraintLayout constraintLayout2, SomaEditText somaEditText, KeyboardView keyboardView, AppCompatTextView appCompatTextView, Toolbar toolbar) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.ColorUtils = constraintLayout2;
        this.FlutterError = somaEditText;
        this.ColorUtilsCompanion = keyboardView;
        this.WakelockPlusApiCompanion = appCompatTextView;
        this.ToggleMessageCompanion = toolbar;
    }

    public static ActivityElectronicSignatureBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityElectronicSignatureBinding activityElectronicSignatureBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i3 = WakelockPlusApi + 55;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return activityElectronicSignatureBindingIsEnabledMessageCompanion;
    }

    private static ActivityElectronicSignatureBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
    }

    private static ActivityElectronicSignatureBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.FlutterError;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
            if (somaButton != null) {
                i3 = R.id.ColorUtilsCompanion;
                SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i3);
                if (somaButton2 != null) {
                    int i4 = WakelockPlusApi + 71;
                    ToggleMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        i3 = R.id.ColorUtils;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i3);
                        if (constraintLayout != null) {
                            i3 = R.id.IsEnabledMessage;
                            SomaEditText somaEditText = (SomaEditText) ViewBindings.findChildViewById(view, i3);
                            if (somaEditText != null) {
                                i3 = R.id.WakelockPlusApiCompanion;
                                KeyboardView keyboardView = (KeyboardView) ViewBindings.findChildViewById(view, i3);
                                if (keyboardView != null) {
                                    int i5 = WakelockPlusApi + 91;
                                    ToggleMessage = i5 % 128;
                                    if (i5 % 2 == 0) {
                                        i3 = R.id.ToggleMessageCompanion;
                                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i3);
                                        if (appCompatTextView != null) {
                                            i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                            Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i3);
                                            if (toolbar != null) {
                                                return new ActivityElectronicSignatureBinding((ConstraintLayout) view, somaButton, somaButton2, constraintLayout, somaEditText, keyboardView, appCompatTextView, toolbar);
                                            }
                                        }
                                    } else {
                                        obj.hashCode();
                                        throw null;
                                    }
                                }
                            }
                        }
                    } else {
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i4 = i3 + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return constraintLayout;
    }
}
