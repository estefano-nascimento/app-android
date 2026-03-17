package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerExpandableLinkSkeletonBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final Guideline IsEnabledMessage;
    public final MotionLayout IsEnabledMessageCompanion;
    private final View Messages_gKt;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaBannerExpandableLinkSkeletonBinding(View view, Guideline guideline, MotionLayout motionLayout, View view2, CardView cardView, View view3, View view4, View view5, View view6) {
        this.Messages_gKt = view;
        this.IsEnabledMessage = guideline;
        this.IsEnabledMessageCompanion = motionLayout;
        this.ColorUtilsCompanion = view2;
        this.ColorUtils = cardView;
        this.FlutterError = view3;
        this.WakelockPlusApi = view4;
        this.ToggleMessageCompanion = view5;
        this.WakelockPlusApiCompanion = view6;
    }

    public static SomaBannerExpandableLinkSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup);
        int i = R.id.ToggleMessageCompanion;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewGroup, i);
        if (guideline != null) {
            i = R.id.ToggleMessage;
            MotionLayout motionLayout = (MotionLayout) ViewBindings.findChildViewById(viewGroup, i);
            if (motionLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0))) != null) {
                i = R.id._BOUNDARY;
                CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
                if (cardView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewGroup, (i = R.id.ICustomTabsCallbackDefault))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewGroup, (i = R.id._CREATION))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewGroup, (i = R.id.CoroutineDebuggingKt))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewGroup, (i = R.id.ICustomTabsCallback))) != null) {
                    return new SomaBannerExpandableLinkSkeletonBinding(viewGroup, guideline, motionLayout, viewFindChildViewById, cardView, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5);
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
