package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class BottomSheetTermSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ShimmerFrameLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i4 = i3 + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayout;
    }
}
