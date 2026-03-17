package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class NewServicesTabLandingPageLoadingIncludeBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final ShimmerFrameLayout ColorUtils;
    private final ShimmerFrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private NewServicesTabLandingPageLoadingIncludeBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.ColorUtils = shimmerFrameLayout2;
    }

    public static NewServicesTabLandingPageLoadingIncludeBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        NewServicesTabLandingPageLoadingIncludeBinding newServicesTabLandingPageLoadingIncludeBinding = new NewServicesTabLandingPageLoadingIncludeBinding(shimmerFrameLayout, shimmerFrameLayout);
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return newServicesTabLandingPageLoadingIncludeBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
