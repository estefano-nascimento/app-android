package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements ViewBinding {
    public final RelativeLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final RelativeLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final ImageButton h;
    public final ImageButton i;
    public final RelativeLayout j;
    public final FrameLayout k;

    public t(RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ProgressBar progressBar, FrameLayout frameLayout3, RelativeLayout relativeLayout2, FrameLayout frameLayout4, FrameLayout frameLayout5, RelativeLayout relativeLayout3, ImageButton imageButton, ImageButton imageButton2, RelativeLayout relativeLayout4, FrameLayout frameLayout6) {
        this.a = relativeLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = relativeLayout2;
        this.f = frameLayout4;
        this.g = frameLayout5;
        this.h = imageButton;
        this.i = imageButton2;
        this.j = relativeLayout4;
        this.k = frameLayout6;
    }

    public static t a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.st_story_group_view_item, (ViewGroup) null, false);
        int i = R.id.st_cart_view_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.st_center_view_holder;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout2 != null) {
                i = R.id.st_default_loading_view;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(viewInflate, i);
                if (progressBar != null) {
                    i = R.id.st_footer_view_holder;
                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout3 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                        i = R.id.st_header_view_holder;
                        FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout4 != null) {
                            i = R.id.st_loading_layout;
                            FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (frameLayout5 != null) {
                                i = R.id.st_loading_layout_wrapper;
                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (relativeLayout2 != null) {
                                    i = R.id.st_navigation_left_button;
                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(viewInflate, i);
                                    if (imageButton != null) {
                                        i = R.id.st_navigation_right_button;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(viewInflate, i);
                                        if (imageButton2 != null) {
                                            i = R.id.st_navigation_view_holder;
                                            RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                                            if (relativeLayout3 != null) {
                                                i = R.id.st_storyly_layer_view;
                                                FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                if (frameLayout6 != null) {
                                                    return new t(relativeLayout, frameLayout, frameLayout2, progressBar, frameLayout3, relativeLayout, frameLayout4, frameLayout5, relativeLayout2, imageButton, imageButton2, relativeLayout3, frameLayout6);
                                                }
                                            }
                                        }
                                    }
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

    public final RelativeLayout a() {
        return this.a;
    }
}
