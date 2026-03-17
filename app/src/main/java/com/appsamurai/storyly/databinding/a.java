package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements ViewBinding {
    public final FrameLayout a;
    public final RelativeLayout b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final TextView e;

    public a(FrameLayout frameLayout, RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.a = frameLayout;
        this.b = relativeLayout;
        this.c = linearLayout;
        this.d = linearLayout2;
        this.e = textView;
    }

    public static a a(LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(R.layout.reels_footer_view, (ViewGroup) null, false);
        int i = R.id.container;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (relativeLayout != null) {
            i = R.id.reels_seek_bar_view;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (linearLayout != null) {
                i = R.id.rls_footer_pager_view;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout2 != null) {
                    i = R.id.rls_title_view;
                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (textView != null) {
                        return new a((FrameLayout) viewInflate, relativeLayout, linearLayout, linearLayout2, textView);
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
