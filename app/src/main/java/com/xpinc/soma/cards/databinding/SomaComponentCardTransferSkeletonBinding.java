package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaComponentCardTransferSkeletonBinding implements ViewBinding {
    public final ShimmerFrameLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final Group IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    private final ShimmerFrameLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaComponentCardTransferSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout2, Group group, View view, View view2, View view3, View view4, View view5, View view6) {
        this.ToggleMessage = shimmerFrameLayout;
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = shimmerFrameLayout2;
        this.IsEnabledMessage = group;
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = view2;
        this.Messages_gKt = view3;
        this.ToggleMessageCompanion = view4;
        this.WakelockPlusApi = view5;
        this.WakelockPlusApiCompanion = view6;
    }

    public static SomaComponentCardTransferSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewInflate = layoutInflater.inflate(R.layout.INotificationSideChannel_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessage;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
            i = R.id.ColorUtils;
            Group group = (Group) ViewBindings.findChildViewById(viewInflate, i);
            if (group != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCodec))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ArtificialStackFrames))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id._BOUNDARY))) != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallbackDefault))) != null) {
                return new SomaComponentCardTransferSkeletonBinding(shimmerFrameLayout, constraintLayout, shimmerFrameLayout, group, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessage;
    }
}
