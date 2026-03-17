package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaComponentCardTransferErrorBinding implements ViewBinding {
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final View IsEnabledMessageCompanion;

    private SomaComponentCardTransferErrorBinding(View view, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = appCompatImageView;
        this.FlutterError = somaTextView;
    }

    public static SomaComponentCardTransferErrorBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ITrustedWebActivityService_Parcel, viewGroup);
        int i = R.id.WakelockPlusApiCompanion;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
        if (appCompatImageView != null) {
            i = R.id.BackEventCompat;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
            if (somaTextView != null) {
                return new SomaComponentCardTransferErrorBinding(viewGroup, appCompatImageView, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
