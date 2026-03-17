package br.com.xpinc.treasury.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySummarySkeletonBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final LinearLayout ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;
    public final RelativeLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private FragmentTreasurySummarySkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, RelativeLayout relativeLayout) {
        this.ToggleMessage = shimmerFrameLayout;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.IsEnabledMessageCompanion = linearLayout3;
        this.ColorUtilsCompanion = linearLayout4;
        this.FlutterError = linearLayout5;
        this.ToggleMessageCompanion = relativeLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
    
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0081, code lost:
    
        if (r0 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        return new br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding((com.facebook.shimmer.ShimmerFrameLayout) r11, r5, r6, r7, r8, r9, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[PHI: r2
      0x0032: PHI (r2v4 android.widget.LinearLayout) = (r2v3 android.widget.LinearLayout), (r2v13 android.widget.LinearLayout) binds: [B:10:0x0030, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding FlutterError(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L98
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.Messages_gKt
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L28
            int r1 = br.com.xpinc.treasury.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r3 = 87
            int r3 = r3 / 0
            if (r2 == 0) goto L98
            goto L32
        L28:
            int r1 = br.com.xpinc.treasury.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            if (r2 == 0) goto L98
        L32:
            r6 = r2
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.Messages_gKt
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L8e
            int r1 = br.com.xpinc.treasury.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            if (r7 == 0) goto L98
            int r1 = br.com.xpinc.treasury.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            if (r8 == 0) goto L98
            int r1 = br.com.xpinc.treasury.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            if (r9 == 0) goto L98
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.Messages_gKt
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L79
            int r1 = br.com.xpinc.treasury.R.id.IEngagementSignalsCallbackDefault
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r2 = 82
            int r2 = r2 / 0
            if (r0 == 0) goto L98
            goto L83
        L79:
            int r1 = br.com.xpinc.treasury.R.id.IEngagementSignalsCallbackDefault
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            if (r0 == 0) goto L98
        L83:
            r10 = r0
            br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding r0 = new br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding
            r4 = r11
            com.facebook.shimmer.ShimmerFrameLayout r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r0
        L8e:
            int r0 = br.com.xpinc.treasury.R.id.ToggleMessageCompanion
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11 = 0
            throw r11
        L98:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.FlutterError(android.view.View):br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding");
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ToggleMessage;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return shimmerFrameLayout;
    }
}
