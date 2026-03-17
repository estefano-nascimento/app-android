package com.xpinc.soma.alerts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.alerts.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaAlertBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final LinearLayout IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    private SomaAlertBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, AppCompatImageView appCompatImageView2, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessage = linearLayout2;
        this.FlutterError = appCompatImageView2;
        this.ColorUtils = somaTextView;
    }

    public static SomaAlertBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtilsCompanion;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (appCompatImageView != null) {
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            i = R.id.FlutterError;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView2 != null) {
                i = R.id.IsEnabledMessageCompanion;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    return new SomaAlertBinding(linearLayout, appCompatImageView, linearLayout, appCompatImageView2, somaTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
