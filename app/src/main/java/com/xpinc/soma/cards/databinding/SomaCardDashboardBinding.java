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
public final class SomaCardDashboardBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final CardView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaHideableTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCardDashboardBinding(CardView cardView, ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaTextView somaTextView, ImageView imageView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaHideableTextView somaHideableTextView) {
        this.Messages_gKt = cardView;
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = frameLayout;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.WakelockPlusApi = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.WakelockPlusApiCompanion = somaTextView4;
        this.ToggleMessageCompanion = somaHideableTextView;
    }

    public static SomaCardDashboardBinding ColorUtils(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessageCompanion, (ViewGroup) null, false);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplBase;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView != null) {
                            i = R.id.MediaSessionCompatResultReceiverWrapper1;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.PlaybackStateCompat;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.ResultReceiver;
                                    SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView4 != null) {
                                        i = R.id.ResultReceiverMyResultReceiver;
                                        SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaHideableTextView != null) {
                                            return new SomaCardDashboardBinding((CardView) viewInflate, constraintLayout, frameLayout, somaTextView, imageView, appCompatImageView, somaTextView2, somaTextView3, somaTextView4, somaHideableTextView);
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
        return this.Messages_gKt;
    }
}
