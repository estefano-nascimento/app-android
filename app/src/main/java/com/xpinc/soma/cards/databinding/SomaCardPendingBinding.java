package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardPendingBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final RelativeLayout IsEnabledMessageCompanion;
    public final AppCompatImageView Messages_gKt;
    public final AppCompatImageView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    private final CardView WakelockPlusApi;
    public final Space WakelockPlusApiCompanion;

    private SomaCardPendingBinding(CardView cardView, SomaButton somaButton, AppCompatImageView appCompatImageView, RelativeLayout relativeLayout, SomaTextView somaTextView, FrameLayout frameLayout, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, SomaTextView somaTextView2, Space space) {
        this.WakelockPlusApi = cardView;
        this.IsEnabledMessage = somaButton;
        this.ColorUtils = appCompatImageView;
        this.IsEnabledMessageCompanion = relativeLayout;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = frameLayout;
        this.ToggleMessage = appCompatImageView2;
        this.Messages_gKt = appCompatImageView3;
        this.ToggleMessageCompanion = somaTextView2;
        this.WakelockPlusApiCompanion = space;
    }

    public static SomaCardPendingBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
        if (somaButton != null) {
            i = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.MediaDescriptionCompatBuilder;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (relativeLayout != null) {
                    i = R.id.MediaDescriptionCompatApi21Impl;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        i = R.id.MediaMetadataCompat;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout != null) {
                            i = R.id.MediaMetadataCompat1;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatImageView2 != null) {
                                i = R.id.MediaDescriptionCompatApi23Impl;
                                AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                if (appCompatImageView3 != null) {
                                    i = R.id.RatingCompatApi19Impl;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView2 != null) {
                                        i = R.id.ResultReceiver1;
                                        Space space = (Space) ViewBindings.findChildViewById(viewInflate, i);
                                        if (space != null) {
                                            return new SomaCardPendingBinding((CardView) viewInflate, somaButton, appCompatImageView, relativeLayout, somaTextView, frameLayout, appCompatImageView2, appCompatImageView3, somaTextView2, space);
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
        return this.WakelockPlusApi;
    }
}
