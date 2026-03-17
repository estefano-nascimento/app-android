package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpInfoSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final ImageView ColorUtils;
    private final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpInfoSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ImageView imageView, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = shimmerFrameLayout2;
    }

    public static ViewSomaXpInfoSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityCallbackDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpInfoSkeletonBinding viewSomaXpInfoSkeletonBindingFlutterError = FlutterError(viewInflate);
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpInfoSkeletonBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4;
        r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding(r4, r2, r4);
        r4 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.IsEnabledMessageCompanion + 39;
        br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.FlutterError = r4 % 128;
        r4 = r4 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.IsEnabledMessageCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 5
            int r3 = r3 / 0
            if (r2 == 0) goto L37
            goto L26
        L1c:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L37
        L26:
            com.facebook.shimmer.ShimmerFrameLayout r4 = (com.facebook.shimmer.ShimmerFrameLayout) r4
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding r1 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding
            r1.<init>(r4, r2, r4)
            int r4 = br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.IsEnabledMessageCompanion
            int r4 = r4 + 39
            int r2 = r4 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.FlutterError = r2
            int r4 = r4 % r0
            return r1
        L37:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpInfoSkeletonBinding");
    }

    public final ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
