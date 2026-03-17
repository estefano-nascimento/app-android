package br.com.xpinc.commons.xpuzzle.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.commons.xpuzzle.components.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes7.dex */
public final class LayoutSomaDialogButtonsBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaButton ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaButton IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private LayoutSomaDialogButtonsBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = somaButton2;
    }

    public static LayoutSomaDialogButtonsBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LayoutSomaDialogButtonsBinding layoutSomaDialogButtonsBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = ColorUtils + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return layoutSomaDialogButtonsBindingIsEnabledMessage;
        }
        throw null;
    }

    private static LayoutSomaDialogButtonsBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ColorUtils;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = IsEnabledMessageCompanion + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.FlutterError;
            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i2);
            if (somaButton2 != null) {
                LayoutSomaDialogButtonsBinding layoutSomaDialogButtonsBinding = new LayoutSomaDialogButtonsBinding((ConstraintLayout) view, somaButton, somaButton2);
                int i5 = ColorUtils + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return layoutSomaDialogButtonsBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            constraintLayout = this.FlutterError;
            int i4 = 52 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
