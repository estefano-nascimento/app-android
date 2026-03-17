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
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardProductMdBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final CardView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final LinkText WakelockPlusApiCompanion;

    private SomaCardProductMdBinding(CardView cardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, AppCompatImageView appCompatImageView, ImageView imageView, LinkText linkText, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        this.Messages_gKt = cardView;
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
        this.ColorUtils = appCompatImageView;
        this.ColorUtilsCompanion = imageView;
        this.WakelockPlusApiCompanion = linkText;
        this.WakelockPlusApi = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
    }

    public static SomaCardProductMdBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IEngagementSignalsCallbackStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IEngagementSignalsCallbackStub;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (constraintLayout != null) {
            i = R.id.ITrustedWebActivityCallbackDefault;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.IPostMessageServiceStub;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView2 != null) {
                    i = R.id.IPostMessageServiceStubProxy;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatImageView != null) {
                        i = R.id.ITrustedWebActivityCallback;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (imageView != null) {
                            i = R.id.IPostMessageService_Parcel;
                            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                            if (linkText != null) {
                                i = R.id.ITrustedWebActivityService;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.ITrustedWebActivityServiceDefault;
                                    SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView4 != null) {
                                        return new SomaCardProductMdBinding((CardView) viewInflate, constraintLayout, somaTextView, somaTextView2, appCompatImageView, imageView, linkText, somaTextView3, somaTextView4);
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
