package com.appsamurai.storyly.verticalfeed.group;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class e1 {
    public static final /* synthetic */ KProperty<Object>[] h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(e1.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(e1.class, "storylyCurrentIndex", "getStorylyCurrentIndex()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final StorylyVerticalFeedConfig b;
    public final com.appsamurai.storyly.localization.a c;
    public com.appsamurai.storyly.databinding.d d;
    public final ReadWriteProperty e;
    public final ReadWriteProperty f;
    public Function0<Unit> g;

    public static final class a extends ObservableProperty<com.appsamurai.storyly.data.i0> {
        public final /* synthetic */ e1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, e1 e1Var) {
            super(null);
            this.a = e1Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.i0 i0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (i0Var2 != null) {
                e1 e1Var = this.a;
                e1Var.c();
                e1Var.b();
            }
        }
    }

    public static final class b extends ObservableProperty<Integer> {
        public final /* synthetic */ e1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, e1 e1Var) {
            super(null);
            this.a = e1Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            List<com.appsamurai.storyly.data.m0> list;
            Intrinsics.checkNotNullParameter(kProperty, "");
            e1 e1Var = this.a;
            com.appsamurai.storyly.data.i0 i0VarA = e1Var.a();
            int size = (i0VarA == null || (list = i0VarA.f) == null) ? 0 : list.size();
            LinearLayout linearLayout = e1Var.d.c;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            linearLayout.setVisibility(size > 1 ? 0 : 8);
            TextView textView = e1Var.d.d;
            Context context = e1Var.a.getContext();
            int i = R.string.reels_header_indicator;
            Object[] objArr = new Object[2];
            Integer num3 = (Integer) e1Var.f.getValue(e1Var, e1.h[1]);
            objArr[0] = num3 == null ? null : Integer.valueOf(num3.intValue() + 1);
            objArr[1] = Integer.valueOf(size);
            textView.setText(context.getString(i, objArr));
            com.appsamurai.storyly.databinding.d dVar = e1Var.d;
            LinearLayout linearLayout2 = dVar.c;
            LinearLayout linearLayout3 = dVar.f;
            Intrinsics.checkNotNullExpressionValue(linearLayout3, "");
            linearLayout2.setBackground(com.appsamurai.storyly.util.ui.b.a(linearLayout3, Color.parseColor("#33000000"), com.appsamurai.storyly.util.o.a(12), null, 0, 12));
        }
    }

    public e1(ViewGroup viewGroup, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = viewGroup;
        this.b = storylyVerticalFeedConfig;
        this.c = aVar;
        com.appsamurai.storyly.databinding.d dVarA = com.appsamurai.storyly.databinding.d.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(dVarA, "");
        this.d = dVarA;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new a(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.f = new b(null, this);
        viewGroup.addView(this.d.a());
    }

    public final com.appsamurai.storyly.data.i0 a() {
        return (com.appsamurai.storyly.data.i0) this.e.getValue(this, h[0]);
    }

    public final void b() {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(this.a.getContext(), R.drawable.st_close);
        ImageView imageView = this.d.b;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        imageView.setVisibility(this.b.getStory().isCloseButtonVisible$storyly_release() ? 0 : 8);
        ImageView imageView2 = this.d.b;
        Drawable closeButtonIcon$storyly_release = this.b.getStory().getCloseButtonIcon$storyly_release();
        if (closeButtonIcon$storyly_release != null) {
            drawableColorUtilsCompanion = closeButtonIcon$storyly_release;
        }
        imageView2.setImageDrawable(drawableColorUtilsCompanion);
        this.d.b.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.group.e1$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e1.m710instrumented$0$b$V(this.f$0, view);
            }
        });
    }

    public final void c() {
        com.appsamurai.storyly.data.i0 i0VarA = a();
        boolean z = (i0VarA == null ? null : i0VarA.g) == StoryGroupType.Ad;
        com.appsamurai.storyly.data.i0 i0VarA2 = a();
        final com.appsamurai.storyly.data.a0 a0Var = i0VarA2 == null ? null : i0VarA2.f43o;
        this.d.g.setTypeface(this.b.getStory().getTitleTypeface$storyly_release());
        LinearLayout linearLayout = this.d.f;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        linearLayout.setVisibility((z || a0Var != null) ? 0 : 8);
        if (z) {
            this.d.g.setText(this.c.a(R.string.sponsored_text, (2 & 2) != 0 ? new Object[0] : null));
            return;
        }
        if (a0Var == null) {
            return;
        }
        this.d.g.setText(a0Var.a);
        this.d.e.setVisibility(0);
        LinearLayout linearLayout2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
        linearLayout2.setBackground(com.appsamurai.storyly.util.ui.b.a(linearLayout2, Color.parseColor("#33000000"), com.appsamurai.storyly.util.o.a(12), null, 0, 12));
        this.d.f.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.group.e1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e1.m711instrumented$0$c$V(this.f$0, a0Var, view);
            }
        });
    }

    public static final void a(e1 e1Var, View view) {
        Intrinsics.checkNotNullParameter(e1Var, "");
        Function0<Unit> function0 = e1Var.g;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            function0 = null;
        }
        function0.invoke();
    }

    public static final void a(e1 e1Var, com.appsamurai.storyly.data.a0 a0Var, View view) {
        Intrinsics.checkNotNullParameter(e1Var, "");
        Context context = e1Var.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        new com.appsamurai.storyly.storylypresenter.sponsored.a(context, e1Var.b, a0Var).show();
    }

    public static final void a(e1 e1Var) {
        Intrinsics.checkNotNullParameter(e1Var, "");
        Intrinsics.checkNotNullParameter(com.appsamurai.storyly.verticalfeed.core.a.HIDE, "");
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public final void a(boolean z) {
        if (z) {
            LinearLayout linearLayout = this.d.a;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            c(linearLayout);
        } else {
            LinearLayout linearLayout2 = this.d.a;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            b(linearLayout2);
        }
    }

    public static final void b(e1 e1Var, View view) {
        Intrinsics.checkNotNullParameter(e1Var, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(com.appsamurai.storyly.verticalfeed.core.a.SHOW, "");
        view.setVisibility(0);
    }

    public final void b(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.e1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                e1.a(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.e1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                e1.a(view);
            }
        });
    }

    public final void c(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.e1$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                e1.b(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$c$--V, reason: not valid java name */
    public static /* synthetic */ void m711instrumented$0$c$V(e1 e1Var, com.appsamurai.storyly.data.a0 a0Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(e1Var, a0Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$b$--V, reason: not valid java name */
    public static /* synthetic */ void m710instrumented$0$b$V(e1 e1Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(e1Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
