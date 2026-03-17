package com.xpinc.soma.infoview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.infoview.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaInfoviewSkeletonBinding implements ViewBinding {
    public final ImageView ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View ToggleMessage;
    public final View WakelockPlusApiCompanion;

    private ViewSomaInfoviewSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, ImageView imageView, ShimmerFrameLayout shimmerFrameLayout2, View view, View view2, View view3) {
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtils = imageView;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.IsEnabledMessageCompanion = view;
        this.WakelockPlusApiCompanion = view2;
        this.ToggleMessage = view3;
    }

    public static ViewSomaInfoviewSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        int i = R.id.IsEnabledMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.IsEnabledMessageCompanion;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView != null) {
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
                i = R.id.WakelockPlusApi;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, i);
                if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ToggleMessage))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ToggleMessageCompanion))) != null) {
                    return new ViewSomaInfoviewSkeletonBinding(shimmerFrameLayout, linearLayout, imageView, shimmerFrameLayout, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
