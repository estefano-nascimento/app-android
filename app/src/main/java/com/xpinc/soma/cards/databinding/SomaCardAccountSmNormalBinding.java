package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardAccountSmNormalBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaHideableTextView IsEnabledMessageCompanion;
    private final View ToggleMessage;
    public final ViewFlipper WakelockPlusApi;

    private SomaCardAccountSmNormalBinding(View view, SomaHideableTextView somaHideableTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2, ViewFlipper viewFlipper) {
        this.ToggleMessage = view;
        this.IsEnabledMessageCompanion = somaHideableTextView;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = appCompatImageView2;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.WakelockPlusApi = viewFlipper;
    }

    public static SomaCardAccountSmNormalBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup);
        int i = R.id.ICustomTabsServiceStubProxy;
        SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewGroup, i);
        if (somaHideableTextView != null) {
            i = R.id.IPostMessageServiceDefault;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.IPostMessageService;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                if (appCompatImageView2 != null) {
                    i = R.id.IEngagementSignalsCallbackStubProxy;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                    if (somaTextView != null) {
                        i = R.id.IEngagementSignalsCallback_Parcel;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaTextView2 != null) {
                            i = R.id.BackEventCompatCompanion;
                            ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(viewGroup, i);
                            if (viewFlipper != null) {
                                return new SomaCardAccountSmNormalBinding(viewGroup, somaHideableTextView, appCompatImageView, appCompatImageView2, somaTextView, somaTextView2, viewFlipper);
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
        return this.ToggleMessage;
    }
}
