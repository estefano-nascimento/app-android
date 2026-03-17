package com.xpinc.soma.infoview.databinding;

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
import com.xpinc.soma.infoview.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaInfoviewItemBinding implements ViewBinding {
    public final ImageView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final LinkText Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    private ViewSomaInfoviewItemBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtilsCompanion = frameLayout;
        this.FlutterError = imageView;
        this.ColorUtils = imageView2;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.Messages_gKt = linkText;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessage = somaTextView2;
    }

    public static ViewSomaInfoviewItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.FlutterError;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout != null) {
                i = R.id.ColorUtilsCompanion;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.IsEnabledMessageCompanion;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView2 != null) {
                        i = R.id.Messages_gKt;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView != null) {
                            i = R.id.WakelockPlusApiCompanion;
                            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                            if (linkText != null) {
                                i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView != null) {
                                    i = R.id.WakelockPlusApiCompanioncodec2;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView2 != null) {
                                        return new ViewSomaInfoviewItemBinding((ConstraintLayout) viewInflate, linearLayout, frameLayout, imageView, imageView2, appCompatImageView, linkText, somaTextView, somaTextView2);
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
