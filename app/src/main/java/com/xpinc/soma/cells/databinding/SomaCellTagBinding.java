package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCellTagBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final SomaTextView FlutterError;
    public final CardView IsEnabledMessageCompanion;

    private SomaCellTagBinding(CardView cardView, CardView cardView2, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = cardView;
        this.ColorUtils = cardView2;
        this.FlutterError = somaTextView;
    }

    public static SomaCellTagBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        CardView cardView = (CardView) viewInflate;
        int i = R.id.IEngagementSignalsCallbackDefault;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            return new SomaCellTagBinding(cardView, cardView, somaTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
