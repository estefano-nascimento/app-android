package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCellTagSkeletonBinding implements ViewBinding {
    public final ShimmerFrameLayout IsEnabledMessageCompanion;

    private SomaCellTagSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
    }

    public static SomaCellTagSkeletonBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false);
        viewGroup.addView(viewInflate);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        return new SomaCellTagSkeletonBinding((ShimmerFrameLayout) viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
