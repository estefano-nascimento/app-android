package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cells.cell.SomaCell;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageMenuItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaCell ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private RotativeLoanActivationLandingPageMenuItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = somaCell;
    }

    public static RotativeLoanActivationLandingPageMenuItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageMenuItemBinding rotativeLoanActivationLandingPageMenuItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationLandingPageMenuItemBindingColorUtils;
    }

    private static RotativeLoanActivationLandingPageMenuItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IconCompatParcelizer;
        SomaCell somaCell = (SomaCell) ViewBindings.findChildViewById(view, i4);
        if (somaCell != null) {
            RotativeLoanActivationLandingPageMenuItemBinding rotativeLoanActivationLandingPageMenuItemBinding = new RotativeLoanActivationLandingPageMenuItemBinding((ConstraintLayout) view, somaCell);
            int i5 = IsEnabledMessageCompanion + 59;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return rotativeLoanActivationLandingPageMenuItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
