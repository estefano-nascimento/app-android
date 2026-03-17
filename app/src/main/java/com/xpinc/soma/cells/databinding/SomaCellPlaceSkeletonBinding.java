package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cells.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCellPlaceSkeletonBinding implements ViewBinding {
    public final LinearLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final ShimmerFrameLayout Messages_gKt;
    public final ShimmerFrameLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaCellPlaceSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, View view, AppCompatImageView appCompatImageView, View view2, View view3, ShimmerFrameLayout shimmerFrameLayout2, View view4, View view5, View view6) {
        this.Messages_gKt = shimmerFrameLayout;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = view;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = view2;
        this.ColorUtilsCompanion = view3;
        this.ToggleMessage = shimmerFrameLayout2;
        this.WakelockPlusApi = view4;
        this.ToggleMessageCompanion = view5;
        this.WakelockPlusApiCompanion = view6;
    }

    public static SomaCellPlaceSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtilsCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ColorUtils))) != null) {
            i = R.id.FlutterError;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IsEnabledMessage))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IsEnabledMessageCompanion))) != null) {
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
                i = R.id.ICustomTabsServiceStub;
                View viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, i);
                if (viewFindChildViewById6 != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IEngagementSignalsCallbackStubProxy))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IPostMessageServiceDefault))) != null) {
                    return new SomaCellPlaceSkeletonBinding(shimmerFrameLayout, linearLayout, viewFindChildViewById, appCompatImageView, viewFindChildViewById2, viewFindChildViewById3, shimmerFrameLayout, viewFindChildViewById6, viewFindChildViewById4, viewFindChildViewById5);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.Messages_gKt;
    }
}
