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
public final class SomaCardRecommentationSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final View ToggleMessageCompanion;
    private final ShimmerFrameLayout WakelockPlusApiCompanion;

    private SomaCardRecommentationSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, ConstraintLayout constraintLayout, View view2, View view3, View view4) {
        this.WakelockPlusApiCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = view2;
        this.ColorUtils = view3;
        this.ToggleMessageCompanion = view4;
    }

    public static SomaCardRecommentationSkeletonBinding FlutterError(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageServiceStub, (ViewGroup) null, false);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaSessionCompatMediaSessionImpl;
        View viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById4 != null) {
            i = R.id.MediaSessionCompatCallback;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompat1))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi181))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ParcelableVolumeInfo))) != null) {
                return new SomaCardRecommentationSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, viewFindChildViewById4, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}
