package com.appsamurai.storyly.verticalfeed.util;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public Function1<? super Pair<Float, Float>, Unit> a;
    public Function1<? super Pair<Float, Float>, Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> e;
    public Pair<Float, Float> f;
    public final Lazy g = LazyKt.lazy(c.a);
    public final Lazy h = LazyKt.lazy(C0220b.a);
    public a i;
    public a j;

    public enum a {
        Click,
        DoubleClick,
        SwipeLeft,
        SwipeRight,
        SwipeUp,
        SwipeDown,
        LongPress
    }

    public static final void b(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        bVar.j = null;
    }

    public final Handler a() {
        return (Handler) this.g.getValue();
    }

    public final void a(MotionEvent motionEvent) {
        Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function4;
        Intrinsics.stringPlus("onTouchEvent: ", motionEvent == null ? null : Integer.valueOf(motionEvent.getAction()));
        if (motionEvent == null) {
            return;
        }
        Pair pair = new Pair(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f = new Pair<>(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
            a().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.util.b$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(this.f$0);
                }
            }, 200L);
            return;
        }
        if (action == 1) {
            a().removeCallbacksAndMessages(null);
            Pair<Float, Float> pair2 = this.f;
            if (pair2 == null) {
                return;
            }
            a aVar = this.i;
            if (aVar == null) {
                ((Handler) this.h.getValue()).removeCallbacksAndMessages(null);
                ((Handler) this.h.getValue()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.util.b$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.b(this.f$0);
                    }
                }, 350L);
                a aVar2 = this.j;
                a aVar3 = a.Click;
                if (aVar2 == aVar3 || aVar2 == a.DoubleClick) {
                    Function1<? super Pair<Float, Float>, Unit> function1 = this.b;
                    if (function1 != null) {
                        function1.invoke(pair2);
                    }
                    aVar3 = a.DoubleClick;
                } else {
                    Function1<? super Pair<Float, Float>, Unit> function12 = this.a;
                    if (function12 != null) {
                        function12.invoke(pair2);
                    }
                }
                this.i = aVar3;
            } else {
                a aVar4 = a.SwipeDown;
                if (aVar == aVar4) {
                    Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function42 = this.e;
                    if (function42 != null) {
                        function42.invoke(aVar4, pair2, pair, Float.valueOf(Float.NaN));
                    }
                } else {
                    Function0<Unit> function0 = this.d;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
            this.j = this.i;
            this.i = null;
            this.f = null;
            return;
        }
        if (action != 2) {
            if (action == 3) {
                Function0<Unit> function02 = this.d;
                if (function02 != null) {
                    function02.invoke();
                }
                a().removeCallbacksAndMessages(null);
                this.i = null;
                this.f = null;
                return;
            }
            return;
        }
        if (this.f == null) {
            this.f = new Pair<>(Float.valueOf(motionEvent.getRawX()), Float.valueOf(motionEvent.getRawY()));
        }
        Pair<Float, Float> pair3 = this.f;
        if (pair3 == null) {
            return;
        }
        float fSqrt = (float) Math.sqrt(((float) Math.pow(motionEvent.getRawX() - pair3.getFirst().floatValue(), 2.0d)) + ((float) Math.pow(motionEvent.getRawY() - pair3.getSecond().floatValue(), 2.0d)));
        a aVar5 = this.i;
        a aVar6 = a.SwipeDown;
        if (aVar5 == aVar6 && ((Number) pair.getSecond()).floatValue() > pair3.getSecond().floatValue() && (function4 = this.e) != null) {
            function4.invoke(aVar6, pair3, pair, Float.valueOf(fSqrt));
        }
        if (this.i == null && fSqrt > 30.0f) {
            a().removeCallbacksAndMessages(null);
            int iAbs = (int) Math.abs(Math.toDegrees((float) Math.atan2(((Number) pair.getSecond()).floatValue() - pair3.getSecond().floatValue(), ((Number) pair.getFirst()).floatValue() - pair3.getFirst().floatValue())));
            if ((iAbs < 0 || iAbs > 45) && (135 > iAbs || iAbs > 180)) {
                if (((Number) pair.getSecond()).floatValue() > pair3.getSecond().floatValue()) {
                    this.i = aVar6;
                    Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function43 = this.e;
                    if (function43 != null) {
                        function43.invoke(aVar6, pair3, pair, Float.valueOf(fSqrt));
                        return;
                    }
                    return;
                }
                if (((Number) pair.getSecond()).floatValue() < pair3.getSecond().floatValue()) {
                    a aVar7 = a.SwipeUp;
                    this.i = aVar7;
                    Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function44 = this.e;
                    if (function44 != null) {
                        function44.invoke(aVar7, pair3, pair, Float.valueOf(fSqrt));
                        return;
                    }
                    return;
                }
                return;
            }
            if (((Number) pair.getFirst()).floatValue() > pair3.getFirst().floatValue()) {
                a aVar8 = a.SwipeRight;
                this.i = aVar8;
                Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function45 = this.e;
                if (function45 != null) {
                    function45.invoke(aVar8, pair3, pair, Float.valueOf(fSqrt));
                    return;
                }
                return;
            }
            if (((Number) pair.getFirst()).floatValue() < pair3.getFirst().floatValue()) {
                a aVar9 = a.SwipeLeft;
                this.i = aVar9;
                Function4<? super a, ? super Pair<Float, Float>, ? super Pair<Float, Float>, ? super Float, Unit> function46 = this.e;
                if (function46 != null) {
                    function46.invoke(aVar9, pair3, pair, Float.valueOf(fSqrt));
                }
            }
        }
    }

    public static final void a(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        if (bVar.i != null) {
            return;
        }
        bVar.i = a.LongPress;
        Function0<Unit> function0 = bVar.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.util.b$b, reason: collision with other inner class name */
    public static final class C0220b extends Lambda implements Function0<Handler> {
        public static final C0220b a = new C0220b();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public C0220b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<Handler> {
        public static final c a = new c();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public c() {
            super(0);
        }
    }
}
