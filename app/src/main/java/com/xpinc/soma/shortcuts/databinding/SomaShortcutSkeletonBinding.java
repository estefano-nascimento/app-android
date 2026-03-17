package com.xpinc.soma.shortcuts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaShortcutSkeletonBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final CardView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    private SomaShortcutSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout, CardView cardView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = cardView;
        this.ColorUtils = somaTextView;
    }

    public static SomaShortcutSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        int i = R.id.ColorUtilsCompanion;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.FlutterError;
            CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
            if (cardView != null) {
                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    return new SomaShortcutSkeletonBinding((ShimmerFrameLayout) viewInflate, constraintLayout, cardView, somaTextView);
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
