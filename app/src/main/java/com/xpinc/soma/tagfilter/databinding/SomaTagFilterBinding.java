package com.xpinc.soma.tagfilter.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.tagfilter.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaTagFilterBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaBadgeNotification IsEnabledMessage;
    public final SomaBadgeNotification IsEnabledMessageCompanion;
    private final View Messages_gKt;
    public final SomaTextView WakelockPlusApi;

    private SomaTagFilterBinding(View view, SomaBadgeNotification somaBadgeNotification, SomaBadgeNotification somaBadgeNotification2, LinearLayout linearLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView) {
        this.Messages_gKt = view;
        this.IsEnabledMessageCompanion = somaBadgeNotification;
        this.IsEnabledMessage = somaBadgeNotification2;
        this.FlutterError = linearLayout;
        this.ColorUtils = appCompatImageView;
        this.ColorUtilsCompanion = appCompatImageView2;
        this.WakelockPlusApi = somaTextView;
    }

    public static SomaTagFilterBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        int i = R.id.IsEnabledMessageCompanion;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
        if (somaBadgeNotification != null) {
            i = R.id.IsEnabledMessage;
            SomaBadgeNotification somaBadgeNotification2 = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
            if (somaBadgeNotification2 != null) {
                i = R.id.ColorUtils;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewGroup, i);
                if (linearLayout != null) {
                    i = R.id.ColorUtilsCompanion;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                    if (appCompatImageView != null) {
                        i = R.id.FlutterError;
                        AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                        if (appCompatImageView2 != null) {
                            i = R.id.ToggleMessageCompanion;
                            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaTextView != null) {
                                return new SomaTagFilterBinding(viewGroup, somaBadgeNotification, somaBadgeNotification2, linearLayout, appCompatImageView, appCompatImageView2, somaTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.Messages_gKt;
    }
}
