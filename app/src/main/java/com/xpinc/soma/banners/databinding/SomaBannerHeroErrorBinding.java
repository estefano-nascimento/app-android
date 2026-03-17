package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerHeroErrorBinding implements ViewBinding {
    public final ImageView ColorUtils;
    public final CardView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;

    private SomaBannerHeroErrorBinding(CardView cardView, ImageView imageView, SomaTextView somaTextView, CardView cardView2) {
        this.ColorUtilsCompanion = cardView;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = cardView2;
    }

    public static SomaBannerHeroErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        int i = R.id.IEngagementSignalsCallback;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.IEngagementSignalsCallbackStubProxy;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                CardView cardView = (CardView) viewInflate;
                return new SomaBannerHeroErrorBinding(cardView, imageView, somaTextView, cardView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
