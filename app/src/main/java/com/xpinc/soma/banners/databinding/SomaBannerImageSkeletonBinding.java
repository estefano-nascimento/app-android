package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.banners.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerImageSkeletonBinding implements ViewBinding {
    public final ShimmerFrameLayout ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;

    private SomaBannerImageSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.ColorUtils = shimmerFrameLayout2;
    }

    public static SomaBannerImageSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        return new SomaBannerImageSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
