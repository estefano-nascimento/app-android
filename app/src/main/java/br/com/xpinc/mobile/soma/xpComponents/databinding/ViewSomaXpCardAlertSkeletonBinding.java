package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCardAlertSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return shimmerFrameLayoutColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return shimmerFrameLayout;
        }
        throw null;
    }
}
