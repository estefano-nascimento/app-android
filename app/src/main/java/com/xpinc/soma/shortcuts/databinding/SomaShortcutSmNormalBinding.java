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
public final class SomaShortcutSmNormalBinding implements ViewBinding {
    public final SomaBadgeNotification ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    private SomaShortcutSmNormalBinding(View view, SomaBadgeNotification somaBadgeNotification, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = somaBadgeNotification;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static SomaShortcutSmNormalBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup);
        int i = R.id.ToggleMessageCompanion;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
        if (somaBadgeNotification != null) {
            i = R.id.WakelockPlusApiCompanion;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.ToggleMessage;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    return new SomaShortcutSmNormalBinding(viewGroup, somaBadgeNotification, appCompatImageView, somaTextView);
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
