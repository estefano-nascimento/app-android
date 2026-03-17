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
public final class SomaCardSuitabilitySkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessageCompanion;
    private final ShimmerFrameLayout WakelockPlusApiCompanion;

    private SomaCardSuitabilitySkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, ConstraintLayout constraintLayout, View view2, View view3, View view4, View view5) {
        this.WakelockPlusApiCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.ColorUtils = view;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = view2;
        this.FlutterError = view3;
        this.ToggleMessageCompanion = view4;
        this.Messages_gKt = view5;
    }

    public static SomaCardSuitabilitySkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityServiceStub, (ViewGroup) null, false);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
        View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById5 != null) {
            i = R.id.MediaSessionCompatCallback;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.PlaybackStateCompatApi21Impl))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.PlaybackStateCompatActions))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IResultReceiver2Default))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ResultReceiverMyRunnable))) != null) {
                return new SomaCardSuitabilitySkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, viewFindChildViewById5, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}
