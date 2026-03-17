package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements ViewBinding {
    public final FrameLayout a;
    public final TextView b;

    public c(FrameLayout frameLayout, TextView textView) {
        this.a = frameLayout;
        this.b = textView;
    }

    public static c a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_group_video_duration_view, (ViewGroup) null, false);
        int i = R.id.reels_video_duration;
        TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
        if (textView != null) {
            return new c((FrameLayout) viewInflate, textView);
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
