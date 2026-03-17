package br.com.xpinc.stock.home.products.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.products.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsFragmentBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final ConstraintLayout ColorUtils;
    public final ProductsErrorBinding ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ProductsLoadingBinding IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ProductsFragmentBinding(ConstraintLayout constraintLayout, ProductsErrorBinding productsErrorBinding, ProductsLoadingBinding productsLoadingBinding, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = productsErrorBinding;
        this.IsEnabledMessage = productsLoadingBinding;
        this.IsEnabledMessageCompanion = recyclerView;
        this.FlutterError = somaTextView;
    }

    public static ProductsFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        ProductsFragmentBinding productsFragmentBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.FlutterError : R.layout.FlutterError, viewGroup, false));
        int i3 = ToggleMessage + 1;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return productsFragmentBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ProductsFragmentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            int i5 = WakelockPlusApi + 9;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                ProductsErrorBinding.IsEnabledMessageCompanion(viewFindChildViewById);
                ViewBindings.findChildViewById(view, R.id.IsEnabledMessageCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ProductsErrorBinding productsErrorBindingIsEnabledMessageCompanion = ProductsErrorBinding.IsEnabledMessageCompanion(viewFindChildViewById);
            i4 = R.id.IsEnabledMessageCompanion;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                ProductsLoadingBinding productsLoadingBindingColorUtilsCompanion = ProductsLoadingBinding.ColorUtilsCompanion(viewFindChildViewById2);
                i4 = R.id.IsEnabledMessage;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                if (recyclerView != null) {
                    i4 = R.id.ToggleMessage;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView != null) {
                        ProductsFragmentBinding productsFragmentBinding = new ProductsFragmentBinding((ConstraintLayout) view, productsErrorBindingIsEnabledMessageCompanion, productsLoadingBindingColorUtilsCompanion, recyclerView, somaTextView);
                        int i6 = ToggleMessage + 105;
                        WakelockPlusApi = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 64 / 0;
                        }
                        return productsFragmentBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
