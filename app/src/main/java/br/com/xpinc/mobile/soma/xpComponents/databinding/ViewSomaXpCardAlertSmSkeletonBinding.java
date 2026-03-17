package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCardAlertSmSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ShimmerFrameLayout FlutterError;
    public final FrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private ViewSomaXpCardAlertSmSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, FrameLayout frameLayout) {
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = frameLayout;
    }

    public static ViewSomaXpCardAlertSmSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false) : layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r4 = null;
        r4.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding((com.facebook.shimmer.ShimmerFrameLayout) r4, r2);
        r4 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.ColorUtilsCompanion + 47;
        br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.IsEnabledMessage = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.ColorUtilsCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IEngagementSignalsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3 = 70
            int r3 = r3 / 0
            if (r2 == 0) goto L3f
            goto L27
        L1d:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IEngagementSignalsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            if (r2 == 0) goto L3f
        L27:
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding
            com.facebook.shimmer.ShimmerFrameLayout r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.ColorUtilsCompanion
            int r4 = r4 + 47
            int r2 = r4 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.IsEnabledMessage = r2
            int r4 = r4 % r0
            if (r4 != 0) goto L3a
            return r1
        L3a:
            r4 = 0
            r4.hashCode()
            throw r4
        L3f:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpCardAlertSmSkeletonBinding");
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
