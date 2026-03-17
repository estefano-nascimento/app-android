package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionCheckboxTermViewBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinkText FlutterError;
    public final SomaCheckBox IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private AcquisitionCheckboxTermViewBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, SomaTextView somaTextView, LinkText linkText) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = somaCheckBox;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = linkText;
    }

    public static AcquisitionCheckboxTermViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 75;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        AcquisitionCheckboxTermViewBinding acquisitionCheckboxTermViewBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = IsEnabledMessage + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionCheckboxTermViewBindingIsEnabledMessage;
        }
        throw null;
    }

    private static AcquisitionCheckboxTermViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.IsEnabledMessageCompanion;
            SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i3);
            if (somaCheckBox != null) {
                i3 = R.id.ToggleMessage;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    i3 = R.id.ArtificialStackFrames;
                    LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
                    if (linkText != null) {
                        AcquisitionCheckboxTermViewBinding acquisitionCheckboxTermViewBinding = new AcquisitionCheckboxTermViewBinding((ConstraintLayout) view, somaCheckBox, somaTextView, linkText);
                        int i4 = ToggleMessageCompanion + 15;
                        IsEnabledMessage = i4 % 128;
                        int i5 = i4 % 2;
                        return acquisitionCheckboxTermViewBinding;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
