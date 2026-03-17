package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardTextSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View WakelockPlusApi;
    private final ShimmerFrameLayout WakelockPlusApiCompanion;

    private SomaCardTextSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5) {
        this.WakelockPlusApiCompanion = shimmerFrameLayout;
        this.FlutterError = shimmerFrameLayout2;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = view;
        this.ColorUtils = view2;
        this.IsEnabledMessageCompanion = view3;
        this.WakelockPlusApi = view4;
        this.Messages_gKt = view5;
    }

    public static SomaCardTextSkeletonBinding FlutterError(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityServiceStubProxy, (ViewGroup) null, false);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaSessionCompatCallback;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi18))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi191))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi19))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplBase))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ParcelableVolumeInfo))) != null) {
            return new SomaCardTextSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}
