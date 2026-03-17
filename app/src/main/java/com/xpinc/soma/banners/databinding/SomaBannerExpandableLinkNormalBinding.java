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
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerExpandableLinkNormalBinding implements ViewBinding {
    public final LinkText ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final MotionLayout IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    private final View ToggleMessageCompanion;
    public final CardView WakelockPlusApiCompanion;

    private SomaBannerExpandableLinkNormalBinding(View view, SomaTextView somaTextView, AppCompatImageView appCompatImageView, LinkText linkText, MotionLayout motionLayout, Guideline guideline, SomaTextView somaTextView2, CardView cardView) {
        this.ToggleMessageCompanion = view;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = appCompatImageView;
        this.ColorUtils = linkText;
        this.IsEnabledMessage = motionLayout;
        this.IsEnabledMessageCompanion = guideline;
        this.ToggleMessage = somaTextView2;
        this.WakelockPlusApiCompanion = cardView;
    }

    public static SomaBannerExpandableLinkNormalBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        int i = R.id.ColorUtilsCompanion;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
        if (somaTextView != null) {
            i = R.id.IsEnabledMessageCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.FlutterError;
                LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewGroup, i);
                if (linkText != null) {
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
                                    return new SomaBannerExpandableLinkNormalBinding(viewGroup, somaTextView, appCompatImageView, linkText, motionLayout, guideline, somaTextView2, cardView);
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
        return this.ToggleMessageCompanion;
    }
}
