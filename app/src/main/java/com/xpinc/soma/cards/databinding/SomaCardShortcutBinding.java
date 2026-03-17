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
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardShortcutBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaHideableTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    private final CardView ToggleMessageCompanion;
    public final SomaHideableTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCardShortcutBinding(CardView cardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, ImageView imageView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaHideableTextView somaHideableTextView2) {
        this.ToggleMessageCompanion = cardView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = appCompatImageView;
        this.FlutterError = somaTextView2;
        this.Messages_gKt = somaHideableTextView;
        this.ToggleMessage = somaTextView3;
        this.WakelockPlusApiCompanion = somaTextView4;
        this.WakelockPlusApi = somaHideableTextView2;
    }

    public static SomaCardShortcutBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityCallbackStubProxy, (ViewGroup) null, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatImageView != null) {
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
                                            return new SomaCardShortcutBinding((CardView) viewInflate, constraintLayout, somaTextView, imageView, appCompatImageView, somaTextView2, somaHideableTextView, somaTextView3, somaTextView4, somaHideableTextView2);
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
        return this.ToggleMessageCompanion;
    }
}
