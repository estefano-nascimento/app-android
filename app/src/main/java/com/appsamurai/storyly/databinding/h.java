package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements ViewBinding {
    public final RelativeLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final FrameLayout j;

    public h(RelativeLayout relativeLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, ProgressBar progressBar, FrameLayout frameLayout6, RelativeLayout relativeLayout2, FrameLayout frameLayout7, FrameLayout frameLayout8, RelativeLayout relativeLayout3, FrameLayout frameLayout9) {
        this.a = relativeLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = frameLayout3;
        this.e = frameLayout4;
        this.f = frameLayout5;
        this.g = frameLayout6;
        this.h = frameLayout7;
        this.i = frameLayout8;
        this.j = frameLayout9;
    }

    public static h a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_story_group_view_item, (ViewGroup) null, false);
        int i = R.id.reels_sidebar_view_holder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (frameLayout != null) {
            i = R.id.reels_video_duration_view_holder;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (frameLayout2 != null) {
                i = R.id.reels_video_play_view_holder;
                FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout3 != null) {
                    i = R.id.st_cart_view_holder;
                    FrameLayout frameLayout4 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout4 != null) {
                        i = R.id.st_center_view_holder;
                        FrameLayout frameLayout5 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout5 != null) {
                            i = R.id.st_default_loading_view;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(viewInflate, i);
                            if (progressBar != null) {
                                i = R.id.st_footer_view_holder;
                                FrameLayout frameLayout6 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (frameLayout6 != null) {
                                    RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
                                    i = R.id.st_header_view_holder;
                                    FrameLayout frameLayout7 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                    if (frameLayout7 != null) {
                                        i = R.id.st_loading_layout;
                                        FrameLayout frameLayout8 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                        if (frameLayout8 != null) {
                                            i = R.id.st_loading_layout_wrapper;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                                            if (relativeLayout2 != null) {
                                                i = R.id.st_storyly_layer_view;
                                                FrameLayout frameLayout9 = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                if (frameLayout9 != null) {
                                                    return new h(relativeLayout, frameLayout, frameLayout2, frameLayout3, frameLayout4, frameLayout5, progressBar, frameLayout6, relativeLayout, frameLayout7, frameLayout8, relativeLayout2, frameLayout9);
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
