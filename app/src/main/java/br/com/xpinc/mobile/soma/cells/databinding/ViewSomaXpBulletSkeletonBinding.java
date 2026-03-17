package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpBulletSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
