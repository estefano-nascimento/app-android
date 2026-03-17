package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class SomaCardRefreshViewSkeletonBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}
