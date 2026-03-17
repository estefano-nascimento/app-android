package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardTextBinding implements ViewBinding {
    public final SomaTextView ArtificialStackFrames;
    public final CardView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    private final CardView CoroutineDebuggingKt;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView ICustomTabsCallbackDefault;
    public final Guideline IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final SomaButton ToggleMessage;
    public final SomaButton ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final LinkText WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final AppCompatImageView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaButton WakelockPlusApiCompanioncodec2;
    public final SomaTextView _BOUNDARY;

    private SomaCardTextBinding(CardView cardView, Guideline guideline, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, CardView cardView2, SomaTextView somaTextView, SomaTextView somaTextView2, ImageView imageView, LinearLayout linearLayout, SomaButton somaButton, SomaButton somaButton2, AppCompatImageView appCompatImageView2, LinkText linkText, SomaTextView somaTextView3, SomaButton somaButton3, SomaTextView somaTextView4, AppCompatImageView appCompatImageView3, SomaTextView somaTextView5) {
        this.CoroutineDebuggingKt = cardView;
        this.IsEnabledMessage = guideline;
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = cardView2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.WakelockPlusApi = imageView;
        this.Messages_gKt = linearLayout;
        this.ToggleMessageCompanion = somaButton;
        this.ToggleMessage = somaButton2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = appCompatImageView2;
        this.WakelockPlusApiCodec = linkText;
        this.ArtificialStackFrames = somaTextView3;
        this.WakelockPlusApiCompanioncodec2 = somaButton3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView4;
        this.ICustomTabsCallbackDefault = appCompatImageView3;
        this._BOUNDARY = somaTextView5;
    }

    public static SomaCardTextBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.INotificationSideChannelDefault, (ViewGroup) null, false);
        int i = R.id.Messages_gKt;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewInflate, i);
        if (guideline != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi26;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (constraintLayout != null) {
                    CardView cardView = (CardView) viewInflate;
                    i = R.id.MediaBrowserCompatMediaBrowserImplApi23;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView2 != null) {
                            i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (imageView != null) {
                                i = R.id.MediaBrowserCompatMediaBrowserImplBase6;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (linearLayout != null) {
                                    i = R.id.MediaBrowserCompatMediaBrowserImplBase5;
                                    SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaButton != null) {
                                        i = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                                        SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaButton2 != null) {
                                            i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (appCompatImageView2 != null) {
                                                i = R.id.MediaDescriptionCompat;
                                                LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                                                if (linkText != null) {
                                                    i = R.id.MediaDescriptionCompat1;
                                                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (somaTextView3 != null) {
                                                        i = R.id.MediaControllerCompatCallback;
                                                        SomaButton somaButton3 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                                                        if (somaButton3 != null) {
                                                            i = R.id.MediaSessionCompatResultReceiverWrapper1;
                                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                            if (somaTextView4 != null) {
                                                                i = R.id.ParcelableVolumeInfo1;
                                                                AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                                if (appCompatImageView3 != null) {
                                                                    i = R.id.ResultReceiver;
                                                                    SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                    if (somaTextView5 != null) {
                                                                        return new SomaCardTextBinding(cardView, guideline, appCompatImageView, constraintLayout, cardView, somaTextView, somaTextView2, imageView, linearLayout, somaButton, somaButton2, appCompatImageView2, linkText, somaTextView3, somaButton3, somaTextView4, appCompatImageView3, somaTextView5);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
        return this.CoroutineDebuggingKt;
    }
}
