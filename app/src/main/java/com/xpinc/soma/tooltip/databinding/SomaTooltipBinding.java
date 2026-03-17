package com.xpinc.soma.tooltip.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.tooltip.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaTooltipBinding implements ViewBinding {
    public final FrameLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final CardView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;

    private SomaTooltipBinding(ConstraintLayout constraintLayout, CardView cardView, FrameLayout frameLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = cardView;
        this.ColorUtils = frameLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = constraintLayout2;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static SomaTooltipBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        int i = R.id.IsEnabledMessageCompanion;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
        if (cardView != null) {
            i = R.id.IsEnabledMessage;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout != null) {
                i = R.id.FlutterError;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                    i = R.id.ColorUtilsCompanion;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        return new SomaTooltipBinding(constraintLayout, cardView, frameLayout, appCompatImageView, constraintLayout, somaTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApi;
    }
}
