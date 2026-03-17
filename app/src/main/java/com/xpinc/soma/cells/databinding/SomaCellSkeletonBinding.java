package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaCellSkeletonBinding implements ViewBinding {
    private final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;

    private SomaCellSkeletonBinding(View view, View view2, View view3) {
        this.ColorUtils = view;
        this.ColorUtilsCompanion = view2;
        this.FlutterError = view3;
    }

    public static SomaCellSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.Messages_gKt, viewGroup);
        int i = R.id.ICustomTabsCallback;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(viewGroup, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.ICustomTabsService))) != null) {
            return new SomaCellSkeletonBinding(viewGroup, viewFindChildViewById2, viewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtils;
    }
}
