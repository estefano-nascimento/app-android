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

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardImageSmErrorBinding implements ViewBinding {
    public final SomaTextView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final ImageView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;

    private SomaCardImageSmErrorBinding(CardView cardView, CardView cardView2, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = cardView;
        this.FlutterError = cardView2;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static SomaCardImageSmErrorBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallbackStubProxy, viewGroup, false);
        CardView cardView = (CardView) viewInflate;
        int i = R.id.ToggleMessageCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.ActivityViewModelLazyKtviewModels3;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaCardImageSmErrorBinding(cardView, cardView, imageView, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
