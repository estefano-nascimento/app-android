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
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardBankInfoBinding implements ViewBinding {
    public final SomaTextView ArtificialStackFrames;
    public final AppCompatImageView ColorUtils;
    public final Guideline ColorUtilsCompanion;
    public final AppCompatImageView CoroutineDebuggingKt;
    public final ConstraintLayout FlutterError;
    public final ImageView ICustomTabsCallback;
    public final ConstraintLayout ICustomTabsCallbackDefault;
    public final ConstraintLayout ICustomTabsCallbackStub;
    public final SomaTextView ICustomTabsCallbackStubProxy;
    public final View ICustomTabsCallback_Parcel;
    public final SomaTextView ICustomTabsService;
    public final SomaTextView ICustomTabsServiceDefault;
    private final LinearLayout IEngagementSignalsCallback;
    public final CardView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final AppCompatImageView ToggleMessageCompanion;
    public final ConstraintLayout WakelockPlusApi;
    public final AppCompatImageView WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ConstraintLayout WakelockPlusApiCompanioncodec2;
    public final SomaTextView _BOUNDARY;
    public final SomaTextView _CREATION;

    private SomaCardBankInfoBinding(LinearLayout linearLayout, Guideline guideline, CardView cardView, SomaTextView somaTextView, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaTextView somaTextView3, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView2, SomaTextView somaTextView4, ConstraintLayout constraintLayout3, SomaTextView somaTextView5, ConstraintLayout constraintLayout4, AppCompatImageView appCompatImageView3, SomaTextView somaTextView6, SomaTextView somaTextView7, ImageView imageView, SomaTextView somaTextView8, ConstraintLayout constraintLayout5, AppCompatImageView appCompatImageView4, SomaTextView somaTextView9, SomaTextView somaTextView10, ConstraintLayout constraintLayout6, SomaTextView somaTextView11, View view) {
        this.IEngagementSignalsCallback = linearLayout;
        this.ColorUtilsCompanion = guideline;
        this.IsEnabledMessage = cardView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = appCompatImageView;
        this.ToggleMessage = somaTextView2;
        this.Messages_gKt = somaTextView3;
        this.WakelockPlusApi = constraintLayout2;
        this.ToggleMessageCompanion = appCompatImageView2;
        this.WakelockPlusApiCompanion = somaTextView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout3;
        this.ArtificialStackFrames = somaTextView5;
        this.WakelockPlusApiCompanioncodec2 = constraintLayout4;
        this.WakelockPlusApiCodec = appCompatImageView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView6;
        this._BOUNDARY = somaTextView7;
        this.ICustomTabsCallback = imageView;
        this._CREATION = somaTextView8;
        this.ICustomTabsCallbackDefault = constraintLayout5;
        this.CoroutineDebuggingKt = appCompatImageView4;
        this.ICustomTabsServiceDefault = somaTextView9;
        this.ICustomTabsCallbackStubProxy = somaTextView10;
        this.ICustomTabsCallbackStub = constraintLayout6;
        this.ICustomTabsService = somaTextView11;
        this.ICustomTabsCallback_Parcel = view;
    }

    public static SomaCardBankInfoBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.Messages_gKt;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewInflate, i);
        if (guideline != null) {
            i = R.id.ITrustedWebActivityService_Parcel;
            CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
            if (cardView != null) {
                i = R.id.INotificationSideChannelDefault;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.INotificationSideChannel;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (constraintLayout != null) {
                        i = R.id.ITrustedWebActivityServiceStubProxy;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView != null) {
                            i = R.id.INotificationSideChannel_Parcel;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.INotificationSideChannelStub;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.RemoteActionCompatParcelizer;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                    if (constraintLayout2 != null) {
                                        i = R.id.INotificationSideChannelStubProxy;
                                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (appCompatImageView2 != null) {
                                            i = R.id.read;
                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaTextView4 != null) {
                                                i = R.id.IconCompatParcelizer;
                                                ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                if (constraintLayout3 != null) {
                                                    i = R.id.AudioAttributesCompatParcelizer;
                                                    SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (somaTextView5 != null) {
                                                        i = R.id.write;
                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                        if (constraintLayout4 != null) {
                                                            i = R.id.AudioAttributesImplApi21Parcelizer;
                                                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                            if (appCompatImageView3 != null) {
                                                                i = R.id.AudioAttributesImplApi26Parcelizer;
                                                                SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                if (somaTextView6 != null) {
                                                                    i = R.id.MediaBrowserCompatApi21Impl;
                                                                    SomaTextView somaTextView7 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                    if (somaTextView7 != null) {
                                                                        i = R.id.AudioAttributesImplBaseParcelizer;
                                                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                                        if (imageView != null) {
                                                                            i = R.id.MediaBrowserCompatConnectionCallback;
                                                                            SomaTextView somaTextView8 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                            if (somaTextView8 != null) {
                                                                                i = R.id.MediaBrowserCompatCallbackHandler;
                                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                                                if (constraintLayout5 != null) {
                                                                                    i = R.id.MediaBrowserCompat;
                                                                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                                                                    if (appCompatImageView4 != null) {
                                                                                        i = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
                                                                                        SomaTextView somaTextView9 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                                        if (somaTextView9 != null) {
                                                                                            i = R.id.MediaBrowserCompatCustomActionResultReceiver;
                                                                                            SomaTextView somaTextView10 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                                            if (somaTextView10 != null) {
                                                                                                i = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
                                                                                                ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                                                                if (constraintLayout6 != null) {
                                                                                                    i = R.id.MediaBrowserCompatCustomActionCallback;
                                                                                                    SomaTextView somaTextView11 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                                                    if (somaTextView11 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaBrowserCompatItemCallback))) != null) {
                                                                                                        return new SomaCardBankInfoBinding((LinearLayout) viewInflate, guideline, cardView, somaTextView, constraintLayout, appCompatImageView, somaTextView2, somaTextView3, constraintLayout2, appCompatImageView2, somaTextView4, constraintLayout3, somaTextView5, constraintLayout4, appCompatImageView3, somaTextView6, somaTextView7, imageView, somaTextView8, constraintLayout5, appCompatImageView4, somaTextView9, somaTextView10, constraintLayout6, somaTextView11, viewFindChildViewById);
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
        return this.IEngagementSignalsCallback;
    }
}
