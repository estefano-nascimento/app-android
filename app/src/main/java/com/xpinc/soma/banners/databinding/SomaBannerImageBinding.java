package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.Chip;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerImageBinding implements ViewBinding {
    public final FrameLayout ColorUtils;
    public final Chip ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final ConstraintLayout Messages_gKt;
    public final ImageView ToggleMessage;
    public final ImageView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaBannerImageBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, LinearLayout linearLayout, SomaButton somaButton, Chip chip, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = frameLayout;
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtilsCompanion = chip;
        this.ToggleMessageCompanion = imageView;
        this.Messages_gKt = constraintLayout2;
        this.ToggleMessage = imageView2;
        this.WakelockPlusApiCompanion = somaTextView;
    }

    public static SomaBannerImageBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessage;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.ICustomTabsCallback_Parcel;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (linearLayout != null) {
                i = R.id.ICustomTabsService;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                if (somaButton != null) {
                    i = R.id.ICustomTabsCallbackStubProxy;
                    Chip chip = (Chip) ViewBindings.findChildViewById(viewInflate, i);
                    if (chip != null) {
                        i = R.id.ICustomTabsCallbackStub;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                            i = R.id.ICustomTabsService_Parcel;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (imageView2 != null) {
                                i = R.id.ICustomTabsServiceStubProxy;
                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView != null) {
                                    return new SomaBannerImageBinding(constraintLayout, frameLayout, linearLayout, somaButton, chip, imageView, constraintLayout, imageView2, somaTextView);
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
        return this.FlutterError;
    }
}
