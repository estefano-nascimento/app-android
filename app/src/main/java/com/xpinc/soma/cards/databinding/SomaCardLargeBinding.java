package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardLargeBinding implements ViewBinding {
    public final SomaHideableTextView ArtificialStackFrames;
    public final SomaHideableTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaHideableTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final ImageView ToggleMessageCompanion;
    public final AppCompatImageView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final FrameLayout WakelockPlusApiCompanion;
    public final SomaHideableTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaTextView WakelockPlusApiCompanioncodec2;
    private final CardView _BOUNDARY;

    private SomaCardLargeBinding(CardView cardView, SomaTextView somaTextView, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView2, SomaHideableTextView somaHideableTextView2, ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaTextView somaTextView3, ImageView imageView, AppCompatImageView appCompatImageView, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7, SomaHideableTextView somaHideableTextView3, SomaHideableTextView somaHideableTextView4) {
        this._BOUNDARY = cardView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaHideableTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.FlutterError = somaHideableTextView2;
        this.IsEnabledMessage = constraintLayout;
        this.WakelockPlusApiCompanion = frameLayout;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessageCompanion = imageView;
        this.WakelockPlusApi = appCompatImageView;
        this.ToggleMessage = somaTextView4;
        this.WakelockPlusApiCodec = somaTextView5;
        this.WakelockPlusApiCompanioncodec2 = somaTextView6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView7;
        this.ArtificialStackFrames = somaHideableTextView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaHideableTextView4;
    }

    public static SomaCardLargeBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsService_Parcel, (ViewGroup) null, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi211;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.MediaBrowserCompatItemReceiver;
            SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaHideableTextView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi21;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView2 != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplApi212;
                    SomaHideableTextView somaHideableTextView2 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaHideableTextView2 != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (constraintLayout != null) {
                            i = R.id.MediaBrowserCompatMediaBrowserImplBase;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (frameLayout != null) {
                                i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (imageView != null) {
                                        i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (appCompatImageView != null) {
                                            i = R.id.MediaSessionCompatResultReceiverWrapper1;
                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaTextView4 != null) {
                                                i = R.id.PlaybackStateCompat;
                                                SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                if (somaTextView5 != null) {
                                                    i = R.id.ResultReceiver;
                                                    SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (somaTextView6 != null) {
                                                        i = R.id.IResultReceiver2StubProxy;
                                                        SomaTextView somaTextView7 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                        if (somaTextView7 != null) {
                                                            i = R.id.IResultReceiver2Stub;
                                                            SomaHideableTextView somaHideableTextView3 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                            if (somaHideableTextView3 != null) {
                                                                i = R.id.ResultReceiverMyResultReceiver;
                                                                SomaHideableTextView somaHideableTextView4 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                                if (somaHideableTextView4 != null) {
                                                                    return new SomaCardLargeBinding((CardView) viewInflate, somaTextView, somaHideableTextView, somaTextView2, somaHideableTextView2, constraintLayout, frameLayout, somaTextView3, imageView, appCompatImageView, somaTextView4, somaTextView5, somaTextView6, somaTextView7, somaHideableTextView3, somaHideableTextView4);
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
        return this._BOUNDARY;
    }
}
