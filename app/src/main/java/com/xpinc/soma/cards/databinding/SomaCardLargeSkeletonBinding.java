package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardLargeSkeletonBinding implements ViewBinding {
    private final ShimmerFrameLayout ArtificialStackFrames;
    public final View ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;
    public final TextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final ConstraintLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;
    public final TextView WakelockPlusApiCompanioncodec2;

    private SomaCardLargeSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, TextView textView, View view2, TextView textView2, View view3, ConstraintLayout constraintLayout, View view4, View view5, View view6, TextView textView3) {
        this.ArtificialStackFrames = shimmerFrameLayout;
        this.FlutterError = shimmerFrameLayout2;
        this.IsEnabledMessageCompanion = view;
        this.IsEnabledMessage = textView;
        this.ColorUtils = view2;
        this.ColorUtilsCompanion = textView2;
        this.Messages_gKt = view3;
        this.ToggleMessage = constraintLayout;
        this.WakelockPlusApiCompanion = view4;
        this.ToggleMessageCompanion = view5;
        this.WakelockPlusApi = view6;
        this.WakelockPlusApiCompanioncodec2 = textView3;
    }

    public static SomaCardLargeSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceStubProxy, (ViewGroup) null, false);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaBrowserCompatMediaBrowserImpl;
        View viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById6 != null) {
            i = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplApi214))) != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi216;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection))) != null) {
                    i = R.id.MediaSessionCompatCallback;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (constraintLayout != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.PlaybackStateCompatApi21Impl))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.PlaybackStateCompatActions))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IResultReceiver2Default))) != null) {
                        i = R.id.ResultReceiverMyRunnable;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (textView3 != null) {
                            return new SomaCardLargeSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, viewFindChildViewById6, textView, viewFindChildViewById, textView2, viewFindChildViewById2, constraintLayout, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ArtificialStackFrames;
    }
}
