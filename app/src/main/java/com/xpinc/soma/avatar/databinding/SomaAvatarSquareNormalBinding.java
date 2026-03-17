package com.xpinc.soma.avatar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.avatar.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaAvatarSquareNormalBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;
    private final LinearLayout Messages_gKt;

    private SomaAvatarSquareNormalBinding(LinearLayout linearLayout, CardView cardView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout2, SomaTextView somaTextView) {
        this.Messages_gKt = linearLayout;
        this.IsEnabledMessageCompanion = cardView;
        this.ColorUtilsCompanion = appCompatImageView;
        this.ColorUtils = appCompatImageView2;
        this.FlutterError = linearLayout2;
        this.IsEnabledMessage = somaTextView;
    }

    public static SomaAvatarSquareNormalBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
        if (cardView != null) {
            i = R.id.IsEnabledMessageCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.ColorUtilsCompanion;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView2 != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    i = R.id.FlutterError;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        return new SomaAvatarSquareNormalBinding(linearLayout, cardView, appCompatImageView, appCompatImageView2, linearLayout, somaTextView);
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
