package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.banners.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerHeroSkeletonBinding implements ViewBinding {
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;

    private SomaBannerHeroSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.FlutterError = shimmerFrameLayout2;
    }

    public static SomaBannerHeroSkeletonBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        return new SomaBannerHeroSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
