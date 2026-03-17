package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.storylypresenter.storylylayer.l3;
import com.dynatrace.android.callback.Callback;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class l3 extends b3 {
    public static final /* synthetic */ int u = 0;
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public com.appsamurai.storyly.data.y0 j;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> k;
    public final long l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f90o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.l = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        this.m = LazyKt.lazy(f.a);
        this.n = LazyKt.lazy(new c(context, this));
        this.f90o = LazyKt.lazy(new a(context));
        this.p = LazyKt.lazy(new d(context));
        this.q = LazyKt.lazy(new b(context));
        this.r = LazyKt.lazy(new h(context, this));
        this.s = LazyKt.lazy(new e(context));
        this.t = LazyKt.lazy(new g(context));
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    public static final void b(l3 l3Var) {
        Intrinsics.checkNotNullParameter(l3Var, "");
        l3Var.getToolTipView().setPivotX(l3Var.getToolTipView().getWidth() / 2);
    }

    private final AppCompatTextView getCodeTextView() {
        return (AppCompatTextView) this.f90o.getValue();
    }

    private final ImageView getCopyImageView() {
        return (ImageView) this.q.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.storylylayer.g getPromoCodeView() {
        return (com.appsamurai.storyly.storylypresenter.storylylayer.g) this.n.getValue();
    }

    private final s3 getSeparatorLineView() {
        return (s3) this.p.getValue();
    }

    private final ImageView getToolTipArrowImageView() {
        return (ImageView) this.s.getValue();
    }

    private final Handler getToolTipHandler() {
        return (Handler) this.m.getValue();
    }

    private final AppCompatTextView getToolTipTextView() {
        return (AppCompatTextView) this.t.getValue();
    }

    private final RelativeLayout getToolTipView() {
        return (RelativeLayout) this.r.getValue();
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.y0 y0Var = p0Var instanceof com.appsamurai.storyly.data.y0 ? (com.appsamurai.storyly.data.y0) p0Var : null;
        if (y0Var == null) {
            return;
        }
        this.j = y0Var;
        setStorylyLayerItem$storyly_release(q0Var);
        AppCompatTextView codeTextView = getCodeTextView();
        com.appsamurai.storyly.data.y0 y0Var2 = this.j;
        if (y0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var2 = null;
        }
        codeTextView.setText(y0Var2.a);
        getCodeTextView().setGravity(1);
        getToolTipTextView().setText(this.i.a(R.string.st_promo_code_tooltip_copied_text, (2 & 2) != 0 ? new Object[0] : null));
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        ViewParent parent = getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            frameLayout.removeView(getToolTipView());
        }
        getToolTipView().removeAllViews();
        getPromoCodeView().removeAllViews();
        getToolTipHandler().removeCallbacksAndMessages(null);
        removeAllViews();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void f() {
        if (getToolTipView().getVisibility() == 0) {
            i();
        }
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.k;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void i() {
        final RelativeLayout toolTipView = getToolTipView();
        toolTipView.animate().cancel();
        toolTipView.animate().setDuration(400L).alpha(0.0f).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.l3$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                l3.a(toolTipView);
            }
        });
    }

    public final void j() {
        if (getToolTipView().getVisibility() == 0) {
            return;
        }
        getToolTipHandler().removeCallbacksAndMessages(null);
        RelativeLayout toolTipView = getToolTipView();
        toolTipView.setVisibility(0);
        toolTipView.setAlpha(0.0f);
        toolTipView.animate().cancel();
        toolTipView.animate().setDuration(300L).alpha(1.0f);
        getToolTipHandler().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.l3$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                l3.a(this.f$0);
            }
        }, this.l);
    }

    public static final class c extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylylayer.g> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ l3 b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.appsamurai.storyly.storylypresenter.storylylayer.g invoke() {
            com.appsamurai.storyly.storylypresenter.storylylayer.g gVar = new com.appsamurai.storyly.storylypresenter.storylylayer.g(this.a);
            final l3 l3Var = this.b;
            gVar.setId(View.generateViewId());
            gVar.setClipChildren(false);
            gVar.setClipToPadding(false);
            gVar.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.l3$c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l3.c.m685x10213e0f(l3Var, view);
                }
            });
            return gVar;
        }

        public static final void a(l3 l3Var, View view) {
            Intrinsics.checkNotNullParameter(l3Var, "");
            int i = l3.u;
            Context context = l3Var.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            com.appsamurai.storyly.data.y0 y0Var = l3Var.j;
            if (y0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                y0Var = null;
            }
            com.appsamurai.storyly.util.h.a(context, "promoCode", y0Var.a);
            l3Var.j();
            Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = l3Var.getOnUserReaction$storyly_release();
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.I;
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = l3Var.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = l3Var.getStorylyLayerItem$storyly_release();
            onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, Integer.MIN_VALUE), null, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Lcom-appsamurai-storyly-storylypresenter-storylylayer-g-, reason: not valid java name */
        public static /* synthetic */ void m685x10213e0f(l3 l3Var, View view) {
            Callback.onClick_enter(view);
            try {
                a(l3Var, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, l3 l3Var) {
            super(0);
            this.a = context;
            this.b = l3Var;
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        float fA = fVar.a();
        FrameLayout.LayoutParams layoutParamsA = a(new FrameLayout.LayoutParams(MathKt.roundToInt(fB * (getStorylyLayerItem$storyly_release().d / 100.0f)), MathKt.roundToInt((getStorylyLayerItem$storyly_release().e / 100.0f) * fA)), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d());
        setLayoutParams(layoutParamsA);
        com.appsamurai.storyly.data.y0 y0Var = this.j;
        if (y0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var = null;
        }
        Float f2 = y0Var.c;
        if (f2 == null) {
            fFloatValue = getStorylyLayerItem$storyly_release().e / 2.0f;
        } else {
            fFloatValue = f2.floatValue();
        }
        float f3 = (fFloatValue / 100.0f) * fA;
        int i = layoutParamsA.height;
        float f4 = (float) (((double) (i / 2)) * 0.4d);
        float f5 = i;
        int i2 = (int) ((f5 - f3) / 8.0f);
        float f6 = 0.03f * f5;
        float f7 = f5 / 6.0f;
        addView(getPromoCodeView(), new FrameLayout.LayoutParams(-1, -1));
        com.appsamurai.storyly.storylypresenter.storylylayer.g promoCodeView = getPromoCodeView();
        com.appsamurai.storyly.data.y0 y0Var2 = this.j;
        if (y0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var2 = null;
        }
        promoCodeView.a = y0Var2.a().a;
        getPromoCodeView().b = f6;
        com.appsamurai.storyly.storylypresenter.storylylayer.g promoCodeView2 = getPromoCodeView();
        com.appsamurai.storyly.data.y0 y0Var3 = this.j;
        if (y0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var3 = null;
        }
        promoCodeView2.c = y0Var3.b().a;
        getPromoCodeView().d = f4;
        getPromoCodeView().e = f7;
        int i3 = ((int) f7) + i2;
        getPromoCodeView().setPaddingRelative(i2, 0, i3, 0);
        com.appsamurai.storyly.storylypresenter.storylylayer.g promoCodeView3 = getPromoCodeView();
        View codeTextView = getCodeTextView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, MathKt.roundToInt(f3));
        layoutParams.addRule(20);
        layoutParams.addRule(16, getSeparatorLineView().getId());
        layoutParams.addRule(15);
        Unit unit = Unit.INSTANCE;
        promoCodeView3.addView(codeTextView, layoutParams);
        AppCompatTextView codeTextView2 = getCodeTextView();
        codeTextView2.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.y0 y0Var4 = this.j;
        if (y0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var4 = null;
        }
        boolean z = y0Var4.g;
        com.appsamurai.storyly.data.y0 y0Var5 = this.j;
        if (y0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var5 = null;
        }
        com.appsamurai.storyly.util.d.a(codeTextView2, z, y0Var5.h);
        com.appsamurai.storyly.data.y0 y0Var6 = this.j;
        if (y0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var6 = null;
        }
        codeTextView2.setTextColor(y0Var6.c().a);
        codeTextView2.setFirstBaselineToTopHeight(0);
        codeTextView2.setIncludeFontPadding(false);
        codeTextView2.setMaxLines(1);
        codeTextView2.setEllipsize(TextUtils.TruncateAt.END);
        codeTextView2.setGravity(17);
        codeTextView2.setTextSize(0, 0.75f * f3);
        int i4 = (int) f3;
        codeTextView2.setLineHeight(i4);
        codeTextView2.setPaddingRelative(i3, 0, i2, 0);
        Unit unit2 = Unit.INSTANCE;
        com.appsamurai.storyly.storylypresenter.storylylayer.g promoCodeView4 = getPromoCodeView();
        View separatorLineView = getSeparatorLineView();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) f6, -1);
        layoutParams2.addRule(16, getCopyImageView().getId());
        layoutParams2.setMarginEnd(i2);
        Unit unit3 = Unit.INSTANCE;
        promoCodeView4.addView(separatorLineView, layoutParams2);
        s3 separatorLineView2 = getSeparatorLineView();
        com.appsamurai.storyly.data.y0 y0Var7 = this.j;
        if (y0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var7 = null;
        }
        separatorLineView2.b = y0Var7.b().a;
        getSeparatorLineView().a = f6;
        com.appsamurai.storyly.storylypresenter.storylylayer.g promoCodeView5 = getPromoCodeView();
        View copyImageView = getCopyImageView();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i4, i4);
        layoutParams3.addRule(21);
        layoutParams3.addRule(15);
        Unit unit4 = Unit.INSTANCE;
        promoCodeView5.addView(copyImageView, layoutParams3);
        ImageView copyImageView2 = getCopyImageView();
        copyImageView2.setImageResource(R.drawable.st_promo_code_copy);
        copyImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Unit unit5 = Unit.INSTANCE;
        float f8 = 0.018f * fA;
        RelativeLayout toolTipView = getToolTipView();
        View toolTipTextView = getToolTipTextView();
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        Unit unit6 = Unit.INSTANCE;
        toolTipView.addView(toolTipTextView, layoutParams4);
        AppCompatTextView toolTipTextView2 = getToolTipTextView();
        toolTipTextView2.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.util.d.a(toolTipTextView2, false, false);
        com.appsamurai.storyly.data.y0 y0Var8 = this.j;
        if (y0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var8 = null;
        }
        toolTipTextView2.setTextColor(y0Var8.c().a);
        toolTipTextView2.setFirstBaselineToTopHeight(0);
        toolTipTextView2.setIncludeFontPadding(false);
        toolTipTextView2.setMaxLines(1);
        toolTipTextView2.setEllipsize(TextUtils.TruncateAt.END);
        toolTipTextView2.setTextSize(0, f8);
        int i5 = (int) (0.9f * f8);
        int i6 = (int) (0.5f * f8);
        toolTipTextView2.setPadding(i5, i6, i5, i6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        com.appsamurai.storyly.data.y0 y0Var9 = this.j;
        if (y0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var9 = null;
        }
        gradientDrawable.setColor(y0Var9.a().a);
        int i7 = (int) (0.1f * f8);
        com.appsamurai.storyly.data.y0 y0Var10 = this.j;
        if (y0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var10 = null;
        }
        gradientDrawable.setStroke(i7, y0Var10.b().a);
        gradientDrawable.setCornerRadii(new float[]{f8, f8, f8, f8, f8, f8, f8, f8});
        Unit unit7 = Unit.INSTANCE;
        toolTipTextView2.setBackground(gradientDrawable);
        Unit unit8 = Unit.INSTANCE;
        getToolTipTextView().measure(0, 0);
        RelativeLayout toolTipView2 = getToolTipView();
        View toolTipArrowImageView = getToolTipArrowImageView();
        int i8 = (int) (0.7f * f8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(i8, i8);
        layoutParams5.addRule(12);
        layoutParams5.addRule(14);
        Unit unit9 = Unit.INSTANCE;
        toolTipView2.addView(toolTipArrowImageView, layoutParams5);
        ImageView toolTipArrowImageView2 = getToolTipArrowImageView();
        toolTipArrowImageView2.setPadding(0, 0, 0, 0);
        com.appsamurai.storyly.data.y0 y0Var11 = this.j;
        if (y0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            y0Var11 = null;
        }
        toolTipArrowImageView2.setImageResource(Intrinsics.areEqual(y0Var11.b, "Dark") ? R.drawable.st_promo_code_arrow_dark : R.drawable.st_promo_code_arrow_light);
        toolTipArrowImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Unit unit10 = Unit.INSTANCE;
        int measuredHeight = getToolTipTextView().getMeasuredHeight() + (i8 - ((int) (0.15f * f8)));
        post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.l3$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                l3.b(this.f$0);
            }
        });
        getToolTipView().setPivotY(measuredHeight + (((fA * getStorylyLayerItem$storyly_release().e) / 100.0f) / 2.0f));
        getToolTipView().setRotation(getStorylyLayerItem$storyly_release().h);
        ViewParent parent = getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            RelativeLayout toolTipView3 = getToolTipView();
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(layoutParamsA.width, measuredHeight);
            layoutParams6.topMargin = (layoutParamsA.topMargin - measuredHeight) - ((int) (f8 * 0.2f));
            layoutParams6.leftMargin = layoutParamsA.leftMargin;
            layoutParams6.gravity = 0;
            Unit unit11 = Unit.INSTANCE;
            frameLayout.addView(toolTipView3, layoutParams6);
            Unit unit12 = Unit.INSTANCE;
        }
    }

    public static final void a(l3 l3Var) {
        Intrinsics.checkNotNullParameter(l3Var, "");
        l3Var.i();
    }

    public static final void a(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "");
        relativeLayout.setVisibility(8);
    }

    public static final class f extends Lambda implements Function0<Handler> {
        public static final f a = new f();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public f() {
            super(0);
        }
    }

    public static final class a extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setTextIsSelectable(false);
            return appCompatTextView;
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
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<s3> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final s3 invoke() {
            s3 s3Var = new s3(this.a);
            s3Var.setId(View.generateViewId());
            return s3Var;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setId(View.generateViewId());
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setTextIsSelectable(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ l3 b;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            l3 l3Var = this.b;
            relativeLayout.setId(View.generateViewId());
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.setAlpha(0.0f);
            relativeLayout.setVisibility(4);
            com.appsamurai.storyly.util.ui.n.b(relativeLayout);
            relativeLayout.setZ(l3Var.getZ());
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, l3 l3Var) {
            super(0);
            this.a = context;
            this.b = l3Var;
        }
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.k = function5;
    }
}
