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
public final class SomaCardAccountSmErrorBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final AppCompatImageView FlutterError;
    private final View IsEnabledMessageCompanion;

    private SomaCardAccountSmErrorBinding(View view, SomaTextView somaTextView, AppCompatImageView appCompatImageView) {
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = somaTextView;
        this.FlutterError = appCompatImageView;
    }

    public static SomaCardAccountSmErrorBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ColorUtils, viewGroup);
        int i = R.id.IEngagementSignalsCallbackDefault;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
        if (somaTextView != null) {
            i = R.id.ICustomTabsService_Parcel;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                return new SomaCardAccountSmErrorBinding(viewGroup, somaTextView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
