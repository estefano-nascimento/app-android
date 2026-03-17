package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardImageMdBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    public final FrameLayout WakelockPlusApiCompanion;

    private SomaCardImageMdBinding(CardView cardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, FrameLayout frameLayout, FrameLayout frameLayout2, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.FlutterError = cardView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.WakelockPlusApi = frameLayout;
        this.WakelockPlusApiCompanion = frameLayout2;
        this.ToggleMessageCompanion = somaTextView2;
        this.ToggleMessage = somaTextView3;
    }

    public static SomaCardImageMdBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplBase;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatImageView2 != null) {
                        i = R.id.MediaBrowserCompatServiceBinderWrapper;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout != null) {
                            i = R.id.MediaBrowserCompatSearchResultReceiver;
                            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (frameLayout2 != null) {
                                i = R.id.MediaSessionCompatResultReceiverWrapper1;
                                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView2 != null) {
                                    i = R.id.ResultReceiver;
                                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView3 != null) {
                                        return new SomaCardImageMdBinding((CardView) viewInflate, constraintLayout, somaTextView, appCompatImageView, appCompatImageView2, frameLayout, frameLayout2, somaTextView2, somaTextView3);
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
