package com.appsamurai.storyly.util.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements View.OnTouchListener {
    public final RecyclerView a;
    public g b;
    public c c;
    public b d;
    public h e;
    public f f;
    public Float g;
    public Function1<? super MotionEvent, Unit> h;
    public float i;

    public static final class a {
        public static final a a = new a();
        public static Property<View, Float> b;
        public static float c;
        public static int d;

        static {
            Property<View, Float> property = View.TRANSLATION_X;
            Intrinsics.checkNotNullExpressionValue(property, "");
            b = property;
        }
    }

    public final class b implements h, Animator.AnimatorListener {
        public Interpolator a;
        public float b;
        public float c;
        public final /* synthetic */ l d;

        public b(l lVar, float f) {
            Intrinsics.checkNotNullParameter(lVar, "");
            this.d = lVar;
            this.a = new DecelerateInterpolator();
            this.b = f;
            this.c = f * 2.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final void a(h hVar) {
            Animator animatorA;
            Intrinsics.checkNotNullParameter(hVar, "");
            RecyclerView recyclerView = this.d.a;
            a aVar = a.a;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            a.c = recyclerView.getTranslationX();
            a.d = recyclerView.getWidth();
            float f = this.d.i;
            if (f == 0.0f || ((f < 0.0f && e.c) || (f > 0.0f && !e.c))) {
                animatorA = a(a.c);
            } else {
                float f2 = -f;
                float f3 = f2 / this.b;
                float f4 = f3 >= 0.0f ? f3 : 0.0f;
                float f5 = a.c + ((f2 * f) / this.c);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) a.b, f5);
                objectAnimatorOfFloat.setDuration((int) f4);
                objectAnimatorOfFloat.setInterpolator(this.a);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
                ObjectAnimator objectAnimatorA = a(f5);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorA);
                animatorA = animatorSet;
            }
            animatorA.addListener(this);
            animatorA.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            l lVar = this.d;
            lVar.a(lVar.c);
        }

        public final ObjectAnimator a(float f) {
            RecyclerView recyclerView = this.d.a;
            float fAbs = Math.abs(f);
            a aVar = a.a;
            float f2 = fAbs / a.d;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(recyclerView, (Property<RecyclerView, Float>) a.b, e.b);
            objectAnimatorOfFloat.setDuration(Math.max((int) (f2 * 800.0f), 200));
            objectAnimatorOfFloat.setInterpolator(this.a);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
            return objectAnimatorOfFloat;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean b(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            return true;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            return true;
        }
    }

    public final class c implements h {
        public final /* synthetic */ l a;

        public c(l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "");
            this.a = lVar;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean b(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            RecyclerView recyclerView = this.a.a;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(motionEvent, "");
            if (motionEvent.getHistorySize() != 0) {
                float y = motionEvent.getY(0);
                float historicalY = motionEvent.getHistoricalY(0, 0);
                float x2 = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
                if (Math.abs(x2) >= Math.abs(y - historicalY)) {
                    d.a = recyclerView.getTranslationX();
                    d.b = x2;
                    d.c = x2 > 0.0f;
                    if (((!this.a.a.canScrollHorizontally(-1)) && d.c) || ((!this.a.a.canScrollHorizontally(1)) && !d.c)) {
                        e.a = motionEvent.getPointerId(0);
                        e.b = d.a;
                        e.c = d.c;
                        l lVar = this.a;
                        lVar.a(lVar.b);
                        return this.a.b.b(motionEvent);
                    }
                }
            }
            return false;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            return false;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final void a(h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "");
        }
    }

    public static final class d {
        public static float a;
        public static float b;
        public static boolean c;
    }

    public static final class e {
        public static int a;
        public static float b;
        public static boolean c;
    }

    public interface f {
        void a(float f, MotionEvent motionEvent);
    }

    public final class g implements h {
        public final float a;
        public final float b;
        public final /* synthetic */ l c;

        public g(l lVar, float f, float f2) {
            Intrinsics.checkNotNullParameter(lVar, "");
            this.c = lVar;
            this.a = f;
            this.b = f2;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean b(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            if (e.a != motionEvent.getPointerId(0)) {
                l lVar = this.c;
                lVar.a(lVar.d);
                return true;
            }
            RecyclerView recyclerView = this.c.a;
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(motionEvent, "");
            if (motionEvent.getHistorySize() != 0) {
                float y = motionEvent.getY(0);
                float historicalY = motionEvent.getHistoricalY(0, 0);
                float x2 = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
                if (Math.abs(x2) >= Math.abs(y - historicalY)) {
                    d.a = recyclerView.getTranslationX();
                    d.b = x2;
                    d.c = x2 > 0.0f;
                    float f = d.b / (d.c == e.c ? this.a : this.b);
                    float f2 = d.a + f;
                    l lVar2 = this.c;
                    if (lVar2.g == null) {
                        lVar2.g = Float.valueOf(motionEvent.getRawX());
                    }
                    boolean z = e.c;
                    if ((z && !d.c && f2 <= e.b) || (!z && d.c && f2 >= e.b)) {
                        l lVar3 = this.c;
                        float f3 = e.b;
                        recyclerView.setTranslationX(f3);
                        Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(lVar3.a).iterator();
                        while (it.hasNext()) {
                            com.appsamurai.storyly.util.ui.a.a(it.next(), (r6.getLeft() + f3) / (((lVar3.a.getMeasuredWidth() - lVar3.a.getPaddingLeft()) - lVar3.a.getPaddingRight()) * 1.0f));
                        }
                        motionEvent.offsetLocation(f3 - motionEvent.getX(0), 0.0f);
                        l lVar4 = this.c;
                        lVar4.a(lVar4.c);
                        return true;
                    }
                    if (recyclerView.getParent() != null) {
                        recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
                    if (eventTime > 0) {
                        this.c.i = f / eventTime;
                    }
                    l lVar5 = this.c;
                    recyclerView.setTranslationX(f2);
                    Iterator<View> it2 = ViewGroupKt.IsEnabledMessageCompanion(lVar5.a).iterator();
                    while (it2.hasNext()) {
                        com.appsamurai.storyly.util.ui.a.a(it2.next(), (r1.getLeft() + f2) / (((lVar5.a.getMeasuredWidth() - lVar5.a.getPaddingLeft()) - lVar5.a.getPaddingRight()) * 1.0f));
                    }
                }
            }
            return true;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final boolean a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            l lVar = this.c;
            Float f = lVar.g;
            if (f != null) {
                float fFloatValue = f.floatValue();
                f fVar = lVar.f;
                if (fVar != null) {
                    fVar.a(fFloatValue, motionEvent);
                }
            }
            l lVar2 = this.c;
            lVar2.a(lVar2.d);
            this.c.g = null;
            return false;
        }

        @Override // com.appsamurai.storyly.util.ui.l.h
        public final void a(h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "");
        }
    }

    public interface h {
        void a(h hVar);

        boolean a(MotionEvent motionEvent);

        boolean b(MotionEvent motionEvent);
    }

    public l(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "");
        this.a = recyclerView;
        this.d = new b(this, -2.0f);
        this.b = new g(this, 3.0f, 1.0f);
        c cVar = new c(this);
        this.c = cVar;
        this.e = cVar;
        a();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Function1<? super MotionEvent, Unit> function1 = this.h;
        if (function1 != null) {
            function1.invoke(motionEvent);
        }
        Integer numValueOf = motionEvent == null ? null : Integer.valueOf(motionEvent.getAction());
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return this.e.b(motionEvent);
        }
        if ((numValueOf == null || numValueOf.intValue() != 3) && (numValueOf == null || numValueOf.intValue() != 1)) {
            return false;
        }
        return this.e.a(motionEvent);
    }

    public final void a() {
        this.a.setOnTouchListener(this);
        this.a.setOverScrollMode(2);
    }

    public final void a(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "");
        h hVar2 = this.e;
        this.e = hVar;
        hVar.a(hVar2);
    }

    public final void a(f fVar) {
        this.f = fVar;
    }
}
