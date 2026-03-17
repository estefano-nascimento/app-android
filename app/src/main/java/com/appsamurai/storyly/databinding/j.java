package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements ViewBinding {
    public final FrameLayout a;
    public final ImageView b;
    public final TextView c;

    public j(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static j a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_type_indicator_view, (ViewGroup) null, false);
        int i = R.id.rls_typeImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.rls_typeText;
            TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
            if (textView != null) {
                return new j((FrameLayout) viewInflate, imageView, textView);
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
