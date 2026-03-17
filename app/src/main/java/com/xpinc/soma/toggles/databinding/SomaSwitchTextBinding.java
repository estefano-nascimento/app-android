package com.xpinc.soma.toggles.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.toggles.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaSwitchTextBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final Guideline WakelockPlusApiCompanion;

    private SomaSwitchTextBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, ConstraintLayout constraintLayout2, FrameLayout frameLayout, Guideline guideline) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtilsCompanion = constraintLayout2;
        this.IsEnabledMessage = frameLayout;
        this.WakelockPlusApiCompanion = guideline;
    }

    public static SomaSwitchTextBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessage;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                i = R.id.ColorUtils;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout != null) {
                    i = R.id.IsEnabledMessageCompanion;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewInflate, i);
                    if (guideline != null) {
                        return new SomaSwitchTextBinding(constraintLayout, somaTextView, somaTextView2, constraintLayout, frameLayout, guideline);
                    }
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
