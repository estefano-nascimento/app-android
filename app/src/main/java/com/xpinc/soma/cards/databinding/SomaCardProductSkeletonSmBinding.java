package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCardProductSkeletonSmBinding implements ViewBinding {
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;

    private SomaCardProductSkeletonSmBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7) {
        this.ToggleMessage = shimmerFrameLayout;
        this.ColorUtils = view;
        this.ColorUtilsCompanion = view2;
        this.IsEnabledMessageCompanion = view3;
        this.IsEnabledMessage = view4;
        this.FlutterError = view5;
        this.WakelockPlusApi = view6;
        this.ToggleMessageCompanion = view7;
    }

    public static SomaCardProductSkeletonSmBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageService, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id._CREATION;
        View viewFindChildViewById7 = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById7 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.CoroutineDebuggingKt))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallback))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallback_Parcel))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallbackStub))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsServiceDefault))) != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsCallbackStubProxy))) != null) {
            return new SomaCardProductSkeletonSmBinding((ShimmerFrameLayout) viewInflate, viewFindChildViewById7, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ToggleMessage;
    }
}
