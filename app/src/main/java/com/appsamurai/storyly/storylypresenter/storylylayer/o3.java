package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.ColorUtils;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class o3 extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public com.appsamurai.storyly.data.c1 j;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> k;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> l;
    public AnimatorSet m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f96o;
    public final Lazy p;

    public final class a implements View.OnTouchListener {
        public final GestureDetector a;
        public final /* synthetic */ o3 b;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.o3$a$a, reason: collision with other inner class name */
        public final class C0201a extends GestureDetector.SimpleOnGestureListener {
            public final /* synthetic */ a a;

            public C0201a(a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "");
                this.a = aVar;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent, "");
                Intrinsics.checkNotNullParameter(motionEvent2, "");
                float y = motionEvent2.getY() - motionEvent.getY();
                if (Math.abs(motionEvent2.getX() - motionEvent.getX()) >= Math.abs(y) || Math.abs(y) <= 30.0f || y >= 0.0f) {
                    return true;
                }
                this.a.b.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.E, this.a.b.getStorylyLayerItem$storyly_release(), null, null, null);
                o3 o3Var = this.a.b;
                a.C0196a.a(o3Var, o3Var.getStorylyLayerItem$storyly_release(), null, null, 6, null);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                this.a.b.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.E, this.a.b.getStorylyLayerItem$storyly_release(), null, null, null);
                o3 o3Var = this.a.b;
                a.C0196a.a(o3Var, o3Var.getStorylyLayerItem$storyly_release(), null, null, 6, null);
                return super.onSingleTapConfirmed(motionEvent);
            }
        }

        public a(o3 o3Var) {
            Intrinsics.checkNotNullParameter(o3Var, "");
            this.b = o3Var;
            this.a = new GestureDetector(o3Var.getContext(), new C0201a(this));
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            this.a.onTouchEvent(motionEvent);
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.n = LazyKt.lazy(new d(context));
        this.f96o = LazyKt.lazy(new c(context));
        this.p = LazyKt.lazy(new b(context));
    }

    private final AppCompatButton getActionButton() {
        return (AppCompatButton) this.p.getValue();
    }

    private final Drawable getEndDrawable() {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_swipe_button_action_bg);
        if (drawableColorUtilsCompanion == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) drawableColorUtilsCompanion;
        com.appsamurai.storyly.data.c1 c1Var = this.j;
        com.appsamurai.storyly.data.c1 c1Var2 = null;
        if (c1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var = null;
        }
        gradientDrawable.setColor(c1Var.c.a);
        com.appsamurai.storyly.data.c1 c1Var3 = this.j;
        if (c1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            c1Var2 = c1Var3;
        }
        com.appsamurai.storyly.data.f fVar = c1Var2.d;
        if (fVar == null) {
            fVar = new com.appsamurai.storyly.data.f(ColorUtils.FlutterError(com.appsamurai.storyly.util.g.a(c1Var2.a(), 0.25f), c1Var2.c.a, 0.5f));
        }
        gradientDrawable.setStroke(4, fVar.a);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getImageView() {
        return (ImageView) this.f96o.getValue();
    }

    private final Drawable getStartDrawable() {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_swipe_button_action_bg);
        if (drawableColorUtilsCompanion == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        }
        GradientDrawable gradientDrawable = (GradientDrawable) drawableColorUtilsCompanion;
        com.appsamurai.storyly.data.c1 c1Var = this.j;
        com.appsamurai.storyly.data.c1 c1Var2 = null;
        if (c1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var = null;
        }
        gradientDrawable.setColor(com.appsamurai.storyly.util.g.a(c1Var.a(), 0.15f));
        com.appsamurai.storyly.data.c1 c1Var3 = this.j;
        if (c1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            c1Var2 = c1Var3;
        }
        gradientDrawable.setStroke(4, com.appsamurai.storyly.util.g.a(c1Var2.c.a, 0.5f));
        return gradientDrawable;
    }

    private final LinearLayout getSwipeActionView() {
        return (LinearLayout) this.n.getValue();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        i();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        i();
        removeAllViews();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.k;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.l;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        getImageView().setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getActionButton(), "translationY", 0.0f, -12.5f);
        objectAnimatorOfFloat.setStartDelay(600L);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{getStartDrawable(), getEndDrawable()});
        getActionButton().setBackground(transitionDrawable);
        com.appsamurai.storyly.data.c1 c1Var = this.j;
        com.appsamurai.storyly.data.c1 c1Var2 = null;
        if (c1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var = null;
        }
        int iA = c1Var.a();
        com.appsamurai.storyly.data.c1 c1Var3 = this.j;
        if (c1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            c1Var2 = c1Var3;
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(getActionButton(), "textColor", c1Var2.c.a, iA);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        objectAnimatorOfInt.setStartDelay(600L);
        objectAnimatorOfInt.setDuration(600L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getImageView(), "translationY", getSafeFrame$storyly_release().a() * 0.01f, -5.0f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setStartDelay(600L);
        objectAnimatorOfFloat2.addListener(new q3(transitionDrawable, this));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getImageView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(600L);
        objectAnimatorOfFloat3.setDuration(600L);
        objectAnimatorOfFloat3.addListener(new p3(this));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getImageView(), "translationY", -5.0f, (float) (((double) (getSafeFrame$storyly_release().a() * 0.01f)) * 0.9d));
        objectAnimatorOfFloat4.setDuration(600L);
        objectAnimatorOfFloat4.setRepeatMode(2);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getImageView(), "scaleY", 1.0f, 0.7f);
        objectAnimatorOfFloat5.setDuration(600L);
        objectAnimatorOfFloat5.setRepeatMode(2);
        objectAnimatorOfFloat5.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getImageView(), "scaleX", 1.0f, 1.15f);
        objectAnimatorOfFloat6.setDuration(600L);
        objectAnimatorOfFloat6.setRepeatMode(2);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2);
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfInt);
        animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat2).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat);
        animatorSet.start();
        Unit unit = Unit.INSTANCE;
        this.m = animatorSet;
    }

    public final void i() {
        ArrayList<Animator> childAnimations;
        AnimatorSet animatorSet = this.m;
        if (animatorSet != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).removeAllListeners();
            }
        }
        AnimatorSet animatorSet2 = this.m;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = this.m;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.c1 c1Var = p0Var instanceof com.appsamurai.storyly.data.c1 ? (com.appsamurai.storyly.data.c1) p0Var : null;
        if (c1Var == null) {
            return;
        }
        this.j = c1Var;
        setStorylyLayerItem$storyly_release(q0Var);
        getOnLayerLoad$storyly_release().invoke();
        setImportantForAccessibility(1);
        com.appsamurai.storyly.data.c1 c1Var2 = this.j;
        if (c1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var2 = null;
        }
        String strA = c1Var2.a;
        if (strA.length() == 0) {
            strA = this.i.a(R.string.st_desc_swipeup, (2 & 2) != 0 ? new Object[0] : null);
        }
        setContentDescription(strA);
        com.appsamurai.storyly.util.ui.n.a(this, new com.appsamurai.storyly.util.ui.c(getActionButton()));
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        View.OnTouchListener aVar = new a(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        setLayoutParams(layoutParams);
        addView(getSwipeActionView(), new LinearLayout.LayoutParams(-1, -2));
        int iA = (int) (fVar.a() * 0.065f);
        int i = iA / 2;
        float f = i;
        ImageView imageView = getImageView();
        imageView.clearColorFilter();
        com.appsamurai.storyly.data.c1 c1Var = this.j;
        com.appsamurai.storyly.data.c1 c1Var2 = null;
        if (c1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var = null;
        }
        imageView.setColorFilter(c1Var.c.a, PorterDuff.Mode.MULTIPLY);
        imageView.setOnTouchListener(aVar);
        AppCompatButton actionButton = getActionButton();
        actionButton.setTextSize(0, f * 0.75f);
        com.appsamurai.storyly.data.c1 c1Var3 = this.j;
        if (c1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var3 = null;
        }
        actionButton.setText(c1Var3.a);
        actionButton.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.c1 c1Var4 = this.j;
        if (c1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var4 = null;
        }
        boolean z = c1Var4.f;
        com.appsamurai.storyly.data.c1 c1Var5 = this.j;
        if (c1Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c1Var5 = null;
        }
        com.appsamurai.storyly.util.d.a(actionButton, z, c1Var5.g);
        actionButton.setOnTouchListener(aVar);
        com.appsamurai.storyly.data.c1 c1Var6 = this.j;
        if (c1Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            c1Var2 = c1Var6;
        }
        actionButton.setTextColor(c1Var2.c.a);
        actionButton.setBackground(getStartDrawable());
        actionButton.setPadding(i, 0, i, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, (int) getContext().getResources().getDimension(R.dimen.st_swipe_action_button_image_height));
        layoutParams2.topMargin = (int) (fVar.a() * 0.01f);
        layoutParams2.gravity = 1;
        getSwipeActionView().addView(getImageView(), layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, iA);
        layoutParams3.gravity = 1;
        layoutParams3.leftMargin = (int) (fVar.b() * 0.05f);
        layoutParams3.rightMargin = (int) (fVar.b() * 0.05f);
        layoutParams3.topMargin = (int) (fVar.a() * 0.01f);
        layoutParams3.bottomMargin = (int) (fVar.a() * 0.02f);
        getSwipeActionView().addView(getActionButton(), layoutParams3);
    }

    public static final class b extends Lambda implements Function0<AppCompatButton> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatButton invoke() {
            AppCompatButton appCompatButton = new AppCompatButton(this.a);
            appCompatButton.setAllCaps(false);
            appCompatButton.setSingleLine(true);
            appCompatButton.setGravity(17);
            appCompatButton.setTextAlignment(4);
            appCompatButton.setEllipsize(TextUtils.TruncateAt.END);
            appCompatButton.setImportantForAccessibility(2);
            appCompatButton.setContentDescription(null);
            appCompatButton.setElevation(0.0f);
            return appCompatButton;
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
            imageView.setAdjustViewBounds(true);
            imageView.setImageResource(R.drawable.st_swipe_up_single_arrow_up);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setClickable(false);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.l = function5;
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.k = function3;
    }
}
