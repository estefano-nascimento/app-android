package br.com.xpinc.commons.xpuzzle.view.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.commons.xpuzzle.view.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class SkeletonImageCellItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ImageView ColorUtils;
    public final View ColorUtilsCompanion;
    private final ShimmerFrameLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = FlutterError();
        int i4 = FlutterError + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutFlutterError;
    }

    private SkeletonImageCellItemBinding(ShimmerFrameLayout shimmerFrameLayout, ImageView imageView, View view, View view2) {
        this.IsEnabledMessage = shimmerFrameLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = view2;
    }

    public static SkeletonImageCellItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        FlutterError = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false) : layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r0 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r0 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        return new br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding((com.facebook.shimmer.ShimmerFrameLayout) r5, r2, r3, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L4f
            int r1 = br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.FlutterError
            int r1 = r1 + 57
            int r3 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L48
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.Messages_gKt
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r3 == 0) goto L4f
            int r1 = br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.WakelockPlusApiCompanion
            int r1 = r1 + 27
            int r4 = r1 % 128
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.FlutterError = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L38
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            r4 = 94
            int r4 = r4 / 0
            if (r0 == 0) goto L4f
            goto L40
        L38:
            int r1 = br.com.xpinc.commons.xpuzzle.view.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r0 == 0) goto L4f
        L40:
            br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding r1 = new br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding
            com.facebook.shimmer.ShimmerFrameLayout r5 = (com.facebook.shimmer.ShimmerFrameLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L48:
            int r0 = br.com.xpinc.commons.xpuzzle.view.R.id.Messages_gKt
            androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            r5 = 0
            throw r5
        L4f:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding.FlutterError(android.view.View):br.com.xpinc.commons.xpuzzle.view.databinding.SkeletonImageCellItemBinding");
    }

    public final ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.IsEnabledMessage;
        int i5 = i2 + 43;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}
