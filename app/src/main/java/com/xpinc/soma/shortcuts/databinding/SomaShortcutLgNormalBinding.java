package com.xpinc.soma.shortcuts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaShortcutLgNormalBinding implements ViewBinding {
    public final SomaBadgeNotification ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    private final View IsEnabledMessageCompanion;

    private SomaShortcutLgNormalBinding(View view, SomaBadgeNotification somaBadgeNotification, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = somaBadgeNotification;
        this.FlutterError = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static SomaShortcutLgNormalBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ColorUtils, viewGroup);
        int i = R.id.IsEnabledMessage;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
        if (somaBadgeNotification != null) {
            i = R.id.ColorUtils;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.Messages_gKt;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    return new SomaShortcutLgNormalBinding(viewGroup, somaBadgeNotification, appCompatImageView, somaTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}
