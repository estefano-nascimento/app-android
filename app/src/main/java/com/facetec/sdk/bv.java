package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.facetec.sdk.b;
import com.facetec.sdk.gj;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
final class bv extends View {
    Paint a;
    int b;
    int c;
    float d;
    d e;
    private RectF f;
    private boolean g;
    private boolean h;
    float i;
    private final Context j;
    private float l;
    private float n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f145o;

    enum d {
        DEFAULT,
        SMALL_FOR_OVERZOOMED
    }

    public bv(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = d.DEFAULT;
        this.g = false;
        this.h = false;
        this.j = context;
        post(new Runnable() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        canvas.drawColor(dp.d(dm.d(this.j), 255));
        if (!this.g || (rectF = this.f) == null || (paint = this.f145o) == null || this.a == null) {
            return;
        }
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, paint);
        RectF rectF2 = this.f;
        float f2 = this.c;
        canvas.drawRoundRect(rectF2, f2, f2, this.a);
    }

    final RectF d() {
        if (this.f == null) {
            d(false);
        }
        return this.f;
    }

    final void b() {
        this.g = true;
        postInvalidate();
    }

    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d(true);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void e() {
        this.c = Math.round(ay.d(dm.M()) * dm.b());
        this.b = Math.round(ay.d(dm.x()) * dm.b());
        c(dm.d());
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f145o = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f145o.setAlpha(0);
        this.f145o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(2, null);
        Paint paint2 = new Paint(1);
        this.a = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(Math.round(this.b));
        this.a.setColor(((Integer) dm.b(gj.AnonymousClass19.a(), -454362248, gj.AnonymousClass19.a(), new Object[]{this.j}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 454362277)).intValue());
    }

    final void d(boolean z) {
        if (!this.h || z) {
            this.h = true;
            int width = getWidth();
            int height = getHeight();
            float f = width;
            float fD = (f - (dm.d() * 2.0f)) * a();
            float f2 = height;
            float f3 = (f2 - (0.632f * fD)) / 2.0f;
            float f4 = (f - fD) / 2.0f;
            c(f4);
            RectF rectF = new RectF();
            this.f = rectF;
            rectF.set(f4, f3, f - f4, f2 - f3);
            ai.f = this.f.centerX();
            ai.g = this.f.centerY();
        }
    }

    private void c(float f) {
        this.d = f;
        this.n = f / 1.5f;
        this.l = getWidth() / 2.0f;
        this.i = this.d;
    }

    private RectF b(float f) {
        float width = getWidth();
        float height = getHeight();
        float f2 = (height - ((width - (f * 2.0f)) * 0.632f)) / 2.0f;
        return new RectF(f, f2, width - f, height - f2);
    }

    final void e(final Runnable runnable) {
        final Runnable runnable2 = new Runnable() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(runnable);
            }
        };
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.i, this.n);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.e(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda5
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                bv.c(runnable2, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator) {
                b.CC.$default$onAnimationRepeat(this, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator) {
                b.CC.$default$onAnimationStart(this, animator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.i = fFloatValue;
        this.f = b(fFloatValue);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.i = fFloatValue;
        this.f = b(fFloatValue);
        this.c = Math.min(Math.round(((getWidth() - (this.i * 2.0f)) * 0.632f) / 2.0f), this.c);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final Runnable runnable, Animator animator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.b, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.b(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda7
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator2) {
                b.CC.$default$onAnimationCancel(this, animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                bv.e(runnable, animator2);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator2) {
                b.CC.$default$onAnimationRepeat(this, animator2);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator2) {
                b.CC.$default$onAnimationStart(this, animator2);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        this.a.setStrokeWidth(((Float) valueAnimator.getAnimatedValue()).floatValue());
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Runnable runnable, Animator animator) {
        if (runnable != null) {
            runnable.run();
        }
    }

    private float a() {
        if (this.e != d.SMALL_FOR_OVERZOOMED) {
            return 1.0f;
        }
        return 1.0f / (((new Random().nextInt(Math.round(0.050000004f) + 1) / 100.0f) + 0.1f) + 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final Runnable runnable) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.i, this.l);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.d(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b() { // from class: com.facetec.sdk.bv$$ExternalSyntheticLambda2
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f$0.d(runnable, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator) {
                b.CC.$default$onAnimationRepeat(this, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator) {
                b.CC.$default$onAnimationStart(this, animator);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
