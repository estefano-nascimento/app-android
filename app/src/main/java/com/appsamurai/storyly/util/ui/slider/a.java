package com.appsamurai.storyly.util.ui.slider;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.util.ui.slider.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends View {
    public final float a;
    public final int b;
    public final int c;
    public int d;
    public boolean e;
    public final int f;
    public float g;
    public float h;
    public boolean i;
    public float j;
    public c k;
    public String l;
    public View m;
    public float n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f109o;
    public Function0<Unit> p;
    public Function0<Unit> q;
    public Drawable r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, float f) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.a = f;
        this.i = true;
        this.j = 0.5f;
        this.k = new c(context);
        this.l = "😍";
        this.n = 0.25f;
        e eVar = new e();
        this.f109o = eVar;
        float f2 = context.getResources().getDisplayMetrics().density;
        Resources resources = context.getResources();
        this.b = (int) (56.0f * f2 * 4.0f);
        int iRoundToInt = MathKt.roundToInt((f2 * 8.0f) + resources.getDimensionPixelSize(R.dimen.st_emoji_slider_thumb_initial_size) + (resources.getDimensionPixelSize(R.dimen.st_emoji_slider_thumb_scale_size_step) * f));
        this.c = iRoundToInt;
        this.f = iRoundToInt / 2;
        eVar.setCallback(this);
        eVar.a(resources.getDimensionPixelSize(R.dimen.st_emoji_slider_initial_height) + (resources.getDimensionPixelSize(R.dimen.st_emoji_slider_scale_height_step) * f));
        eVar.b(context.getResources().getDimension(R.dimen.st_emoji_slider_track_initial_height) + (f * resources.getDimensionPixelSize(R.dimen.st_emoji_slider_track_scale_height_step)));
        eVar.invalidateSelf();
        eVar.b(com.appsamurai.storyly.config.styling.a.COLOR_DBDBDB.a());
        eVar.a(com.appsamurai.storyly.config.styling.a.COLOR_F50000.a());
        eVar.a().setColor(com.appsamurai.storyly.config.styling.a.COLOR_B900B4.a());
        setEmoji(this.l);
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        super.onDraw(canvas);
        this.f109o.draw(canvas);
        float f = this.n;
        float fWidth = this.f109o.getBounds().width();
        canvas.save();
        canvas.translate(this.f109o.getBounds().left, this.f109o.getBounds().top);
        Drawable drawable = this.r;
        Drawable drawable2 = null;
        if (drawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            drawable = null;
        }
        int iRoundToInt = MathKt.roundToInt(f * fWidth);
        int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
        int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
        int iHeight = this.f109o.getBounds().height() / 2;
        drawable.setBounds(iRoundToInt - intrinsicWidth, iHeight - intrinsicHeight, iRoundToInt + intrinsicWidth, iHeight + intrinsicHeight);
        Drawable drawable3 = this.r;
        if (drawable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            drawable2 = drawable3;
        }
        drawable2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.resolveSizeAndState(this.b, i, 0), View.resolveSizeAndState(this.c, i2, 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.f109o.setBounds(Math.max(getPaddingLeft(), this.f), i5 - (((int) this.f109o.h) / 2), i - Math.max(getPaddingRight(), this.f), i5 + (((int) this.f109o.h) / 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r1 = r5.i
            r2 = 0
            if (r1 == 0) goto Lad
            boolean r1 = r5.isEnabled()
            if (r1 == 0) goto Lad
            int r1 = r6.getAction()
            r3 = 1
            if (r1 == 0) goto L9c
            if (r1 == r3) goto L49
            r0 = 2
            if (r1 == r0) goto L2d
            r6 = 3
            if (r1 != r6) goto Lac
            boolean r6 = r5.e
            if (r6 == 0) goto L28
            r5.e = r2
            r5.setPressed(r2)
        L28:
            r5.invalidate()
            goto Lac
        L2d:
            boolean r0 = r5.e
            if (r0 == 0) goto L36
            r5.b(r6)
            goto Lac
        L36:
            float r0 = r6.getX()
            float r1 = r5.g
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r5.d
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lac
            goto La9
        L49:
            boolean r1 = r5.e
            if (r1 == 0) goto L50
            super.performClick()
        L50:
            boolean r1 = r5.e
            if (r1 != 0) goto L75
            com.appsamurai.storyly.util.ui.slider.e r1 = r5.f109o
            android.graphics.Rect r1 = r1.getBounds()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            float r0 = r6.getX()
            int r0 = (int) r0
            float r4 = r6.getY()
            int r4 = (int) r4
            boolean r0 = r1.contains(r0, r4)
            if (r0 == 0) goto L75
            r5.e = r3
            r5.a()
            r5.b(r6)
        L75:
            boolean r6 = r5.e
            if (r6 == 0) goto L93
            r5.i = r2
            r5.invalidate()
            com.appsamurai.storyly.util.ui.slider.c r6 = r5.k
            com.appsamurai.storyly.util.ui.slider.c$a r0 = r6.l
            if (r0 == 0) goto L8c
            java.util.List<com.appsamurai.storyly.util.ui.slider.c$a> r1 = r6.e
            r1.add(r2, r0)
            r0 = 0
            r6.l = r0
        L8c:
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r5.q
            if (r6 == 0) goto L93
            r6.invoke()
        L93:
            r5.e = r2
            r5.setPressed(r2)
            r5.invalidate()
            goto Lac
        L9c:
            boolean r0 = r5.isScrollContainer()
            if (r0 == 0) goto La9
            float r6 = r6.getX()
            r5.g = r6
            goto Lac
        La9:
            r5.a(r6)
        Lac:
            return r3
        Lad:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.util.ui.slider.a.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setProgress(float f) {
        float fMax = Math.max(Math.min(f, 1.0f), 0.0f);
        this.n = fMax;
        e eVar = this.f109o;
        eVar.d = fMax;
        eVar.invalidateSelf();
        invalidate();
    }

    private final Pair<Float, Float> getPaddingForFloatingEmoji() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        View view = this.m;
        Intrinsics.checkNotNull(view);
        view.getLocationOnScreen(iArr2);
        float fWidth = this.n * this.f109o.getBounds().width();
        float f = this.h;
        if (f >= -30.0f && f <= 30.0f) {
            float f2 = iArr[0];
            float f3 = iArr2[0];
            float f4 = iArr[1];
            float f5 = this.f109o.getBounds().top;
            return new Pair<>(Float.valueOf((f2 + fWidth) - f3), Float.valueOf(((f4 + f5) + ((int) (getContext().getResources().getDisplayMetrics().density * 32.0f))) - iArr2[1]));
        }
        if (f >= 0.0f || f <= -360.0f) {
            this.h = Math.abs(f % 360.0f);
        } else {
            this.h = f + 360.0f;
        }
        float f6 = this.h;
        if (f6 > 270.0f && f6 < 330.0f) {
            float f7 = iArr[0];
            float f8 = this.f109o.getBounds().left;
            return new Pair<>(Float.valueOf((f7 + f8) - iArr2[0]), Float.valueOf(((iArr[1] + this.f109o.getBounds().top) - fWidth) - iArr2[1]));
        }
        if (f6 <= 30.0f || f6 > 90.0f) {
            float f9 = iArr[0];
            float f10 = this.f109o.getBounds().left;
            float f11 = iArr2[0];
            float f12 = iArr[1];
            float f13 = this.f109o.getBounds().top;
            return new Pair<>(Float.valueOf(((f9 + f10) + fWidth) - f11), Float.valueOf(((f12 + f13) + ((int) (getContext().getResources().getDisplayMetrics().density * 32.0f))) - iArr2[1]));
        }
        float f14 = iArr[0];
        float f15 = this.f109o.getBounds().left;
        float f16 = this.n;
        float f17 = this.h / 360.0f;
        return new Pair<>(Float.valueOf(((f14 + f15) + ((f16 * fWidth) * f17)) - iArr2[0]), Float.valueOf(iArr[1] + this.f109o.getBounds().top + fWidth + iArr2[1]));
    }

    public final void b(MotionEvent motionEvent) {
        if (this.e) {
            setProgress((((int) motionEvent.getX()) - this.f109o.getBounds().left) / this.f109o.getBounds().width());
            float f = this.n;
            if (this.m != null) {
                Pair<Float, Float> paddingForFloatingEmoji = getPaddingForFloatingEmoji();
                float fFloatValue = paddingForFloatingEmoji.component1().floatValue();
                float fFloatValue2 = paddingForFloatingEmoji.component2().floatValue();
                c cVar = this.k;
                float f2 = this.h;
                c.a aVar = cVar.l;
                if (aVar != null) {
                    aVar.b = fFloatValue;
                    aVar.c = fFloatValue2;
                    aVar.e = cVar.b + (f * (cVar.c - r0));
                    aVar.g = f2;
                }
                cVar.invalidateSelf();
            }
        }
    }

    public final void setEmoji(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.l = str;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        d dVarA = b.a(context, str, getContext().getResources().getDimensionPixelSize(R.dimen.st_emoji_slider_thumb_initial_size) + (this.a * getContext().getResources().getDimensionPixelSize(R.dimen.st_emoji_slider_thumb_scale_size_step)), null);
        this.r = dVarA;
        dVarA.setCallback(this);
        invalidate();
    }

    public final void setSliderParticleSystem(View view) {
        this.m = view;
        if (!((view == null ? null : view.getBackground()) instanceof c)) {
            if (view != null) {
                view.setBackground(this.k);
            }
        } else {
            Drawable background = view.getBackground();
            if (background == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.appsamurai.storyly.util.ui.slider.FloatingEmoji");
            }
            this.k = (c) background;
        }
    }

    public final void a() {
        if (this.m == null) {
            return;
        }
        Pair<Float, Float> paddingForFloatingEmoji = getPaddingForFloatingEmoji();
        float fFloatValue = paddingForFloatingEmoji.component1().floatValue();
        float fFloatValue2 = paddingForFloatingEmoji.component2().floatValue();
        c cVar = this.k;
        String str = this.l;
        float f = this.h;
        Intrinsics.checkNotNullParameter(str, "");
        c.a aVar = new c.a(str);
        aVar.b = fFloatValue;
        aVar.c = fFloatValue2;
        aVar.e = 0.0f;
        aVar.g = f;
        Unit unit = Unit.INSTANCE;
        cVar.l = aVar;
        if (cVar.k) {
            return;
        }
        cVar.k = true;
        cVar.doFrame(System.currentTimeMillis());
    }

    public final void a(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int i = this.f109o.getBounds().left;
        int y = (int) motionEvent.getY();
        int i2 = this.f109o.getBounds().top;
        Drawable drawable = this.r;
        if (drawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            drawable = null;
        }
        if (!drawable.getBounds().contains(x2 - i, y - i2)) {
            Rect bounds = this.f109o.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "");
            if (!bounds.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return;
            }
        }
        dispatchSetPressed(true);
        a();
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            function0.invoke();
        }
        this.e = true;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Intrinsics.checkNotNullParameter(drawable, "");
        Intrinsics.checkNotNullParameter(runnable, "");
    }

    public final void setUserSeekable(boolean z) {
        this.i = z;
    }

    public final void setStopTrackingListener(Function0<Unit> function0) {
        this.q = function0;
    }

    public final void setStartTrackingListener(Function0<Unit> function0) {
        this.p = function0;
    }

    public final void setDegree(float f) {
        this.h = f;
    }

    public final void setAverageProgressValue(float f) {
        this.j = f;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(drawable, "");
        Intrinsics.checkNotNullParameter(runnable, "");
    }

    public final Function0<Unit> getStopTrackingListener() {
        return this.q;
    }

    public final Function0<Unit> getStartTrackingListener() {
        return this.p;
    }

    public final View getSliderParticleSystem() {
        return this.m;
    }

    public final float getProgress() {
        return this.n;
    }

    public final String getEmoji() {
        return this.l;
    }

    public final float getDegree() {
        return this.h;
    }

    public final float getAverageProgressValue() {
        return this.j;
    }
}
