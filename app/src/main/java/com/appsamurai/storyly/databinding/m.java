package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements ViewBinding {
    public final FrameLayout a;
    public final FrameLayout b;
    public final RelativeLayout c;
    public final LinearLayout d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final AppCompatTextView g;
    public final FrameLayout h;

    public m(FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, LinearLayout linearLayout, FrameLayout frameLayout3, FrameLayout frameLayout4, AppCompatTextView appCompatTextView, FrameLayout frameLayout5) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = relativeLayout;
        this.d = linearLayout;
        this.e = frameLayout3;
        this.f = frameLayout4;
        this.g = appCompatTextView;
        this.h = frameLayout5;
    }

    public static m a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.st_list_energized_view_item, (ViewGroup) null, false);
        int i = R.id.st_badge_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.st_cover_holder;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (relativeLayout != null) {
                i = R.id.st_cover_title_holder;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout != null) {
                    i = R.id.st_icon_holder;
                    FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout2 != null) {
                        i = R.id.st_pin_icon_holder;
                        FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout3 != null) {
                            i = R.id.st_storyly_title;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatTextView != null) {
                                i = R.id.st_thumbnail_holder;
                                FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (frameLayout4 != null) {
                                    return new m((FrameLayout) viewInflate, frameLayout, relativeLayout, linearLayout, frameLayout2, frameLayout3, appCompatTextView, frameLayout4);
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
    public final View getRoot() {
        return this.a;
    }

    public final FrameLayout a() {
        return this.a;
    }
}
