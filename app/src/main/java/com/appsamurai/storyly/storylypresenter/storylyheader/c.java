package com.appsamurai.storyly.storylypresenter.storylyheader;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.util.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ProgressBar {
    public static final /* synthetic */ int j = 0;
    public final StorylyConfig a;
    public Function2<? super Long, ? super Long, Unit> b;
    public Function0<Unit> c;
    public q d;
    public ObjectAnimator e;
    public Long f;
    public long g;
    public long h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i, StorylyConfig storylyConfig) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        this.a = storylyConfig;
        this.f = 7000L;
        setProgressDrawable(AppCompatResources.ColorUtilsCompanion(context, R.drawable.st_progress_bar));
        setImportantForAccessibility(4);
        b();
        c();
    }

    private final LayerDrawable getProgressLayerDrawable() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            return (LayerDrawable) progressDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
    }

    public final void c() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.e = null;
        q qVar = this.d;
        if (qVar != null) {
            qVar.a();
        }
        this.d = null;
        setProgress(0);
        setMax(1000);
        this.g = 0L;
        this.i = false;
    }

    public final long getCurrentPlayTime$storyly_release() {
        ObjectAnimator objectAnimator = this.e;
        return this.h + (objectAnimator == null ? 0L : objectAnimator.getCurrentPlayTime());
    }

    public final Function0<Unit> getOnTimeCompleted() {
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function2<Long, Long, Unit> getOnTimeUpdated() {
        Function2 function2 = this.b;
        if (function2 != null) {
            return function2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void b() {
        Drawable drawableFindDrawableByLayerId = getProgressLayerDrawable().findDrawableByLayerId(android.R.id.background);
        b1 storylyStyle = this.a.getStorylyStyle();
        Integer num = storylyStyle == null ? null : storylyStyle.O;
        if (num == null) {
            num = this.a.getStory().getProgressBarColor$storyly_release().get(1);
        }
        DrawableCompat.ColorUtils(drawableFindDrawableByLayerId, num.intValue());
        Drawable drawableFindDrawableByLayerId2 = getProgressLayerDrawable().findDrawableByLayerId(android.R.id.progress);
        b1 storylyStyle2 = this.a.getStorylyStyle();
        Integer num2 = storylyStyle2 != null ? storylyStyle2.P : null;
        DrawableCompat.ColorUtils(drawableFindDrawableByLayerId2, num2 == null ? this.a.getStory().getProgressBarColor$storyly_release().get(0).intValue() : num2.intValue());
    }

    public final void a(Long l, long j2) {
        this.h = j2;
        this.f = l;
        long jLongValue = l == null ? 7000L : l.longValue();
        long j3 = jLongValue - j2;
        long jCeil = (long) Math.ceil(j3 / ((double) getMax()));
        setProgress((int) ((((long) getMax()) * j2) / jLongValue));
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "progress", getProgress(), getMax());
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(j3);
        objectAnimatorOfInt.start();
        Unit unit = Unit.INSTANCE;
        this.e = objectAnimatorOfInt;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        q qVar = new q(context, j3, jCeil);
        qVar.e = new a();
        qVar.d = new b(j2, jLongValue);
        Unit unit2 = Unit.INSTANCE;
        this.d = qVar.e();
        this.i = false;
    }

    public final void a() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        q qVar = this.d;
        if (qVar != null) {
            qVar.a();
        }
        setProgress(getMax());
    }

    public static final class a extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.getOnTimeCompleted().invoke();
            return Unit.INSTANCE;
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function1<Long, Unit> {
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l) {
            c.this.getOnTimeUpdated().invoke(Long.valueOf(this.b + l.longValue()), Long.valueOf(this.c));
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, long j2) {
            super(1);
            this.b = j;
            this.c = j2;
        }
    }

    public final void setOnTimeUpdated(Function2<? super Long, ? super Long, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "");
        this.b = function2;
    }

    public final void setOnTimeCompleted(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.c = function0;
    }
}
