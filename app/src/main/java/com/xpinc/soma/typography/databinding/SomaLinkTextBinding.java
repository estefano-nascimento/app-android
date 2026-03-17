package com.xpinc.soma.typography.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.typography.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaLinkTextBinding implements ViewBinding {
    public final AppCompatImageView ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;

    private SomaLinkTextBinding(LinearLayout linearLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessage = somaTextView;
    }

    public static SomaLinkTextBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessageCompanion;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (appCompatImageView != null) {
            i = R.id.ColorUtils;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaLinkTextBinding((LinearLayout) viewInflate, appCompatImageView, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
