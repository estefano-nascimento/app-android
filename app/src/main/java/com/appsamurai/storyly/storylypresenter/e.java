package com.appsamurai.storyly.storylypresenter;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewGroupKt;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Lambda implements Function0<Unit> {
    public final /* synthetic */ c a;

    public static final class a implements Animator.AnimatorListener {
        public final /* synthetic */ c a;
        public final /* synthetic */ com.appsamurai.storyly.data.i0 b;

        public a(c cVar, com.appsamurai.storyly.data.i0 i0Var) {
            this.a = cVar;
            this.b = i0Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this.a).iterator();
            while (it.hasNext()) {
                com.appsamurai.storyly.util.ui.a.a(it.next());
            }
            c cVar = this.a;
            cVar.q = false;
            com.appsamurai.storyly.analytics.f storylyTracker = cVar.getStorylyTracker();
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.e;
            com.appsamurai.storyly.data.i0 i0Var = this.b;
            com.appsamurai.storyly.analytics.f.a(storylyTracker, aVar, i0Var, i0Var == null ? null : i0Var.w, null, null, null, null, null, null, null, null, 2040);
            c cVar2 = this.a;
            cVar2.setSelectedStorylyGroupIndex(cVar2.c());
            this.a.b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class b implements Animator.AnimatorListener {
        public final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.a.d();
            this.a.a();
        }
    }

    public final void a() {
        com.appsamurai.storyly.data.i0 i0Var = (com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(this.a.getStorylyGroupItems(), this.a.getSelectedStorylyGroupIndex());
        if (this.a.getLinearLayoutManager().findLastVisibleItemPosition() == this.a.getStorylyGroupItems().size() - 1) {
            com.appsamurai.storyly.analytics.f.a(this.a.getStorylyTracker(), com.appsamurai.storyly.analytics.a.e, i0Var, i0Var == null ? null : i0Var.w, null, null, null, null, null, null, null, null, 2040);
            this.a.getOnCompleted$storyly_release().invoke();
            com.appsamurai.storyly.analytics.f.a(this.a.getStorylyTracker(), com.appsamurai.storyly.analytics.a.f, i0Var, i0Var == null ? null : i0Var.w, null, null, null, null, null, null, null, null, 2040);
            return;
        }
        c cVar = this.a;
        cVar.q = true;
        int measuredWidth = cVar.getMeasuredWidth();
        int[] iArr = new int[measuredWidth];
        int i = 0;
        while (i < measuredWidth) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        if (!com.appsamurai.storyly.util.m.a(this.a)) {
            ArraysKt.reverse(iArr);
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(iArr, measuredWidth));
        final c cVar2 = this.a;
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(200L);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = com.appsamurai.storyly.util.m.a(cVar2) ? 0 : cVar2.getMeasuredWidth();
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.e$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e.a(intRef, cVar2, valueAnimator);
            }
        });
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "");
        valueAnimatorOfInt.addListener(new a(cVar2, i0Var));
        valueAnimatorOfInt.addListener(new b(cVar2));
        valueAnimatorOfInt.start();
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        a();
        return Unit.INSTANCE;
    }

    public static final void a(Ref.IntRef intRef, c cVar, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(intRef, "");
        Intrinsics.checkNotNullParameter(cVar, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        if (((Integer) animatedValue).intValue() - intRef.element != 0) {
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            if (animatedValue2 != null) {
                cVar.scrollBy(((Integer) animatedValue2).intValue() - intRef.element, 0);
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                if (animatedValue3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                intRef.element = ((Integer) animatedValue3).intValue();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c cVar) {
        super(0);
        this.a = cVar;
    }
}
