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
public final class RotativeLoanPaymentOptionsItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final SomaCell IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private RotativeLoanPaymentOptionsItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCell;
    }

    public static RotativeLoanPaymentOptionsItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsItemBinding rotativeLoanPaymentOptionsItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.IEngagementSignalsCallbackDefault, viewGroup, false));
        int i4 = ColorUtils + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentOptionsItemBindingFlutterError;
        }
        throw null;
    }

    private static RotativeLoanPaymentOptionsItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.AudioAttributesImplBaseParcelizer;
            SomaCell somaCell = (SomaCell) ViewBindings.findChildViewById(view, i3);
            if (somaCell != null) {
                RotativeLoanPaymentOptionsItemBinding rotativeLoanPaymentOptionsItemBinding = new RotativeLoanPaymentOptionsItemBinding((ConstraintLayout) view, somaCell);
                int i4 = ColorUtilsCompanion + 117;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 74 / 0;
                }
                return rotativeLoanPaymentOptionsItemBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
