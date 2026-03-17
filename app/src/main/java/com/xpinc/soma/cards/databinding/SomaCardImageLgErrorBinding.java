package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardImageLgErrorBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final CardView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    private SomaCardImageLgErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.FlutterError = cardView;
        this.ColorUtils = cardView2;
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = somaTextView;
    }

    public static SomaCardImageLgErrorBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout._CREATION, viewGroup, false);
        viewGroup.addView(viewInflate);
        CardView cardView = (CardView) viewInflate;
        int i = R.id.ToggleMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.ActivityViewModelLazyKtviewModels3;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaCardImageLgErrorBinding(cardView, cardView, imageView, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
