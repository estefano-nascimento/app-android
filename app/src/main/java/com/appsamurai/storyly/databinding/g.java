package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements ViewBinding {
    public final FrameLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final ImageView d;
    public final ImageView e;
    public final LinearLayout f;
    public final TextView g;
    public final ImageView h;

    public g(FrameLayout frameLayout, LinearLayout linearLayout, TextView textView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, TextView textView2, ImageView imageView3) {
        this.a = frameLayout;
        this.b = linearLayout;
        this.c = textView;
        this.d = imageView;
        this.e = imageView2;
        this.f = linearLayout2;
        this.g = textView2;
        this.h = imageView3;
    }

    public static g a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_sidebar_view, (ViewGroup) null, false);
        int i = R.id.rls_main_like_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.rls_main_like_count_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
            if (textView != null) {
                i = R.id.rls_main_like_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.rls_main_like_icon_filled;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView2 != null) {
                        i = R.id.rls_main_share_container;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (linearLayout2 != null) {
                            i = R.id.rls_main_share_count_text;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (textView2 != null) {
                                i = R.id.rls_main_share_icon;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                if (imageView3 != null) {
                                    return new g((FrameLayout) viewInflate, linearLayout, textView, imageView, imageView2, linearLayout2, textView2, imageView3);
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
