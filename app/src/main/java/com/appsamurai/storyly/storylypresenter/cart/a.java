package com.appsamurai.storyly.storylypresenter.cart;

import android.view.animation.Animation;
import com.appsamurai.storyly.util.c;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {
    public final /* synthetic */ b a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public a(b bVar, int i, int i2) {
        this.a = bVar;
        this.b = i;
        this.c = i2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.c().setText(String.valueOf(this.b));
        int i = this.b;
        int i2 = this.c;
        if (i != i2) {
            b.a(this.a, i, i2);
        }
    }
}
