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

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerExpandableButtonErrorBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final MotionLayout ColorUtilsCompanion;
    private final View FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;

    private SomaBannerExpandableButtonErrorBinding(View view, CardView cardView, AppCompatImageView appCompatImageView, SomaTextView somaTextView, MotionLayout motionLayout) {
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = cardView;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = motionLayout;
    }

    public static SomaBannerExpandableButtonErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup);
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
                        return new SomaBannerExpandableButtonErrorBinding(viewGroup, cardView, appCompatImageView, somaTextView, motionLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.FlutterError;
    }
}
