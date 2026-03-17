package com.xpinc.soma.dialog.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.dialog.R;

/* JADX INFO: loaded from: classes10.dex */
public final class DialogSomaSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final LinearLayout WakelockPlusApiCompanion;

    private DialogSomaSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, View view, ImageView imageView, View view2, ShimmerFrameLayout shimmerFrameLayout2, LinearLayout linearLayout2, View view3) {
        this.ToggleMessage = shimmerFrameLayout;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtils = view;
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = view2;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.WakelockPlusApiCompanion = linearLayout2;
        this.ToggleMessageCompanion = view3;
    }

    public static DialogSomaSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.FlutterError;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ColorUtilsCompanion))) != null) {
            i = R.id.ColorUtils;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ToggleMessage))) != null) {
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout2 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.WakelockPlusApiCodec))) != null) {
                    return new DialogSomaSkeletonBinding(shimmerFrameLayout, linearLayout, viewFindChildViewById, imageView, viewFindChildViewById2, shimmerFrameLayout, linearLayout2, viewFindChildViewById3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessage;
    }
}
