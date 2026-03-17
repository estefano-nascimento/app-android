package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCellPlaceBinding implements ViewBinding {
    public final View ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final ConstraintLayout ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    private SomaCellPlaceBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, View view, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = view;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = appCompatImageView2;
        this.IsEnabledMessage = appCompatImageView3;
        this.ToggleMessageCompanion = constraintLayout2;
        this.WakelockPlusApi = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
    }

    public static SomaCellPlaceBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtilsCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ColorUtils))) != null) {
            i = R.id.FlutterError;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.IsEnabledMessage;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView2 != null) {
                    i = R.id.IsEnabledMessageCompanion;
                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatImageView3 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        i = R.id.ICustomTabsServiceStub;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView != null) {
                            i = R.id.IEngagementSignalsCallbackStubProxy;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.IPostMessageServiceDefault;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    return new SomaCellPlaceBinding(constraintLayout, linearLayout, viewFindChildViewById, appCompatImageView, appCompatImageView2, appCompatImageView3, constraintLayout, somaTextView, somaTextView2, somaTextView3);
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
        return this.ToggleMessage;
    }
}
