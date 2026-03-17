package com.xpinc.soma.dialog.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.dialog.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class DialogNormalBinding implements ViewBinding {
    public final LinearLayout ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final LinkText Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    private DialogNormalBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, LinkText linkText, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = linearLayout;
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = imageView2;
        this.IsEnabledMessage = appCompatImageView;
        this.Messages_gKt = linkText;
        this.ToggleMessageCompanion = constraintLayout2;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessage = somaTextView2;
    }

    public static DialogNormalBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessageCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.IsEnabledMessage;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout != null) {
                i = R.id.WakelockPlusApi;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.WakelockPlusApiCompanion;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView2 != null) {
                        i = R.id.ToggleMessageCompanion;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView != null) {
                            i = R.id.Messages_gKt;
                            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                            if (linkText != null) {
                                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (constraintLayout != null) {
                                    i = R.id.WakelockPlusApiCompanioncodec2;
                                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView != null) {
                                        i = R.id.ArtificialStackFrames;
                                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView2 != null) {
                                            return new DialogNormalBinding((ConstraintLayout) viewInflate, linearLayout, frameLayout, imageView, imageView2, appCompatImageView, linkText, constraintLayout, somaTextView, somaTextView2);
                                        }
                                    }
                                }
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
        return this.WakelockPlusApiCompanion;
    }
}
