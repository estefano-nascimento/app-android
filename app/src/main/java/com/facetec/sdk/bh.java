package com.facetec.sdk;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes4.dex */
class bh extends dc {
    Paint c;
    private final Matrix k;
    private final Context l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f137o;
    private boolean p;
    private float q;
    private int r;
    private final float[] s;
    private float t;
    private int y;

    public bh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new Matrix();
        this.s = new float[9];
        this.q = 0.0f;
        this.t = 0.0f;
        this.p = false;
        this.r = -1;
        this.y = -1;
        this.l = context;
        post(new Runnable() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
    }

    @Override // com.facetec.sdk.dc, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = this.f137o;
        if (drawable != null) {
            drawable.draw(canvas);
            if (!this.p || this.e == null || this.h == null || this.g == null || this.c == null || this.d == null || this.a == null) {
                return;
            }
            canvas.concat(this.k);
            canvas.drawOval(this.e, this.d);
            canvas.drawOval(this.g, this.c);
            canvas.drawOval(this.h, this.a);
            return;
        }
        canvas.drawColor(dp.d(dm.m(this.l), 255));
    }

    final void b() {
        Paint paint = this.c;
        if (paint == null) {
            return;
        }
        ay.d(this.c, this, paint.getColor(), dm.k(this.l)).start();
        ay.d(this.a, this, this.a.getColor(), dm.n(this.l)).start();
        ValueAnimator valueAnimatorA = ay.a(this.f137o, this, this.y, dm.X());
        valueAnimatorA.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.a(valueAnimator);
            }
        });
        valueAnimatorA.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.y = ((Integer) valueAnimator.getAnimatedValue()).intValue();
    }

    final void d(final int i, final int i2, int i3) {
        postDelayed(new Runnable() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(i, i2);
            }
        }, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(255, i);
        valueAnimatorOfInt.setDuration(i2);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.e(valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(ValueAnimator valueAnimator) {
        Drawable drawable = this.f137o;
        if (drawable == null) {
            return;
        }
        drawable.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        postInvalidateOnAnimation();
    }

    final void c(final int i) {
        postDelayed(new Runnable() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(i);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i) {
        int alpha = this.c.getAlpha();
        Context context = this.l;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(alpha, dm.d(context, dm.k(context)));
        long j = i;
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.d(valueAnimator);
            }
        });
        int alpha2 = this.a.getAlpha();
        Context context2 = this.l;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(alpha2, dm.d(context2, dm.n(context2)));
        valueAnimatorOfInt2.setDuration(j);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.b(valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        valueAnimatorOfInt2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(ValueAnimator valueAnimator) {
        Paint paint = this.c;
        if (paint == null) {
            return;
        }
        paint.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        if (this.a == null) {
            return;
        }
        this.a.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        postInvalidateOnAnimation();
    }

    final void d() {
        this.p = true;
        float fB = dp.b().width * dm.b();
        this.q = fB;
        this.k.setTranslate(fB, 0.0f);
        post(new Runnable() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(this.q, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bh$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.c(valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(ValueAnimator valueAnimator) {
        Matrix matrix = this.k;
        if (matrix == null) {
            return;
        }
        matrix.getValues(this.s);
        float f = -((valueAnimator.getAnimatedFraction() * this.q) - (this.q - this.s[2]));
        this.t = f;
        this.k.postTranslate(f, 0.0f);
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        if (width != this.r) {
            if (this.f137o == null) {
                this.y = dm.X();
                Drawable drawableS = dm.s(this.l);
                this.f137o = drawableS;
                drawableS.setAlpha(255);
            }
            this.f137o.setBounds(0, 0, getWidth(), getHeight());
            if (this.r != -1) {
                d(true);
            }
            this.r = width;
        }
    }

    final void e() {
        this.p = true;
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        setLayerType(2, null);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.c.setColor(dm.k(this.l));
    }
}
