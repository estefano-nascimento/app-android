package com.appsamurai.storyly.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements ViewBinding {
    public final RelativeLayout a;
    public final ImageView b;
    public final SeekBar c;
    public final TextView d;

    public p(RelativeLayout relativeLayout, ImageView imageView, SeekBar seekBar, TextView textView) {
        this.a = relativeLayout;
        this.b = imageView;
        this.c = seekBar;
        this.d = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.a;
    }

    public final RelativeLayout a() {
        return this.a;
    }
}
