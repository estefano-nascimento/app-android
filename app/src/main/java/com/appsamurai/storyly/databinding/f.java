package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements ViewBinding {
    public final LinearLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final TextView f;

    public f(LinearLayout linearLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, TextView textView) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = frameLayout4;
        this.f = textView;
    }

    public static f a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_list_view_item, (ViewGroup) null, false);
        int i = R.id.reels_icon_container_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.reels_type_indicator_holder;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout2 != null) {
                i = R.id.st_badge_holder;
                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout3 != null) {
                    i = R.id.st_icon_holder;
                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout4 != null) {
                        i = R.id.st_storyly_title;
                        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (textView != null) {
                            return new f((LinearLayout) viewInflate, frameLayout, frameLayout2, frameLayout3, frameLayout4, textView);
                        }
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
