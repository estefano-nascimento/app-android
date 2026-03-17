package com.appsamurai.storyly.util.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.util.ui.m;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends AppCompatImageView {
    public static final /* synthetic */ KProperty<Object>[] I = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(m.class, "borderColor", "getBorderColor$storyly_release()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(m.class, "avatarBackgroundColor", "getAvatarBackgroundColor$storyly_release()I", 0))};
    public int A;
    public int B;
    public final ReadWriteProperty C;
    public float D;
    public final ValueAnimator E;
    public boolean F;
    public StoryGroupAnimation G;
    public boolean H;
    public boolean a;
    public Integer b;
    public Integer c;
    public Integer d;
    public final RectF e;
    public final RectF f;
    public final RectF g;
    public final RectF h;
    public final Matrix i;
    public final Paint j;
    public final Paint k;
    public final Paint l;
    public final Paint m;
    public a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f107o;
    public float p;
    public Bitmap q;
    public BitmapShader r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f108x;
    public float y;
    public final ReadWriteProperty z;

    public final class b extends ViewOutlineProvider {
        public final /* synthetic */ m a;

        public b(m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "");
            this.a = mVar;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(outline, "");
            Rect rect = new Rect();
            this.a.g.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public static final class c implements Animator.AnimatorListener {
        public c() {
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

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            m mVar = m.this;
            if (mVar.F) {
                mVar.D = 0.0f;
                mVar.F = false;
            }
        }
    }

    public static final class d extends ObservableProperty<List<? extends Integer>> {
        public final /* synthetic */ m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, m mVar) {
            super(obj);
            this.a = mVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends Integer> list, List<? extends Integer> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            m mVar = this.a;
            Integer num = mVar.get_borderDistance();
            mVar.A = num == null ? this.a.getResources().getDimensionPixelSize(R.dimen.st_story_group_icon_distance_to_border) : num.intValue();
            m mVar2 = this.a;
            Integer num2 = mVar2.get_borderThickness();
            mVar2.B = num2 == null ? this.a.getResources().getDimensionPixelSize(R.dimen.st_story_group_icon_border_thickness) : num2.intValue();
            this.a.b();
        }
    }

    public static final class e extends ObservableProperty<Integer> {
        public final /* synthetic */ m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, m mVar) {
            super(obj);
            this.a = mVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.a = z;
        this.e = new RectF();
        this.f = new RectF();
        this.g = new RectF();
        this.h = new RectF();
        this.i = new Matrix();
        this.j = new Paint();
        this.k = new Paint();
        this.l = new Paint();
        this.m = new Paint();
        this.f107o = new Paint();
        this.f108x = 360.0f;
        this.y = 1.0f;
        Delegates delegates = Delegates.INSTANCE;
        this.z = new d(CollectionsKt.listOf((Object[]) new Integer[]{0, 0}), this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.C = new e(0, this);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "");
        valueAnimatorOfFloat.addListener(new c());
        Unit unit = Unit.INSTANCE;
        this.E = valueAnimatorOfFloat;
        this.G = StoryGroupAnimation.BorderRotation;
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        setOutlineProvider(new b(this));
        b();
    }

    public final void b() {
        RectF rectF;
        float fWidth;
        float fHeight;
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        Bitmap bitmap = this.q;
        if (bitmap == null) {
            setImageResource(android.R.color.transparent);
            return;
        }
        this.t = bitmap.getHeight();
        this.s = bitmap.getWidth();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.r = new BitmapShader(bitmap, tileMode, tileMode);
        this.j.setAntiAlias(true);
        this.j.setShader(this.r);
        float f = this.B;
        RectF rectF2 = this.g;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        if (this.a) {
            int i = this.B;
            float paddingLeft = getPaddingLeft() + (this.B / 2);
            float paddingTop = getPaddingTop() + (this.B / 2);
            rectF = new RectF(paddingLeft, paddingTop, (width - i) + paddingLeft, (height - i) + paddingTop);
        } else {
            int iMin = Math.min(width, height);
            float paddingLeft2 = getPaddingLeft() + ((width - iMin) / 2.0f);
            float paddingTop2 = getPaddingTop() + ((height - iMin) / 2.0f);
            float f2 = iMin;
            rectF = new RectF(paddingLeft2, paddingTop2, paddingLeft2 + f2, f2 + paddingTop2);
        }
        rectF2.set(rectF);
        this.w = Math.min((this.g.height() - f) / 2.0f, (this.g.width() - f) / 2.0f);
        SweepGradient sweepGradient = new SweepGradient(getWidth() / 2.0f, getHeight() / 2.0f, CollectionsKt.toIntArray(getBorderColor$storyly_release()), (float[]) null);
        Paint paint = this.l;
        paint.setShader(sweepGradient);
        paint.setStrokeWidth(f);
        paint.setAntiAlias(true);
        paint.setStrokeCap(this.a ? Paint.Cap.SQUARE : Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = this.m;
        paint2.setShader(sweepGradient);
        paint2.setStrokeWidth(f);
        paint2.setAntiAlias(true);
        paint2.setStrokeCap(this.a ? Paint.Cap.SQUARE : Paint.Cap.ROUND);
        paint2.setStyle(Paint.Style.STROKE);
        this.e.set(this.g);
        if (this.a) {
            this.e.inset(getAvatarInset() * 0.75f, getAvatarInset() * 0.75f);
        } else {
            this.e.inset(getAvatarInset(), getAvatarInset());
        }
        this.p = ((this.g.width() - (f * 2.0f)) - this.e.width()) / 2.0f;
        this.f.set(this.g);
        RectF rectF3 = this.f;
        float f3 = (this.p / 2.0f) + f;
        rectF3.inset(f3, f3);
        this.v = Math.min((float) Math.floor(this.f.height() / 2.0f), (float) Math.floor(this.f.width() / 2.0f));
        this.u = Math.min(this.e.height() / 2.0f, this.e.width() / 2.0f);
        Paint paint3 = this.k;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setColor(0);
        paint3.setStrokeWidth(this.p);
        Paint paint4 = this.f107o;
        paint4.setStyle(Paint.Style.FILL);
        paint4.setAntiAlias(true);
        paint4.setColor(getAvatarBackgroundColor$storyly_release());
        RectF rectF4 = this.h;
        rectF4.set(this.g);
        float f4 = f / 2.0f;
        rectF4.inset(f4, f4);
        this.i.set(null);
        float fWidth2 = 0.0f;
        if (this.s * this.e.height() > this.e.width() * this.t) {
            fWidth = this.e.height() / this.t;
            fHeight = 0.0f;
            fWidth2 = (this.e.width() - (this.s * fWidth)) / 2.0f;
        } else {
            fWidth = this.e.width() / this.s;
            fHeight = (this.e.height() - (this.t * fWidth)) / 2.0f;
        }
        this.i.setScale(fWidth, fWidth);
        Matrix matrix = this.i;
        RectF rectF5 = this.e;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF5.left, ((int) (fHeight + 0.5f)) + rectF5.top);
        BitmapShader bitmapShader = this.r;
        Intrinsics.checkNotNull(bitmapShader);
        bitmapShader.setLocalMatrix(this.i);
        invalidate();
    }

    public final int getAvatarBackgroundColor$storyly_release() {
        return ((Number) this.C.getValue(this, I[1])).intValue();
    }

    public final List<Integer> getBorderColor$storyly_release() {
        return (List) this.z.getValue(this, I[0]);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "");
        return Math.pow(((double) motionEvent.getX()) - ((double) this.g.centerX()), 2.0d) + Math.pow(((double) motionEvent.getY()) - ((double) this.g.centerY()), 2.0d) <= Math.pow((double) this.w, 2.0d) && super.onTouchEvent(motionEvent);
    }

    public final void setAvatarBackgroundColor$storyly_release(int i) {
        this.C.setValue(this, I[1], Integer.valueOf(i));
    }

    public final void setBorderColor$storyly_release(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.z.setValue(this, I[0], list);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public final void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public final void setImageResource(int i) {
        super.setImageResource(i);
        a();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public final void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a();
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        b();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        b();
    }

    public final void setTheme(StoryGroupAnimation storyGroupAnimation) {
        if (storyGroupAnimation == StoryGroupAnimation.BorderRotation) {
            this.n = new a(this);
        }
        this.G = storyGroupAnimation;
    }

    public final void a() {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            bitmap = null;
        } else if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            try {
                Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                bitmap = bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
                bitmap = null;
            }
        }
        this.q = bitmap;
        b();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "");
        if (this.q == null) {
            return;
        }
        Integer num = this.d;
        int iA = num == null ? o.a((Number) 40) : num.intValue();
        if (this.a) {
            float f = iA;
            float fMax = Math.max(f - getAvatarInset(), 0.0f);
            float fMax2 = Math.max(f - (this.B + (this.p / 2.0f)), 0.0f);
            if (getAvatarBackgroundColor$storyly_release() != 0) {
                canvas.drawRoundRect(this.e, fMax, fMax, this.f107o);
            }
            canvas.drawRoundRect(this.e, fMax, fMax, this.j);
            if (this.p > 0.0f) {
                canvas.drawRoundRect(this.f, fMax2, fMax2, this.k);
            }
        } else {
            if (getAvatarBackgroundColor$storyly_release() != 0) {
                canvas.drawCircle(this.e.centerX(), this.e.centerY(), this.u, this.f107o);
            }
            canvas.drawCircle(this.e.centerX(), this.e.centerY(), this.u, this.j);
            if (this.p > 0.0f) {
                canvas.drawCircle(this.f.centerX(), this.f.centerY(), this.v, this.k);
            }
        }
        if (!this.H || this.a) {
            if (!this.a) {
                canvas.drawCircle(this.g.centerX(), this.g.centerY(), this.w, this.l);
                return;
            } else {
                float fMax3 = Math.max(iA - (this.B / 2), 0);
                canvas.drawRoundRect(this.g, fMax3, fMax3, this.l);
                return;
            }
        }
        a aVar = this.n;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            aVar = null;
        }
        Intrinsics.checkNotNullParameter(canvas, "");
        m mVar = aVar.b;
        float f2 = (mVar.D + 270.0f) % 360.0f;
        if (mVar.getCurrentAnimationArchesArea() != 0.0f) {
            a(aVar.b, f2, canvas);
        }
        float currentAnimationArchesArea = aVar.b.getCurrentAnimationArchesArea();
        m mVar2 = aVar.b;
        canvas.drawArc(mVar2.h, f2 + currentAnimationArchesArea, 360.0f - mVar2.getCurrentAnimationArchesArea(), false, aVar.b.l);
    }

    public final void c() {
        a aVar = this.n;
        if (aVar != null) {
            this.H = true;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                aVar = null;
            }
            m mVar = aVar.b;
            mVar.f108x = 360.0f;
            if (mVar.a) {
                return;
            }
            aVar.b().start();
        }
    }

    public static final void a(m mVar, float f, Canvas canvas) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            canvas.drawArc(mVar.h, f + ((mVar.getSpaceBetweenArches() + 3.0f) * i * mVar.y), 3.0f, false, mVar.l);
            if (i2 > 20) {
                return;
            } else {
                i = i2;
            }
        }
    }

    public final class a {
        public final ValueAnimator a;
        public final /* synthetic */ m b;

        public a(final m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "");
            this.b = mVar;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.util.ui.m$a$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    m.a.a(mVar, this, valueAnimator);
                }
            });
            Unit unit = Unit.INSTANCE;
            this.a = valueAnimatorOfFloat;
        }

        public static final void a(m mVar, a aVar, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(mVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            if (!mVar.H) {
                aVar.a();
                return;
            }
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            }
            mVar.D = ((Float) animatedValue).floatValue();
            float f = mVar.f108x;
            if (f >= 0.0f) {
                mVar.f108x = f - 1.0f;
            } else {
                mVar.setAnimating(false);
            }
            mVar.invalidate();
        }

        public final AnimatorSet b() {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(this.b.E, this.a);
            return animatorSet;
        }

        public final void a() {
            this.a.removeAllUpdateListeners();
            this.a.removeAllListeners();
            this.b.E.removeAllListeners();
            b().cancel();
            this.b.invalidate();
        }
    }

    public final void set_borderThickness(Integer num) {
        this.c = num;
    }

    public final void set_borderRadius(Integer num) {
        this.d = num;
    }

    public final void set_borderDistance(Integer num) {
        this.b = num;
    }

    public final void setRect$storyly_release(boolean z) {
        this.a = z;
    }

    public final void setAnimating(boolean z) {
        this.H = z;
    }

    public final Integer get_borderThickness() {
        return this.c;
    }

    public final Integer get_borderRadius() {
        return this.d;
    }

    public final Integer get_borderDistance() {
        return this.b;
    }

    public final StoryGroupAnimation getTheme() {
        return this.G;
    }

    private final float getSpaceBetweenArches() {
        return (this.f108x / 20.0f) - 3.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCurrentAnimationArchesArea() {
        return this.y * this.f108x;
    }

    private final float getAvatarInset() {
        return this.A + this.B;
    }
}
