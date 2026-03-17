package com.appsamurai.storyly.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.appsamurai.storyly.R;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements ViewBinding {
    public final ConstraintLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final TextView d;
    public final View e;
    public final RecyclerView f;
    public final LinearLayout g;
    public final TextView h;
    public final LinearLayout i;
    public final TextView j;
    public final TextView k;

    public q(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView, View view, RecyclerView recyclerView, LinearLayout linearLayout2, TextView textView2, LinearLayout linearLayout3, TextView textView3, View view2, TextView textView4) {
        this.a = constraintLayout;
        this.b = imageView2;
        this.c = linearLayout;
        this.d = textView;
        this.e = view;
        this.f = recyclerView;
        this.g = linearLayout2;
        this.h = textView2;
        this.i = linearLayout3;
        this.j = textView3;
        this.k = textView4;
    }

    public static q a(LayoutInflater layoutInflater) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewInflate = layoutInflater.inflate(R.layout.st_share_bottom_sheet, (ViewGroup) null, false);
        int i = R.id.st_bottom_sheet_indicator;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.st_copy_link_image;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView2 != null) {
                i = R.id.st_copy_link_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout != null) {
                    i = R.id.st_copy_link_text;
                    TextView textView = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.st_divider))) != null) {
                        i = R.id.st_recycler_view;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(viewInflate, i);
                        if (recyclerView != null) {
                            i = R.id.st_share_link_via_layout;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                            if (linearLayout2 != null) {
                                i = R.id.st_share_link_via_text;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (textView2 != null) {
                                    i = R.id.st_share_screenshot_via_layout;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.st_share_screenshot_via_text;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (textView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.st_space_view))) != null) {
                                            i = R.id.st_title;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (textView4 != null) {
                                                return new q((ConstraintLayout) viewInflate, imageView, imageView2, linearLayout, textView, viewFindChildViewById, recyclerView, linearLayout2, textView2, linearLayout3, textView3, viewFindChildViewById2, textView4);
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

    public final ConstraintLayout a() {
        return this.a;
    }
}
