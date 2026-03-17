package com.appsamurai.storyly.verticalfeed.group;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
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
public final class g1 {
    public static final /* synthetic */ KProperty<Object>[] p = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(g1.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public final ViewGroup a;
    public final StorylyVerticalFeedConfig b;
    public com.appsamurai.storyly.util.q c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public Function2<? super Long, ? super Long, Unit> h;
    public Function0<Unit> i;
    public Function1<? super Long, Unit> j;
    public Function0<Unit> k;
    public Function0<Unit> l;
    public Function1<? super Long, Unit> m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ReadWriteProperty f115o;

    public static final class b extends ObservableProperty<com.appsamurai.storyly.data.m0> {
        public final /* synthetic */ g1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, g1 g1Var) {
            super(null);
            this.a = g1Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.m0 m0Var, com.appsamurai.storyly.data.m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (m0Var2 != null) {
                this.a.a.removeAllViews();
                g1 g1Var = this.a;
                ViewGroup viewGroup = g1Var.a;
                AppCompatSeekBar appCompatSeekBarA = g1Var.a();
                Class cls = Integer.TYPE;
                ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
                Intrinsics.checkNotNullExpressionValue(layoutParams, "");
                Unit unit = Unit.INSTANCE;
                viewGroup.addView(appCompatSeekBarA, layoutParams);
                this.a.c();
            }
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g1 g1Var = g1.this;
            g1Var.c();
            Function0<Unit> function0 = g1Var.i;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
            return Unit.INSTANCE;
        }

        public c() {
            super(0);
        }
    }

    public g1(ViewGroup viewGroup, StorylyVerticalFeedConfig storylyVerticalFeedConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        this.a = viewGroup;
        this.b = storylyVerticalFeedConfig;
        this.d = 7000L;
        this.n = LazyKt.lazy(new a());
        Delegates delegates = Delegates.INSTANCE;
        this.f115o = new b(null, this);
    }

    public final AppCompatSeekBar a() {
        return (AppCompatSeekBar) this.n.getValue();
    }

    public final com.appsamurai.storyly.data.m0 b() {
        return (com.appsamurai.storyly.data.m0) this.f115o.getValue(this, p[0]);
    }

    public final void c() {
        com.appsamurai.storyly.util.q qVar = this.c;
        if (qVar != null) {
            qVar.a();
        }
        com.appsamurai.storyly.util.q qVar2 = this.c;
        if (qVar2 != null) {
            qVar2.e = null;
        }
        if (qVar2 != null) {
            qVar2.d = null;
        }
        this.c = null;
        a().setProgress(0);
        a().setMax(1000);
        this.e = 0L;
        this.f = false;
    }

    public final void a(Long l, long j) {
        this.f = true;
        this.e = j;
        long jLongValue = l == null ? 7000L : l.longValue();
        this.d = jLongValue;
        a().setProgress((int) ((j / this.d) * ((long) a().getMax())));
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        com.appsamurai.storyly.util.q qVar = new com.appsamurai.storyly.util.q(context, jLongValue - j, this.d / ((long) a().getMax()));
        qVar.e = new c();
        qVar.d = new d();
        Unit unit = Unit.INSTANCE;
        this.c = qVar.e();
    }

    public static final class a extends Lambda implements Function0<AppCompatSeekBar> {
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatSeekBar invoke() {
            AppCompatSeekBar appCompatSeekBar = new AppCompatSeekBar(g1.this.a.getContext());
            g1 g1Var = g1.this;
            LayerDrawable layerDrawable = (LayerDrawable) ContextCompat.getDrawable(g1Var.a.getContext(), R.drawable.reels_video_seek_bar);
            Drawable drawableFindDrawableByLayerId = layerDrawable == null ? null : layerDrawable.findDrawableByLayerId(android.R.id.background);
            if (drawableFindDrawableByLayerId == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.Drawable");
            }
            com.appsamurai.storyly.data.b1 storylyStyle = g1Var.b.getStorylyStyle();
            Integer num = storylyStyle == null ? null : storylyStyle.O;
            if (num == null) {
                num = g1Var.b.getStory().getProgressBarColor$storyly_release().get(1);
            }
            drawableFindDrawableByLayerId.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN));
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(android.R.id.progress);
            if (drawableFindDrawableByLayerId2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.Drawable");
            }
            com.appsamurai.storyly.data.b1 storylyStyle2 = g1Var.b.getStorylyStyle();
            Integer num2 = storylyStyle2 != null ? storylyStyle2.P : null;
            if (num2 == null) {
                num2 = g1Var.b.getStory().getProgressBarColor$storyly_release().get(0);
            }
            drawableFindDrawableByLayerId2.setColorFilter(new PorterDuffColorFilter(num2.intValue(), PorterDuff.Mode.SRC_IN));
            appCompatSeekBar.setProgressDrawable(layerDrawable);
            appCompatSeekBar.setThumb(ContextCompat.getDrawable(g1Var.a.getContext(), R.drawable.reels_video_seek_bar_thumb));
            appCompatSeekBar.setPadding(g1Var.a.getResources().getDimensionPixelSize(R.dimen.reels_seek_bar_gap_left_padding), g1Var.a.getResources().getDimensionPixelSize(R.dimen.reels_seek_bar_gap_top_padding), g1Var.a.getResources().getDimensionPixelSize(R.dimen.reels_seek_bar_gap_right_padding), g1Var.a.getResources().getDimensionPixelSize(R.dimen.reels_seek_bar_gap_bottom_padding));
            appCompatSeekBar.setOnSeekBarChangeListener(new f1(g1Var));
            return appCompatSeekBar;
        }

        public a() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function1<Long, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l) {
            long jLongValue = l.longValue();
            g1 g1Var = g1.this;
            if (!g1Var.g) {
                g1Var.a().setProgress((int) (((jLongValue + (g1Var.e * 1.0f)) / g1Var.d) * g1Var.a().getMax()));
                Function2<? super Long, ? super Long, Unit> function2 = g1Var.h;
                if (function2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function2 = null;
                }
                function2.invoke(Long.valueOf(jLongValue + g1Var.e), Long.valueOf(g1Var.d));
            }
            return Unit.INSTANCE;
        }

        public d() {
            super(1);
        }
    }
}
