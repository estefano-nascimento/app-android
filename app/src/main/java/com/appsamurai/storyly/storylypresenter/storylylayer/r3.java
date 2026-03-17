package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.appsamurai.storyly.config.STRConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class r3 extends b3 {
    public final STRConfig h;
    public final List<Integer> i;
    public final List<Integer> j;
    public List<Integer> k;
    public com.appsamurai.storyly.data.d1 l;
    public float m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f98o;
    public int p;
    public int q;
    public List<View> r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.data.i0 i0Var) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.i = CollectionsKt.listOf((Object[]) new Integer[]{1, 4, 6});
        this.j = CollectionsKt.listOf((Object[]) new Integer[]{3, 1, 5});
        this.k = CollectionsKt.listOf((Object[]) new Integer[]{48, 16, 80});
        this.s = LazyKt.lazy(new d(context));
        this.t = LazyKt.lazy(new e(context));
        this.u = LazyKt.lazy(new c(context));
        setImportantForAccessibility(1);
        com.appsamurai.storyly.util.ui.n.a(this, new com.appsamurai.storyly.util.ui.f());
    }

    private final View getRetroBackground() {
        return (View) this.u.getValue();
    }

    private final FrameLayout getTextContainer() {
        return (FrameLayout) this.s.getValue();
    }

    private final com.appsamurai.storyly.util.font.h getTextView() {
        return (com.appsamurai.storyly.util.font.h) this.t.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.data.q0 r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.appsamurai.storyly.data.p0 r1 = r5.j
            boolean r2 = r1 instanceof com.appsamurai.storyly.data.d1
            r3 = 0
            if (r2 == 0) goto Lf
            com.appsamurai.storyly.data.d1 r1 = (com.appsamurai.storyly.data.d1) r1
            goto L10
        Lf:
            r1 = r3
        L10:
            if (r1 != 0) goto L13
            return
        L13:
            r4.l = r1
            r4.setStorylyLayerItem$storyly_release(r5)
            com.appsamurai.storyly.util.font.h r1 = r4.getTextView()
            com.appsamurai.storyly.data.d1 r2 = r4.l
            if (r2 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r3
        L24:
            java.lang.String r2 = r2.a
            r1.setText(r2)
            float r5 = r5.h
            r4.setRotation(r5)
            com.appsamurai.storyly.data.d1 r5 = r4.l
            if (r5 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r3
        L36:
            com.appsamurai.storyly.util.font.g r5 = r5.k
            if (r5 == 0) goto L47
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r5 = r5.a
            java.lang.String r1 = "Inter"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r5 == 0) goto L64
        L47:
            com.appsamurai.storyly.config.STRConfig r5 = r4.h
            com.appsamurai.storyly.config.styling.story.a r5 = r5.getStory()
            android.graphics.Typeface r5 = r5.get_interactiveTypeface$storyly_release()
            if (r5 == 0) goto L64
            com.appsamurai.storyly.util.font.g r5 = new com.appsamurai.storyly.util.font.g
            com.appsamurai.storyly.config.STRConfig r0 = r4.h
            com.appsamurai.storyly.config.styling.story.a r0 = r0.getStory()
            android.graphics.Typeface r0 = r0.get_interactiveTypeface$storyly_release()
            r1 = 3
            r5.<init>(r3, r3, r0, r1)
            goto L6e
        L64:
            com.appsamurai.storyly.data.d1 r5 = r4.l
            if (r5 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r3
        L6c:
            com.appsamurai.storyly.util.font.g r5 = r5.k
        L6e:
            com.appsamurai.storyly.util.font.h r0 = r4.getTextView()
            if (r5 != 0) goto L7a
            com.appsamurai.storyly.util.font.g r5 = new com.appsamurai.storyly.util.font.g
            r1 = 7
            r5.<init>(r3, r3, r3, r1)
        L7a:
            com.appsamurai.storyly.storylypresenter.storylylayer.r3$b r1 = new com.appsamurai.storyly.storylypresenter.storylylayer.r3$b
            r1.<init>()
            r0.a(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.r3.a(com.appsamurai.storyly.data.q0):void");
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        List<View> animatableTextViews = getAnimatableTextViews();
        if (animatableTextViews != null) {
            for (View view : animatableTextViews) {
                com.appsamurai.storyly.data.d dVar = getStorylyLayerItem$storyly_release().n;
                if (Intrinsics.areEqual(dVar == null ? null : dVar.g, "counter")) {
                    com.appsamurai.storyly.util.ui.d dVar2 = view instanceof com.appsamurai.storyly.util.ui.d ? (com.appsamurai.storyly.util.ui.d) view : null;
                    if (dVar2 != null) {
                        dVar2.getTextView$storyly_release().clearAnimation();
                    }
                }
                view.clearAnimation();
            }
        }
        removeAllViews();
        setAnimatableTextViews(null);
    }

    private final void setRoundBackground(View view) {
        float f = this.m;
        int i = (int) (f / 3.0f);
        int i2 = (int) (f / 2.0f);
        float f2 = this.p / 2;
        com.appsamurai.storyly.data.d1 d1Var = this.l;
        if (d1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d1Var = null;
        }
        GradientDrawable gradientDrawableA = com.appsamurai.storyly.util.ui.b.a(this, d1Var.i.a, f2, null, 0, 12);
        view.setPadding(i2, i, i2, i);
        view.setBackground(gradientDrawableA);
    }

    private final void setSoftBackground(View view) {
        float f = this.m;
        int i = (int) (f / 3.0f);
        int i2 = (int) (f / 2.0f);
        float f2 = this.p / 3;
        com.appsamurai.storyly.data.d1 d1Var = this.l;
        if (d1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d1Var = null;
        }
        GradientDrawable gradientDrawableA = com.appsamurai.storyly.util.ui.b.a(this, d1Var.i.a, f2, null, 0, 12);
        view.setPadding(i2, i, i2, i);
        view.setBackground(gradientDrawableA);
    }

    private final void setSharpBackground(View view) {
        float f = this.m;
        int i = (int) (f / 3.0f);
        int i2 = (int) (f / 2.0f);
        view.setPadding(i2, i, i2, i);
        com.appsamurai.storyly.data.d1 d1Var = this.l;
        if (d1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d1Var = null;
        }
        view.setBackgroundColor(d1Var.i.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01dd  */
    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f r15) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.r3.a(com.appsamurai.storyly.storylypresenter.storylylayer.f):void");
    }

    public final void a(View view, boolean z) {
        com.appsamurai.storyly.data.d1 d1Var = this.l;
        com.appsamurai.storyly.data.d1 d1Var2 = null;
        if (d1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d1Var = null;
        }
        com.appsamurai.storyly.config.styling.b bVar = d1Var.g;
        int i = bVar == null ? -1 : a.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            setSharpBackground(view);
            return;
        }
        if (i == 2) {
            setSoftBackground(view);
            return;
        }
        if (i == 3) {
            setRoundBackground(view);
            return;
        }
        if (i == 4) {
            int i2 = (int) (this.m / 3.0f);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int i3 = this.q;
                layoutParams2.topMargin = i3;
                layoutParams2.leftMargin = i3;
                view.setLayoutParams(layoutParams2);
                view.setPadding(i2, i2, i2, i2);
                View retroBackground = getRetroBackground();
                com.appsamurai.storyly.data.d1 d1Var3 = this.l;
                if (d1Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    d1Var3 = null;
                }
                retroBackground.setBackgroundColor(d1Var3.e.a);
                com.appsamurai.storyly.data.d1 d1Var4 = this.l;
                if (d1Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    d1Var2 = d1Var4;
                }
                view.setBackgroundColor(d1Var2.i.a);
                if (z && getRetroBackground().getParent() == null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(this.f98o, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.n, Integer.MIN_VALUE));
                    FrameLayout textContainer = getTextContainer();
                    View retroBackground2 = getRetroBackground();
                    int measuredWidth = getTextView().getMeasuredWidth();
                    int measuredHeight = getTextView().getMeasuredHeight();
                    Class cls = Integer.TYPE;
                    ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
                    Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
                    ((FrameLayout.LayoutParams) layoutParams3).gravity = 51;
                    Unit unit = Unit.INSTANCE;
                    textContainer.addView(retroBackground2, layoutParams3);
                    view.bringToFront();
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a() {
        com.appsamurai.storyly.data.d dVar = getStorylyLayerItem$storyly_release().n;
        com.appsamurai.storyly.data.b bVar = dVar == null ? null : dVar.e;
        if (bVar == null) {
            bVar = com.appsamurai.storyly.data.b.Box;
        }
        if (bVar == com.appsamurai.storyly.data.b.Box) {
            com.appsamurai.storyly.data.d dVar2 = getStorylyLayerItem$storyly_release().n;
            if (!Intrinsics.areEqual(dVar2 == null ? null : dVar2.g, "counter")) {
                a(this, (Long) null);
                return;
            }
        }
        getTextView().setVisibility(4);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.r3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws NoSuchMethodException {
                r3.a(this.f$0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, com.appsamurai.storyly.storylypresenter.storylylayer.b3, com.appsamurai.storyly.storylypresenter.storylylayer.r3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(final com.appsamurai.storyly.storylypresenter.storylylayer.r3 r23) throws java.lang.NoSuchMethodException {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.r3.a(com.appsamurai.storyly.storylypresenter.storylylayer.r3):void");
    }

    public static final void a(r3 r3Var, long j) {
        Intrinsics.checkNotNullParameter(r3Var, "");
        List<View> animatableTextViews = r3Var.getAnimatableTextViews();
        if (animatableTextViews != null) {
            int i = 0;
            for (Object obj : animatableTextViews) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                com.appsamurai.storyly.data.d dVar = r3Var.getStorylyLayerItem$storyly_release().n;
                if (Intrinsics.areEqual(dVar == null ? null : dVar.g, "counter")) {
                    com.appsamurai.storyly.util.ui.d dVar2 = view instanceof com.appsamurai.storyly.util.ui.d ? (com.appsamurai.storyly.util.ui.d) view : null;
                    if (dVar2 != null) {
                        com.appsamurai.storyly.data.d dVar3 = r3Var.getStorylyLayerItem$storyly_release().n;
                        com.appsamurai.storyly.data.c cVar = dVar3 != null ? dVar3.f : null;
                        long j2 = dVar2.b ? 1500L : 600L;
                        dVar2.getTextView$storyly_release().measure(0, 0);
                        int lineHeight = dVar2.getTextView$storyly_release().getLineHeight() * dVar2.getTextView$storyly_release().getLineCount();
                        dVar2.addView(dVar2.getTextView$storyly_release(), new FrameLayout.LayoutParams(-2, lineHeight));
                        com.appsamurai.storyly.data.c cVar2 = com.appsamurai.storyly.data.c.Ascending;
                        float lineHeight2 = cVar == cVar2 ? dVar2.getTextView$storyly_release().getLineHeight() : -lineHeight;
                        float lineHeight3 = cVar == cVar2 ? dVar2.getTextView$storyly_release().getLineHeight() - lineHeight : 0.0f;
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(CollectionsKt.listOf((Object[]) new ObjectAnimator[]{dVar2.a(dVar2.getTextView$storyly_release(), "translationY", CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(lineHeight2), Float.valueOf(lineHeight3)}), j2, new DecelerateInterpolator()), dVar2.a(dVar2.getTextView$storyly_release(), "alpha", CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(dVar2.getTextView$storyly_release().getAlpha())}), j2 / 2, new DecelerateInterpolator())}));
                        animatorSet.start();
                    }
                } else {
                    r3Var.a(view, Long.valueOf(((long) i) * j));
                }
                i++;
            }
        }
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.appsamurai.storyly.config.styling.b.values().length];
            com.appsamurai.storyly.config.styling.b bVar = com.appsamurai.storyly.config.styling.b.SHARP;
            iArr[0] = 1;
            com.appsamurai.storyly.config.styling.b bVar2 = com.appsamurai.storyly.config.styling.b.SOFT;
            iArr[1] = 2;
            com.appsamurai.storyly.config.styling.b bVar3 = com.appsamurai.storyly.config.styling.b.ROUND;
            iArr[2] = 3;
            com.appsamurai.storyly.config.styling.b bVar4 = com.appsamurai.storyly.config.styling.b.RETRO;
            iArr[3] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            r3.this.getOnLayerLoad$storyly_release().invoke();
            return Unit.INSTANCE;
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            View view = new View(this.a);
            view.setClickable(false);
            return view;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setClickable(false);
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<com.appsamurai.storyly.util.font.h> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.font.h invoke() {
            com.appsamurai.storyly.util.font.h hVar = new com.appsamurai.storyly.util.font.h(this.a, null);
            hVar.setTextIsSelectable(false);
            com.appsamurai.storyly.util.e.a(hVar);
            Intrinsics.checkNotNullParameter(hVar, "");
            hVar.setHyphenationFrequency(0);
            hVar.setClickable(false);
            hVar.setBackgroundColor(0);
            hVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            hVar.setPadding(0, 0, 0, 0);
            return hVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final void setAnimatableTextViews(List<View> list) {
        this.r = list;
    }

    public final List<View> getAnimatableTextViews() {
        return this.r;
    }
}
