package br.com.xpinc.stock.home.products.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.products.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsLoadingBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final View FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private ProductsLoadingBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view) {
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.FlutterError = view;
    }

    public static ProductsLoadingBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i3 = R.id.WakelockPlusApi;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                ProductsLoadingBinding productsLoadingBinding = new ProductsLoadingBinding(linearLayout, linearLayout, viewFindChildViewById);
                int i4 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return productsLoadingBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.WakelockPlusApi);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtils;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
