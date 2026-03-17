package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class f3 extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public AnimatorSet A;
    public AnimatorSet B;
    public boolean C;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> D;
    public Function0<Unit> E;
    public Function0<Unit> F;
    public Function0<Unit> G;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> H;
    public final STRConfig h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f86o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public com.appsamurai.storyly.data.x0 t;
    public com.appsamurai.storyly.data.m0 u;
    public final double v;
    public final double w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f87x;
    public Point y;
    public com.appsamurai.storyly.data.g1 z;

    public static final class i implements Animator.AnimatorListener {
        public i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(f3.this.getPoint(), "scaleY", f3.this.getPoint().getScaleY(), 1.0f), ObjectAnimator.ofFloat(f3.this.getPoint(), "scaleX", f3.this.getPoint().getScaleX(), 1.0f));
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration((long) (((double) ((f3.this.getPoint().getScaleX() - 1.0f) * 1000.0f)) / 0.5d));
            animatorSet.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.i = LazyKt.lazy(new h(context));
        this.j = LazyKt.lazy(new e(context));
        this.k = LazyKt.lazy(new c(context));
        this.l = LazyKt.lazy(new f(context));
        this.m = LazyKt.lazy(new k(context, this));
        this.n = LazyKt.lazy(new l(context));
        this.f86o = LazyKt.lazy(new b(context));
        this.p = LazyKt.lazy(new j(context));
        this.q = LazyKt.lazy(new g(context));
        this.r = LazyKt.lazy(new d(context));
        this.s = LazyKt.lazy(new a(context));
        this.v = 13.0d;
        this.w = 0.6d;
        this.y = new Point(0, 0);
        this.z = com.appsamurai.storyly.data.g1.UpMiddle;
        this.C = true;
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    public static final void g(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        f3Var.getPointButton().setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getActionButton() {
        return (Button) this.s.getValue();
    }

    private final ImageView getChevronImageView() {
        return (ImageView) this.f86o.getValue();
    }

    private final ImageView getIconView() {
        return (ImageView) this.k.getValue();
    }

    private final TextView getOldPriceTextView() {
        return (TextView) this.r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RelativeLayout getPoint() {
        return (RelativeLayout) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getPointButton() {
        return (Button) this.l.getValue();
    }

    private final TextView getPriceTextView() {
        return (TextView) this.q.getValue();
    }

    private final RelativeLayout getProductTagView() {
        return (RelativeLayout) this.i.getValue();
    }

    private final TextView getTitleTextView() {
        return (TextView) this.p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getToolTip() {
        return (FrameLayout) this.m.getValue();
    }

    private final RelativeLayout getToolTipContainer() {
        return (RelativeLayout) this.n.getValue();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        ViewParent parent = getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            frameLayout.removeView(getToolTip());
        }
        i();
        getToolTip().removeAllViews();
        getProductTagView().removeAllViews();
        removeAllViews();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void f() {
        if (getToolTip().getVisibility() == 0) {
            c(400L);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.H;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.F;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.E;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.D;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserTapPoint$storyly_release() {
        Function0<Unit> function0 = this.G;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        getToolTip().setVisibility(0);
        getToolTip().setAlpha(0.0f);
        float measuredHeight = getPoint().getMeasuredHeight() * 0.5f * (this.z.a() ? 1 : -1);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        float f2 = -measuredHeight;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(getToolTip(), "translationY", f2, 0.0f), ObjectAnimator.ofFloat(getToolTip(), "alpha", 0.0f, 1.0f));
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        animatorSet.setStartDelay(300L);
        animatorSet2.setDuration(400L);
        animatorSet2.addListener(new j3(this));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(ObjectAnimator.ofFloat(getToolTip(), "translationY", f2), ObjectAnimator.ofFloat(getToolTip(), "alpha", 1.0f, 0.0f));
        animatorSet3.setInterpolator(new DecelerateInterpolator());
        animatorSet3.setDuration(400L);
        animatorSet3.addListener(new k3(this));
        animatorSet.addListener(new i3(this));
        animatorSet.addListener(new g3(this));
        animatorSet.addListener(new h3(this, measuredHeight));
        animatorSet.play(animatorSet2).before(animatorSet3);
        animatorSet.play(animatorSet3).after(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        animatorSet.start();
        Unit unit = Unit.INSTANCE;
        this.B = animatorSet;
    }

    public final void i() {
        AnimatorSet animatorSet = this.A;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.A;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.B;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.B;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
    }

    public static final void b(f3 f3Var, View view) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        f3Var.getOnUserInteractionStarted$storyly_release().invoke();
        f3Var.getOnUserTapPoint$storyly_release().invoke();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    public final void c(long j2) {
        j();
        final float measuredHeight = getPoint().getMeasuredHeight() * 0.5f * (this.z.a() ? 1.0f : -1.0f);
        getToolTip().animate().cancel();
        getToolTip().animate().setStartDelay(0L).setDuration(j2).setInterpolator(new DecelerateInterpolator()).alpha(0.0f).translationYBy(-measuredHeight).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.f3$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                f3.e(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.f3$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                f3.a(this.f$0, measuredHeight);
            }
        });
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        i();
    }

    public final void j() {
        AnimatorSet animatorSet = this.A;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getPoint(), "scaleY", 1.0f, 1.5f);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        Unit unit = Unit.INSTANCE;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getPoint(), "scaleX", 1.0f, 1.5f);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        Unit unit2 = Unit.INSTANCE;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet2.setDuration(1000L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet2.addListener(new i());
        animatorSet2.start();
        Unit unit3 = Unit.INSTANCE;
        this.A = animatorSet2;
    }

    public final void k() {
        if (!this.C) {
            AnimatorSet animatorSet = this.B;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            d(0L);
            return;
        }
        if (getToolTip().getVisibility() == 0) {
            c(400L);
        } else {
            getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.B, getStorylyLayerItem$storyly_release(), null, null, null);
            d(400L);
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.x0 x0Var = p0Var instanceof com.appsamurai.storyly.data.x0 ? (com.appsamurai.storyly.data.x0) p0Var : null;
        if (x0Var == null) {
            return;
        }
        this.t = x0Var;
        setStorylyLayerItem$storyly_release(q0Var);
        setStorylyProductLayerItem$storyly_release(q0Var.k);
        getOnLayerLoad$storyly_release().invoke();
    }

    public final void d(long j2) {
        AnimatorSet animatorSet = this.A;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        getToolTip().setVisibility(0);
        getToolTip().setAlpha(0.0f);
        float measuredHeight = getPoint().getMeasuredHeight() * 0.5f * (this.z.a() ? 1.0f : -1.0f);
        getToolTip().setTranslationY(getToolTip().getTranslationY() - measuredHeight);
        getToolTip().animate().cancel();
        getToolTip().animate().setStartDelay(0L).setDuration(j2).setInterpolator(new DecelerateInterpolator()).alpha(1.0f).translationYBy(measuredHeight).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.f3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f3.f(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.f3$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                f3.g(this.f$0);
            }
        });
    }

    public static final void e(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        f3Var.getPointButton().setEnabled(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03bb  */
    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f r28) {
        /*
            Method dump skipped, instruction units count: 2664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.f3.a(com.appsamurai.storyly.storylypresenter.storylylayer.f):void");
    }

    public static final void f(f3 f3Var) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        f3Var.getPointButton().setEnabled(false);
    }

    public static final void a(f3 f3Var, View view) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        if (!f3Var.C) {
            f3Var.getOnUserInteractionStarted$storyly_release().invoke();
            f3Var.getOnUserTapPoint$storyly_release().invoke();
        }
        f3Var.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.F, f3Var.getStorylyLayerItem$storyly_release(), null, null, null);
        a.C0196a.a(f3Var, f3Var.getStorylyLayerItem$storyly_release(), null, null, 6, null);
    }

    public static final void a(f3 f3Var, float f2) {
        Intrinsics.checkNotNullParameter(f3Var, "");
        f3Var.getPointButton().setEnabled(true);
        f3Var.getToolTip().setVisibility(8);
        f3Var.getToolTip().setTranslationY(f3Var.getToolTip().getTranslationY() + f2);
        f3Var.getOnUserInteractionEnded$storyly_release().invoke();
    }

    public final Drawable a(int i2, float f2, float f3, float f4, float f5) {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i2);
            float fApplyDimension = TypedValue.applyDimension(1, f2, getContext().getResources().getDisplayMetrics());
            float fApplyDimension2 = TypedValue.applyDimension(1, f3, getContext().getResources().getDisplayMetrics());
            float fApplyDimension3 = TypedValue.applyDimension(1, f4, getContext().getResources().getDisplayMetrics());
            float fApplyDimension4 = TypedValue.applyDimension(1, f5, getContext().getResources().getDisplayMetrics());
            gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension2, fApplyDimension2, fApplyDimension3, fApplyDimension3, fApplyDimension4, fApplyDimension4});
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final void setStorylyItem$storyly_release(com.appsamurai.storyly.data.m0 m0Var) {
        this.u = m0Var;
    }

    public final void setOnUserTapPoint$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.G = function0;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.D = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.E = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.F = function0;
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.H = function3;
    }

    public final com.appsamurai.storyly.data.m0 getStorylyItem$storyly_release() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m673xa3181cbd(f3 f3Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(f3Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m672xaf88987c(f3 f3Var, View view) {
        Callback.onClick_enter(view);
        try {
            b(f3Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final class a extends Lambda implements Function0<Button> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final Button invoke() {
            Button button = new Button(this.a);
            button.setId(View.generateViewId());
            button.setBackgroundColor(0);
            return button;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setId(View.generateViewId());
            imageView.setBackgroundColor(0);
            imageView.setEnabled(false);
            imageView.setPadding(0, 0, 0, 0);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setId(View.generateViewId());
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            textView.setId(View.generateViewId());
            textView.setMaxLines(1);
            textView.setMinLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxWidth((int) com.appsamurai.storyly.util.o.a(60));
            textView.setIncludeFontPadding(false);
            textView.setTextAlignment(1);
            textView.setLineSpacing(0.0f, 0.0f);
            textView.setPaintFlags(textView.getPaintFlags() | 16);
            textView.setHorizontallyScrolling(false);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<Button> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final Button invoke() {
            Button button = new Button(this.a);
            button.setId(View.generateViewId());
            button.setBackgroundColor(0);
            return button;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            textView.setId(View.generateViewId());
            textView.setMaxLines(1);
            textView.setMinLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxWidth((int) com.appsamurai.storyly.util.o.a(75));
            textView.setTextAlignment(1);
            textView.setIncludeFontPadding(false);
            textView.setLineSpacing(0.0f, 0.0f);
            textView.setHorizontallyScrolling(false);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.setBackgroundColor(0);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            textView.setId(View.generateViewId());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxLines(2);
            textView.setMinLines(1);
            textView.setMinHeight(20);
            textView.setMinWidth((int) com.appsamurai.storyly.util.o.a(30));
            textView.setMaxWidth((int) com.appsamurai.storyly.util.o.a(145));
            textView.setHorizontallyScrolling(false);
            textView.setGravity(8388611);
            textView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(textView);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f3 b;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            f3 f3Var = this.b;
            frameLayout.setId(View.generateViewId());
            frameLayout.setAlpha(0.0f);
            frameLayout.setVisibility(4);
            com.appsamurai.storyly.util.ui.n.b(frameLayout);
            frameLayout.setZ(f3Var.getZ());
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context, f3 f3Var) {
            super(0);
            this.a = context;
            this.b = f3Var;
        }
    }

    public static final class l extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setBackgroundColor(0);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }
}
