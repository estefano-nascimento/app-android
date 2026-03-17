package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements ViewBinding {
    public final LinearLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final AppCompatImageView e;
    public final LinearLayout f;
    public final TextView g;

    public d(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout2, ImageView imageView2, TextView textView, AppCompatImageView appCompatImageView, LinearLayout linearLayout3, TextView textView2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = linearLayout2;
        this.d = textView;
        this.e = appCompatImageView;
        this.f = linearLayout3;
        this.g = textView2;
    }

    public static d a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_header_view, (ViewGroup) null, false);
        int i = R.id.reels_close_button;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.reels_hedaer_container;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (relativeLayout != null) {
                i = R.id.reels_indicator_container;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout != null) {
                    i = R.id.reels_indicator_image;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView2 != null) {
                        i = R.id.reels_indicator_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (textView != null) {
                            i = R.id.reels_sponsored_image;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatImageView != null) {
                                i = R.id.reels_sponsored_layout;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (linearLayout2 != null) {
                                    i = R.id.reels_sponsored_text;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (textView2 != null) {
                                        return new d((LinearLayout) viewInflate, imageView, relativeLayout, linearLayout, imageView2, textView, appCompatImageView, linearLayout2, textView2);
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

    public final LinearLayout a() {
        return this.a;
    }
}
