package com.xpinc.soma.toolbar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaToolbarContentBinding implements ViewBinding {
    public final RelativeLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final View Messages_gKt;
    public final SomaTextView ToggleMessage;

    private SomaToolbarContentBinding(View view, RelativeLayout relativeLayout, SomaButton somaButton, ImageView imageView, ImageView imageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.Messages_gKt = view;
        this.ColorUtils = relativeLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = imageView2;
        this.IsEnabledMessage = somaTextView;
        this.ToggleMessage = somaTextView2;
    }

    public static SomaToolbarContentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup);
        int i = R.id.IsEnabledMessage;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewGroup, i);
        if (relativeLayout != null) {
            i = R.id.ColorUtilsCompanion;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewGroup, i);
            if (somaButton != null) {
                i = R.id.FlutterError;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewGroup, i);
                if (imageView != null) {
                    i = R.id.ColorUtils;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewGroup, i);
                    if (imageView2 != null) {
                        i = R.id.IsEnabledMessageCompanion;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaTextView != null) {
                            i = R.id.ToggleMessageCompanion;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaTextView2 != null) {
                                return new SomaToolbarContentBinding(viewGroup, relativeLayout, somaButton, imageView, imageView2, somaTextView, somaTextView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.Messages_gKt;
    }
}
