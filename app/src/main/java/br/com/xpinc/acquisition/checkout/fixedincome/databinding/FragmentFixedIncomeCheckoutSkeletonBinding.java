package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeCheckoutSkeletonBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;
    public final LinearLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentFixedIncomeCheckoutSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6) {
        this.ToggleMessage = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = linearLayout2;
        this.FlutterError = linearLayout3;
        this.IsEnabledMessage = linearLayout4;
        this.ColorUtilsCompanion = linearLayout5;
        this.ToggleMessageCompanion = linearLayout6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[PHI: r2
      0x0051: PHI (r2v7 android.widget.LinearLayout) = (r2v6 android.widget.LinearLayout), (r2v12 android.widget.LinearLayout) binds: [B:14:0x004f, B:11:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding IsEnabledMessageCompanion(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L81
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.WakelockPlusApi
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.Messages_gKt = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L81
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            if (r7 == 0) goto L81
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.WakelockPlusApi
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L47
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r3 = 76
            int r3 = r3 / 0
            if (r2 == 0) goto L81
            goto L51
        L47:
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            if (r2 == 0) goto L81
        L51:
            r8 = r2
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            if (r9 == 0) goto L81
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r10 = r2
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            if (r10 == 0) goto L81
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding r1 = new br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding
            r4 = r11
            com.facebook.shimmer.ShimmerFrameLayout r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.WakelockPlusApi
            int r11 = r11 + 5
            int r2 = r11 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.Messages_gKt = r2
            int r11 = r11 % r0
            if (r11 != 0) goto L80
            r11 = 99
            int r11 = r11 / 0
        L80:
            return r1
        L81:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeCheckoutSkeletonBinding");
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 55;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ToggleMessage;
        int i5 = i2 + 77;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
