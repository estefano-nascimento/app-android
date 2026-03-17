package com.xpinc.soma.modals.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.modals.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaModalDialogBinding implements ViewBinding {
    public final SomaButton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final LinkText Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;

    private SomaModalDialogBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaButton somaButton, SomaButton somaButton2, LinkText linkText, SomaTextView somaTextView2) {
        this.WakelockPlusApi = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = constraintLayout2;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtils = somaButton2;
        this.Messages_gKt = linkText;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static SomaModalDialogBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false);
        int i = R.id.IsEnabledMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            i = R.id.IsEnabledMessage;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.FlutterError;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                if (somaButton != null) {
                    i = R.id.ColorUtilsCompanion;
                    SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaButton2 != null) {
                        i = R.id.ColorUtils;
                        LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                        if (linkText != null) {
                            i = R.id.ToggleMessageCompanion;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                return new SomaModalDialogBinding(constraintLayout, imageView, constraintLayout, somaTextView, somaButton, somaButton2, linkText, somaTextView2);
                            }
                        }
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
