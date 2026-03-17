package br.com.xpinc.stock.home.products.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.products.R;
import com.xpinc.soma.cells.cell.SomaCell;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsItemBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final SomaCell FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 37 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private ProductsItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaCell;
    }

    public static ProductsItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductsItemBinding productsItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = ColorUtils + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return productsItemBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ProductsItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        SomaCell somaCell = (SomaCell) ViewBindings.findChildViewById(view, i4);
        if (somaCell != null) {
            ProductsItemBinding productsItemBinding = new ProductsItemBinding((ConstraintLayout) view, somaCell);
            int i5 = ColorUtilsCompanion + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return productsItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
