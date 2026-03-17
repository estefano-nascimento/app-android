package br.com.xpinc.treasury.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySchedulerSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ShimmerFrameLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 20 / 0;
        } else {
            shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FragmentTreasurySchedulerSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.ColorUtils = shimmerFrameLayout;
    }

    public static FragmentTreasurySchedulerSkeletonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentTreasurySchedulerSkeletonBinding fragmentTreasurySchedulerSkeletonBinding = new FragmentTreasurySchedulerSkeletonBinding((ShimmerFrameLayout) view);
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return fragmentTreasurySchedulerSkeletonBinding;
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return shimmerFrameLayout;
        }
        throw null;
    }
}
