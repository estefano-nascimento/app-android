package com.xpinc.soma.stepper.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.stepper.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaStepNormalBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final LinkText IsEnabledMessageCompanion;
    public final View ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    private final View WakelockPlusApiCompanion;

    private SomaStepNormalBinding(View view, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2, ImageView imageView, FrameLayout frameLayout, View view2, View view3, SomaTextView somaTextView3) {
        this.WakelockPlusApiCompanion = view;
        this.IsEnabledMessageCompanion = linkText;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = frameLayout;
        this.ToggleMessage = view2;
        this.WakelockPlusApi = view3;
        this.ToggleMessageCompanion = somaTextView3;
    }

    public static SomaStepNormalBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup);
        int i = R.id.IsEnabledMessageCompanion;
        LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewGroup, i);
        if (linkText != null) {
            i = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
            if (somaTextView != null) {
                i = R.id.IsEnabledMessage;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView2 != null) {
                    i = R.id.ColorUtils;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewGroup, i);
                    if (imageView != null) {
                        i = R.id.ColorUtilsCompanion;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewGroup, i);
                        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.ToggleMessage))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewGroup, (i = R.id.ToggleMessageCompanion))) != null) {
                            i = R.id.WakelockPlusApi;
                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaTextView3 != null) {
                                return new SomaStepNormalBinding(viewGroup, linkText, somaTextView, somaTextView2, imageView, frameLayout, viewFindChildViewById, viewFindChildViewById2, somaTextView3);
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
        return this.WakelockPlusApiCompanion;
    }
}
