package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerExpandableLinkErrorBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    private final View IsEnabledMessage;
    public final MotionLayout IsEnabledMessageCompanion;

    private SomaBannerExpandableLinkErrorBinding(View view, CardView cardView, AppCompatImageView appCompatImageView, SomaTextView somaTextView, MotionLayout motionLayout) {
        this.IsEnabledMessage = view;
        this.ColorUtilsCompanion = cardView;
        this.FlutterError = appCompatImageView;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = motionLayout;
    }

    public static SomaBannerExpandableLinkErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ColorUtils, viewGroup);
        int i = R.id.WakelockPlusApiCompanioncodec2;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
        if (cardView != null) {
            i = R.id.WakelockPlusApiCodec;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.ArtificialStackFrames;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    MotionLayout motionLayout = (MotionLayout) ViewBindings.findChildViewById(viewGroup, i);
                    if (motionLayout != null) {
                        return new SomaBannerExpandableLinkErrorBinding(viewGroup, cardView, appCompatImageView, somaTextView, motionLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.IsEnabledMessage;
    }
}
