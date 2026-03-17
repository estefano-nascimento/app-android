package com.xpinc.soma.inputs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.inputs.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaUnitsBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final View ToggleMessageCompanion;

    private SomaUnitsBinding(View view, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessageCompanion = view;
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.FlutterError = appCompatImageView2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static SomaUnitsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup);
        int i = R.id.ToggleMessageCompanion;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
        if (constraintLayout != null) {
            i = R.id.Messages_gKt;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                if (appCompatImageView2 != null) {
                    i = R.id.WakelockPlusApiCodec;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                    if (somaTextView != null) {
                        i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaTextView2 != null) {
                            return new SomaUnitsBinding(viewGroup, constraintLayout, appCompatImageView, appCompatImageView2, somaTextView, somaTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ToggleMessageCompanion;
    }
}
