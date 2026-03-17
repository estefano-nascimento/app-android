package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.donutchart.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaDonutCellSkeletonViewBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final View ColorUtilsCompanion;
    private final ShimmerFrameLayout FlutterError;
    public final View IsEnabledMessageCompanion;

    private SomaDonutCellSkeletonViewBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, ConstraintLayout constraintLayout) {
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = view2;
        this.ColorUtils = constraintLayout;
    }

    public static SomaDonutCellSkeletonViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessage;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.FlutterError))) != null) {
            i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null) {
                return new SomaDonutCellSkeletonViewBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById2, viewFindChildViewById, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
