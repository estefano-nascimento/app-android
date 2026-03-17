package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerImageErrorBinding implements ViewBinding {
    public final SomaTextView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;

    private SomaBannerImageErrorBinding(LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView, AppCompatImageView appCompatImageView) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessage = appCompatImageView;
    }

    public static SomaBannerImageErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i = R.id.ICustomTabsServiceDefault;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
        if (somaTextView != null) {
            i = R.id.IEngagementSignalsCallbackDefault;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                return new SomaBannerImageErrorBinding(linearLayout, linearLayout, somaTextView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}
