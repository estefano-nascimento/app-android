package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ExpandableListView;
import com.facetec.sdk.b;
import com.google.common.base.Ascii;
import com.google.logging.type.LogSeverity;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
class dc extends View {
    private static final int t = (int) ay.d(10);
    protected Paint a;
    RectF b;
    private boolean c;
    protected Paint d;
    protected RectF e;
    protected final float f;
    protected RectF g;
    protected RectF h;
    AnimatorSet i;
    protected final float j;
    private Paint k;
    private d l;
    AnimatorSet m;
    AnimatorSet n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AnimatorSet f165o;
    private final Handler p;
    private boolean q;
    private Animator s;

    final boolean h() {
        return this.c;
    }

    public void setOvalHasExpanded(boolean z) {
        this.c = z;
    }

    public dc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = null;
        this.q = false;
        this.p = new Handler();
        this.j = ay.d(dm.C()) * dm.b();
        this.f = ay.d(dm.A()) * dm.b();
        post(new Runnable() { // from class: com.facetec.sdk.dc$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        d(false);
        d();
        float fWidth = this.b.width() / this.e.width();
        float fHeight = this.b.height() / this.e.height();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_X, 1.0f, fWidth);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_Y, 1.0f, fHeight);
        AnimatorSet animatorSet = new AnimatorSet();
        this.i = animatorSet;
        animatorSet.setInterpolator(new OvershootInterpolator(0.8f));
        this.i.setDuration(1600L);
        this.i.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f165o = animatorSet2;
        animatorSet2.setDuration(0L);
        this.f165o.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_X, 1.0f, fWidth);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_Y, 1.0f, fHeight);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.m = animatorSet3;
        animatorSet3.setInterpolator(new OvershootInterpolator(1.5f));
        this.m.setDuration(1200L);
        this.m.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_X, fWidth, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_Y, fHeight, 1.0f);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.n = animatorSet4;
        animatorSet4.setDuration(700L);
        this.n.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
    }

    public final void a() {
        d dVar = this.l;
        if (dVar != null) {
            dVar.c();
        }
    }

    public final void c() {
        b();
        invalidate();
    }

    public void setTransparentBackground() {
        if (this.k == null) {
            d();
            b();
        }
        this.k.setColor(0);
        invalidate();
    }

    public void setOvalStrokeWidth(int i) {
        if (this.a == null) {
            d();
            b();
        }
        this.a.setStrokeWidth(i);
        invalidate();
    }

    public final RectF j() {
        d(false);
        return this.e;
    }

    public final int g() {
        return (int) this.e.bottom;
    }

    public final void f() {
        setOvalHasExpanded(false);
        a(this.n);
    }

    final void a(final AnimatorSet animatorSet) {
        this.s = animatorSet;
        this.p.post(new Runnable() { // from class: com.facetec.sdk.dc$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(animatorSet);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(AnimatorSet animatorSet) {
        if (animatorSet != null) {
            animatorSet.start();
        } else {
            t.c(getContext(), c.NON_FATAL_ERROR, "animatorSet is null unexpectedly.", (Throwable) null);
        }
    }

    public final void a(final Runnable runnable, boolean z) {
        float f;
        float f2;
        c();
        FaceTecExitAnimationStyle faceTecExitAnimationStyle = z ? FaceTecSDK.a.s : FaceTecSDK.a.r;
        int i = AnonymousClass1.d[faceTecExitAnimationStyle.ordinal()];
        int i2 = LogSeverity.EMERGENCY_VALUE;
        if (i == 2) {
            f = 1.0f;
            f2 = 1.0f;
        } else {
            if (i != 3) {
                if (i == 4) {
                    this.a.setColor(dm.m(getContext()));
                    i2 = 1000;
                }
                f = 1.0f;
                f2 = 1.0f;
            }
            f = 2.1f;
            f2 = 1.8f;
        }
        if (faceTecExitAnimationStyle != FaceTecExitAnimationStyle.NONE) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_X, getScaleX(), f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<dc, Float>) View.SCALE_Y, getScaleY(), f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(i2);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new b() { // from class: com.facetec.sdk.dc$$ExternalSyntheticLambda1
                @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
                public final /* synthetic */ void onAnimationCancel(Animator animator) {
                    b.CC.$default$onAnimationCancel(this, animator);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.f$0.c(runnable, animator);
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
            animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.facetec.sdk.dc.2
                private static final byte[] $$a = null;
                private static final int $$b = 0;
                private static int[] d;

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                private static java.lang.String $$c(byte r5, short r6, short r7) {
                    /*
                        int r7 = r7 * 2
                        int r7 = 3 - r7
                        byte[] r0 = com.facetec.sdk.dc.AnonymousClass2.$$a
                        int r6 = r6 * 4
                        int r5 = r5 * 3
                        int r5 = 73 - r5
                        int r1 = r6 + 1
                        byte[] r1 = new byte[r1]
                        r2 = 0
                        if (r0 != 0) goto L16
                        r3 = r6
                        r4 = r2
                        goto L28
                    L16:
                        r3 = r2
                    L17:
                        byte r4 = (byte) r5
                        r1[r3] = r4
                        int r4 = r3 + 1
                        if (r3 != r6) goto L24
                        java.lang.String r5 = new java.lang.String
                        r5.<init>(r1, r2)
                        return r5
                    L24:
                        int r7 = r7 + 1
                        r3 = r0[r7]
                    L28:
                        int r3 = -r3
                        int r5 = r5 + r3
                        r3 = r4
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dc.AnonymousClass2.$$c(byte, short, short):java.lang.String");
                }

                static {
                    init$0();
                    d = new int[]{-1798185642, 504584127, 1264994679, 2079417522, 827347808, 1430701762, 485655922, -65022309, 1421657012, -2129469917, -1706508900, -1640911996, -831048902, 111586445, -913460198, -536086576, -971773126, 1453025018};
                }

                static void init$0() {
                    $$a = new byte[]{102, Ascii.EM, -112, 77};
                    $$b = 141;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                private static void b(int[] iArr, int i3, Object[] objArr) throws Throwable {
                    int i4;
                    hl hlVar = new hl();
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length * 2];
                    int[] iArr2 = d;
                    int i5 = -915298838;
                    int i6 = 16;
                    int i7 = 0;
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int[] iArr3 = new int[length];
                        int i8 = 0;
                        while (i8 < length) {
                            try {
                                Object[] objArr2 = {Integer.valueOf(iArr2[i8])};
                                Object objD = al.d(-915298838);
                                if (objD == null) {
                                    objD = al.c((char) ((ViewConfiguration.getJumpTapTimeout() >> i6) + 28976), Color.red(0) + 1693, 24 - View.resolveSizeAndState(0, 0, 0), 1855905554, false, "H", new Class[]{Integer.TYPE});
                                }
                                iArr3[i8] = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                                i8++;
                                i6 = 16;
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause == null) {
                                    throw th;
                                }
                                throw cause;
                            }
                        }
                        iArr2 = iArr3;
                    }
                    int length2 = iArr2.length;
                    int[] iArr4 = new int[length2];
                    int[] iArr5 = d;
                    float f3 = 0.0f;
                    if (iArr5 != null) {
                        int length3 = iArr5.length;
                        int[] iArr6 = new int[length3];
                        int i9 = 0;
                        while (i9 < length3) {
                            Object[] objArr3 = new Object[1];
                            objArr3[i7] = Integer.valueOf(iArr5[i9]);
                            Object objD2 = al.d(i5);
                            if (objD2 == null) {
                                objD2 = al.c((char) (28976 - (AudioTrack.getMinVolume() > f3 ? 1 : (AudioTrack.getMinVolume() == f3 ? 0 : -1))), 1692 - TextUtils.indexOf((CharSequence) "", '0'), (ViewConfiguration.getPressedStateDuration() >> 16) + 24, 1855905554, false, "H", new Class[]{Integer.TYPE});
                            }
                            iArr6[i9] = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                            i9++;
                            i5 = -915298838;
                            i7 = 0;
                            f3 = 0.0f;
                        }
                        i4 = i7;
                        iArr5 = iArr6;
                    } else {
                        i4 = 0;
                    }
                    System.arraycopy(iArr5, i4, iArr4, i4, length2);
                    hlVar.d = i4;
                    while (hlVar.d < iArr.length) {
                        int i10 = 16;
                        cArr[i4] = (char) (iArr[hlVar.d] >> 16);
                        cArr[1] = (char) iArr[hlVar.d];
                        cArr[2] = (char) (iArr[hlVar.d + 1] >> 16);
                        int i11 = 3;
                        cArr[3] = (char) iArr[hlVar.d + 1];
                        hlVar.c = (cArr[0] << 16) + cArr[1];
                        hlVar.e = (cArr[2] << 16) + cArr[3];
                        hl.d(iArr4);
                        int i12 = 0;
                        while (i12 < i10) {
                            hlVar.c ^= iArr4[i12];
                            int iC = hl.c(hlVar.c);
                            Object[] objArr4 = new Object[4];
                            objArr4[i11] = hlVar;
                            objArr4[2] = hlVar;
                            objArr4[1] = Integer.valueOf(iC);
                            objArr4[0] = hlVar;
                            Object objD3 = al.d(-1807501612);
                            if (objD3 == null) {
                                char c = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                                long packedPositionForGroup = ExpandableListView.getPackedPositionForGroup(0);
                                int trimmedLength = TextUtils.getTrimmedLength("");
                                byte b = (byte) ($$b & i11);
                                byte b2 = (byte) (b - 1);
                                objD3 = al.c(c, (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)) + 407, 24 - trimmedLength, 866962476, false, $$c(b, b2, b2), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                            }
                            int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
                            hlVar.c = hlVar.e;
                            hlVar.e = iIntValue;
                            i12++;
                            i10 = 16;
                            i11 = 3;
                        }
                        int i13 = hlVar.c;
                        hlVar.c = hlVar.e;
                        hlVar.e = i13;
                        hlVar.e ^= iArr4[16];
                        hlVar.c ^= iArr4[17];
                        int i14 = hlVar.c;
                        int i15 = hlVar.e;
                        cArr[0] = (char) (hlVar.c >>> 16);
                        cArr[1] = (char) hlVar.c;
                        cArr[2] = (char) (hlVar.e >>> 16);
                        cArr[3] = (char) hlVar.e;
                        hl.d(iArr4);
                        cArr2[hlVar.d * 2] = cArr[0];
                        cArr2[(hlVar.d * 2) + 1] = cArr[1];
                        cArr2[(hlVar.d * 2) + 2] = cArr[2];
                        cArr2[(hlVar.d * 2) + 3] = cArr[3];
                        Object[] objArr5 = {hlVar, hlVar};
                        Object objD4 = al.d(-260749244);
                        if (objD4 == null) {
                            byte b3 = (byte) 0;
                            objD4 = al.c((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 18696), Color.rgb(0, 0, 0) + 16779003, 24 - TextUtils.getCapsMode("", 0, 0), 1469723324, false, $$c(b3, b3, b3), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD4).invoke(null, objArr5);
                        i4 = 0;
                    }
                    objArr[0] = new String(cArr2, 0, i3);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) throws Throwable {
                    try {
                        Object[] objArr = new Object[1];
                        b(new int[]{1691935678, -1079155475, 618003789, 1208238636, -1134543486, 2005871626, 1414553313, -963019655}, (ViewConfiguration.getPressedStateDuration() >> 16) + 16, objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        b(new int[]{-1710113176, -1496969575, 53736788, -1541893482, -2096358375, -410514560, -1887439610, 710048152, -1531870476, -2075820928}, (-16777199) - Color.rgb(0, 0, 0), new Object[1]);
                        cq.K("brsts", ((Long) cls.getMethod((String) r1[0], null).invoke(null, null)).longValue());
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) throws Throwable {
                    try {
                        Object[] objArr = new Object[1];
                        b(new int[]{1691935678, -1079155475, 618003789, 1208238636, -1134543486, 2005871626, 1414553313, -963019655}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 16, objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        b(new int[]{-1710113176, -1496969575, 53736788, -1541893482, -2096358375, -410514560, -1887439610, 710048152, -1531870476, -2075820928}, 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), new Object[1]);
                        cq.K("brets", ((Long) cls.getMethod((String) r1[0], null).invoke(null, null)).longValue());
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
            });
            a(animatorSet);
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.dc$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[FaceTecExitAnimationStyle.values().length];
            d = iArr;
            try {
                iArr[FaceTecExitAnimationStyle.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[FaceTecExitAnimationStyle.RIPPLE_IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[FaceTecExitAnimationStyle.RIPPLE_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[FaceTecExitAnimationStyle.CIRCLE_FADE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable, Animator animator) {
        setVisibility(4);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e != null) {
            canvas.drawRect(-400.0f, -400.0f, getWidth() + LogSeverity.EMERGENCY_VALUE, getHeight() + LogSeverity.EMERGENCY_VALUE, this.k);
            canvas.drawOval(this.e, this.d);
            canvas.drawOval(this.h, this.a);
        }
        d dVar = this.l;
        if (dVar == null || dVar.c == null) {
            return;
        }
        float f = -(dVar.e - dVar.g);
        canvas.drawArc(dVar.a, dVar.e, f, false, dVar.d);
        canvas.drawArc(dVar.a, (dVar.e + 180.0f) % 360.0f, f, false, dVar.b);
    }

    private void d() {
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.d.setAlpha(0);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        setLayerType(2, null);
        Paint paint2 = new Paint(1);
        this.a = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.j);
        String[] strArr = {"Nokia 2.2", "Nokia_2_2", "G5", "G5_Plus", "LM-X320", "LM-X420", "LM-X520", "LM-X525", "JAT-L29", "Infinix X650B", "moto e(6) plus", "Multilaser_G_Max"};
        for (int i = 0; i < 12; i++) {
            if (Build.MODEL.equals(strArr[i])) {
                this.a.setAntiAlias(false);
            }
        }
        Paint paint3 = new Paint(1);
        this.k = paint3;
        paint3.setStyle(Paint.Style.FILL);
        b();
    }

    final void d(boolean z) {
        synchronized (this) {
            if (!this.q || z) {
                this.q = true;
                int width = getWidth();
                int height = dm.b() < 1.0f ? dp.d().heightPixels : getHeight();
                float f = width;
                float f2 = 0.65f * f;
                float f3 = (f - f2) / 2.0f;
                float height2 = (getHeight() - (f2 * 1.48f)) / 2.0f;
                RectF rectF = new RectF();
                this.e = rectF;
                rectF.set(f3, height2, f - f3, getHeight() - height2);
                RectF rectF2 = new RectF();
                this.h = rectF2;
                rectF2.set(this.e.left + (this.j / 2.0f), this.e.top + (this.j / 2.0f), this.e.right - (this.j / 2.0f), this.e.bottom - (this.j / 2.0f));
                RectF rectF3 = new RectF();
                this.g = rectF3;
                rectF3.set(this.e.left + this.j, this.e.top + this.j, this.e.right - this.j, this.e.bottom - this.j);
                float f4 = 0.98f * f;
                float f5 = (f - f4) / 2.0f;
                float f6 = f4 * 1.7f;
                float f7 = height - (t << 1);
                if (f7 <= f6) {
                    f6 = f7;
                }
                float height3 = (getHeight() - f6) / 2.0f;
                RectF rectF4 = new RectF();
                this.b = rectF4;
                rectF4.set(f5, height3, f - f5, getHeight() - height3);
                this.l = new d(getContext());
            }
        }
    }

    private void b() {
        if (this.k != null) {
            Context context = getContext();
            this.a.setColor(dm.n(context));
            this.k.setColor(dm.m(context));
        }
    }

    final class d {
        final Paint b;
        final Paint d;
        private final int h;
        private final int i;
        private final TimeInterpolator j;
        AnimatorSet c = null;
        RectF a = null;
        float e = 0.0f;
        float g = 0.0f;
        private final ValueAnimator.AnimatorUpdateListener f = new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.dc$d$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.a(valueAnimator);
            }
        };

        public final void setEndStrokePosition(float f) {
            this.g = f;
        }

        public final void setStartStrokePosition(float f) {
            this.e = f;
        }

        d(Context context) {
            int iE = dp.e(context, FaceTecSDK.a.k.progressColor1);
            int iE2 = dp.e(context, FaceTecSDK.a.k.progressColor2);
            this.b = b(iE);
            this.d = b(iE2);
            this.h = dm.d(context, FaceTecSDK.a.k.progressColor1);
            this.i = dm.d(context, FaceTecSDK.a.k.progressColor2);
            this.j = new AccelerateDecelerateInterpolator();
        }

        private ObjectAnimator c(Paint paint, int i) {
            paint.setAlpha(Math.max(0, i - 50));
            double d = i;
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(paint, "alpha", (int) (0.8d * d), (int) (d * 0.24d));
            objectAnimatorOfInt.setDuration(500L);
            objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfInt.setStartDelay(dc.this.h() ? 600L : 400L);
            return objectAnimatorOfInt;
        }

        private Paint b(int i) {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(dc.this.f);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setColor(i);
            return paint;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(ValueAnimator valueAnimator) {
            dc.this.invalidate();
        }

        final void c() {
            AnimatorSet animatorSet = this.c;
            if (animatorSet == null || !animatorSet.isStarted()) {
                if (this.a == null) {
                    float fD = FaceTecSDK.a.k.progressRadialOffset == 0 ? dc.this.f + dc.this.j : ay.d((int) (FaceTecSDK.a.k.progressRadialOffset * dm.b()));
                    this.a = new RectF(dc.this.h.left + fD, dc.this.h.top + fD, dc.this.h.right - fD, dc.this.h.bottom - fD);
                }
                ObjectAnimator objectAnimatorC = c(this.b, this.h);
                ObjectAnimator objectAnimatorC2 = c(this.d, this.i);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "startStrokePosition", 0.0f, 360.0f);
                boolean zH = dc.this.h();
                objectAnimatorOfFloat.addUpdateListener(this.f);
                objectAnimatorOfFloat.setInterpolator(this.j);
                objectAnimatorOfFloat.setDuration(zH ? 1000L : 800L);
                this.g = 0.0f;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "endStrokePosition", 0.0f, 360.0f);
                objectAnimatorOfFloat2.setDuration(zH ? 1000L : 800L);
                objectAnimatorOfFloat2.addUpdateListener(this.f);
                objectAnimatorOfFloat2.setInterpolator(this.j);
                objectAnimatorOfFloat2.setStartDelay(zH ? 200L : 100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.c = animatorSet2;
                animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorC, objectAnimatorC2);
                this.c.start();
            }
        }
    }
}
