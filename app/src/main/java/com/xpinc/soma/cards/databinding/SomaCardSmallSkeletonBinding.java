package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardSmallSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    private final ShimmerFrameLayout ToggleMessage;

    private SomaCardSmallSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4) {
        this.ToggleMessage = shimmerFrameLayout;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = view2;
        this.IsEnabledMessage = view3;
        this.Messages_gKt = view4;
    }

    public static SomaCardSmallSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityServiceDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaSessionCompatCallback;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi19))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplBase))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ParcelableVolumeInfo))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatToken1))) != null) {
            return new SomaCardSmallSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessage;
    }
}
