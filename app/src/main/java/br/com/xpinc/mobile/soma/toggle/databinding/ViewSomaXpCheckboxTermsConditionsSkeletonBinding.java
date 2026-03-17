package br.com.xpinc.mobile.soma.toggle.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.toggle.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCheckboxTermsConditionsSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ShimmerFrameLayout FlutterError;
    public final ShimmerFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayoutFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 43 / 0;
        }
        return shimmerFrameLayoutFlutterError;
    }

    private ViewSomaXpCheckboxTermsConditionsSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = shimmerFrameLayout2;
    }

    public static ViewSomaXpCheckboxTermsConditionsSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCheckboxTermsConditionsSkeletonBinding viewSomaXpCheckboxTermsConditionsSkeletonBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewSomaXpCheckboxTermsConditionsSkeletonBindingIsEnabledMessageCompanion;
    }

    private static ViewSomaXpCheckboxTermsConditionsSkeletonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        ViewSomaXpCheckboxTermsConditionsSkeletonBinding viewSomaXpCheckboxTermsConditionsSkeletonBinding = new ViewSomaXpCheckboxTermsConditionsSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout);
        int i4 = ColorUtils + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSomaXpCheckboxTermsConditionsSkeletonBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.FlutterError;
        int i5 = i3 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
