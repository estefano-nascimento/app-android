package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements ViewBinding {
    public final RelativeLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final RelativeLayout e;
    public final ImageView f;
    public final AppCompatImageView g;
    public final LinearLayout h;
    public final TextView i;
    public final TextView j;

    public l(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, FrameLayout frameLayout, RelativeLayout relativeLayout2, ImageView imageView2, AppCompatImageView appCompatImageView, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = linearLayout;
        this.d = frameLayout;
        this.e = relativeLayout2;
        this.f = imageView2;
        this.g = appCompatImageView;
        this.h = linearLayout2;
        this.i = textView;
        this.j = textView2;
    }

    public static l a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.st_default_header_view, (ViewGroup) null, false);
        int i = R.id.st_close_button;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.st_header_pager_view;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (linearLayout != null) {
                i = R.id.st_icon_image_view;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (frameLayout != null) {
                    i = R.id.st_icon_title_container;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (relativeLayout != null) {
                        i = R.id.st_share_button;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                        if (imageView2 != null) {
                            i = R.id.st_sponsored_image;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatImageView != null) {
                                i = R.id.st_sponsored_layout;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (linearLayout2 != null) {
                                    i = R.id.st_sponsored_text;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (textView != null) {
                                        i = R.id.st_title_view;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (textView2 != null) {
                                            return new l((RelativeLayout) viewInflate, imageView, linearLayout, frameLayout, relativeLayout, imageView2, appCompatImageView, linearLayout2, textView, textView2);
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
}
