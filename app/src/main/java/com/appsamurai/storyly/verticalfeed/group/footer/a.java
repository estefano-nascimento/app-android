package com.appsamurai.storyly.verticalfeed.group.footer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.group.g1;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] q = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyCurrentIndex", "getStorylyCurrentIndex()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final com.appsamurai.storyly.localization.a b;
    public final StorylyVerticalFeedConfig c;
    public com.appsamurai.storyly.verticalfeed.core.a d;
    public com.appsamurai.storyly.databinding.a e;
    public Function0<Unit> f;
    public Function1<? super Long, Unit> g;
    public Function0<Unit> h;
    public Function0<Unit> i;
    public Function1<? super Long, Unit> j;
    public Function2<? super Long, ? super Long, Unit> k;
    public i0 l;
    public final ReadWriteProperty m;
    public final ReadWriteProperty n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f112o;
    public final Lazy p;

    public static final class c extends ObservableProperty<m0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (m0Var2 != null) {
                this.a.b().c();
                a aVar = this.a;
                LinearLayout linearLayout = aVar.e.c;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                linearLayout.setVisibility(aVar.d() ? 0 : 8);
                LinearLayout linearLayout2 = aVar.e.d;
                Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
                linearLayout2.setVisibility(aVar.d() ^ true ? 0 : 8);
                TextView textView = aVar.e.e;
                i0 i0Var = aVar.l;
                textView.setText(i0Var == null ? null : i0Var.b);
                aVar.e.e.setTypeface(aVar.c.getStory().getTitleTypeface$storyly_release());
                TextView textView2 = aVar.e.e;
                b1 storylyStyle = aVar.c.getStorylyStyle();
                Boolean bool = storylyStyle != null ? storylyStyle.Q : null;
                textView2.setVisibility(bool == null ? aVar.c.getStory().isTitleVisible$storyly_release() : bool.booleanValue() ? 0 : 8);
                if (aVar.c.getStory().isTitleVisible$storyly_release()) {
                    aVar.e.b.getLayoutParams().height = aVar.a.getResources().getDimensionPixelSize(R.dimen.reels_footer_view_height);
                } else {
                    aVar.e.b.getLayoutParams().height = aVar.a.getResources().getDimensionPixelSize(R.dimen.reels_footer_view_height_without_title);
                }
                com.appsamurai.storyly.verticalfeed.group.footer.b bVarA = aVar.a();
                bVarA.f.setValue(bVarA, com.appsamurai.storyly.verticalfeed.group.footer.b.h[0], aVar.l);
                aVar.b().a().setVisibility(aVar.c.getVerticalFeedStyling$storyly_release().getIsProgressBarVisible() ? 0 : 8);
                if (aVar.d()) {
                    g1 g1VarB = aVar.b();
                    g1VarB.f115o.setValue(g1VarB, g1.p[0], aVar.c());
                }
            }
        }
    }

    public static final class d extends ObservableProperty<Integer> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            List<m0> list;
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.verticalfeed.group.footer.b bVarA = this.a.a();
            a aVar = this.a;
            ReadWriteProperty readWriteProperty = aVar.n;
            KProperty<?>[] kPropertyArr = a.q;
            bVarA.g.setValue(bVarA, com.appsamurai.storyly.verticalfeed.group.footer.b.h[1], (Integer) readWriteProperty.getValue(aVar, kPropertyArr[1]));
            a aVar2 = this.a;
            com.appsamurai.storyly.localization.a aVar3 = aVar2.b;
            int i = R.string.st_desc_story_index;
            Object[] objArr = new Object[2];
            Integer num3 = (Integer) aVar2.n.getValue(aVar2, kPropertyArr[1]);
            Integer numValueOf = null;
            objArr[0] = num3 == null ? null : Integer.valueOf(num3.intValue() + 1);
            i0 i0Var = this.a.l;
            if (i0Var != null && (list = i0Var.f) != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            objArr[1] = numValueOf;
            this.a.e.d.setContentDescription(aVar3.a(i, objArr));
        }
    }

    public a(ViewGroup viewGroup, com.appsamurai.storyly.localization.a aVar, StorylyVerticalFeedConfig storylyVerticalFeedConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        this.a = viewGroup;
        this.b = aVar;
        this.c = storylyVerticalFeedConfig;
        this.d = com.appsamurai.storyly.verticalfeed.core.a.SHOW;
        com.appsamurai.storyly.databinding.a aVarA = com.appsamurai.storyly.databinding.a.a(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(aVarA, "");
        this.e = aVarA;
        Delegates delegates = Delegates.INSTANCE;
        this.m = new c(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.n = new d(null, this);
        this.f112o = LazyKt.lazy(new C0211a());
        this.p = LazyKt.lazy(new b());
        viewGroup.addView(this.e.a());
    }

    public final com.appsamurai.storyly.verticalfeed.group.footer.b a() {
        return (com.appsamurai.storyly.verticalfeed.group.footer.b) this.f112o.getValue();
    }

    public final g1 b() {
        return (g1) this.p.getValue();
    }

    public final m0 c() {
        return (m0) this.m.getValue(this, q[0]);
    }

    public final boolean d() {
        m0 m0VarC = c();
        if ((m0VarC == null ? null : m0VarC.j) != StoryType.LongVideo) {
            m0 m0VarC2 = c();
            if ((m0VarC2 != null ? m0VarC2.j : null) != StoryType.Video) {
                return false;
            }
        }
        return true;
    }

    public static final void a(a aVar, View view) {
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(view, "");
        aVar.d = com.appsamurai.storyly.verticalfeed.core.a.SHOW;
        view.setVisibility(0);
    }

    public final void b(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.footer.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0);
            }
        }).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.footer.a$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                a.a(view);
            }
        });
    }

    public final void c(final View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.animate().cancel();
        view.animate().alpha(1.0f).setDuration(200L).withStartAction(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.footer.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0, view);
            }
        });
    }

    public static final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.d = com.appsamurai.storyly.verticalfeed.core.a.HIDE;
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public final void a(boolean z) {
        RelativeLayout relativeLayout = this.e.b;
        if (z) {
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
            c(relativeLayout);
        } else {
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
            b(relativeLayout);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.group.footer.a$a, reason: collision with other inner class name */
    public static final class C0211a extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.group.footer.b> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.group.footer.b invoke() {
            LinearLayout linearLayout = a.this.e.d;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            return new com.appsamurai.storyly.verticalfeed.group.footer.b(linearLayout, a.this.c);
        }

        public C0211a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<g1> {
        @Override // kotlin.jvm.functions.Function0
        public final g1 invoke() {
            LinearLayout linearLayout = a.this.e.c;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            g1 g1Var = new g1(linearLayout, a.this.c);
            a aVar = a.this;
            Function0<Unit> function0 = aVar.f;
            Function2<? super Long, ? super Long, Unit> function2 = null;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            Intrinsics.checkNotNullParameter(function0, "");
            g1Var.i = function0;
            Function1<? super Long, Unit> function1 = aVar.g;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function1 = null;
            }
            Intrinsics.checkNotNullParameter(function1, "");
            g1Var.j = function1;
            Function0<Unit> function02 = aVar.i;
            if (function02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function02 = null;
            }
            Intrinsics.checkNotNullParameter(function02, "");
            g1Var.k = function02;
            Function0<Unit> function03 = aVar.h;
            if (function03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function03 = null;
            }
            Intrinsics.checkNotNullParameter(function03, "");
            g1Var.l = function03;
            Function1<? super Long, Unit> function12 = aVar.j;
            if (function12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function12 = null;
            }
            Intrinsics.checkNotNullParameter(function12, "");
            g1Var.m = function12;
            Function2<? super Long, ? super Long, Unit> function22 = aVar.k;
            if (function22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function2 = function22;
            }
            Intrinsics.checkNotNullParameter(function2, "");
            g1Var.h = function2;
            return g1Var;
        }

        public b() {
            super(0);
        }
    }
}
