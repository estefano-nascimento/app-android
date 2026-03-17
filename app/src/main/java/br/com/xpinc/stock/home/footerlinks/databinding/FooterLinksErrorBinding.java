package br.com.xpinc.stock.home.footerlinks.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksErrorBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    public final ImageView ColorUtilsCompanion;
    public final CardView FlutterError;
    private final CardView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        CardView cardViewColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            cardViewColorUtils = ColorUtils();
            int i3 = 82 / 0;
        } else {
            cardViewColorUtils = ColorUtils();
        }
        int i4 = ColorUtils + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cardViewColorUtils;
    }

    private FooterLinksErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessage = cardView;
        this.FlutterError = cardView2;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r4 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        r6 = new br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding(r1, r1, r3, r4);
        r1 = br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ColorUtils + 39;
        br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ToggleMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding IsEnabledMessage(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r6
            androidx.cardview.widget.CardView r1 = (androidx.cardview.widget.CardView) r1
            int r2 = br.com.xpinc.stock.home.footerlinks.R.id.FlutterError
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L43
            int r2 = br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ColorUtils
            int r2 = r2 + 9
            int r4 = r2 % 128
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ToggleMessageCompanion = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L2a
            int r2 = br.com.xpinc.stock.home.footerlinks.R.id.WakelockPlusApi
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 55
            int r5 = r5 / 0
            if (r4 == 0) goto L43
            goto L34
        L2a:
            int r2 = br.com.xpinc.stock.home.footerlinks.R.id.WakelockPlusApi
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L43
        L34:
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding r6 = new br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding
            r6.<init>(r1, r1, r3, r4)
            int r1 = br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ColorUtils
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            return r6
        L43:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding");
    }

    private CardView ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        CardView cardView = this.IsEnabledMessage;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardView;
    }
}
