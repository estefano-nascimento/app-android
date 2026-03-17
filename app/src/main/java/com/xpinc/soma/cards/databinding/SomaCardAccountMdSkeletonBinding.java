package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardAccountMdSkeletonBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    private final ShimmerFrameLayout ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaCardAccountMdSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, CardView cardView, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5) {
        this.ToggleMessageCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.ColorUtilsCompanion = cardView;
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = view;
        this.FlutterError = view2;
        this.Messages_gKt = view3;
        this.WakelockPlusApi = view4;
        this.WakelockPlusApiCompanion = view5;
    }

    public static SomaCardAccountMdSkeletonBinding ColorUtils(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.ICustomTabsServiceStub;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
        if (cardView != null) {
            i = R.id.MediaSessionCompatCallback;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi21))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi22))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi29))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ParcelableVolumeInfo))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatToken1))) != null) {
                return new SomaCardAccountMdSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, cardView, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessageCompanion;
    }
}
