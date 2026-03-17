package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardImageLgSkeletonBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaCardImageLgSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, View view, View view2, View view3, SomaTextView somaTextView, View view4) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.ColorUtils = constraintLayout;
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = view2;
        this.IsEnabledMessage = view3;
        this.WakelockPlusApi = somaTextView;
        this.WakelockPlusApiCompanion = view4;
    }

    public static SomaCardImageLgSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallbackDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplBase))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplBase1))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl))) != null) {
            i = R.id.MediaSessionCompatResultReceiverWrapper1;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ResultReceiver))) != null) {
                return new SomaCardImageLgSkeletonBinding((ShimmerFrameLayout) viewInflate, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, somaTextView, viewFindChildViewById4);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
