package br.com.xpinc.treasury.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasuryCheckoutSkeletonBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    private final ShimmerFrameLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentTreasuryCheckoutSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6) {
        this.ToggleMessageCompanion = shimmerFrameLayout;
        this.ColorUtils = linearLayout;
        this.FlutterError = linearLayout2;
        this.ColorUtilsCompanion = linearLayout3;
        this.IsEnabledMessage = linearLayout4;
        this.IsEnabledMessageCompanion = linearLayout5;
        this.Messages_gKt = linearLayout6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        r1 = new br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding((com.facebook.shimmer.ShimmerFrameLayout) r11, r5, r6, r7, r8, r9, r2);
        r11 = br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApiCompanion + 89;
        br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApi = r11 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if ((r11 % 2) != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        r11 = null;
        r11.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding ColorUtilsCompanion(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L7a
            int r1 = br.com.xpinc.treasury.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L7a
            int r1 = br.com.xpinc.treasury.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            if (r7 == 0) goto L7a
            int r1 = br.com.xpinc.treasury.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            if (r8 == 0) goto L7a
            int r1 = br.com.xpinc.treasury.R.id.ArtificialStackFrames
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            if (r9 == 0) goto L7a
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApi
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L55
            int r1 = br.com.xpinc.treasury.R.id.ICustomTabsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r3 = 25
            int r3 = r3 / 0
            if (r2 == 0) goto L7a
        L53:
            r10 = r2
            goto L60
        L55:
            int r1 = br.com.xpinc.treasury.R.id.ICustomTabsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            if (r2 == 0) goto L7a
            goto L53
        L60:
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding r1 = new br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding
            r4 = r11
            com.facebook.shimmer.ShimmerFrameLayout r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApiCompanion
            int r11 = r11 + 89
            int r2 = r11 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.WakelockPlusApi = r2
            int r11 = r11 % r0
            if (r11 != 0) goto L75
            return r1
        L75:
            r11 = 0
            r11.hashCode()
            throw r11
        L7a:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.treasury.databinding.FragmentTreasuryCheckoutSkeletonBinding");
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 109;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
