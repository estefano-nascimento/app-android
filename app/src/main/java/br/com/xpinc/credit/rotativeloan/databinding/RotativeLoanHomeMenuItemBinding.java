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
public final class RotativeLoanHomeMenuItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaCell ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private RotativeLoanHomeMenuItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = somaCell;
    }

    public static RotativeLoanHomeMenuItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeMenuItemBinding rotativeLoanHomeMenuItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsCallback_Parcel, viewGroup, false));
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeMenuItemBindingColorUtils;
    }

    private static RotativeLoanHomeMenuItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
        SomaCell somaCell = (SomaCell) ViewBindings.findChildViewById(view, i4);
        if (somaCell != null) {
            RotativeLoanHomeMenuItemBinding rotativeLoanHomeMenuItemBinding = new RotativeLoanHomeMenuItemBinding((ConstraintLayout) view, somaCell);
            int i5 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 21 / 0;
            }
            return rotativeLoanHomeMenuItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return constraintLayout;
    }
}
