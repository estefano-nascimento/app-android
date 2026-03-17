package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellHotArticleSkeletonBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final View ColorUtils;
    private final ShimmerFrameLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ViewSomaXpCellHotArticleSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, View view2, View view3) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.ColorUtils = view;
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = view3;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d A[PHI: r1 r3
      0x001d: PHI (r1v7 com.facebook.shimmer.ShimmerFrameLayout) = (r1v5 com.facebook.shimmer.ShimmerFrameLayout), (r1v15 com.facebook.shimmer.ShimmerFrameLayout) binds: [B:8:0x0029, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r3v1 android.view.View) = (r3v0 android.view.View), (r3v2 android.view.View) binds: [B:8:0x0029, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding ColorUtilsCompanion(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.WakelockPlusApiCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L20
            r1 = r10
            com.facebook.shimmer.ShimmerFrameLayout r1 = (com.facebook.shimmer.ShimmerFrameLayout) r1
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsServiceStubProxy
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            r4 = 23
            int r4 = r4 / 0
            if (r3 == 0) goto L5d
        L1d:
            r6 = r1
            r7 = r3
            goto L2c
        L20:
            r1 = r10
            com.facebook.shimmer.ShimmerFrameLayout r1 = (com.facebook.shimmer.ShimmerFrameLayout) r1
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsServiceStubProxy
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            if (r3 == 0) goto L5d
            goto L1d
        L2c:
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageService
            android.view.View r8 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            if (r8 == 0) goto L5d
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.Messages_gKt
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r2 = br.com.xpinc.mobile.soma.xpComponents.R.id.IEngagementSignalsCallbackStubProxy
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            if (r9 == 0) goto L5d
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding r10 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding
            r4 = r10
            r5 = r6
            r4.<init>(r5, r6, r7, r8, r9)
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.WakelockPlusApiCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L58
            return r10
        L58:
            r10 = 0
            r10.hashCode()
            throw r10
        L5d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCellHotArticleSkeletonBinding");
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        ShimmerFrameLayout shimmerFrameLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            shimmerFrameLayout = this.ColorUtilsCompanion;
            int i4 = 86 / 0;
        } else {
            shimmerFrameLayout = this.ColorUtilsCompanion;
        }
        int i5 = i3 + 125;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        throw null;
    }
}
