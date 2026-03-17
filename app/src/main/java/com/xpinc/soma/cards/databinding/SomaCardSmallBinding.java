package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardSmallBinding implements ViewBinding {
    public final SomaBadgeNotification ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    private final CardView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final Group ToggleMessageCompanion;
    public final SomaHideableTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCardSmallBinding(CardView cardView, SomaBadgeNotification somaBadgeNotification, ConstraintLayout constraintLayout, SomaTextView somaTextView, ImageView imageView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaHideableTextView somaHideableTextView, Group group) {
        this.Messages_gKt = cardView;
        this.ColorUtils = somaBadgeNotification;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = imageView;
        this.ColorUtilsCompanion = appCompatImageView;
        this.ToggleMessage = somaTextView2;
        this.WakelockPlusApiCompanion = somaTextView3;
        this.WakelockPlusApi = somaHideableTextView;
        this.ToggleMessageCompanion = group;
    }

    public static SomaCardSmallBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityCallback_Parcel, (ViewGroup) null, false);
        int i = R.id.ITrustedWebActivityCallback_Parcel;
        SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewInflate, i);
        if (somaBadgeNotification != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (constraintLayout != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (appCompatImageView != null) {
                            i = R.id.MediaSessionCompatResultReceiverWrapper1;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.ResultReceiver;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.ResultReceiverMyResultReceiver;
                                    SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaHideableTextView != null) {
                                        i = R.id.ActivityViewModelLazyKtviewModels1;
                                        Group group = (Group) ViewBindings.findChildViewById(viewInflate, i);
                                        if (group != null) {
                                            return new SomaCardSmallBinding((CardView) viewInflate, somaBadgeNotification, constraintLayout, somaTextView, imageView, appCompatImageView, somaTextView2, somaTextView3, somaHideableTextView, group);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.Messages_gKt;
    }
}
