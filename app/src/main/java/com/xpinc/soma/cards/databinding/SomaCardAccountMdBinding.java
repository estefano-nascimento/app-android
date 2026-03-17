package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardAccountMdBinding implements ViewBinding {
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final SomaHideableTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    private final CardView ToggleMessage;
    public final SomaHideableTextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCardAccountMdBinding(CardView cardView, SomaHideableTextView somaHideableTextView, ImageView imageView, ConstraintLayout constraintLayout, SomaTextView somaTextView, ImageView imageView2, View view, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaHideableTextView somaHideableTextView2) {
        this.ToggleMessage = cardView;
        this.IsEnabledMessage = somaHideableTextView;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = imageView2;
        this.WakelockPlusApi = view;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessageCompanion = somaHideableTextView2;
    }

    public static SomaCardAccountMdBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false);
        int i = R.id.ITrustedWebActivityCallbackStub;
        SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaHideableTextView != null) {
            i = R.id.ITrustedWebActivityCallbackStubProxy;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (constraintLayout != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.MediaControllerCompat))) != null) {
                            i = R.id.MediaSessionCompatResultReceiverWrapper1;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.ResultReceiver;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.ResultReceiverMyResultReceiver;
                                    SomaHideableTextView somaHideableTextView2 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaHideableTextView2 != null) {
                                        return new SomaCardAccountMdBinding((CardView) viewInflate, somaHideableTextView, imageView, constraintLayout, somaTextView, imageView2, viewFindChildViewById, somaTextView2, somaTextView3, somaHideableTextView2);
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
        return this.ToggleMessage;
    }
}
