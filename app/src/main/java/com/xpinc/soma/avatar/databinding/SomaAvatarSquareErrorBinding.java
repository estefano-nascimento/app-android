package com.xpinc.soma.avatar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.avatar.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaAvatarSquareErrorBinding implements ViewBinding {
    public final AppCompatImageView ColorUtilsCompanion;
    public final CardView FlutterError;
    public final SomaTextView IsEnabledMessage;
    private final CardView IsEnabledMessageCompanion;

    private SomaAvatarSquareErrorBinding(CardView cardView, CardView cardView2, SomaTextView somaTextView, AppCompatImageView appCompatImageView) {
        this.IsEnabledMessageCompanion = cardView;
        this.FlutterError = cardView2;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = appCompatImageView;
    }

    public static SomaAvatarSquareErrorBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        CardView cardView = (CardView) viewInflate;
        int i = R.id.IsEnabledMessage;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.IsEnabledMessageCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                return new SomaAvatarSquareErrorBinding(cardView, cardView, somaTextView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
