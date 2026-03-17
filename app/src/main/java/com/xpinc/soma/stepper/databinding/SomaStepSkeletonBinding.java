package com.xpinc.soma.stepper.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.stepper.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaStepSkeletonBinding implements ViewBinding {
    public final Guideline ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final CardView IsEnabledMessage;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    private SomaStepSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, CardView cardView, CardView cardView2, CardView cardView3, Guideline guideline) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.ColorUtilsCompanion = cardView;
        this.IsEnabledMessage = cardView2;
        this.FlutterError = cardView3;
        this.ColorUtils = guideline;
    }

    public static SomaStepSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
        if (cardView != null) {
            i = R.id.ToggleMessage;
            CardView cardView2 = (CardView) ViewBindings.findChildViewById(viewInflate, i);
            if (cardView2 != null) {
                i = R.id.WakelockPlusApi;
                CardView cardView3 = (CardView) ViewBindings.findChildViewById(viewInflate, i);
                if (cardView3 != null) {
                    i = R.id.WakelockPlusApiCompanion;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewInflate, i);
                    if (guideline != null) {
                        return new SomaStepSkeletonBinding((ShimmerFrameLayout) viewInflate, cardView, cardView2, cardView3, guideline);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
