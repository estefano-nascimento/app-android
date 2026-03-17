package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaBadgeRisk;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardSuggestionBinding implements ViewBinding {
    public final ConstraintLayout ArtificialStackFrames;
    public final CardView ColorUtils;
    public final SomaBadgeRisk ColorUtilsCompanion;
    public final SomaTextView CoroutineDebuggingKt;
    public final TextView FlutterError;
    public final AppCompatImageView ICustomTabsCallback;
    public final AppCompatImageView ICustomTabsCallbackDefault;
    public final Guideline IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final SomaButton Messages_gKt;
    public final SomaButton ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final SomaButton WakelockPlusApi;
    public final AppCompatImageView WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ImageView WakelockPlusApiCompanioncodec2;
    public final LinearLayout _BOUNDARY;
    private final CardView _CREATION;

    private SomaCardSuggestionBinding(CardView cardView, Guideline guideline, SomaBadgeRisk somaBadgeRisk, TextView textView, CardView cardView2, SomaButton somaButton, SomaButton somaButton2, SomaButton somaButton3, SomaButton somaButton4, ConstraintLayout constraintLayout, SomaTextView somaTextView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout3, SomaTextView somaTextView2, ImageView imageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, AppCompatImageView appCompatImageView3, SomaTextView somaTextView3) {
        this._CREATION = cardView;
        this.IsEnabledMessage = guideline;
        this.ColorUtilsCompanion = somaBadgeRisk;
        this.FlutterError = textView;
        this.ColorUtils = cardView2;
        this.IsEnabledMessageCompanion = somaButton;
        this.Messages_gKt = somaButton2;
        this.ToggleMessage = somaButton3;
        this.WakelockPlusApi = somaButton4;
        this.ToggleMessageCompanion = constraintLayout;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ArtificialStackFrames = constraintLayout2;
        this.WakelockPlusApiCodec = appCompatImageView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView2;
        this.WakelockPlusApiCompanioncodec2 = imageView;
        this.ICustomTabsCallbackDefault = appCompatImageView2;
        this._BOUNDARY = linearLayout;
        this.ICustomTabsCallback = appCompatImageView3;
        this.CoroutineDebuggingKt = somaTextView3;
    }

    public static SomaCardSuggestionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityService, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.Messages_gKt;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewInflate, i);
        if (guideline != null) {
            i = R.id.ITrustedWebActivityServiceStub;
            SomaBadgeRisk somaBadgeRisk = (SomaBadgeRisk) ViewBindings.findChildViewById(viewInflate, i);
            if (somaBadgeRisk != null) {
                i = R.id.IMediaSessionStub;
                TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                if (textView != null) {
                    CardView cardView = (CardView) viewInflate;
                    i = R.id.PlaybackStateCompat1;
                    SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaButton != null) {
                        i = R.id.PlaybackStateCompatBuilder;
                        SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaButton2 != null) {
                            i = R.id.PlaybackStateCompatCustomActionBuilder;
                            SomaButton somaButton3 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaButton3 != null) {
                                i = R.id.PlaybackStateCompatCustomAction;
                                SomaButton somaButton4 = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaButton4 != null) {
                                    i = R.id.PlaybackStateCompatApi22Impl;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                    if (constraintLayout != null) {
                                        i = R.id.PlaybackStateCompatCustomAction1;
                                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView != null) {
                                            i = R.id.PlaybackStateCompatMediaKeyAction;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                            if (constraintLayout2 != null) {
                                                i = R.id.PlaybackStateCompatState;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                if (appCompatImageView != null) {
                                                    i = R.id.PlaybackStateCompatShuffleMode;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (constraintLayout3 != null) {
                                                        i = R.id.PlaybackStateCompatRepeatMode;
                                                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                        if (somaTextView2 != null) {
                                                            i = R.id.IResultReceiver;
                                                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                            if (imageView != null) {
                                                                i = R.id.IResultReceiver_Parcel;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                                if (appCompatImageView2 != null) {
                                                                    i = R.id.IResultReceiverStubProxy;
                                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                                    if (linearLayout != null) {
                                                                        i = R.id.IResultReceiverDefault;
                                                                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                                        if (appCompatImageView3 != null) {
                                                                            i = R.id.IResultReceiver2;
                                                                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                            if (somaTextView3 != null) {
                                                                                return new SomaCardSuggestionBinding(cardView, guideline, somaBadgeRisk, textView, cardView, somaButton, somaButton2, somaButton3, somaButton4, constraintLayout, somaTextView, constraintLayout2, appCompatImageView, constraintLayout3, somaTextView2, imageView, appCompatImageView2, linearLayout, appCompatImageView3, somaTextView3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this._CREATION;
    }
}
