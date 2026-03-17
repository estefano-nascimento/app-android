package com.xpinc.soma.bottomnavigation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.bottomnavigation.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBottomDrawerBinding implements ViewBinding {
    private final LinearLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final LinearLayout IsEnabledMessage;

    private SomaBottomDrawerBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view, FrameLayout frameLayout) {
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtilsCompanion = view;
        this.FlutterError = frameLayout;
    }

    public static SomaBottomDrawerBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i = R.id.ColorUtilsCompanion;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById != null) {
            i = R.id.IsEnabledMessageCompanion;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout != null) {
                return new SomaBottomDrawerBinding(linearLayout, linearLayout, viewFindChildViewById, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}
