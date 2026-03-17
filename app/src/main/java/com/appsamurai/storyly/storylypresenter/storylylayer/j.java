package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.badge.BadgeDrawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends b3 {
    public final Float[] A;
    public final Float[] B;
    public final Float[] C;
    public final float D;
    public final float E;
    public final float F;
    public final int G;
    public final float H;
    public final int I;
    public AnimatorSet J;
    public AnimatorSet K;
    public boolean L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public final Lazy a0;
    public final Lazy b0;
    public final Lazy c0;
    public final Lazy d0;
    public final Lazy e0;
    public final Lazy f0;
    public final STRConfig h;
    public com.appsamurai.storyly.data.d0 i;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> j;
    public Function0<Unit> k;
    public Function0<Unit> l;
    public Function0<Bitmap> m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f88o;
    public final Float[] p;
    public final float q;
    public final Float[] r;
    public final Float[] s;
    public final Float[] t;
    public final Float[] u;
    public final Float[] v;
    public final Float[] w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Float[] f89x;
    public final Float[] y;
    public final Float[] z;

    public static final class a extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            j.this.a(false);
            return Boolean.TRUE;
        }

        public a() {
            super(0);
        }
    }

    public static final class b implements TextWatcher {
        public final /* synthetic */ com.appsamurai.storyly.util.ui.i a;
        public final /* synthetic */ j b;

        public b(com.appsamurai.storyly.util.ui.i iVar, j jVar) {
            this.a = iVar;
            this.b = jVar;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            if (this.a.getLineCount() > this.b.G && editable != null) {
                editable.delete(this.a.getSelectionEnd() - 1, this.a.getSelectionStart());
            }
            Editable text = this.a.getText();
            if (text == null || text.length() <= 0) {
                j.h(this.b);
            } else {
                j.l(this.b);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class k implements Animator.AnimatorListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ float c;

        public k(boolean z, float f) {
            this.b = z;
            this.c = f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            j.i(j.this);
            j jVar = j.this;
            jVar.L = false;
            jVar.getPopupView().setVisibility(4);
            j.this.getPopupBackgroundView().setVisibility(4);
            if (this.b) {
                j.this.getPopupEditTextView().setText("");
                RelativeLayout popupView = j.this.getPopupView();
                popupView.setTranslationY(popupView.getTranslationY() - this.c);
            }
            j.j(j.this);
            j.this.getCommentHandler().postDelayed(j.this.new RunnableC0200j(), 100L);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class l implements Animator.AnimatorListener {
        public final /* synthetic */ AnimatorSet b;

        public l(AnimatorSet animatorSet) {
            this.b = animatorSet;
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
            j.this.getPopupBackgroundView().setEnabled(false);
            j.this.getCommentHandler().postDelayed(j.this.new i(), this.b.getStartDelay());
        }
    }

    public static final class y implements Animator.AnimatorListener {
        public y() {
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
            AnimatorSet animatorSet = j.this.J;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            j jVar = j.this;
            jVar.J = null;
            jVar.getPopupBackgroundView().setEnabled(true);
            j jVar2 = j.this;
            jVar2.L = false;
            String strReplace$default = StringsKt.replace$default(StringsKt.trim((CharSequence) String.valueOf(jVar2.getPopupEditTextView().getText())).toString(), Global.NEWLINE, " ", false, 4, (Object) null);
            Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = j.this.getOnUserReaction$storyly_release();
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.J;
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = j.this.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = j.this.getStorylyLayerItem$storyly_release();
            Intrinsics.checkNotNullParameter(strReplace$default, "");
            StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, strReplace$default);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", strReplace$default);
            Unit unit = Unit.INSTANCE;
            onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), j.this.new x());
        }
    }

    public static final class z implements Animator.AnimatorListener {
        public z() {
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
            j.this.getPopupSendButton().setEnabled(false);
            j.this.getPopupBackgroundView().setEnabled(false);
            j.this.getPopupSendImage().setImageDrawable(AppCompatResources.ColorUtilsCompanion(j.this.getContext(), R.drawable.st_comment_icon_load));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.n = LazyKt.lazy(new e(context));
        this.f88o = 0.82f;
        this.p = new Float[]{Float.valueOf(15.51f), Float.valueOf(19.09f), Float.valueOf(23.87f)};
        this.q = 0.75f;
        Float fValueOf = Float.valueOf(0.85f);
        this.r = new Float[]{fValueOf, Float.valueOf(0.88f), fValueOf};
        this.s = new Float[]{Float.valueOf(205.0f), Float.valueOf(256.0f), Float.valueOf(320.0f)};
        this.t = new Float[]{Float.valueOf(122.0f), Float.valueOf(141.0f), Float.valueOf(178.75f)};
        this.u = new Float[]{Float.valueOf(77.0f), Float.valueOf(93.4f), Float.valueOf(118.75f)};
        this.v = new Float[]{Float.valueOf(17.92f), Float.valueOf(22.38f), Float.valueOf(27.97f)};
        Float fValueOf2 = Float.valueOf(1.0f);
        this.w = new Float[]{fValueOf2, Float.valueOf(1.4f), Float.valueOf(1.75f)};
        Float fValueOf3 = Float.valueOf(13.0f);
        this.f89x = new Float[]{fValueOf3, Float.valueOf(17.0f), Float.valueOf(21.5f)};
        Float fValueOf4 = Float.valueOf(16.0f);
        Float fValueOf5 = Float.valueOf(20.0f);
        this.y = new Float[]{fValueOf3, fValueOf4, fValueOf5};
        this.z = new Float[]{fValueOf3, fValueOf4, fValueOf5};
        this.A = new Float[]{Float.valueOf(32.0f), Float.valueOf(38.0f), Float.valueOf(48.0f)};
        this.B = new Float[]{Float.valueOf(35.0f), Float.valueOf(40.0f), Float.valueOf(52.0f)};
        this.C = new Float[]{fValueOf2, Float.valueOf(1.6f), Float.valueOf(2.0f)};
        this.D = 0.6f;
        this.E = 0.21f;
        this.F = 296.0f;
        this.G = 6;
        this.H = 15.0f;
        this.I = Color.parseColor("#1e1e1e66");
        this.M = LazyKt.lazy(new d(context));
        this.N = LazyKt.lazy(new f(context));
        this.O = LazyKt.lazy(new g(context));
        this.P = LazyKt.lazy(new h(context));
        this.Q = LazyKt.lazy(new c(context));
        this.R = LazyKt.lazy(new m(context));
        this.S = LazyKt.lazy(new a0(context));
        this.T = LazyKt.lazy(new n(context));
        this.U = LazyKt.lazy(new o(context));
        this.V = LazyKt.lazy(new s(context));
        this.W = LazyKt.lazy(new q(context));
        this.a0 = LazyKt.lazy(new p(context));
        this.b0 = LazyKt.lazy(new w(context));
        this.c0 = LazyKt.lazy(new v(context));
        this.d0 = LazyKt.lazy(new r(context, this));
        this.e0 = LazyKt.lazy(new t(context));
        this.f0 = LazyKt.lazy(new u(context));
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    private final RelativeLayout getBackgroundContainerView() {
        return (RelativeLayout) this.Q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getCommentHandler() {
        return (Handler) this.M.getValue();
    }

    private final SharedPreferences getCommentSharedPreferences() {
        return (SharedPreferences) this.n.getValue();
    }

    private final RelativeLayout getCommentView() {
        return (RelativeLayout) this.N.getValue();
    }

    private final FrameLayout getContainerBorderView() {
        return (FrameLayout) this.O.getValue();
    }

    private final RelativeLayout getContainerView() {
        return (RelativeLayout) this.P.getValue();
    }

    private final LinearLayout getInputContainerView() {
        return (LinearLayout) this.R.getValue();
    }

    private final ImageView getInputImageView() {
        return (ImageView) this.T.getValue();
    }

    private final AppCompatTextView getInputTextView() {
        return (AppCompatTextView) this.U.getValue();
    }

    private final ViewGroup getParentStorylyGroupView() {
        ViewParent parent;
        ViewParent parent2;
        FrameLayout parentView = getParentView();
        ViewParent parent3 = (parentView == null || (parent = parentView.getParent()) == null || (parent2 = parent.getParent()) == null) ? null : parent2.getParent();
        if (parent3 instanceof ViewGroup) {
            return (ViewGroup) parent3;
        }
        return null;
    }

    private final FrameLayout getParentView() {
        ViewParent parent = getParent();
        if (parent instanceof FrameLayout) {
            return (FrameLayout) parent;
        }
        return null;
    }

    private final com.appsamurai.storyly.util.ui.blur.c getPopupBackgroundBlurView() {
        return (com.appsamurai.storyly.util.ui.blur.c) this.a0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RelativeLayout getPopupBackgroundView() {
        return (RelativeLayout) this.W.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.util.ui.i getPopupEditTextView() {
        return (com.appsamurai.storyly.util.ui.i) this.d0.getValue();
    }

    private final com.appsamurai.storyly.util.ui.j getPopupHolderView() {
        return (com.appsamurai.storyly.util.ui.j) this.V.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout getPopupSendButton() {
        return (FrameLayout) this.e0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getPopupSendImage() {
        return (ImageView) this.f0.getValue();
    }

    private final AppCompatTextView getPopupTextView() {
        return (AppCompatTextView) this.c0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RelativeLayout getPopupView() {
        return (RelativeLayout) this.b0.getValue();
    }

    private final AppCompatTextView getTitleTextView() {
        return (AppCompatTextView) this.S.getValue();
    }

    public static final void h(j jVar) {
        jVar.getPopupSendButton().setVisibility(8);
    }

    public static final void i(j jVar) {
        ViewGroup parentStorylyGroupView = jVar.getParentStorylyGroupView();
        if (parentStorylyGroupView != null) {
            parentStorylyGroupView.removeView(jVar.getPopupHolderView());
        }
    }

    public static final void k(j jVar) {
        Bitmap bitmapInvoke = jVar.getOnExtractBackgroundBitmap$storyly_release().invoke();
        if (bitmapInvoke != null) {
            jVar.getPopupBackgroundView().setBackground(new BitmapDrawable(jVar.getContext().getResources(), bitmapInvoke));
        }
    }

    public static final void l(j jVar) {
        jVar.getPopupSendButton().setVisibility(0);
    }

    /* JADX INFO: renamed from: setupSingleResultLayout$lambda-14, reason: not valid java name */
    private static final void m683setupSingleResultLayout$lambda14(View view) {
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.d0 d0Var = p0Var instanceof com.appsamurai.storyly.data.d0 ? (com.appsamurai.storyly.data.d0) p0Var : null;
        if (d0Var == null) {
            return;
        }
        this.i = d0Var;
        setStorylyLayerItem$storyly_release(q0Var);
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    public final Function0<Bitmap> getOnExtractBackgroundBitmap$storyly_release() {
        Function0<Bitmap> function0 = this.m;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.j;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void j() {
        getInputImageView().setVisibility(0);
        AppCompatTextView inputTextView = getInputTextView();
        com.appsamurai.storyly.data.d0 d0Var = this.i;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var = null;
        }
        inputTextView.setText(d0Var.w);
        setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.j$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.m681instrumented$0$j$V(view);
            }
        });
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2 && getPopupView().getVisibility() == 0 && !getPopupEditTextView().getHasFocused()) {
            getPopupEditTextView().requestFocus();
        }
    }

    public static final void b(j jVar, View view) {
        Intrinsics.checkNotNullParameter(jVar, "");
        ViewGroup parentStorylyGroupView = jVar.getParentStorylyGroupView();
        if (parentStorylyGroupView != null) {
            parentStorylyGroupView.removeView(jVar.getPopupHolderView());
        }
        ViewGroup parentStorylyGroupView2 = jVar.getParentStorylyGroupView();
        if (parentStorylyGroupView2 != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            jVar.getPopupHolderView().setPadding(0, 0, 0, 0);
            parentStorylyGroupView2.addView(jVar.getPopupHolderView(), layoutParams);
        }
        jVar.getOnUserInteractionStarted$storyly_release().invoke();
        jVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.K, jVar.getStorylyLayerItem$storyly_release(), null, null, null);
        if (jVar.getPopupView().getVisibility() == 0 || jVar.L) {
            return;
        }
        jVar.L = true;
        float measuredHeight = jVar.getPopupView().getMeasuredHeight();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(jVar.getCommentView(), "alpha", 0.0f, 0.0f), ObjectAnimator.ofFloat(jVar.getPopupBackgroundView(), "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(jVar.getPopupView(), "translationY", measuredHeight, 0.0f), ObjectAnimator.ofFloat(jVar.getPopupView(), "alpha", 0.0f, 1.0f));
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.addListener(new com.appsamurai.storyly.storylypresenter.storylylayer.m(jVar));
        animatorSet.addListener(new com.appsamurai.storyly.storylypresenter.storylylayer.l(jVar));
        animatorSet.start();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        removeAllViews();
        getContainerBorderView().removeAllViews();
        getContainerView().removeAllViews();
        ViewGroup parentStorylyGroupView = getParentStorylyGroupView();
        if (parentStorylyGroupView != null) {
            parentStorylyGroupView.removeView(getPopupHolderView());
        }
        getPopupHolderView().removeAllViews();
        getPopupBackgroundView().removeAllViews();
        getPopupBackgroundBlurView().removeAllViews();
        getPopupView().removeAllViews();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void f() {
        a(false);
    }

    public final void i() {
        com.appsamurai.storyly.data.d0 d0Var;
        RelativeLayout popupBackgroundView = getPopupBackgroundView();
        popupBackgroundView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.j$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.m680instrumented$0$i$V(this.f$0, view);
            }
        });
        popupBackgroundView.setPadding(0, 0, 0, 0);
        Unit unit = Unit.INSTANCE;
        getPopupHolderView().addView(getPopupBackgroundView(), new RelativeLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
        com.appsamurai.storyly.util.ui.blur.c popupBackgroundBlurView = getPopupBackgroundBlurView();
        RelativeLayout popupBackgroundView2 = getPopupBackgroundView();
        Intrinsics.checkNotNullParameter(popupBackgroundView2, "");
        com.appsamurai.storyly.util.ui.blur.a aVar = new com.appsamurai.storyly.util.ui.blur.a(popupBackgroundBlurView, popupBackgroundView2, popupBackgroundBlurView.a);
        com.appsamurai.storyly.util.ui.blur.b bVar = popupBackgroundBlurView.b;
        if (bVar != null) {
            bVar.a();
        }
        popupBackgroundBlurView.b = aVar;
        aVar.e = this.H;
        int i2 = this.I;
        if (aVar.c != i2) {
            aVar.c = i2;
            aVar.a.invalidate();
        }
        aVar.b(false);
        Unit unit2 = Unit.INSTANCE;
        getPopupBackgroundView().addView(getPopupBackgroundBlurView(), layoutParams);
        float f2 = this.F;
        float fB = getSafeFrame$storyly_release().b();
        Lazy lazy = com.appsamurai.storyly.util.o.a;
        float f3 = (fB * f2) / 360.0f;
        float f4 = this.F;
        float f5 = (19.0f * f3) / f4;
        float f6 = (16.0f * f3) / f4;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt.roundToInt(f3), -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = MathKt.roundToInt(layoutParams.height * 0.5f);
        Unit unit3 = Unit.INSTANCE;
        RelativeLayout popupView = getPopupView();
        com.appsamurai.storyly.data.d0 d0Var2 = this.i;
        if (d0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var2 = null;
        }
        popupView.setBackground(com.appsamurai.storyly.util.ui.b.a(popupView, d0Var2.c().a, f5, null, 0, 12));
        int iRoundToInt = MathKt.roundToInt(f6);
        popupView.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        Unit unit4 = Unit.INSTANCE;
        getPopupBackgroundBlurView().addView(getPopupView(), layoutParams2);
        float f7 = this.F;
        float f8 = 24.0f * f3;
        float f9 = f8 / f7;
        float f10 = (8.0f * f3) / f7;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(10);
        layoutParams3.addRule(14);
        layoutParams3.bottomMargin = MathKt.roundToInt(f10);
        Unit unit5 = Unit.INSTANCE;
        AppCompatTextView popupTextView = getPopupTextView();
        com.appsamurai.storyly.data.d0 d0Var3 = this.i;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var3 = null;
        }
        popupTextView.setText(d0Var3.c);
        popupTextView.setLineHeight(MathKt.roundToInt(f9));
        popupTextView.setTextSize(0, popupTextView.getLineHeight() * this.f88o);
        popupTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.d0 d0Var4 = this.i;
        if (d0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var4 = null;
        }
        boolean z2 = d0Var4.f;
        com.appsamurai.storyly.data.d0 d0Var5 = this.i;
        if (d0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var5 = null;
        }
        com.appsamurai.storyly.util.d.a(popupTextView, z2, d0Var5.g);
        com.appsamurai.storyly.data.d0 d0Var6 = this.i;
        if (d0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var6 = null;
        }
        popupTextView.setTextColor(d0Var6.f().a);
        popupTextView.setLineSpacing(0.0f, 1.0f);
        com.appsamurai.storyly.data.d0 d0Var7 = this.i;
        if (d0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var7 = null;
        }
        popupTextView.setVisibility(d0Var7.a() ? 0 : 8);
        popupTextView.setPadding(0, 0, 0, 0);
        Unit unit6 = Unit.INSTANCE;
        getPopupView().addView(getPopupTextView(), layoutParams3);
        float f11 = this.F;
        float f12 = (12.0f * f3) / f11;
        float f13 = (20.0f * f3) / f11;
        float f14 = (6.0f * f3) / f11;
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(14);
        layoutParams4.addRule(3, getPopupTextView().getId());
        Unit unit7 = Unit.INSTANCE;
        com.appsamurai.storyly.util.ui.i popupEditTextView = getPopupEditTextView();
        popupEditTextView.setTextSize(0, f13 * this.f88o);
        popupEditTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.d0 d0Var8 = this.i;
        if (d0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var8 = null;
        }
        popupEditTextView.setHintTextColor(d0Var8.e().a);
        com.appsamurai.storyly.data.d0 d0Var9 = this.i;
        if (d0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var9 = null;
        }
        popupEditTextView.setTextColor(d0Var9.e().a);
        popupEditTextView.setLineSpacing(0.0f, 1.0f);
        com.appsamurai.storyly.data.d0 d0Var10 = this.i;
        if (d0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var10 = null;
        }
        popupEditTextView.setBackground(com.appsamurai.storyly.util.ui.b.a(popupEditTextView, d0Var10.d().a, f14, null, 0, 12));
        int iRoundToInt2 = MathKt.roundToInt(f12);
        popupEditTextView.setPadding(iRoundToInt2, iRoundToInt2, iRoundToInt2, iRoundToInt2);
        b bVar2 = new b(popupEditTextView, this);
        popupEditTextView.addTextChangedListener(bVar2);
        popupEditTextView.addTextChangedListener(bVar2);
        popupEditTextView.setOnBackPressed(new a());
        Unit unit8 = Unit.INSTANCE;
        getPopupView().addView(getPopupEditTextView(), layoutParams4);
        float f15 = this.F;
        float f16 = (10.0f * f3) / f15;
        float f17 = (300.0f * f3) / f15;
        float f18 = (9.0f * f3) / f15;
        float f19 = f8 / f15;
        final float f20 = (f3 * 42.0f) / f15;
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(14);
        layoutParams5.addRule(3, getPopupEditTextView().getId());
        layoutParams5.topMargin = MathKt.roundToInt(f16);
        Unit unit9 = Unit.INSTANCE;
        FrameLayout popupSendButton = getPopupSendButton();
        com.appsamurai.storyly.data.d0 d0Var11 = this.i;
        if (d0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var11 = null;
        }
        com.appsamurai.storyly.data.f fVarF = d0Var11.p;
        if (fVarF == null) {
            fVarF = d0Var11.f();
        }
        popupSendButton.setBackground(com.appsamurai.storyly.util.ui.b.a(popupSendButton, fVarF.a, f17, null, 0, 12));
        int iRoundToInt3 = MathKt.roundToInt(f18);
        popupSendButton.setPadding(iRoundToInt3, iRoundToInt3, iRoundToInt3, iRoundToInt3);
        popupSendButton.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.j$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.m682instrumented$1$i$V(this.f$0, f20, view);
            }
        });
        Unit unit10 = Unit.INSTANCE;
        getPopupView().addView(getPopupSendButton(), layoutParams5);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(MathKt.roundToInt(f19), MathKt.roundToInt(f19));
        layoutParams6.gravity = 17;
        Unit unit11 = Unit.INSTANCE;
        ImageView popupSendImage = getPopupSendImage();
        popupSendImage.setImageDrawable(AppCompatResources.ColorUtilsCompanion(popupSendImage.getContext(), R.drawable.st_comment_icon_send));
        com.appsamurai.storyly.data.d0 d0Var12 = this.i;
        if (d0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var = null;
        } else {
            d0Var = d0Var12;
        }
        com.appsamurai.storyly.data.f fVarC = d0Var.q;
        if (fVarC == null) {
            fVarC = d0Var.c();
        }
        popupSendImage.setColorFilter(new PorterDuffColorFilter(fVarC.a, PorterDuff.Mode.SRC_ATOP));
        Unit unit12 = Unit.INSTANCE;
        getPopupSendButton().addView(getPopupSendImage(), layoutParams6);
        Editable text = getPopupEditTextView().getText();
        if (text != null && text.length() > 0) {
            getPopupSendButton().setVisibility(0);
        } else {
            getPopupSendButton().setVisibility(8);
        }
        getPopupView().measure(0, 0);
    }

    public static final void j(j jVar) {
        AnimatorSet animatorSet = jVar.J;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = jVar.K;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        jVar.J = null;
        jVar.K = null;
        ImageView popupSendImage = jVar.getPopupSendImage();
        popupSendImage.setRotation(0.0f);
        popupSendImage.setImageDrawable(AppCompatResources.ColorUtilsCompanion(jVar.getContext(), R.drawable.st_comment_icon_send));
        FrameLayout popupSendButton = jVar.getPopupSendButton();
        popupSendButton.getLayoutParams().width = -1;
        popupSendButton.requestLayout();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        float fA;
        com.appsamurai.storyly.data.f fVarC;
        int i2;
        com.appsamurai.storyly.data.d0 d0Var;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        float fA2 = fVar.a();
        float f2 = fB * (getStorylyLayerItem$storyly_release().d / 100.0f);
        float f3 = fA2 * (getStorylyLayerItem$storyly_release().e / 100.0f);
        com.appsamurai.storyly.data.d0 d0Var2 = this.i;
        if (d0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var2 = null;
        }
        float fA3 = d0Var2.a(this.s);
        com.appsamurai.storyly.data.d0 d0Var3 = this.i;
        if (d0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var3 = null;
        }
        if (d0Var3.a()) {
            com.appsamurai.storyly.data.d0 d0Var4 = this.i;
            if (d0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var4 = null;
            }
            fA = d0Var4.a(this.t);
        } else {
            com.appsamurai.storyly.data.d0 d0Var5 = this.i;
            if (d0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var5 = null;
            }
            fA = d0Var5.a(this.u);
        }
        float f4 = fA;
        FrameLayout.LayoutParams layoutParamsA = a(new FrameLayout.LayoutParams(MathKt.roundToInt(f2), MathKt.roundToInt(f3)), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d());
        setLayoutParams(layoutParamsA);
        com.appsamurai.storyly.data.d0 d0Var6 = this.i;
        if (d0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var6 = null;
        }
        if (!d0Var6.b()) {
            setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.j$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.m679xaf88987c(this.f$0, view);
                }
            });
        }
        addView(getCommentView(), new FrameLayout.LayoutParams(-1, -1));
        com.appsamurai.storyly.data.d0 d0Var7 = this.i;
        if (d0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var7 = null;
        }
        float fA4 = d0Var7.a(this.y);
        Lazy lazy = com.appsamurai.storyly.util.o.a;
        int i3 = (int) ((fA4 * f2) / fA3);
        com.appsamurai.storyly.data.d0 d0Var8 = this.i;
        if (d0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var8 = null;
        }
        int iA = (int) ((d0Var8.a(this.z) * f3) / f4);
        com.appsamurai.storyly.data.d0 d0Var9 = this.i;
        if (d0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var9 = null;
        }
        int iA2 = (int) ((d0Var9.a(this.f89x) * f3) / f4);
        int iRoundToInt = MathKt.roundToInt(f3);
        com.appsamurai.storyly.data.d0 d0Var10 = this.i;
        if (d0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var10 = null;
        }
        int iRoundToInt2 = MathKt.roundToInt((d0Var10.a(this.w) * f2) / fA3);
        com.appsamurai.storyly.data.d0 d0Var11 = this.i;
        if (d0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var11 = null;
        }
        float fA5 = (d0Var11.a(this.v) * f2) / fA3;
        com.appsamurai.storyly.data.d0 d0Var12 = this.i;
        if (d0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var12 = null;
        }
        int iRoundToInt3 = MathKt.roundToInt((d0Var12.a(this.B) * f3) / f4);
        com.appsamurai.storyly.data.d0 d0Var13 = this.i;
        if (d0Var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var13 = null;
        }
        if (d0Var13.b()) {
            com.appsamurai.storyly.data.d0 d0Var14 = this.i;
            if (d0Var14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var14 = null;
            }
            Float f5 = d0Var14.s;
            if (f5 != null) {
                iRoundToInt3 = MathKt.roundToInt(fA2 * (f5.floatValue() / 100.0f)) - iRoundToInt2;
                Unit unit = Unit.INSTANCE;
            }
        }
        int i4 = iRoundToInt2 * 2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(layoutParamsA.width - i4, iRoundToInt - i4);
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        layoutParams.topMargin = iRoundToInt2;
        Unit unit2 = Unit.INSTANCE;
        RelativeLayout backgroundContainerView = getBackgroundContainerView();
        com.appsamurai.storyly.data.d0 d0Var15 = this.i;
        if (d0Var15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var15 = null;
        }
        com.appsamurai.storyly.data.f fVar2 = d0Var15.k;
        if (fVar2 == null) {
            fVar2 = new com.appsamurai.storyly.data.f(com.appsamurai.storyly.util.g.a(d0Var15.f().a, d0Var15.f41x));
        }
        int i5 = fVar2.a;
        com.appsamurai.storyly.data.d0 d0Var16 = this.i;
        if (d0Var16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var16 = null;
        }
        backgroundContainerView.setBackground(new com.appsamurai.storyly.storylypresenter.storylylayer.b(fA5, iA2, iRoundToInt2, i5, d0Var16.c().a));
        Unit unit3 = Unit.INSTANCE;
        RelativeLayout containerView = getContainerView();
        com.appsamurai.storyly.data.d0 d0Var17 = this.i;
        if (d0Var17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var17 = null;
        }
        com.appsamurai.storyly.data.f fVar3 = d0Var17.k;
        if (fVar3 == null) {
            fVar3 = new com.appsamurai.storyly.data.f(com.appsamurai.storyly.util.g.a(d0Var17.f().a, d0Var17.f41x));
        }
        int i6 = fVar3.a;
        com.appsamurai.storyly.data.d0 d0Var18 = this.i;
        if (d0Var18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var18 = null;
        }
        if (d0Var18.b()) {
            com.appsamurai.storyly.data.d0 d0Var19 = this.i;
            if (d0Var19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var19 = null;
            }
            fVarC = d0Var19.d();
        } else {
            com.appsamurai.storyly.data.d0 d0Var20 = this.i;
            if (d0Var20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var20 = null;
            }
            fVarC = d0Var20.c();
        }
        containerView.setBackground(new com.appsamurai.storyly.storylypresenter.storylylayer.b(fA5, iA2, iRoundToInt2, i6, fVarC.a));
        Unit unit4 = Unit.INSTANCE;
        com.appsamurai.storyly.data.d0 d0Var21 = this.i;
        if (d0Var21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var21 = null;
        }
        if (d0Var21.b()) {
            getCommentView().addView(getBackgroundContainerView(), layoutParams);
        }
        getCommentView().addView(getContainerView(), layoutParams);
        float fA6 = a(true, f4, f3);
        com.appsamurai.storyly.data.d0 d0Var22 = this.i;
        if (d0Var22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var22 = null;
        }
        if (d0Var22.a()) {
            com.appsamurai.storyly.data.d0 d0Var23 = this.i;
            if (d0Var23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var23 = null;
            }
            float fA7 = (d0Var23.a(this.A) * f3) / f4;
            com.appsamurai.storyly.data.d0 d0Var24 = this.i;
            if (d0Var24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var24 = null;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, d0Var24.b() ? ((int) f3) - iRoundToInt3 : MathKt.roundToInt(Math.max(2.0f * fA6, fA7)));
            layoutParams2.addRule(10);
            layoutParams2.addRule(14);
            com.appsamurai.storyly.data.d0 d0Var25 = this.i;
            if (d0Var25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var25 = null;
            }
            if (!d0Var25.b()) {
                int i7 = iRoundToInt2 + i3;
                layoutParams2.setMargins(i7, iRoundToInt2 + iA, i7, 0);
            } else {
                layoutParams2.setMargins(iRoundToInt2, iRoundToInt2, iRoundToInt2, 0);
            }
            Unit unit5 = Unit.INSTANCE;
            AppCompatTextView titleTextView = getTitleTextView();
            com.appsamurai.storyly.data.d0 d0Var26 = this.i;
            if (d0Var26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var26 = null;
            }
            titleTextView.setText(d0Var26.c);
            titleTextView.setLineHeight((int) fA6);
            float lineHeight = titleTextView.getLineHeight();
            com.appsamurai.storyly.data.d0 d0Var27 = this.i;
            if (d0Var27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var27 = null;
            }
            titleTextView.setTextSize(0, lineHeight * (d0Var27.b() ? this.q : this.f88o));
            com.appsamurai.storyly.data.d0 d0Var28 = this.i;
            if (d0Var28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var28 = null;
            }
            titleTextView.setBackground(com.appsamurai.storyly.util.ui.b.a(titleTextView, (96 & 1) != 0 ? 0 : d0Var28.c().a, fA5, fA5, 0.0f, 0.0f, null, (96 & 64) != 0 ? 0 : 0));
            titleTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
            com.appsamurai.storyly.data.d0 d0Var29 = this.i;
            if (d0Var29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var29 = null;
            }
            boolean zB = d0Var29.b();
            com.appsamurai.storyly.data.d0 d0Var30 = this.i;
            if (d0Var30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var30 = null;
            }
            com.appsamurai.storyly.util.d.a(titleTextView, !zB, d0Var30.g);
            com.appsamurai.storyly.data.d0 d0Var31 = this.i;
            if (d0Var31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var31 = null;
            }
            titleTextView.setTextColor(d0Var31.f().a);
            com.appsamurai.storyly.data.d0 d0Var32 = this.i;
            if (d0Var32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var32 = null;
            }
            if (d0Var32.b()) {
                titleTextView.setPadding(i3, 0, i3, 0);
            }
            titleTextView.setLineSpacing(0.0f, 1.0f);
            Unit unit6 = Unit.INSTANCE;
            getContainerView().addView(getTitleTextView(), layoutParams2);
        }
        float fA8 = a(false, f4, f3);
        com.appsamurai.storyly.data.d0 d0Var33 = this.i;
        if (d0Var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var33 = null;
        }
        float fA9 = (f2 * d0Var33.a(this.C)) / fA3;
        float f6 = iRoundToInt3;
        double d2 = iRoundToInt3;
        float f7 = this.D * f6;
        float f8 = this.E;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12);
        com.appsamurai.storyly.data.d0 d0Var34 = this.i;
        if (d0Var34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var34 = null;
        }
        if (!d0Var34.b()) {
            i2 = 0;
            layoutParams3.setMargins(i3, 0, i3, i3 + iA2);
        } else {
            i2 = 0;
            layoutParams3.setMargins(i3, 0, i3, i3);
        }
        Unit unit7 = Unit.INSTANCE;
        getContainerView().addView(getInputContainerView(), layoutParams3);
        LinearLayout inputContainerView = getInputContainerView();
        int i8 = (int) (d2 * 0.2d);
        inputContainerView.setPadding(i8, i2, i8, i2);
        inputContainerView.setGravity(17);
        com.appsamurai.storyly.data.d0 d0Var35 = this.i;
        if (d0Var35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var35 = null;
        }
        GradientDrawable gradientDrawableA = com.appsamurai.storyly.util.ui.b.a(inputContainerView, d0Var35.d().a, f6 * 0.5f, null, 0, 12);
        int iRoundToInt4 = MathKt.roundToInt(fA9);
        com.appsamurai.storyly.data.d0 d0Var36 = this.i;
        if (d0Var36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var36 = null;
        }
        com.appsamurai.storyly.data.f fVar4 = d0Var36.n;
        if (fVar4 == null) {
            fVar4 = new com.appsamurai.storyly.data.f(com.appsamurai.storyly.util.g.a(d0Var36.f().a, d0Var36.z));
        }
        gradientDrawableA.setStroke(iRoundToInt4, fVar4.a);
        Unit unit8 = Unit.INSTANCE;
        inputContainerView.setBackground(gradientDrawableA);
        Unit unit9 = Unit.INSTANCE;
        int i9 = (int) f7;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i9, i9);
        layoutParams4.setMarginEnd(i8);
        Unit unit10 = Unit.INSTANCE;
        getInputContainerView().addView(getInputImageView(), layoutParams4);
        ImageView inputImageView = getInputImageView();
        com.appsamurai.storyly.data.d0 d0Var37 = this.i;
        if (d0Var37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var37 = null;
        }
        inputImageView.setBackground(com.appsamurai.storyly.util.ui.b.a(inputImageView, d0Var37.e().a, f7 * 0.5f, null, 0, 12));
        int i10 = (int) (f8 * f7);
        inputImageView.setPadding(i10, i10, i10, i10);
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(inputImageView.getContext(), R.drawable.st_comment_icon_tick);
        if (drawableColorUtilsCompanion == null) {
            drawableColorUtilsCompanion = null;
        } else {
            com.appsamurai.storyly.data.d0 d0Var38 = this.i;
            if (d0Var38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var38 = null;
            }
            DrawableCompat.ColorUtils(drawableColorUtilsCompanion, d0Var38.d().a);
            Unit unit11 = Unit.INSTANCE;
        }
        inputImageView.setImageDrawable(drawableColorUtilsCompanion);
        inputImageView.setVisibility(8);
        Unit unit12 = Unit.INSTANCE;
        AppCompatTextView inputTextView = getInputTextView();
        inputTextView.setLineHeight((int) fA8);
        inputTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.d0 d0Var39 = this.i;
        if (d0Var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var39 = null;
        }
        inputTextView.setTextColor(d0Var39.e().a);
        com.appsamurai.storyly.data.d0 d0Var40 = this.i;
        if (d0Var40 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var40 = null;
        }
        if (d0Var40.b()) {
            com.appsamurai.storyly.data.d0 d0Var41 = this.i;
            if (d0Var41 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var41 = null;
            }
            boolean zB2 = d0Var41.b();
            com.appsamurai.storyly.data.d0 d0Var42 = this.i;
            if (d0Var42 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var42 = null;
            }
            com.appsamurai.storyly.util.d.a(inputTextView, zB2, d0Var42.g);
            com.appsamurai.storyly.data.d0 d0Var43 = this.i;
            if (d0Var43 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var43 = null;
            }
            inputTextView.setText(d0Var43.r);
            inputTextView.setLineSpacing(0.0f, 1.2f);
            AppCompatTextView inputTextView2 = getInputTextView();
            com.appsamurai.storyly.data.d0 d0Var44 = this.i;
            if (d0Var44 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var44 = null;
            }
            Integer num = d0Var44.t;
            inputTextView2.setMaxLines(num == null ? Math.max(((iRoundToInt3 - iA2) - iA) / MathKt.roundToInt(fA8), 1) : num.intValue());
            inputTextView.setPadding(0, 0, 0, iA2);
        } else {
            com.appsamurai.storyly.data.d0 d0Var45 = this.i;
            if (d0Var45 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var45 = null;
            }
            inputTextView.setText(d0Var45.e);
            inputTextView.setLineSpacing(0.0f, 0.0f);
        }
        inputTextView.setTextSize(0, fA8 * this.q);
        Unit unit13 = Unit.INSTANCE;
        getInputContainerView().addView(getInputTextView(), new LinearLayout.LayoutParams(-2, iRoundToInt3));
        com.appsamurai.storyly.data.d0 d0Var46 = this.i;
        if (d0Var46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var = null;
        } else {
            d0Var = d0Var46;
        }
        if (Intrinsics.areEqual(d0Var.v, Boolean.TRUE)) {
            String str = getStorylyLayerItem$storyly_release().i;
            if (getCommentSharedPreferences().contains(str) && getCommentSharedPreferences().getBoolean(str, false)) {
                j();
            }
        }
        i();
    }

    public final float a(boolean z2, float f2, float f3) {
        float fA;
        com.appsamurai.storyly.data.d0 d0Var = this.i;
        com.appsamurai.storyly.data.d0 d0Var2 = null;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var = null;
        }
        if (d0Var.b()) {
            com.appsamurai.storyly.data.d0 d0Var3 = this.i;
            if (d0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                d0Var3 = null;
            }
            Float f4 = d0Var3.u;
            if (f4 != null) {
                float fFloatValue = f4.floatValue();
                if (z2) {
                    com.appsamurai.storyly.data.d0 d0Var4 = this.i;
                    if (d0Var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        d0Var2 = d0Var4;
                    }
                    fA = d0Var2.a(this.r);
                } else {
                    fA = 1.0f;
                }
                return com.appsamurai.storyly.util.o.c().height() * (fFloatValue / 100.0f) * fA;
            }
        }
        com.appsamurai.storyly.data.d0 d0Var5 = this.i;
        if (d0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            d0Var2 = d0Var5;
        }
        float fA2 = d0Var2.a(this.p);
        Lazy lazy = com.appsamurai.storyly.util.o.a;
        return (f3 * fA2) / f2;
    }

    public static final void a(j jVar, View view) {
        Intrinsics.checkNotNullParameter(jVar, "");
        jVar.a(false);
        jVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.L, jVar.getStorylyLayerItem$storyly_release(), null, null, null);
    }

    public static final void a(j jVar, float f2, View view) {
        Intrinsics.checkNotNullParameter(jVar, "");
        jVar.a(f2);
    }

    public final void a(float f2) {
        int measuredWidth = getPopupSendButton().getMeasuredWidth();
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getPopupSendImage(), "rotation", 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Unit unit = Unit.INSTANCE;
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.setDuration(1000L);
        animatorSet.start();
        Unit unit2 = Unit.INSTANCE;
        this.K = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(measuredWidth, (int) f2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.j$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                j.a(this.f$0, valueAnimator);
            }
        });
        Unit unit3 = Unit.INSTANCE;
        animatorSet2.play(valueAnimatorOfInt);
        animatorSet2.setDuration(200L);
        animatorSet2.addListener(new z());
        animatorSet2.addListener(new y());
        animatorSet2.start();
        Unit unit4 = Unit.INSTANCE;
        this.J = animatorSet2;
    }

    public static final void a(j jVar, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(jVar, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            jVar.getPopupSendButton().getLayoutParams().width = ((Integer) animatedValue).intValue();
            jVar.getPopupSendButton().requestLayout();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void a(j jVar) {
        AnimatorSet animatorSet = jVar.K;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        jVar.getPopupSendImage().setRotation(0.0f);
        jVar.getPopupSendImage().setImageDrawable(AppCompatResources.ColorUtilsCompanion(jVar.getContext(), R.drawable.st_comment_icon_tick));
        com.appsamurai.storyly.data.d0 d0Var = jVar.i;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            d0Var = null;
        }
        if (Intrinsics.areEqual(d0Var.v, Boolean.TRUE)) {
            String str = jVar.getStorylyLayerItem$storyly_release().i;
            SharedPreferences commentSharedPreferences = jVar.getCommentSharedPreferences();
            Intrinsics.checkNotNullExpressionValue(commentSharedPreferences, "");
            SharedPreferences.Editor editorEdit = commentSharedPreferences.edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
            editorEdit.putBoolean(str, true);
            editorEdit.apply();
            jVar.j();
        }
        jVar.a(true);
    }

    public final void a(boolean z2) {
        if (getPopupView().getVisibility() != 0 || this.L) {
            return;
        }
        this.L = true;
        float measuredHeight = getPopupView().getMeasuredHeight() * (z2 ? -1 : 1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(getCommentView(), "alpha", 1.0f, 1.0f), ObjectAnimator.ofFloat(getPopupBackgroundView(), "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(getPopupView(), "translationY", 0.0f, measuredHeight), ObjectAnimator.ofFloat(getPopupView(), "alpha", 1.0f, 0.0f));
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setStartDelay(z2 ? 800L : 0L);
        animatorSet.setDuration(300L);
        animatorSet.addListener(new l(animatorSet));
        animatorSet.addListener(new k(z2, measuredHeight));
        animatorSet.start();
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.j = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.k = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.l = function0;
    }

    public final void setOnExtractBackgroundBitmap$storyly_release(Function0<Bitmap> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.m = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$i$--V, reason: not valid java name */
    public static /* synthetic */ void m682instrumented$1$i$V(j jVar, float f2, View view) {
        Callback.onClick_enter(view);
        try {
            a(jVar, f2, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$j$--V, reason: not valid java name */
    public static /* synthetic */ void m681instrumented$0$j$V(View view) {
        Callback.onClick_enter(view);
        try {
            m683setupSingleResultLayout$lambda14(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$i$--V, reason: not valid java name */
    public static /* synthetic */ void m680instrumented$0$i$V(j jVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(jVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m679xaf88987c(j jVar, View view) {
        Callback.onClick_enter(view);
        try {
            b(jVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final class a0 extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setMinLines(2);
            appCompatTextView.setMaxLines(2);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setHorizontallyScrolling(false);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<Handler> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(this.a.getMainLooper());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-comment-results", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setId(View.generateViewId());
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            return frameLayout;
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
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            j.this.getPopupEditTextView().clearFocus();
        }

        public i() {
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.j$j, reason: collision with other inner class name */
    public static final class RunnableC0200j implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            j.this.getOnUserInteractionEnded$storyly_release().invoke();
        }

        public RunnableC0200j() {
        }
    }

    public static final class m extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            linearLayout.setGravity(17);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class n extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class o extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setMaxLines(1);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class p extends Lambda implements Function0<com.appsamurai.storyly.util.ui.blur.c> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.blur.c invoke() {
            return new com.appsamurai.storyly.util.ui.blur.c(this.a, null, 0, 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class q extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setVisibility(8);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class r extends Lambda implements Function0<com.appsamurai.storyly.util.ui.i> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ j b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.i invoke() {
            com.appsamurai.storyly.util.ui.i iVar = new com.appsamurai.storyly.util.ui.i(this.a);
            j jVar = this.b;
            iVar.setId(View.generateViewId());
            iVar.setMinLines(2);
            iVar.setMaxLines(jVar.G);
            iVar.setGravity(BadgeDrawable.TOP_START);
            iVar.setTextAlignment(1);
            iVar.setIncludeFontPadding(false);
            iVar.setHorizontallyScrolling(false);
            com.appsamurai.storyly.util.e.a(iVar);
            iVar.setCursorVisible(true);
            iVar.setFocusable(true);
            iVar.setFocusableInTouchMode(true);
            iVar.setImeOptions(1073741824);
            iVar.setInputType(131073);
            return iVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Context context, j jVar) {
            super(0);
            this.a = context;
            this.b = jVar;
        }
    }

    public static final class s extends Lambda implements Function0<com.appsamurai.storyly.util.ui.j> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.j invoke() {
            com.appsamurai.storyly.util.ui.j jVar = new com.appsamurai.storyly.util.ui.j(this.a);
            jVar.setId(View.generateViewId());
            jVar.setScrollable(false);
            jVar.setFillViewport(true);
            jVar.setVerticalScrollBarEnabled(false);
            jVar.setHorizontalScrollBarEnabled(false);
            jVar.setOverScrollMode(2);
            com.appsamurai.storyly.util.ui.n.b(jVar);
            return jVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class t extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setId(View.generateViewId());
            frameLayout.setVisibility(8);
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class u extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setId(View.generateViewId());
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class v extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setMinLines(1);
            appCompatTextView.setMaxLines(2);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setHorizontallyScrolling(false);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class w extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.setVisibility(8);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class x extends Lambda implements Function1<Boolean, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (bool.booleanValue() && j.this.getPopupView().getVisibility() == 0) {
                j.a(j.this);
            }
            return Unit.INSTANCE;
        }

        public x() {
            super(1);
        }
    }
}
