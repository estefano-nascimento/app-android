package com.xpinc.soma.alerts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.alerts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaAlertLoadingBinding implements ViewBinding {
    public final LinearLayout ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaAlertLoadingBinding(LinearLayout linearLayout, ProgressBar progressBar, AppCompatImageView appCompatImageView, SomaTextView somaTextView, LinearLayout linearLayout2) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = progressBar;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = linearLayout2;
    }

    public static SomaAlertLoadingBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessage;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(viewInflate, i);
        if (progressBar != null) {
            i = R.id.FlutterError;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.IsEnabledMessageCompanion;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    return new SomaAlertLoadingBinding(linearLayout, progressBar, appCompatImageView, somaTextView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
