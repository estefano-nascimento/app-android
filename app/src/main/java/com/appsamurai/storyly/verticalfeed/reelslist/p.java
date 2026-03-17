package com.appsamurai.storyly.verticalfeed.reelslist;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class p extends FrameLayout {
    public com.appsamurai.storyly.databinding.i a;
    public final AnimatorSet b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        com.appsamurai.storyly.databinding.i iVarA = com.appsamurai.storyly.databinding.i.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(iVarA, "");
        this.a = iVarA;
        this.b = new AnimatorSet();
        addView(this.a.a());
        this.a.c.setBackground(com.appsamurai.storyly.util.ui.b.a(this, Color.parseColor("#33FFFFFF"), com.appsamurai.storyly.util.o.a((Number) 16), Integer.valueOf(Color.parseColor("#FFFFFF")), 10));
    }

    public final void a() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.b, "rotation", 0.0f, 15.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a.b, "translationY", 0.0f, -100.0f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setDuration(500L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a.d, "translationY", 0.0f, -200.0f, 200.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(1000L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.a.d, "alpha", 1.0f, 0.0f, 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(1000L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.b.playTogether(animatorSet, animatorSet2);
        this.b.start();
    }
}
