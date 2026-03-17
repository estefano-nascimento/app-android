package com.xpinc.soma.feedback.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.feedback.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaFeedbackBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    private final View ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaFeedbackBinding(View view, ImageView imageView, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = view;
        this.FlutterError = imageView;
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static SomaFeedbackBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        int i = R.id.IsEnabledMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewGroup, i);
        if (imageView != null) {
            i = R.id.ColorUtils;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
            if (constraintLayout != null) {
                i = R.id.IsEnabledMessage;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    i = R.id.ColorUtilsCompanion;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                    if (somaTextView2 != null) {
                        return new SomaFeedbackBinding(viewGroup, imageView, constraintLayout, somaTextView, somaTextView2);
                    }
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
