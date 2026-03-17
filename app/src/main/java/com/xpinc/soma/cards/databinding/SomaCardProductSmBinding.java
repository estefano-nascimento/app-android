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
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardProductSmBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final CardView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCardProductSmBinding(CardView cardView, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, AppCompatImageView appCompatImageView, ImageView imageView, SomaTextView somaTextView3) {
        this.WakelockPlusApi = cardView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.ColorUtilsCompanion = imageView;
        this.WakelockPlusApiCompanion = somaTextView3;
    }

    public static SomaCardProductSmBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IEngagementSignalsCallbackStubProxy, viewGroup, false);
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
                            i = R.id.ITrustedWebActivityServiceDefault;
                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView3 != null) {
                                return new SomaCardProductSmBinding((CardView) viewInflate, constraintLayout, somaTextView, somaTextView2, appCompatImageView, imageView, somaTextView3);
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
        return this.WakelockPlusApi;
    }
}
