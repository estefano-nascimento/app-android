package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardSuggestionSkeletonBinding implements ViewBinding {
    public final View ArtificialStackFrames;
    public final ShimmerFrameLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCodec;
    public final View WakelockPlusApiCompanion;
    public final View WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final View WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final View WakelockPlusApiCompanioncodec2;
    private final ShimmerFrameLayout _BOUNDARY;
    public final View _CREATION;

    private SomaCardSuggestionSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, ConstraintLayout constraintLayout3, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10, View view11, View view12) {
        this._BOUNDARY = shimmerFrameLayout;
        this.ColorUtils = shimmerFrameLayout2;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = constraintLayout2;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessageCompanion = constraintLayout3;
        this.ToggleMessage = view2;
        this.WakelockPlusApi = view3;
        this.Messages_gKt = view4;
        this.ToggleMessageCompanion = view5;
        this.WakelockPlusApiCompanion = view6;
        this.WakelockPlusApiCompanioncodec2 = view7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = view8;
        this.ArtificialStackFrames = view9;
        this.WakelockPlusApiCodec = view10;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = view11;
        this._CREATION = view12;
    }

    public static SomaCardSuggestionSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        View viewFindChildViewById8;
        View viewFindChildViewById9;
        View viewFindChildViewById10;
        View viewFindChildViewById11;
        View viewFindChildViewById12;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityCallbackStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaSessionCompatCallback;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.MediaSessionCompatMediaSessionImplApi21ExtraSession;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplApi28))) != null) {
                i = R.id.MediaSessionCompatMediaSessionImplBase1;
                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (constraintLayout3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplBaseCommand))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatOnActiveChangeListener))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplBaseMediaSessionStub))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatMediaSessionImplBaseMessageHandler))) != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatRegistrationCallbackHandler))) != null && (viewFindChildViewById7 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatQueueItem1))) != null && (viewFindChildViewById8 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatQueueItemApi21Impl))) != null && (viewFindChildViewById9 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatQueueItem))) != null && (viewFindChildViewById10 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatRegistrationCallback))) != null && (viewFindChildViewById11 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatResultReceiverWrapper))) != null && (viewFindChildViewById12 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatToken))) != null) {
                    return new SomaCardSuggestionSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, constraintLayout, constraintLayout2, viewFindChildViewById, constraintLayout3, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6, viewFindChildViewById7, viewFindChildViewById8, viewFindChildViewById9, viewFindChildViewById10, viewFindChildViewById11, viewFindChildViewById12);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this._BOUNDARY;
    }
}
