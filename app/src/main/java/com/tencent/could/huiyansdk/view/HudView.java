package com.tencent.could.huiyansdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.could.huiyansdk.R;

/* JADX INFO: loaded from: classes10.dex */
public class HudView extends LinearLayout {
    public TextView a;
    public long b;
    public int c;

    public HudView(Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        this.a = (TextView) LayoutInflater.from(context).inflate(R.layout.txy_huiyan_hud_view, this).findViewById(R.id.txy_fps_txt_view);
    }

    public HudView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HudView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = System.currentTimeMillis();
        this.c = 0;
        a(context);
    }
}
