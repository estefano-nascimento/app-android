package br.com.xpinc.acquisition.base.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class SkeletonAcquisitionFaqDetailBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return shimmerFrameLayoutIsEnabledMessageCompanion;
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.FlutterError;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
