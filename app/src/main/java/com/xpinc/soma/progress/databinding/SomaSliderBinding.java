package com.xpinc.soma.progress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.slider.RangeSlider;
import com.xpinc.soma.progress.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaSliderBinding implements ViewBinding {
    private final RelativeLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final RangeSlider IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaSliderBinding(RelativeLayout relativeLayout, RangeSlider rangeSlider, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = relativeLayout;
        this.IsEnabledMessage = rangeSlider;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static SomaSliderBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessageCompanion;
        RangeSlider rangeSlider = (RangeSlider) ViewBindings.findChildViewById(viewInflate, i);
        if (rangeSlider != null) {
            i = R.id.ColorUtils;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.ColorUtilsCompanion;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView2 != null) {
                    return new SomaSliderBinding((RelativeLayout) viewInflate, rangeSlider, somaTextView, somaTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}
