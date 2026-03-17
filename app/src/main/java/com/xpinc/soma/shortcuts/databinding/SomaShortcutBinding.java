package com.xpinc.soma.shortcuts.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.shortcuts.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaShortcutBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final SomaBadgeNotification ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    private SomaShortcutBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaBadgeNotification somaBadgeNotification, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtilsCompanion = somaBadgeNotification;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static SomaShortcutBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.IsEnabledMessageCompanion;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewInflate, i);
        if (somaBadgeNotification != null) {
            i = R.id.FlutterError;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.WakelockPlusApi;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView2 != null) {
                        return new SomaShortcutBinding(constraintLayout, constraintLayout, somaBadgeNotification, appCompatImageView, somaTextView, somaTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}
