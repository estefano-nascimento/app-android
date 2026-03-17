package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardStockSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final ConstraintLayout ColorUtils;
    private final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return shimmerFrameLayoutColorUtilsCompanion;
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        throw null;
    }
}
