package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardServiceErrorBinding implements ViewBinding {
    public final AppCompatImageView ColorUtils;
    private final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;

    private SomaCardServiceErrorBinding(View view, SomaTextView somaTextView, AppCompatImageView appCompatImageView) {
        this.ColorUtilsCompanion = view;
        this.FlutterError = somaTextView;
        this.ColorUtils = appCompatImageView;
    }

    public static SomaCardServiceErrorBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IPostMessageService_Parcel, viewGroup);
        int i = R.id.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
        if (somaTextView != null) {
            i = R.id.MediaControllerCompatMediaControllerImplApi21ExtraCallback;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
            if (appCompatImageView != null) {
                return new SomaCardServiceErrorBinding(viewGroup, somaTextView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
