package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements ViewBinding {
    public final LinearLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final AppCompatTextView e;

    public n(LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, AppCompatTextView appCompatTextView) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = appCompatTextView;
    }

    public static n a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.st_list_view_item, (ViewGroup) null, false);
        int i = R.id.st_badge_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.st_icon_holder;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout2 != null) {
                i = R.id.st_pin_icon_holder;
                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout3 != null) {
                    i = R.id.st_storyly_title;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatTextView != null) {
                        return new n((LinearLayout) viewInflate, frameLayout, frameLayout2, frameLayout3, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.a;
    }

    public final LinearLayout a() {
        return this.a;
    }
}
