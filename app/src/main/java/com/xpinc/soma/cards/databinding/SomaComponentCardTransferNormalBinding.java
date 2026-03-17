package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaBadgeLabel;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaComponentCardTransferNormalBinding implements ViewBinding {
    public final Group ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final LinkText IsEnabledMessage;
    public final SomaBadgeLabel IsEnabledMessageCompanion;
    public final SomaHideableTextView Messages_gKt;
    private final View ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaComponentCardTransferNormalBinding(View view, SomaBadgeLabel somaBadgeLabel, LinkText linkText, Group group, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView2, View view2) {
        this.ToggleMessage = view;
        this.IsEnabledMessageCompanion = somaBadgeLabel;
        this.IsEnabledMessage = linkText;
        this.ColorUtils = group;
        this.ColorUtilsCompanion = appCompatImageView;
        this.FlutterError = somaTextView;
        this.Messages_gKt = somaHideableTextView;
        this.WakelockPlusApi = somaTextView2;
        this.WakelockPlusApiCompanion = view2;
    }

    public static SomaComponentCardTransferNormalBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        layoutInflater.inflate(R.layout.RemoteActionCompatParcelizer, viewGroup);
        int i = R.id.IsEnabledMessageCompanion;
        SomaBadgeLabel somaBadgeLabel = (SomaBadgeLabel) ViewBindings.findChildViewById(viewGroup, i);
        if (somaBadgeLabel != null) {
            i = R.id.ColorUtilsCompanion;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewGroup, i);
            if (linkText != null) {
                i = R.id.WakelockPlusApi;
                Group group = (Group) ViewBindings.findChildViewById(viewGroup, i);
                if (group != null) {
                    i = R.id.WakelockPlusApiCompanioncodec2;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
                    if (appCompatImageView != null) {
                        i = R.id.ActivityViewModelLazyKtviewModelsfactoryPromise1;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaTextView != null) {
                            i = R.id.BackEventCompatSwipeEdge;
                            SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaHideableTextView != null) {
                                i = R.id.Api26Impl;
                                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                                if (somaTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.Api34Impl))) != null) {
                                    return new SomaComponentCardTransferNormalBinding(viewGroup, somaBadgeLabel, linkText, group, appCompatImageView, somaTextView, somaHideableTextView, somaTextView2, viewFindChildViewById);
                                }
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
        return this.ToggleMessage;
    }
}
