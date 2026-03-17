package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cards.SomaCardProduct;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeOptionsItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final SomaCardProduct ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private RotativeLoanHomeOptionsItemBinding(ConstraintLayout constraintLayout, SomaCardProduct somaCardProduct) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaCardProduct;
    }

    public static RotativeLoanHomeOptionsItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeOptionsItemBinding rotativeLoanHomeOptionsItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ICustomTabsService, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeOptionsItemBindingColorUtils;
    }

    private static RotativeLoanHomeOptionsItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessageCompanion;
        SomaCardProduct somaCardProduct = (SomaCardProduct) ViewBindings.findChildViewById(view, i4);
        if (somaCardProduct != null) {
            RotativeLoanHomeOptionsItemBinding rotativeLoanHomeOptionsItemBinding = new RotativeLoanHomeOptionsItemBinding((ConstraintLayout) view, somaCardProduct);
            int i5 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return rotativeLoanHomeOptionsItemBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
