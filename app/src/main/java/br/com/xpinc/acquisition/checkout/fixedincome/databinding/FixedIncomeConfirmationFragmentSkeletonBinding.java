package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeConfirmationFragmentSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ShimmerFrameLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private FixedIncomeConfirmationFragmentSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.ColorUtils = shimmerFrameLayout;
    }

    public static FixedIncomeConfirmationFragmentSkeletonBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FixedIncomeConfirmationFragmentSkeletonBinding fixedIncomeConfirmationFragmentSkeletonBinding = new FixedIncomeConfirmationFragmentSkeletonBinding((ShimmerFrameLayout) view);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeConfirmationFragmentSkeletonBinding;
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}
