package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerExpandableButtonNormalBinding implements ViewBinding {
    public final MotionLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;
    public final CardView Messages_gKt;
    private final View ToggleMessage;
    public final SomaTextView WakelockPlusApi;

    private SomaBannerExpandableButtonNormalBinding(View view, SomaButton somaButton, SomaTextView somaTextView, AppCompatImageView appCompatImageView, MotionLayout motionLayout, Guideline guideline, SomaTextView somaTextView2, CardView cardView) {
        this.ToggleMessage = view;
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = appCompatImageView;
        this.ColorUtils = motionLayout;
        this.IsEnabledMessageCompanion = guideline;
        this.WakelockPlusApi = somaTextView2;
        this.Messages_gKt = cardView;
    }

    public static SomaBannerExpandableButtonNormalBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup);
        int i = R.id.ColorUtils;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewGroup, i);
        if (somaButton != null) {
            i = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
            if (somaTextView != null) {
                i = R.id.IsEnabledMessageCompanion;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                if (appCompatImageView != null) {
                    i = R.id.WakelockPlusApiCompanion;
                    MotionLayout motionLayout = (MotionLayout) ViewBindings.findChildViewById(viewGroup, i);
                    if (motionLayout != null) {
                        i = R.id.ToggleMessageCompanion;
                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewGroup, i);
                        if (guideline != null) {
                            i = R.id.Messages_gKt;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaTextView2 != null) {
                                i = R.id.WakelockPlusApi;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
                                if (cardView != null) {
                                    return new SomaBannerExpandableButtonNormalBinding(viewGroup, somaButton, somaTextView, appCompatImageView, motionLayout, guideline, somaTextView2, cardView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ToggleMessage;
    }
}
