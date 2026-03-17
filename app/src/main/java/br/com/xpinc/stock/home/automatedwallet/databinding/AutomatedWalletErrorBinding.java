package br.com.xpinc.stock.home.automatedwallet.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletErrorBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final CardView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return cardViewColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AutomatedWalletErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtils = cardView;
        this.ColorUtilsCompanion = cardView2;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = somaTextView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r4 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        r6 = new br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding(r1, r1, r3, r4);
        r1 = br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.ToggleMessage + 1;
        br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding ColorUtils(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            r1 = r6
            androidx.cardview.widget.CardView r1 = (androidx.cardview.widget.CardView) r1
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.ColorUtils
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L4a
            int r2 = br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.ToggleMessage
            int r2 = r2 + 75
            int r4 = r2 % 128
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.IsEnabledMessage = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L2a
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.ToggleMessageCompanion
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 27
            int r5 = r5 / 0
            if (r4 == 0) goto L4a
            goto L34
        L2a:
            int r2 = br.com.xpinc.stock.home.automatedwallet.R.id.ToggleMessageCompanion
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r2)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L4a
        L34:
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding r6 = new br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding
            r6.<init>(r1, r1, r3, r4)
            int r1 = br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.ToggleMessage
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L45
            return r6
        L45:
            r6 = 0
            r6.hashCode()
            throw r6
        L4a:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding.ColorUtils(android.view.View):br.com.xpinc.stock.home.automatedwallet.databinding.AutomatedWalletErrorBinding");
    }

    private CardView ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CardView cardView = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        return cardView;
    }
}
