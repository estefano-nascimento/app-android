package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class n3 extends b3 {
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f95o;
    public com.appsamurai.storyly.data.a1 p;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> q;
    public Function0<Unit> r;
    public Function0<Unit> s;
    public final Lazy t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.j = LazyKt.lazy(new f(context));
        this.k = LazyKt.lazy(new a(context));
        this.l = LazyKt.lazy(new h(context));
        this.m = LazyKt.lazy(new g(context, this));
        this.n = LazyKt.lazy(new d(context, this));
        this.f95o = LazyKt.lazy(new e(context));
        this.t = LazyKt.lazy(new i(context));
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    public static final void b(n3 n3Var, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(n3Var, "");
        com.appsamurai.storyly.util.ui.slider.a ratingSlider = n3Var.getRatingSlider();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        ratingSlider.setProgress(((Float) animatedValue).floatValue());
    }

    private final int getAverage() {
        Integer numB = b(getStorylyLayerItem$storyly_release().i);
        com.appsamurai.storyly.data.a1 a1Var = null;
        if (numB == null) {
            com.appsamurai.storyly.data.a1 a1Var2 = this.p;
            if (a1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                a1Var = a1Var2;
            }
            return a1Var.d;
        }
        int iIntValue = numB.intValue();
        com.appsamurai.storyly.data.a1 a1Var3 = this.p;
        if (a1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var3 = null;
        }
        int i2 = a1Var3.d;
        com.appsamurai.storyly.data.a1 a1Var4 = this.p;
        if (a1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var4 = null;
        }
        double d2 = (i2 * a1Var4.e) + iIntValue;
        com.appsamurai.storyly.data.a1 a1Var5 = this.p;
        if (a1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            a1Var = a1Var5;
        }
        return MathKt.roundToInt(d2 / (((double) a1Var.e) + 1.0d));
    }

    private final RelativeLayout getContainer() {
        return (RelativeLayout) this.k.getValue();
    }

    private final View getRatingAnimationView() {
        return (View) this.n.getValue();
    }

    private final RelativeLayout getRatingAverageView() {
        return (RelativeLayout) this.f95o.getValue();
    }

    private final SharedPreferences getRatingSharedPreferences() {
        return (SharedPreferences) this.j.getValue();
    }

    private final com.appsamurai.storyly.util.ui.slider.a getRatingSlider() {
        return (com.appsamurai.storyly.util.ui.slider.a) this.m.getValue();
    }

    private final TextView getRatingTitle() {
        return (TextView) this.l.getValue();
    }

    private final RelativeLayout getRatingView() {
        return (RelativeLayout) this.t.getValue();
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.a1 a1Var = null;
        com.appsamurai.storyly.data.a1 a1Var2 = p0Var instanceof com.appsamurai.storyly.data.a1 ? (com.appsamurai.storyly.data.a1) p0Var : null;
        if (a1Var2 == null) {
            return;
        }
        this.p = a1Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        TextView ratingTitle = getRatingTitle();
        com.appsamurai.storyly.data.a1 a1Var3 = this.p;
        if (a1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var3 = null;
        }
        com.appsamurai.storyly.data.f fVar = a1Var3.i;
        if (fVar == null) {
            fVar = Intrinsics.areEqual(a1Var3.b, "Dark") ? new com.appsamurai.storyly.data.f(-1) : com.appsamurai.storyly.config.styling.a.COLOR_262626.b();
        }
        ratingTitle.setTextColor(fVar.a);
        TextView ratingTitle2 = getRatingTitle();
        com.appsamurai.storyly.data.a1 a1Var4 = this.p;
        if (a1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var4 = null;
        }
        ratingTitle2.setText(a1Var4.a);
        TextView ratingTitle3 = getRatingTitle();
        float dimension = getContext().getResources().getDimension(R.dimen.st_rating_title_initial_text_size);
        com.appsamurai.storyly.data.a1 a1Var5 = this.p;
        if (a1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var5 = null;
        }
        ratingTitle3.setTextSize(0, dimension + (a1Var5.f * getContext().getResources().getDimension(R.dimen.st_rating_title_scale_text_size_step)));
        getRatingTitle().setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        TextView ratingTitle4 = getRatingTitle();
        com.appsamurai.storyly.data.a1 a1Var6 = this.p;
        if (a1Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var6 = null;
        }
        boolean z = a1Var6.m;
        com.appsamurai.storyly.data.a1 a1Var7 = this.p;
        if (a1Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var7 = null;
        }
        com.appsamurai.storyly.util.d.a(ratingTitle4, z, a1Var7.n);
        getRatingSlider().setDegree(q0Var.h);
        com.appsamurai.storyly.util.ui.slider.a ratingSlider = getRatingSlider();
        com.appsamurai.storyly.data.a1 a1Var8 = this.p;
        if (a1Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            a1Var = a1Var8;
        }
        ratingSlider.setEmoji(a1Var.c);
        getRatingSlider().setProgress(0.0f);
        getRatingSlider().setAverageProgressValue(getAverage());
        getRatingSlider().setStartTrackingListener(new b());
        getRatingSlider().setStopTrackingListener(new c());
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        getRatingSlider().clearAnimation();
        com.appsamurai.storyly.util.ui.slider.a ratingSlider = getRatingSlider();
        ratingSlider.i = true;
        ratingSlider.invalidate();
        getRatingAverageView().removeAllViews();
        getRatingAnimationView().setVisibility(8);
        removeAllViews();
        getRatingView().removeAllViews();
        getContainer().removeAllViews();
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.r;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.q;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        if (b(getStorylyLayerItem$storyly_release().i) == null) {
            getRatingSlider().setUserSeekable(true);
            i();
        }
    }

    public final void i() {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setFloatValues(0.0f, 0.25f);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.n3$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                n3.b(this.f$0, valueAnimator2);
            }
        });
        valueAnimator.setInterpolator(new DecelerateInterpolator());
        valueAnimator.setDuration(300L);
        valueAnimator.setStartDelay(300L);
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setFloatValues(0.25f, 0.0f);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.n3$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                n3.a(this.f$0, valueAnimator3);
            }
        });
        valueAnimator2.setInterpolator(new DecelerateInterpolator());
        valueAnimator2.setDuration(300L);
        valueAnimator2.setStartDelay(600L);
        arrayList.add(valueAnimator);
        arrayList.add(valueAnimator2);
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public static final void b(n3 n3Var) {
        n3Var.getRatingSlider().setUserSeekable(false);
        int iRoundToInt = MathKt.roundToInt((float) Math.ceil(n3Var.getRatingSlider().getProgress() * 100.0f));
        String str = n3Var.getStorylyLayerItem$storyly_release().i;
        SharedPreferences ratingSharedPreferences = n3Var.getRatingSharedPreferences();
        Intrinsics.checkNotNullExpressionValue(ratingSharedPreferences, "");
        SharedPreferences.Editor editorEdit = ratingSharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putInt(str, iRoundToInt);
        editorEdit.apply();
        com.appsamurai.storyly.data.a1 a1Var = n3Var.p;
        if (a1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var = null;
        }
        if (a1Var.p) {
            n3Var.a(n3Var.getAverage());
        }
        Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = n3Var.getOnUserReaction$storyly_release();
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.A;
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = n3Var.getStorylyLayerItem$storyly_release();
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = n3Var.getStorylyLayerItem$storyly_release();
        StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, iRoundToInt);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", String.valueOf(iRoundToInt));
        Unit unit = Unit.INSTANCE;
        onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        fVar.a();
        addView(getRatingView(), new FrameLayout.LayoutParams(-1, -2));
        com.appsamurai.storyly.data.a1 a1Var = this.p;
        com.appsamurai.storyly.data.a1 a1Var2 = null;
        if (a1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var = null;
        }
        float f2 = fB * (((a1Var.f * 4.0f) + 55.0f) / 100.0f);
        RelativeLayout container = getContainer();
        com.appsamurai.storyly.data.a1 a1Var3 = this.p;
        if (a1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            a1Var3 = null;
        }
        int i2 = (Intrinsics.areEqual(a1Var3.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_141414.b() : new com.appsamurai.storyly.data.f(-1)).a;
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i2);
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 15.0f, getContext().getResources().getDisplayMetrics()));
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.st_rating_background_border_initial_thickness);
            com.appsamurai.storyly.data.a1 a1Var4 = this.p;
            if (a1Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                a1Var4 = null;
            }
            com.appsamurai.storyly.data.f fVarB = a1Var4.l;
            if (fVarB == null) {
                fVarB = (Intrinsics.areEqual(a1Var4.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_3D3D3D : com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0).b();
            }
            gradientDrawable.setStroke(dimensionPixelSize, fVarB.a);
            Unit unit = Unit.INSTANCE;
            container.setBackground(gradientDrawable);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) getContext().getResources().getDimension(R.dimen.st_rating_tooltip_width), (int) getContext().getResources().getDimension(R.dimen.st_rating_tooltip_height));
            layoutParams.addRule(5, getRatingView().getId());
            layoutParams.addRule(3, getContainer().getId());
            layoutParams.topMargin = (int) (((double) getContext().getResources().getDimension(R.dimen.st_rating_tooltip_height)) * (-0.33d));
            getRatingView().addView(getRatingAverageView(), layoutParams);
            getRatingView().addView(getContainer(), new FrameLayout.LayoutParams(MathKt.roundToInt(f2), -2));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.leftMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_child_horizontal_margin);
            layoutParams2.rightMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_child_horizontal_margin);
            layoutParams2.topMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_child_vertical_margin);
            getContainer().addView(getRatingTitle(), layoutParams2);
            com.appsamurai.storyly.data.a1 a1Var5 = this.p;
            if (a1Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                a1Var5 = null;
            }
            if (!a1Var5.g) {
                getRatingTitle().setVisibility(8);
            }
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams3.gravity = 0;
            ViewParent parent = getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null) {
                frameLayout.addView(getRatingAnimationView(), layoutParams3);
            }
            getRatingAnimationView().setVisibility(8);
            getRatingSlider().setSliderParticleSystem(getRatingAnimationView());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams4.addRule(9);
            layoutParams4.addRule(11);
            layoutParams4.addRule(3, getRatingTitle().getId());
            layoutParams4.topMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_child_vertical_margin);
            layoutParams4.bottomMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_child_vertical_margin);
            getContainer().addView(getRatingSlider(), layoutParams4);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(MathKt.roundToInt(f2), -2);
            setLayoutParams(layoutParams5);
            measure(0, 0);
            setLayoutParams(a(layoutParams5, (24 & 2) != 0 ? 0 : getStorylyLayerItem$storyly_release().a().x, (24 & 4) != 0 ? 0 : getStorylyLayerItem$storyly_release().a().y, (24 & 8) != 0 ? 0.0f : 0.0f, (24 & 16) != 0 ? 0.0f : 0.0f));
            getRatingAverageView().setVisibility(8);
            Integer numB = b(getStorylyLayerItem$storyly_release().i);
            com.appsamurai.storyly.data.a1 a1Var6 = this.p;
            if (a1Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                a1Var6 = null;
            }
            if (a1Var6.f37o || numB != null) {
                getRatingAnimationView().setVisibility(8);
                ViewParent parent2 = getParent();
                FrameLayout frameLayout2 = parent2 instanceof FrameLayout ? (FrameLayout) parent2 : null;
                if (frameLayout2 != null) {
                    frameLayout2.removeView(getRatingAnimationView());
                }
                getRatingSlider().setUserSeekable(false);
                com.appsamurai.storyly.util.ui.slider.a ratingSlider = getRatingSlider();
                com.appsamurai.storyly.data.a1 a1Var7 = this.p;
                if (a1Var7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    a1Var7 = null;
                }
                if (a1Var7.f37o) {
                    numB = Integer.valueOf(getAverage());
                }
                ratingSlider.setProgress(numB == null ? 0.0f : numB.intValue() / 100.0f);
                com.appsamurai.storyly.data.a1 a1Var8 = this.p;
                if (a1Var8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    a1Var2 = a1Var8;
                }
                if (a1Var2.p) {
                    a(getAverage());
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final Integer b(String str) {
        int i2 = getRatingSharedPreferences().getInt(str, -1);
        if (i2 == -1) {
            return null;
        }
        return Integer.valueOf(i2);
    }

    public final void a(int i2) {
        int i3;
        getRatingAverageView().removeAllViews();
        getRatingAverageView().setVisibility(0);
        getRatingAverageView().bringToFront();
        ViewGroup.LayoutParams layoutParams = getRatingAverageView().getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.leftMargin = (int) (((double) (((getLayoutParams().width - (getContext().getResources().getDimension(R.dimen.st_rating_child_horizontal_margin) * 2.0f)) * i2) / 100.0f)) + (((double) getContext().getResources().getDimension(R.dimen.st_rating_tooltip_width)) * (i2 <= 25 ? 0.1d : i2 >= 75 ? -0.9d : -0.5d)));
        }
        RelativeLayout ratingAverageView = getRatingAverageView();
        if (i2 <= 25) {
            i3 = R.drawable.st_tooltip_left;
        } else if (i2 >= 75) {
            i3 = R.drawable.st_tooltip_right;
        } else {
            i3 = R.drawable.st_tooltip;
        }
        ratingAverageView.setBackgroundResource(i3);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(11);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = (int) getContext().getResources().getDimension(R.dimen.st_rating_average_text_bottom_margin);
        TextView textView = new TextView(getContext());
        textView.setText(this.i.a(R.string.average_answer_text, (2 & 2) != 0 ? new Object[0] : null));
        textView.setMaxLines(1);
        textView.setGravity(17);
        textView.setTextAlignment(1);
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(0, textView.getContext().getResources().getDimension(R.dimen.st_rating_average_text_font_size));
        textView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        getRatingAverageView().addView(textView, layoutParams3);
    }

    public static final void a(n3 n3Var, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(n3Var, "");
        com.appsamurai.storyly.util.ui.slider.a ratingSlider = n3Var.getRatingSlider();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        ratingSlider.setProgress(((Float) animatedValue).floatValue());
    }

    public static final void a(n3 n3Var) {
        n3Var.getRatingAnimationView().setVisibility(0);
        n3Var.getRatingAnimationView().bringToFront();
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.q = function5;
    }

    public static final class a extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setId(View.generateViewId());
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            n3.this.getOnUserInteractionStarted$storyly_release().invoke();
            n3.a(n3.this);
            return Unit.INSTANCE;
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            n3.this.getOnUserInteractionEnded$storyly_release().invoke();
            n3.b(n3.this);
            return Unit.INSTANCE;
        }

        public c() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ n3 b;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            View view = new View(this.a);
            n3 n3Var = this.b;
            view.setId(View.generateViewId());
            view.setZ(n3Var.getZ());
            return view;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, n3 n3Var) {
            super(0);
            this.a = context;
            this.b = n3Var;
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

    public static final class f extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-rating-results", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<com.appsamurai.storyly.util.ui.slider.a> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ n3 b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.ui.slider.a invoke() {
            Context context = this.a;
            com.appsamurai.storyly.data.a1 a1Var = this.b.p;
            if (a1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                a1Var = null;
            }
            return new com.appsamurai.storyly.util.ui.slider.a(context, a1Var.f);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, n3 n3Var) {
            super(0);
            this.a = context;
            this.b = n3Var;
        }
    }

    public static final class h extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            textView.setId(View.generateViewId());
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setMaxLines(2);
            textView.setMinLines(2);
            textView.setHorizontallyScrolling(false);
            textView.setGravity(17);
            textView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(textView);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            relativeLayout.setClipChildren(false);
            relativeLayout.setClipToPadding(false);
            relativeLayout.setBackgroundColor(0);
            relativeLayout.setLayoutDirection(0);
            return relativeLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.r = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.s = function0;
    }
}
