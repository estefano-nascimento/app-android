package com.xpinc.soma.error.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.error.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaComponentErrorBinding implements ViewBinding {
    private final LinearLayout ColorUtilsCompanion;
    public final ImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaComponentErrorBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessage = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SomaComponentErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaComponentErrorBinding((LinearLayout) viewInflate, imageView, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
