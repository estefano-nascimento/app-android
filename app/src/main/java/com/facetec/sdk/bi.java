package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.facetec.sdk.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class bi extends View {
    private final int a;
    private int b;
    private final ArrayList<b> c;
    private final int d;
    private int e;
    private boolean f;

    static final class e {
        float a = 0.0f;
        float b;
        float e;

        e(float f, float f2) {
            this.e = f;
            this.b = f2;
        }
    }

    final class b {
        Paint a;
        e e;
        float d = 0.0f;
        private int c = -1;
        ArrayList<Animator> b = new ArrayList<>();

        b(float f, float f2) {
            this.e = new e(f, f2);
            bi.this.setLayerType(2, null);
            Paint paint = new Paint(1);
            this.a = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.a.setStrokeWidth(this.d);
            this.a.setColor(this.c);
        }
    }

    public bi(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 500;
        this.d = 5;
        this.c = new ArrayList<>();
        this.f = false;
        post(new Runnable() { // from class: com.facetec.sdk.bi$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b();
            }
        });
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        ArrayList<b> arrayList;
        if (!this.f || (arrayList = this.c) == null || arrayList.size() <= 0) {
            return;
        }
        for (b bVar : this.c) {
            e eVar = bVar.e;
            canvas.drawCircle(eVar.e, eVar.b, eVar.a, bVar.a);
        }
        this.f = false;
    }

    private void c() {
        this.f = true;
        postInvalidate();
    }

    final void c(float f, float f2) {
        if (this.c.size() > 5) {
            return;
        }
        final b bVar = new b(f, f2);
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(bVar.e.a, this.b);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.bi$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.e(bVar, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new com.facetec.sdk.b() { // from class: com.facetec.sdk.bi$$ExternalSyntheticLambda2
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f$0.e(bVar, valueAnimatorOfFloat, animator);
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
        bVar.b.add(valueAnimatorOfFloat);
        this.c.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(b bVar, ValueAnimator valueAnimator) {
        bVar.e.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bVar.d = Math.min(this.e, bVar.e.a);
        if (bVar.a != null) {
            bVar.a.setStrokeWidth(bVar.d);
        }
        bVar.a.setAlpha(Math.round((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f));
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(b bVar, ValueAnimator valueAnimator, Animator animator) {
        bVar.a.setAlpha(0);
        c();
        bVar.b.remove(valueAnimator);
        this.c.remove(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.b = Math.round(ay.d(50) * dm.b() * dm.a());
        this.e = Math.round(ay.d(3) * dm.b() * dm.a());
    }
}
