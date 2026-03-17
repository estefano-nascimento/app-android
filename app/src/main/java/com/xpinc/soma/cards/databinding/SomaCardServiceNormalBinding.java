package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardServiceNormalBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    private final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaBadgeNotification IsEnabledMessageCompanion;

    private SomaCardServiceNormalBinding(View view, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaBadgeNotification somaBadgeNotification, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = view;
        this.FlutterError = somaTextView;
        this.ColorUtils = appCompatImageView;
        this.IsEnabledMessageCompanion = somaBadgeNotification;
        this.IsEnabledMessage = somaTextView2;
    }

    public static SomaCardServiceNormalBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.ITrustedWebActivityCallbackDefault, viewGroup);
        int i = R.id.MediaControllerCompatCallbackMediaControllerCallbackApi21;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
        if (somaTextView != null) {
            i = R.id.MediaControllerCompatMediaControllerImplApi21;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                i = R.id.MediaControllerCompatTransportControls;
                SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
                if (somaBadgeNotification != null) {
                    i = R.id.MediaControllerCompatPlaybackInfo;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                    if (somaTextView2 != null) {
                        return new SomaCardServiceNormalBinding(viewGroup, somaTextView, appCompatImageView, somaBadgeNotification, somaTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
