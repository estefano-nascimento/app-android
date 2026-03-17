package com.xpinc.soma.bottomnavigation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.bottomnavigation.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBottomSheetDialogBinding implements ViewBinding {
    public final ImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final View FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final ImageView Messages_gKt;
    public final LinearLayout ToggleMessage;
    public final FrameLayout ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;
    public final LinearLayout WakelockPlusApiCompanion;

    private SomaBottomSheetDialogBinding(LinearLayout linearLayout, View view, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2, LinearLayout linearLayout2, FrameLayout frameLayout, LinearLayout linearLayout3, ImageView imageView2, ConstraintLayout constraintLayout) {
        this.ToggleMessage = linearLayout;
        this.FlutterError = view;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.IsEnabledMessage = linearLayout2;
        this.ToggleMessageCompanion = frameLayout;
        this.WakelockPlusApiCompanion = linearLayout3;
        this.Messages_gKt = imageView2;
        this.WakelockPlusApi = constraintLayout;
    }

    public static SomaBottomSheetDialogBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false);
        int i = R.id.ColorUtilsCompanion;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById != null) {
            i = R.id.IsEnabledMessage;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.ColorUtils;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.FlutterError;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView2 != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        i = R.id.IsEnabledMessageCompanion;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout != null) {
                            i = R.id.ToggleMessageCompanion;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (linearLayout2 != null) {
                                i = R.id.WakelockPlusApi;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                if (imageView2 != null) {
                                    i = R.id.Messages_gKt;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                    if (constraintLayout != null) {
                                        return new SomaBottomSheetDialogBinding(linearLayout, viewFindChildViewById, somaTextView, imageView, somaTextView2, linearLayout, frameLayout, linearLayout2, imageView2, constraintLayout);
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
        return this.ToggleMessage;
    }
}
