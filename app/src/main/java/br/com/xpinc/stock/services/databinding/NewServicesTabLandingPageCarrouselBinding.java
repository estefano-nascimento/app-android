package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.services.R;
import br.com.xpinc.stock.widget.card.ProductCard;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageCarrouselBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final ProductCard FlutterError;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return linearLayoutColorUtilsCompanion;
    }

    private NewServicesTabLandingPageCarrouselBinding(LinearLayout linearLayout, ProductCard productCard) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.FlutterError = productCard;
    }

    public static NewServicesTabLandingPageCarrouselBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return FlutterError(layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        r4 = 7 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = new br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding((android.widget.LinearLayout) r4, r2);
        r4 = br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.IsEnabledMessage + 3;
        br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.ColorUtilsCompanion = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.IsEnabledMessage
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xpinc.stock.widget.card.ProductCard r2 = (br.com.xpinc.stock.widget.card.ProductCard) r2
            r3 = 21
            int r3 = r3 / 0
            if (r2 == 0) goto L3d
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xpinc.stock.widget.card.ProductCard r2 = (br.com.xpinc.stock.widget.card.ProductCard) r2
            if (r2 == 0) goto L3d
        L27:
            br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding r1 = new br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.IsEnabledMessage
            int r4 = r4 + 3
            int r2 = r4 % 128
            br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.ColorUtilsCompanion = r2
            int r4 = r4 % r0
            if (r4 != 0) goto L3c
            r4 = 7
            int r4 = r4 / 0
        L3c:
            return r1
        L3d:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding.FlutterError(android.view.View):br.com.xpinc.stock.services.databinding.NewServicesTabLandingPageCarrouselBinding");
    }

    public final LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i4 = i3 + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayout;
        }
        obj.hashCode();
        throw null;
    }
}
