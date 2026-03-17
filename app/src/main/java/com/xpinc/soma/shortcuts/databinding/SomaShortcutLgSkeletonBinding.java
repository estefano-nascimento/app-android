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
public final class SomaShortcutLgSkeletonBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    private final View ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final CardView IsEnabledMessageCompanion;

    private SomaShortcutLgSkeletonBinding(View view, ConstraintLayout constraintLayout, CardView cardView, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = view;
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = cardView;
        this.ColorUtils = somaTextView;
    }

    public static SomaShortcutLgSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        int i = R.id.ColorUtilsCompanion;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
        if (constraintLayout != null) {
            i = R.id.FlutterError;
            CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
            if (cardView != null) {
                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    return new SomaShortcutLgSkeletonBinding(viewGroup, constraintLayout, cardView, somaTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
