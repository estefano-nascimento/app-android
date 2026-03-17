package br.com.xpinc.finance.financecomponents.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.finance.financecomponents.components.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceBetweenAccountsCardViewBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaBadgeNotification IsEnabledMessage;
    public final LinkText IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    public final View WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private FinanceBetweenAccountsCardViewBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaBadgeNotification somaBadgeNotification, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, View view) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = somaBadgeNotification;
        this.IsEnabledMessageCompanion = linkText;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.WakelockPlusApi = view;
    }

    public static FinanceBetweenAccountsCardViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessageCompanion(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[PHI: r0
      0x005e: PHI (r0v5 com.xpinc.soma.typography.SomaTextView) = (r0v4 com.xpinc.soma.typography.SomaTextView), (r0v9 com.xpinc.soma.typography.SomaTextView) binds: [B:18:0x005c, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding IsEnabledMessageCompanion(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding.Messages_gKt
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L90
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L7c
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r6 = r2
            com.xpinc.soma.typography.SomaBadgeNotification r6 = (com.xpinc.soma.typography.SomaBadgeNotification) r6
            if (r6 == 0) goto L7c
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r7 = r2
            com.xpinc.soma.typography.LinkText r7 = (com.xpinc.soma.typography.LinkText) r7
            if (r7 == 0) goto L7c
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L7c
            int r1 = br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding.WakelockPlusApiCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L54
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.WakelockPlusApi
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r2 = 98
            int r2 = r2 / 0
            if (r0 == 0) goto L7c
            goto L5e
        L54:
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.WakelockPlusApi
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L7c
        L5e:
            r9 = r0
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.ToggleMessage
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r10 = r0
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            if (r10 == 0) goto L7c
            int r1 = br.com.xpinc.finance.financecomponents.components.R.id.WakelockPlusApiCompanion
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r11 == 0) goto L7c
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r0 = new br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding
            r4 = r12
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L7c:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        L90:
            int r0 = br.com.xpinc.finance.financecomponents.components.R.id.IsEnabledMessage
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r12 = 0
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 67;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i2 + 49;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
