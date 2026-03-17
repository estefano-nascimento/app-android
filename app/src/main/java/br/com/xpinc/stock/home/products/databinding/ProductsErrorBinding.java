package br.com.xpinc.stock.home.products.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductsErrorBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final CardView IsEnabledMessage;
    private final CardView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return cardViewIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ProductsErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = cardView;
        this.IsEnabledMessage = cardView2;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = somaTextView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        return new br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding(r1, r1, r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding IsEnabledMessageCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding.ToggleMessageCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L59
            r1 = r5
            androidx.cardview.widget.CardView r1 = (androidx.cardview.widget.CardView) r1
            int r2 = br.com.xpinc.stock.home.products.R.id.FlutterError
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r2)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L45
            int r2 = br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding.ToggleMessageCompanion
            int r2 = r2 + 65
            int r4 = r2 % 128
            br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding.FlutterError = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L35
            int r2 = br.com.xpinc.stock.home.products.R.id.WakelockPlusApiCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r2)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r4 = 91
            int r4 = r4 / 0
            if (r0 == 0) goto L45
            goto L3f
        L35:
            int r2 = br.com.xpinc.stock.home.products.R.id.WakelockPlusApiCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r2)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L45
        L3f:
            br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding r5 = new br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding
            r5.<init>(r1, r1, r3, r0)
            return r5
        L45:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        L59:
            r0 = r5
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            int r0 = br.com.xpinc.stock.home.products.R.id.FlutterError
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.home.products.databinding.ProductsErrorBinding");
    }

    private CardView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        CardView cardView = this.IsEnabledMessageCompanion;
        int i4 = i3 + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return cardView;
        }
        throw null;
    }
}
