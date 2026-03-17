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

/* JADX INFO: loaded from: classes5.dex */
public final class SomaBannerExpandableButtonSkeletonBinding implements ViewBinding {
    public final View ColorUtils;
    public final MotionLayout ColorUtilsCompanion;
    public final CardView FlutterError;
    public final View IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;
    public final View Messages_gKt;
    private final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaBannerExpandableButtonSkeletonBinding(View view, Guideline guideline, MotionLayout motionLayout, View view2, CardView cardView, View view3, View view4, View view5, View view6) {
        this.ToggleMessageCompanion = view;
        this.IsEnabledMessageCompanion = guideline;
        this.ColorUtilsCompanion = motionLayout;
        this.ColorUtils = view2;
        this.FlutterError = cardView;
        this.IsEnabledMessage = view3;
        this.WakelockPlusApi = view4;
        this.WakelockPlusApiCompanion = view5;
        this.Messages_gKt = view6;
    }

    public static SomaBannerExpandableButtonSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup);
        int i = R.id.ToggleMessageCompanion;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(viewGroup, i);
        if (guideline != null) {
            i = R.id.ToggleMessage;
            MotionLayout motionLayout = (MotionLayout) ViewBindings.findChildViewById(viewGroup, i);
            if (motionLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0))) != null) {
                i = R.id._BOUNDARY;
                CardView cardView = (CardView) ViewBindings.findChildViewById(viewGroup, i);
                if (cardView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewGroup, (i = R.id.ICustomTabsCallbackDefault))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewGroup, (i = R.id._CREATION))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewGroup, (i = R.id.CoroutineDebuggingKt))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewGroup, (i = R.id.ICustomTabsCallback))) != null) {
                    return new SomaBannerExpandableButtonSkeletonBinding(viewGroup, guideline, motionLayout, viewFindChildViewById, cardView, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ToggleMessageCompanion;
    }
}
