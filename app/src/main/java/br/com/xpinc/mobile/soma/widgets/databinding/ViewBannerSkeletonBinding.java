package br.com.xpinc.mobile.soma.widgets.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.widgets.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewBannerSkeletonBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ShimmerFrameLayout ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return shimmerFrameLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewBannerSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtils = shimmerFrameLayout;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
    }

    public static ViewBannerSkeletonBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
        if (constraintLayout != null) {
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
            ViewBannerSkeletonBinding viewBannerSkeletonBinding = new ViewBannerSkeletonBinding(shimmerFrameLayout, constraintLayout, shimmerFrameLayout);
            int i5 = FlutterError + 75;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return viewBannerSkeletonBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}
