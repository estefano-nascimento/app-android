package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardImageActionBinding implements ViewBinding {
    public final SomaButton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final CardView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final ImageView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final AppCompatImageView WakelockPlusApi;
    public final AppCompatImageView WakelockPlusApiCompanion;

    private SomaCardImageActionBinding(CardView cardView, SomaButton somaButton, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2) {
        this.FlutterError = cardView;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = constraintLayout2;
        this.WakelockPlusApi = appCompatImageView2;
        this.WakelockPlusApiCompanion = appCompatImageView3;
        this.ToggleMessageCompanion = somaTextView;
        this.Messages_gKt = imageView;
        this.ToggleMessage = somaTextView2;
    }

    public static SomaCardImageActionBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ArtificialStackFrames, (ViewGroup) null, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi213;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
        if (somaButton != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null) {
                i = R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView != null) {
                    i = R.id.MediaBrowserCompatMediaItem;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (constraintLayout2 != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView2 != null) {
                            i = R.id.MediaBrowserCompatSearchCallback;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatImageView3 != null) {
                                i = R.id.MediaBrowserCompatMediaItem1;
                                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView != null) {
                                    i = R.id.MediaBrowserCompatSubscription;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (imageView != null) {
                                        i = R.id.ResultReceiver;
                                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView2 != null) {
                                            return new SomaCardImageActionBinding((CardView) viewInflate, somaButton, constraintLayout, appCompatImageView, constraintLayout2, appCompatImageView2, appCompatImageView3, somaTextView, imageView, somaTextView2);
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
        return this.FlutterError;
    }
}
