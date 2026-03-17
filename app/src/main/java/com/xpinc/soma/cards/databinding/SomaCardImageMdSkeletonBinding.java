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

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardImageMdSkeletonBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaCardImageMdSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, View view, View view2, AppCompatImageView appCompatImageView, View view3, FrameLayout frameLayout, SomaTextView somaTextView, View view4) {
        this.IsEnabledMessage = shimmerFrameLayout;
        this.ColorUtils = constraintLayout;
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = view2;
        this.ColorUtilsCompanion = appCompatImageView;
        this.WakelockPlusApiCompanion = view3;
        this.WakelockPlusApi = frameLayout;
        this.ToggleMessageCompanion = somaTextView;
        this.Messages_gKt = view4;
    }

    public static SomaCardImageMdSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallback_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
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
                        return new SomaCardImageMdSkeletonBinding((ShimmerFrameLayout) viewInflate, constraintLayout, viewFindChildViewById, viewFindChildViewById2, appCompatImageView, viewFindChildViewById3, frameLayout, somaTextView, viewFindChildViewById4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessage;
    }
}
