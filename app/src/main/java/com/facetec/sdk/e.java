package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.b;
import com.facetec.sdk.gj;

/* JADX INFO: loaded from: classes4.dex */
class e extends AppCompatButton {
    private Drawable a;
    private int b;
    private int c;
    boolean d;
    private Typeface e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private FaceTecSDK.b m;
    private ValueAnimator n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EnumC0224e f179o;
    private ValueAnimator r;
    private ValueAnimator t;

    /* JADX INFO: renamed from: com.facetec.sdk.e$e, reason: collision with other inner class name */
    enum EnumC0224e {
        Guidance,
        IDScan,
        OCRConfirmation
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Animator animator) {
        this.d = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$b$-Ljava-lang-Runnable--V, reason: not valid java name */
    public static /* synthetic */ void m889instrumented$0$b$LjavalangRunnableV(e eVar, Runnable runnable, View view) {
        Callback.onClick_enter(view);
        try {
            eVar.d(runnable, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 200;
        this.d = false;
        this.k = false;
        this.l = false;
        this.f179o = EnumC0224e.Guidance;
        this.m = FaceTecSDK.b.NORMAL;
        this.n = new ValueAnimator();
        this.r = new ValueAnimator();
        this.t = new ValueAnimator();
    }

    final void b(final Runnable runnable) {
        setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.m889instrumented$0$b$LjavalangRunnableV(this.f$0, runnable, view);
            }
        });
    }

    private /* synthetic */ void d(Runnable runnable, View view) {
        c(false, true);
        if (runnable != null) {
            runnable.run();
        }
    }

    final void a() {
        if (this.l) {
            return;
        }
        ay.c(this);
        this.l = true;
        Context context = getContext();
        this.a = ContextCompat.getDrawable(context, R.drawable.facetec_button_background);
        int i = AnonymousClass1.c[this.f179o.ordinal()];
        if (i == 1) {
            this.c = dp.e(context, isEnabled() ? dm.Y() : dm.ac());
            this.b = dp.e(context, isEnabled() ? ((Integer) dm.b(gj.AnonymousClass19.a(), 267803742, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -267803698)).intValue() : dm.ab());
            this.f = dp.e(context, dm.af());
            this.i = ((Integer) dm.b(gj.AnonymousClass19.a(), 1135720948, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1135720948)).intValue();
            this.j = dm.G();
            this.h = 20;
            this.e = FaceTecSDK.a.g.buttonFont;
        } else if (i == 2) {
            this.c = dp.e(context, isEnabled() ? dm.ad() : dm.ai());
            this.b = dp.e(context, isEnabled() ? ((Integer) dm.b(gj.AnonymousClass19.a(), -721444267, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 721444308)).intValue() : dm.ag());
            this.f = dp.e(context, dm.aj());
            this.i = ((Integer) dm.b(gj.AnonymousClass19.a(), -1664573873, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1664573900)).intValue();
            this.j = dm.E();
            this.h = 20;
            this.e = FaceTecSDK.a.i.buttonFont;
        } else if (i == 3) {
            this.c = dp.e(context, isEnabled() ? ((Integer) dm.b(gj.AnonymousClass19.a(), 676273973, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -676273931)).intValue() : dm.ao());
            this.b = dp.e(context, isEnabled() ? dm.al() : dm.aq());
            this.f = dp.e(context, dm.ar());
            this.i = ((Integer) dm.b(gj.AnonymousClass19.a(), 2053843160, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2053843125)).intValue();
            this.j = dm.I();
            this.h = 20;
            this.e = FaceTecSDK.a.f.buttonFont;
        }
        setTextSize(2, this.h * dm.a() * dm.b());
        setTypeface(this.e);
        setMaxLines(1);
        b(false);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.a(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: com.facetec.sdk.e$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EnumC0224e.values().length];
            c = iArr;
            try {
                iArr[EnumC0224e.Guidance.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EnumC0224e.IDScan.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[EnumC0224e.OCRConfirmation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (!isEnabled()) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            c(true, false);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() > getHeight()) {
            c(false, true);
        } else if (motionEvent.getAction() == 1) {
            performClick();
        }
        return true;
    }

    final void c() {
        this.f179o = EnumC0224e.IDScan;
        this.l = false;
        a();
    }

    final void e() {
        this.f179o = EnumC0224e.OCRConfirmation;
        this.l = false;
        a();
    }

    private void b(boolean z) {
        int iE;
        int iE2;
        int iE3;
        if (this.d) {
            d();
        }
        this.d = true;
        Context context = getContext();
        final float fB = dm.b();
        int i = z ? this.g : 0;
        int i2 = this.c;
        int i3 = this.f;
        int i4 = this.b;
        int i5 = AnonymousClass1.c[this.f179o.ordinal()];
        if (i5 == 1) {
            iE = dp.e(context, dm.af());
            if (!isEnabled()) {
                iE2 = dp.e(context, dm.ac());
                iE3 = dp.e(context, dm.ab());
            } else if (this.k) {
                iE2 = dp.e(context, ((Integer) dm.b(gj.AnonymousClass19.a(), 258885347, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -258885341)).intValue());
                iE3 = dp.e(context, dm.Z());
            } else {
                iE2 = dp.e(context, dm.Y());
                iE3 = dp.e(context, ((Integer) dm.b(gj.AnonymousClass19.a(), 267803742, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -267803698)).intValue());
            }
        } else if (i5 == 2) {
            iE = dp.e(context, dm.aj());
            if (!isEnabled()) {
                iE2 = dp.e(context, dm.ai());
                iE3 = dp.e(context, dm.ag());
            } else if (this.k) {
                iE2 = dp.e(context, dm.am());
                iE3 = dp.e(context, ((Integer) dm.b(gj.AnonymousClass19.a(), 1648131984, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1648131960)).intValue());
            } else {
                iE2 = dp.e(context, dm.ad());
                iE3 = dp.e(context, ((Integer) dm.b(gj.AnonymousClass19.a(), -721444267, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 721444308)).intValue());
            }
        } else if (i5 != 3) {
            iE3 = 0;
            iE = 0;
            iE2 = 0;
        } else {
            iE = dp.e(context, dm.ar());
            if (!isEnabled()) {
                iE2 = dp.e(context, dm.ao());
                iE3 = dp.e(context, dm.aq());
            } else if (this.k) {
                iE2 = dp.e(context, dm.ap());
                iE3 = dp.e(context, dm.ak());
            } else {
                iE2 = dp.e(context, ((Integer) dm.b(gj.AnonymousClass19.a(), 676273973, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -676273931)).intValue());
                iE3 = dp.e(context, dm.al());
            }
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i2), Integer.valueOf(iE2));
        this.n = valueAnimatorOfObject;
        long j = i;
        valueAnimatorOfObject.setDuration(j);
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.b(valueAnimator);
            }
        });
        this.n.start();
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i3), Integer.valueOf(iE));
        this.r = valueAnimatorOfObject2;
        valueAnimatorOfObject2.setDuration(j);
        this.r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.b(fB, valueAnimator);
            }
        });
        this.r.start();
        ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i4), Integer.valueOf(iE3));
        this.t = valueAnimatorOfObject3;
        valueAnimatorOfObject3.setDuration(j);
        this.t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.a(valueAnimator);
            }
        });
        this.t.addListener(new b() { // from class: com.facetec.sdk.e$$ExternalSyntheticLambda5
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f$0.b(animator);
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
        this.t.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        this.c = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        dp.c(this.a, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(float f, ValueAnimator valueAnimator) {
        this.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        dp.a(this.a, ((Integer) valueAnimator.getAnimatedValue()).intValue(), Math.round(ay.d(this.i) * f), ay.d(this.j) * f);
        setBackground(this.a);
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.b = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        b(false);
    }

    final void a(boolean z, boolean z2) {
        if (isEnabled() == z) {
            if (this.d) {
                return;
            }
            b(false);
        } else {
            super.setEnabled(z);
            this.g = 200;
            b(z2);
        }
    }

    private void c(boolean z, boolean z2) {
        if (this.k == z || !isEnabled()) {
            return;
        }
        this.k = z;
        b(z2);
    }

    final void b() {
        if (this.m == FaceTecSDK.e) {
            return;
        }
        this.m = FaceTecSDK.e;
        this.g = 1000;
        b(true);
    }

    private void d() {
        this.n.cancel();
        this.r.cancel();
        this.t.cancel();
    }
}
