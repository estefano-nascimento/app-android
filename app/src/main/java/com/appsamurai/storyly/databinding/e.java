package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements ViewBinding {
    public final LinearLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final ImageView d;
    public final LinearLayout e;
    public final TextView f;
    public final ImageView g;

    public e(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, ImageView imageView, LinearLayout linearLayout3, TextView textView2, ImageView imageView2) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = textView;
        this.d = imageView;
        this.e = linearLayout3;
        this.f = textView2;
        this.g = imageView2;
    }

    public static e a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_icon_container_view, (ViewGroup) null, false);
        int i = R.id.rls_impression_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.rls_impression_count_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
            if (textView != null) {
                i = R.id.rls_impression_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (imageView != null) {
                    i = R.id.rls_like_container;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (linearLayout2 != null) {
                        i = R.id.rls_like_count_text;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (textView2 != null) {
                            i = R.id.rls_like_icon;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (imageView2 != null) {
                                return new e((LinearLayout) viewInflate, linearLayout, textView, imageView, linearLayout2, textView2, imageView2);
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
