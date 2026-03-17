package com.appsamurai.storyly.verticalfeed.group;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.dynatrace.android.callback.Callback;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class h1 {
    public static final /* synthetic */ KProperty<Object>[] i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(h1.class, "strGroupItem", "getStrGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0))};
    public final ViewGroup a;
    public final StorylyVerticalFeedConfig b;
    public com.appsamurai.storyly.databinding.g c;
    public final Lazy d;
    public Boolean e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public final ReadWriteProperty h;

    public static final class a extends Lambda implements Function0<SharedPreferences> {
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return h1.this.a.getContext().getSharedPreferences("vertical-feed-liked-state", 0);
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends ObservableProperty<com.appsamurai.storyly.data.i0> {
        public final /* synthetic */ h1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, h1 h1Var) {
            super(null);
            this.a = h1Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.i0 i0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.data.i0 i0Var3 = i0Var2;
            if (i0Var3 != null) {
                this.a.a(i0Var3);
            }
        }
    }

    public h1(ViewGroup viewGroup, StorylyVerticalFeedConfig storylyVerticalFeedConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        this.a = viewGroup;
        this.b = storylyVerticalFeedConfig;
        com.appsamurai.storyly.databinding.g gVarA = com.appsamurai.storyly.databinding.g.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(gVarA, "");
        this.c = gVarA;
        this.d = LazyKt.lazy(new a());
        Delegates delegates = Delegates.INSTANCE;
        this.h = new b(null, this);
        viewGroup.addView(this.c.a());
    }

    public static final void a(h1 h1Var) {
        Intrinsics.checkNotNullParameter(h1Var, "");
    }

    public static final void b(h1 h1Var, View view) {
        Intrinsics.checkNotNullParameter(h1Var, "");
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(0);
    }

    public final SharedPreferences a() {
        return (SharedPreferences) this.d.getValue();
    }

    public final void c(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.h1$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                h1.b(this.f$0, view);
            }
        });
    }

    public static final void a(h1 h1Var, View view) {
        Intrinsics.checkNotNullParameter(h1Var, "");
        Function0<Unit> function0 = h1Var.f;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            function0 = null;
        }
        function0.invoke();
    }

    public final void b(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.h1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                h1.a(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.h1$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                h1.a(view);
            }
        });
    }

    public final void a(final com.appsamurai.storyly.data.i0 i0Var) {
        ShareType shareType;
        com.appsamurai.storyly.data.m0 m0Var = i0Var.w;
        if (m0Var == null) {
            return;
        }
        String str = i0Var.a;
        Boolean boolValueOf = a().contains(str) ? Boolean.valueOf(a().getBoolean(str, false)) : null;
        this.e = boolValueOf;
        this.c.e.setAlpha(Intrinsics.areEqual(boolValueOf, Boolean.TRUE) ? 1.0f : 0.0f);
        LinearLayout linearLayout = this.c.b;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        linearLayout.setVisibility(this.b.getVerticalFeedStyling$storyly_release().getIsLikeButtonVisible() ? 0 : 8);
        LinearLayout linearLayout2 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
        linearLayout2.setVisibility((!this.b.getVerticalFeedStyling$storyly_release().getIsShareButtonVisible() || (shareType = m0Var.h) == ShareType.Disabled || shareType == null) ? 8 : 0);
        FrameLayout frameLayout = this.c.a;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        frameLayout.setVisibility((this.b.getVerticalFeedStyling$storyly_release().getIsLikeButtonVisible() || this.b.getVerticalFeedStyling$storyly_release().getIsShareButtonVisible()) ? 0 : 8);
        this.c.f.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.group.h1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h1.m714instrumented$0$a$Lcomappsamuraistorylydatai0V(this.f$0, view);
            }
        });
        this.c.b.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.group.h1$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h1.m715instrumented$1$a$Lcomappsamuraistorylydatai0V(this.f$0, i0Var, view);
            }
        });
        Drawable shareButtonIcon$storyly_release = this.b.getVerticalFeedStyling$storyly_release().getShareButtonIcon$storyly_release();
        if (shareButtonIcon$storyly_release != null) {
            this.c.h.setImageDrawable(shareButtonIcon$storyly_release);
        }
        Drawable likeButtonIcon = this.b.getVerticalFeedStyling$storyly_release().getLikeButtonIcon();
        if (likeButtonIcon != null) {
            this.c.d.setImageDrawable(likeButtonIcon);
        }
        long j = i0Var.r;
        long j2 = i0Var.s;
        this.c.c.setVisibility(j >= 10 ? 0 : 8);
        this.c.g.setVisibility(j2 < 10 ? 8 : 0);
        this.c.g.setText(com.appsamurai.storyly.util.l.a(i0Var.s));
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public final void a(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.c.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            c(frameLayout);
        } else {
            FrameLayout frameLayout2 = this.c.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            b(frameLayout2);
        }
    }

    public static final void a(h1 h1Var, com.appsamurai.storyly.data.i0 i0Var, View view) {
        Intrinsics.checkNotNullParameter(h1Var, "");
        Intrinsics.checkNotNullParameter(i0Var, "");
        ImageView imageView = h1Var.c.e;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        Boolean bool = h1Var.e;
        Boolean bool2 = Boolean.TRUE;
        float[] fArr = Intrinsics.areEqual(bool, bool2) ? new float[]{1.0f, 0.0f} : new float[]{0.0f, 1.2f, 1.0f};
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleX", Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleY", Arrays.copyOf(fArr, fArr.length));
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", Arrays.copyOf(Intrinsics.areEqual(h1Var.e, bool2) ? new float[]{1.0f, 0.0f} : new float[]{0.0f, 1.0f}, 2));
        objectAnimatorOfFloat3.setDuration(400L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
        if (Intrinsics.areEqual(h1Var.e, bool2)) {
            String str = i0Var.a;
            SharedPreferences sharedPreferencesA = h1Var.a();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, "");
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
            editorEdit.putBoolean(str, false);
            editorEdit.apply();
            h1Var.e = Boolean.FALSE;
            return;
        }
        String str2 = i0Var.a;
        SharedPreferences sharedPreferencesA2 = h1Var.a();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA2, "");
        SharedPreferences.Editor editorEdit2 = sharedPreferencesA2.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit2, "");
        editorEdit2.putBoolean(str2, true);
        editorEdit2.apply();
        if (h1Var.e == null) {
            Function0<Unit> function0 = h1Var.g;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }
        h1Var.e = bool2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$a$-Lcom-appsamurai-storyly-data-i0--V, reason: not valid java name */
    public static /* synthetic */ void m715instrumented$1$a$Lcomappsamuraistorylydatai0V(h1 h1Var, com.appsamurai.storyly.data.i0 i0Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(h1Var, i0Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-data-i0--V, reason: not valid java name */
    public static /* synthetic */ void m714instrumented$0$a$Lcomappsamuraistorylydatai0V(h1 h1Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(h1Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
