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
public final class SomaCardImageActionSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;
    public final View WakelockPlusApi;

    private SomaCardImageActionSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, ConstraintLayout constraintLayout, View view2, View view3, View view4, View view5) {
        this.ToggleMessage = shimmerFrameLayout;
        this.ColorUtils = view;
        this.FlutterError = constraintLayout;
        this.IsEnabledMessage = view2;
        this.ColorUtilsCompanion = view3;
        this.IsEnabledMessageCompanion = view4;
        this.WakelockPlusApi = view5;
    }

    public static SomaCardImageActionSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout._BOUNDARY, (ViewGroup) null, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi215;
        View viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById5 != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatSubscriptionCallback))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IMediaSessionStubProxy))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IResultReceiverStub))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IResultReceiver2Default))) != null) {
                return new SomaCardImageActionSkeletonBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById5, constraintLayout, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessage;
    }
}
