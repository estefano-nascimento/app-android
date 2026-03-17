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
public final class ViewSomaWalletDonutChartSkeletonBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final View ColorUtilsCompanion;
    private final ShimmerFrameLayout IsEnabledMessage;

    private ViewSomaWalletDonutChartSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, ConstraintLayout constraintLayout) {
        this.IsEnabledMessage = shimmerFrameLayout;
        this.ColorUtilsCompanion = view;
        this.ColorUtils = constraintLayout;
    }

    public static ViewSomaWalletDonutChartSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id._CREATION;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById != null) {
            i = R.id.ICustomTabsCallbackStub;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null) {
                return new ViewSomaWalletDonutChartSkeletonBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessage;
    }
}
