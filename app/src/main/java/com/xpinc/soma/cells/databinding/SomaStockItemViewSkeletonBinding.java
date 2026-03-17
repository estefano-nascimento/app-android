package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaStockItemViewSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessageCompanion;

    private SomaStockItemViewSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, View view2) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.FlutterError = view;
        this.ColorUtils = view2;
    }

    public static SomaStockItemViewSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, false);
        viewGroup.addView(viewInflate);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.INotificationSideChannelDefault;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ITrustedWebActivityServiceStubProxy))) != null) {
            return new SomaStockItemViewSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, viewFindChildViewById2, viewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
