package com.xpinc.soma.shortcuts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaShortcutSmSkeletonBinding implements ViewBinding {
    private final View ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final CardView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaShortcutSmSkeletonBinding(View view, ConstraintLayout constraintLayout, CardView cardView, SomaTextView somaTextView) {
        this.ColorUtils = view;
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = cardView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SomaShortcutSmSkeletonBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup);
        int i = R.id.ColorUtilsCompanion;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
        if (constraintLayout != null) {
            i = R.id.FlutterError;
            CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
            if (cardView != null) {
                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    return new SomaShortcutSmSkeletonBinding(viewGroup, constraintLayout, cardView, somaTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtils;
    }
}
