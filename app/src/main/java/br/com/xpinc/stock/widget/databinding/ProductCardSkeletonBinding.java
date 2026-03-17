package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class ProductCardSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ShimmerFrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i3 = ColorUtils + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return shimmerFrameLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
