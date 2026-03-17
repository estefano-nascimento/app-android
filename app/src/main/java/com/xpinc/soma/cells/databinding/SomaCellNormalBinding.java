package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.avatar.SomaAvatarCircle;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCellNormalBinding implements ViewBinding {
    public final SomaBadgeNotification ColorUtils;
    public final LinearLayoutCompat ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final SomaAvatarCircle IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final Guideline WakelockPlusApi;
    private final View WakelockPlusApiCompanion;

    private SomaCellNormalBinding(View view, SomaAvatarCircle somaAvatarCircle, SomaBadgeNotification somaBadgeNotification, LinearLayoutCompat linearLayoutCompat, FrameLayout frameLayout, SomaTextView somaTextView, View view2, SomaTextView somaTextView2, Guideline guideline) {
        this.WakelockPlusApiCompanion = view;
        this.IsEnabledMessageCompanion = somaAvatarCircle;
        this.ColorUtils = somaBadgeNotification;
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.IsEnabledMessage = frameLayout;
        this.FlutterError = somaTextView;
        this.Messages_gKt = view2;
        this.ToggleMessageCompanion = somaTextView2;
        this.WakelockPlusApi = guideline;
    }

    public static SomaCellNormalBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup);
        int i = R.id.ICustomTabsCallbackStubProxy;
        SomaAvatarCircle somaAvatarCircle = (SomaAvatarCircle) ViewBindings.findChildViewById(viewGroup, i);
        if (somaAvatarCircle != null) {
            i = R.id.ICustomTabsServiceDefault;
            SomaBadgeNotification somaBadgeNotification = (SomaBadgeNotification) ViewBindings.findChildViewById(viewGroup, i);
            if (somaBadgeNotification != null) {
                i = R.id.ICustomTabsCallbackStub;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(viewGroup, i);
                if (linearLayoutCompat != null) {
                    i = R.id.ICustomTabsCallback_Parcel;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewGroup, i);
                    if (frameLayout != null) {
                        i = R.id.ICustomTabsService_Parcel;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.IEngagementSignalsCallback))) != null) {
                            i = R.id.ICustomTabsServiceStubProxy;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaTextView2 != null) {
                                i = R.id.ITrustedWebActivityCallback_Parcel;
                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewGroup, i);
                                if (guideline != null) {
                                    return new SomaCellNormalBinding(viewGroup, somaAvatarCircle, somaBadgeNotification, linearLayoutCompat, frameLayout, somaTextView, viewFindChildViewById, somaTextView2, guideline);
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
        return this.WakelockPlusApiCompanion;
    }
}
