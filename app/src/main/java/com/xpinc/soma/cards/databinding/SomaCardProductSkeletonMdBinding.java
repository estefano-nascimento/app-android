package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardProductSkeletonMdBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    private SomaCardProductSkeletonMdBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9) {
        this.Messages_gKt = shimmerFrameLayout;
        this.ColorUtilsCompanion = view;
        this.ColorUtils = view2;
        this.IsEnabledMessage = view3;
        this.FlutterError = view4;
        this.IsEnabledMessageCompanion = view5;
        this.ToggleMessageCompanion = view6;
        this.WakelockPlusApi = view7;
        this.WakelockPlusApiCompanion = view8;
        this.ToggleMessage = view9;
    }

    public static SomaCardProductSkeletonMdBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        View viewFindChildViewById8;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageServiceDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id._CREATION;
        View viewFindChildViewById9 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById9 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.CoroutineDebuggingKt))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallback))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallback_Parcel))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallbackStub))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsServiceDefault))) != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsService))) != null && (viewFindChildViewById7 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallbackStubProxy))) != null && (viewFindChildViewById8 = ViewBindings.findChildViewById(viewInflate, (i = R.id.IEngagementSignalsCallback))) != null) {
            return new SomaCardProductSkeletonMdBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById9, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6, viewFindChildViewById7, viewFindChildViewById8);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.Messages_gKt;
    }
}
