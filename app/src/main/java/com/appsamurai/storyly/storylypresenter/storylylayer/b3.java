package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b3 extends FrameLayout {
    public static final /* synthetic */ KProperty<Object>[] g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b3.class, "safeFrame", "getSafeFrame$storyly_release()Lcom/appsamurai/storyly/storylypresenter/storylylayer/SafeFrame;", 0))};
    public com.appsamurai.storyly.data.q0 a;
    public com.appsamurai.storyly.data.v0 b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public final ReadWriteProperty e;
    public FrameLayout f;

    public static final class a extends ObservableProperty<f> {
        public final /* synthetic */ b3 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, b3 b3Var) {
            super(obj);
            this.a = b3Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, f fVar, f fVar2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.a(fVar2);
            this.a.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Delegates delegates = Delegates.INSTANCE;
        Float fValueOf = Float.valueOf(0.0f);
        this.e = new a(new f(new Pair(fValueOf, fValueOf), new Pair(fValueOf, fValueOf)), this);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
    }

    public void a(long j) {
    }

    public abstract void a(f fVar);

    public final void a(String str) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(this, "");
        Intrinsics.checkNotNullParameter(str, "");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (com.appsamurai.storyly.util.h.b(context)) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            com.appsamurai.storyly.util.ui.n.a(frameLayout2, new com.appsamurai.storyly.util.ui.f());
            frameLayout2.setImportantForAccessibility(1);
            frameLayout2.setContentDescription(str);
            frameLayout = frameLayout2;
        } else {
            frameLayout = null;
        }
        this.f = frameLayout;
    }

    public void b(long j) {
    }

    public final boolean b() {
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return true;
        }
        return com.appsamurai.storyly.util.m.a(view);
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout);
            }
        }
        this.f = null;
    }

    public void f() {
    }

    public void g() {
    }

    public Bitmap getCurrentBitmap$storyly_release() {
        return null;
    }

    public final Function0<Unit> getOnLayerLoad$storyly_release() {
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnLayerLoadFail$storyly_release() {
        Function0<Unit> function0 = this.d;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final f getSafeFrame$storyly_release() {
        return (f) this.e.getValue(this, g[0]);
    }

    public final com.appsamurai.storyly.data.q0 getStorylyLayerItem$storyly_release() {
        com.appsamurai.storyly.data.q0 q0Var = this.a;
        if (q0Var != null) {
            return q0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public void h() {
    }

    public final void setSafeFrame$storyly_release(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.e.setValue(this, g[0], fVar);
    }

    public final FrameLayout.LayoutParams a(FrameLayout.LayoutParams layoutParams, int i, int i2, float f, float f2) {
        Intrinsics.checkNotNullParameter(layoutParams, "");
        layoutParams.gravity = 0;
        layoutParams.leftMargin = MathKt.roundToInt(i + f);
        layoutParams.topMargin = MathKt.roundToInt(i2 + f2);
        return layoutParams;
    }

    public void a() {
        a(this, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.view.View r20, java.lang.Long r21) {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.b3.a(android.view.View, java.lang.Long):void");
    }

    public final ObjectAnimator a(View view, String str, float[] fArr, long j, Interpolator interpolator) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, str, Arrays.copyOf(fArr, fArr.length));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "");
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolator);
        return objectAnimatorOfFloat;
    }

    public final void setStorylyProductLayerItem$storyly_release(com.appsamurai.storyly.data.v0 v0Var) {
        this.b = v0Var;
    }

    public final void setStorylyLayerItem$storyly_release(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        this.a = q0Var;
    }

    public final void setOnLayerLoadFail$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.d = function0;
    }

    public final void setOnLayerLoad$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.c = function0;
    }

    public final void setAccessibilityLayerView$storyly_release(FrameLayout frameLayout) {
        this.f = frameLayout;
    }

    public final com.appsamurai.storyly.data.v0 getStorylyProductLayerItem$storyly_release() {
        return this.b;
    }

    public final FrameLayout getAccessibilityLayerView$storyly_release() {
        return this.f;
    }
}
