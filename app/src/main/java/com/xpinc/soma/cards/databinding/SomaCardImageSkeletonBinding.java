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
public final class SomaCardImageSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    private SomaCardImageSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, View view, View view2, View view3) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = view;
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = view3;
    }

    public static SomaCardImageSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsService, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatSubscriptionCallback))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.PlaybackStateCompatApi21Impl))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IResultReceiver2Default))) != null) {
            return new SomaCardImageSkeletonBinding((ShimmerFrameLayout) viewInflate, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
