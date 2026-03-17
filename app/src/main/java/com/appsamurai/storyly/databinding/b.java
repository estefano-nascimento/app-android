package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements ViewBinding {
    public final FrameLayout a;

    public b(FrameLayout frameLayout, ImageView imageView) {
        this.a = frameLayout;
    }

    public static b a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_group_play_view, (ViewGroup) null, false);
        int i = R.id.reels_video_play_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            return new b((FrameLayout) viewInflate, imageView);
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
