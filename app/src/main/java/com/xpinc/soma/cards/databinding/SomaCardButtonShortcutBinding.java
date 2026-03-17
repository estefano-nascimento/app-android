package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardButtonShortcutBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final Barrier IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final SomaHideableTextView WakelockPlusApiCompanion;
    public final SomaHideableTextView WakelockPlusApiCompanionExternalSyntheticLambda0;

    private SomaCardButtonShortcutBinding(CardView cardView, Barrier barrier, SomaButton somaButton, ConstraintLayout constraintLayout, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaHideableTextView somaHideableTextView2) {
        this.ColorUtils = cardView;
        this.IsEnabledMessageCompanion = barrier;
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaTextView;
        this.WakelockPlusApi = imageView;
        this.Messages_gKt = somaTextView2;
        this.WakelockPlusApiCompanion = somaHideableTextView;
        this.ToggleMessage = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaHideableTextView2;
    }

    public static SomaCardButtonShortcutBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, (ViewGroup) null, false);
        int i = R.id.FlutterError;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(viewInflate, i);
        if (barrier != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi213;
            SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(viewInflate, i);
            if (somaButton != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (constraintLayout != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (imageView != null) {
                            i = R.id.IMediaSession;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.IMediaControllerCallback_Parcel;
                                SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaHideableTextView != null) {
                                    i = R.id.MediaSessionCompatResultReceiverWrapper1;
                                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView3 != null) {
                                        i = R.id.ResultReceiver;
                                        SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView4 != null) {
                                            i = R.id.ResultReceiverMyResultReceiver;
                                            SomaHideableTextView somaHideableTextView2 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaHideableTextView2 != null) {
                                                return new SomaCardButtonShortcutBinding((CardView) viewInflate, barrier, somaButton, constraintLayout, somaTextView, imageView, somaTextView2, somaHideableTextView, somaTextView3, somaTextView4, somaHideableTextView2);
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
        return this.ColorUtils;
    }
}
