package br.com.xpinc.treasury.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasuryConfirmationFragmentSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutColorUtils;
    }

    private TreasuryConfirmationFragmentSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.ColorUtils = shimmerFrameLayout;
    }

    public static TreasuryConfirmationFragmentSkeletonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TreasuryConfirmationFragmentSkeletonBinding treasuryConfirmationFragmentSkeletonBinding = new TreasuryConfirmationFragmentSkeletonBinding((ShimmerFrameLayout) view);
        int i3 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return treasuryConfirmationFragmentSkeletonBinding;
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 38 / 0;
        }
        return shimmerFrameLayout;
    }
}
