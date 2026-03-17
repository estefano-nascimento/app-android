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

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardBankInfoSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final ShimmerFrameLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    private SomaCardBankInfoSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, SomaTextView somaTextView, ConstraintLayout constraintLayout, View view, SomaTextView somaTextView2, ConstraintLayout constraintLayout2, View view2, SomaTextView somaTextView3, View view3, View view4, ConstraintLayout constraintLayout3) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = view;
        this.ColorUtilsCompanion = somaTextView2;
        this.WakelockPlusApi = constraintLayout2;
        this.ToggleMessage = view2;
        this.WakelockPlusApiCompanion = somaTextView3;
        this.Messages_gKt = view3;
        this.ToggleMessageCompanion = view4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout3;
    }

    public static SomaCardBankInfoSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.MediaControllerCompatMediaControllerImplBase;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.MediaControllerCompatTransportControlsApi21;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaControllerCompatTransportControlsApi23))) != null) {
                i = R.id.MediaControllerCompatTransportControlsApi24;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView2 != null) {
                    i = R.id.MediaControllerCompatTransportControlsApi29;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (constraintLayout2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaControllerCompatTransportControlsBase))) != null) {
                        i = R.id.MediaSessionCompat;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView3 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatCallbackMediaSessionCallbackApi21))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaSessionCompatCallbackCallbackHandler))) != null) {
                            i = R.id.MediaSessionCompatCallback;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (constraintLayout3 != null) {
                                return new SomaCardBankInfoSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, somaTextView, constraintLayout, viewFindChildViewById, somaTextView2, constraintLayout2, viewFindChildViewById2, somaTextView3, viewFindChildViewById3, viewFindChildViewById4, constraintLayout3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
