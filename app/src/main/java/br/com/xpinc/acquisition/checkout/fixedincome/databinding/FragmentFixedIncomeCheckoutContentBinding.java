package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeCheckoutContentBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    public final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    private final CoordinatorLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CoordinatorLayout coordinatorLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return coordinatorLayoutIsEnabledMessage;
        }
        throw null;
    }

    private FragmentFixedIncomeCheckoutContentBinding(CoordinatorLayout coordinatorLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        this.IsEnabledMessage = coordinatorLayout;
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.FlutterError = linearLayout3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        return new br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding((androidx.coordinatorlayout.widget.CoordinatorLayout) r5, r2, r3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            if (r2 == 0) goto L4c
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding.IsEnabledMessageCompanion
            int r1 = r1 + 41
            int r3 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding.Messages_gKt = r3
            int r1 = r1 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCodec
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            if (r3 == 0) goto L4c
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding.IsEnabledMessageCompanion
            int r1 = r1 + 15
            int r4 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding.Messages_gKt = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L3a
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallback
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r4 = 79
            int r4 = r4 / 0
            if (r0 == 0) goto L4c
            goto L44
        L3a:
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallback
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            if (r0 == 0) goto L4c
        L44:
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding r1 = new br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding
            androidx.coordinatorlayout.widget.CoordinatorLayout r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L4c:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding.FlutterError(android.view.View):br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutContentBinding");
    }

    private CoordinatorLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        CoordinatorLayout coordinatorLayout = this.IsEnabledMessage;
        int i5 = i3 + 85;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return coordinatorLayout;
    }
}
