package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardPendingSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final RelativeLayout FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final ImageView WakelockPlusApiCompanion;

    private SomaCardPendingSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, RelativeLayout relativeLayout, View view3, ImageView imageView, ImageView imageView2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = view;
        this.ColorUtils = view2;
        this.FlutterError = relativeLayout;
        this.IsEnabledMessageCompanion = view3;
        this.WakelockPlusApi = imageView;
        this.WakelockPlusApiCompanion = imageView2;
    }

    public static SomaCardPendingSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewInflate = layoutInflater.inflate(R.layout.IEngagementSignalsCallbackDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26))) != null) {
            i = R.id.MediaDescriptionCompatBuilder;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (relativeLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaDescriptionCompatApi21Impl))) != null) {
                i = R.id.MediaMetadataCompat;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.RatingCompatApi19Impl;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView2 != null) {
                        return new SomaCardPendingSkeletonBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById3, viewFindChildViewById, relativeLayout, viewFindChildViewById2, imageView, imageView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
