package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardImageSmSkeletonBinding implements ViewBinding {
    public final ShimmerFrameLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final View ToggleMessage;
    public final FrameLayout ToggleMessageCompanion;
    public final View WakelockPlusApi;

    private SomaCardImageSmSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, View view, View view2, AppCompatImageView appCompatImageView, View view3, FrameLayout frameLayout, SomaTextView somaTextView, View view4) {
        this.ColorUtils = shimmerFrameLayout;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = view;
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ToggleMessage = view3;
        this.ToggleMessageCompanion = frameLayout;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApi = view4;
    }

    public static SomaCardImageSmSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.IEngagementSignalsCallback, viewGroup, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplBase))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplBase1))) != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl))) != null) {
                i = R.id.MediaBrowserCompatServiceBinderWrapper;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout != null) {
                    i = R.id.MediaSessionCompatResultReceiverWrapper1;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ResultReceiver))) != null) {
                        return new SomaCardImageSmSkeletonBinding((ShimmerFrameLayout) viewInflate, constraintLayout, viewFindChildViewById, viewFindChildViewById2, appCompatImageView, viewFindChildViewById3, frameLayout, somaTextView, viewFindChildViewById4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}
