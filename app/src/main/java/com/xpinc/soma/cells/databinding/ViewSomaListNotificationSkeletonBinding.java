package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewSomaListNotificationSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;
    private final ShimmerFrameLayout WakelockPlusApiCompanion;

    private ViewSomaListNotificationSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4, View view5, ConstraintLayout constraintLayout) {
        this.WakelockPlusApiCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = view;
        this.FlutterError = view2;
        this.ColorUtilsCompanion = view3;
        this.ColorUtils = view4;
        this.IsEnabledMessageCompanion = view5;
        this.WakelockPlusApi = constraintLayout;
    }

    public static ViewSomaListNotificationSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
        View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ArtificialStackFrames))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCodec))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCompanioncodec2))) != null) {
            i = R.id.ICustomTabsCallbackDefault;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null) {
                return new ViewSomaListNotificationSkeletonBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById5, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}
