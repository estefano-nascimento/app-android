package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements ViewBinding {
    public final RelativeLayout a;
    public final FrameLayout b;
    public final RelativeLayout c;
    public final FrameLayout d;

    public k(RelativeLayout relativeLayout, FrameLayout frameLayout, RelativeLayout relativeLayout2, CoordinatorLayout coordinatorLayout, FrameLayout frameLayout2) {
        this.a = relativeLayout;
        this.b = frameLayout;
        this.c = relativeLayout2;
        this.d = frameLayout2;
    }

    public static k a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.st_bottom_sheet, (ViewGroup) null, false);
        int i = R.id.bottomSheet;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
            i = R.id.sheetContainer;
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (coordinatorLayout != null) {
                i = R.id.stickyContainer;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout2 != null) {
                    return new k(relativeLayout, frameLayout, relativeLayout, coordinatorLayout, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.a;
    }
}
