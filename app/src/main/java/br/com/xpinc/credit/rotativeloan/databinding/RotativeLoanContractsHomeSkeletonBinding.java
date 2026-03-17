package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutFlutterError;
    }

    private RotativeLoanContractsHomeSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.FlutterError = shimmerFrameLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        throw new java.lang.NullPointerException("rootView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding((com.facebook.shimmer.ShimmerFrameLayout) r3);
        r3 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.ColorUtilsCompanion + 103;
        br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding IsEnabledMessageCompanion(android.view.View r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.ColorUtilsCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 26
            int r1 = r1 / 0
            if (r3 == 0) goto L28
            goto L17
        L15:
            if (r3 == 0) goto L28
        L17:
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding
            com.facebook.shimmer.ShimmerFrameLayout r3 = (com.facebook.shimmer.ShimmerFrameLayout) r3
            r1.<init>(r3)
            int r3 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.ColorUtilsCompanion
            int r3 = r3 + 103
            int r2 = r3 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.IsEnabledMessage = r2
            int r3 = r3 % r0
            return r1
        L28:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "rootView"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeSkeletonBinding");
    }

    public final ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = this.FlutterError;
        int i4 = i2 + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayout;
    }
}
