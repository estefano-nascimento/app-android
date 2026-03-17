package com.appsamurai.storyly.storylypresenter.cart;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ImageViewCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.util.o;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final /* synthetic */ KProperty<Object>[] i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, FirebaseAnalytics.Param.QUANTITY, "getQuantity$storyly_release()Ljava/lang/Integer;", 0))};
    public final ViewGroup a;
    public final STRConfig b;
    public final ReadWriteProperty c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public static final class f extends ObservableProperty<Integer> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            Integer num3 = num2;
            Integer num4 = num;
            this.a.e().setVisibility((num3 == null || num3.intValue() <= 0) ? 8 : 0);
            if (Intrinsics.areEqual(num3, num4)) {
                return;
            }
            if (num4 != null && num3 != null) {
                b.a(this.a, num4.intValue(), num3.intValue());
            } else {
                this.a.c().setText(String.valueOf(num3));
                this.a.b().setText(String.valueOf(num3));
            }
        }
    }

    public b(ViewGroup viewGroup, STRConfig sTRConfig) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = viewGroup;
        this.b = sTRConfig;
        Delegates delegates = Delegates.INSTANCE;
        this.c = new f(null, this);
        this.d = LazyKt.lazy(new a());
        this.e = LazyKt.lazy(new C0175b());
        this.f = LazyKt.lazy(new e());
        this.g = LazyKt.lazy(new d());
        this.h = LazyKt.lazy(new c());
        g();
    }

    public final AppCompatTextView b() {
        return (AppCompatTextView) this.h.getValue();
    }

    public final AppCompatTextView c() {
        return (AppCompatTextView) this.g.getValue();
    }

    public final Integer d() {
        return (Integer) this.c.getValue(this, i[0]);
    }

    public final FrameLayout e() {
        return (FrameLayout) this.f.getValue();
    }

    public final void f() {
        a((Integer) null);
        this.a.setVisibility(4);
        AppCompatTextView appCompatTextViewC = c();
        appCompatTextViewC.clearAnimation();
        appCompatTextViewC.setText(String.valueOf(d()));
        AppCompatTextView appCompatTextViewB = b();
        appCompatTextViewB.clearAnimation();
        appCompatTextViewB.setText(String.valueOf(d()));
    }

    public final void g() {
        int iHeight = (int) (((double) o.c().height()) * 0.0625d);
        int iHeight2 = (int) (((double) o.c().height()) * 0.12d);
        double d2 = iHeight;
        int i2 = (int) (0.025d * d2);
        float f2 = iHeight / 2;
        int i3 = (int) (0.5d * d2);
        int i4 = (int) (0.275d * d2);
        int i5 = (int) (0.6d * d2);
        int i6 = (int) (0.2d * d2);
        int i7 = (int) (0.225d * d2);
        float f3 = i5 / 2;
        StorylyLayoutDirection layoutDirection = this.b.getLayoutDirection();
        StorylyLayoutDirection storylyLayoutDirection = StorylyLayoutDirection.LTR;
        float f4 = layoutDirection == storylyLayoutDirection ? f2 : 0.0f;
        if (this.b.getLayoutDirection() == storylyLayoutDirection) {
            f2 = 0.0f;
        }
        a().setBackground(com.appsamurai.storyly.util.ui.b.a(this.a, -1, f2, f4, f4, f2, Integer.valueOf(Color.parseColor("#EEEEEE")), i2));
        e().setBackground(com.appsamurai.storyly.util.ui.b.a(this.a, (96 & 1) != 0 ? 0 : -16777216, f3, f3, f3, f3, null, (96 & 64) != 0 ? 0 : 0));
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, iHeight2, 0, 0);
        ViewGroup viewGroup = this.a;
        LinearLayout linearLayoutA = a();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(iHeight));
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        Unit unit = Unit.INSTANCE;
        viewGroup.addView(linearLayoutA, layoutParams2);
        LinearLayout linearLayoutA2 = a();
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.e.getValue();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i3), Integer.valueOf(i3));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.setMarginStart(i4);
        layoutParams4.setMarginEnd(i4);
        Unit unit2 = Unit.INSTANCE;
        linearLayoutA2.addView(appCompatImageView, layoutParams3);
        LinearLayout linearLayoutA3 = a();
        FrameLayout frameLayoutE = e();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i5));
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        ((LinearLayout.LayoutParams) layoutParams5).setMarginEnd(i6);
        Unit unit3 = Unit.INSTANCE;
        linearLayoutA3.addView(frameLayoutE, layoutParams5);
        FrameLayout frameLayoutE2 = e();
        AppCompatTextView appCompatTextViewC = c();
        ViewGroup.LayoutParams layoutParams6 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i5));
        Intrinsics.checkNotNullExpressionValue(layoutParams6, "");
        Unit unit4 = Unit.INSTANCE;
        frameLayoutE2.addView(appCompatTextViewC, layoutParams6);
        AppCompatTextView appCompatTextViewB = b();
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i5));
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        Unit unit5 = Unit.INSTANCE;
        frameLayoutE2.addView(appCompatTextViewB, layoutParams7);
        AppCompatTextView appCompatTextViewC2 = c();
        appCompatTextViewC2.setTypeface(this.b.getStory().getInteractiveTypeface$storyly_release());
        appCompatTextViewC2.setPadding(i7, 0, i7, 0);
        float f5 = (float) (d2 * 0.325d);
        appCompatTextViewC2.setTextSize(0, f5);
        AppCompatTextView appCompatTextViewB2 = b();
        appCompatTextViewB2.setTypeface(this.b.getStory().getInteractiveTypeface$storyly_release());
        appCompatTextViewB2.setPadding(i7, 0, i7, 0);
        appCompatTextViewB2.setTextSize(0, f5);
    }

    public static final AppCompatTextView a(b bVar) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(bVar.a.getContext());
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setTextColor(-1);
        appCompatTextView.setIncludeFontPadding(false);
        appCompatTextView.setText(String.valueOf(bVar.d()));
        appCompatTextView.setHorizontallyScrolling(false);
        appCompatTextView.setTextAlignment(4);
        appCompatTextView.setGravity(17);
        com.appsamurai.storyly.util.e.a(appCompatTextView);
        return appCompatTextView;
    }

    public final void a(Integer num) {
        this.c.setValue(this, i[0], null);
    }

    public final LinearLayout a() {
        return (LinearLayout) this.d.getValue();
    }

    public static final void a(b bVar, int i2, int i3) {
        int i4 = i3 > i2 ? i3 - i2 > 3 ? i3 - 3 : i2 + 1 : i2 - i3 > 3 ? i3 + 3 : i2 - 1;
        bVar.b().setText(String.valueOf(i4));
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, i3 >= i2 ? -100.0f : 100.0f);
        translateAnimation.setDuration(400L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, i3 >= i2 ? 100.0f : -100.0f, 0.0f);
        translateAnimation2.setDuration(400L);
        translateAnimation2.setAnimationListener(new com.appsamurai.storyly.storylypresenter.cart.a(bVar, i4, i3));
        bVar.c().startAnimation(translateAnimation);
        bVar.b().startAnimation(translateAnimation2);
    }

    public static final class a extends Lambda implements Function0<LinearLayout> {
        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(b.this.a.getContext());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            return linearLayout;
        }

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.cart.b$b, reason: collision with other inner class name */
    public static final class C0175b extends Lambda implements Function0<AppCompatImageView> {
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(b.this.a.getContext());
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setImageResource(R.drawable.st_basket);
            ImageViewCompat.IsEnabledMessage(appCompatImageView, ColorStateList.valueOf(-16777216));
            return appCompatImageView;
        }

        public C0175b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<AppCompatTextView> {
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            return b.a(b.this);
        }

        public c() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatTextView> {
        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            return b.a(b.this);
        }

        public d() {
            super(0);
        }
    }

    public static final class e extends Lambda implements Function0<FrameLayout> {
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(b.this.a.getContext());
            frameLayout.setVisibility(8);
            return frameLayout;
        }

        public e() {
            super(0);
        }
    }
}
