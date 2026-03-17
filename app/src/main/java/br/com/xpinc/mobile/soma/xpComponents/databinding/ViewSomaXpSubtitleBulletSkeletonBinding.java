package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpSubtitleBulletSkeletonBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final ShimmerFrameLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtils = ColorUtils();
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutColorUtils;
    }

    private ShimmerFrameLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
        return shimmerFrameLayout;
    }
}
