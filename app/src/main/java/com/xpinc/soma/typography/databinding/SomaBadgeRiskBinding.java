package com.xpinc.soma.typography.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.typography.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBadgeRiskBinding implements ViewBinding {
    public final CardView ColorUtils;
    private final CardView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaBadgeRiskBinding(CardView cardView, CardView cardView2, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = cardView;
        this.ColorUtils = cardView2;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SomaBadgeRiskBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        CardView cardView = (CardView) viewInflate;
        int i = R.id.FlutterError;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            return new SomaBadgeRiskBinding(cardView, cardView, somaTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
