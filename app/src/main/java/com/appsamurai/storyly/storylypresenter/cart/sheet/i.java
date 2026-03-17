package com.appsamurai.storyly.storylypresenter.cart.sheet;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.storylypresenter.cart.sheet.i;
import com.appsamurai.storyly.util.o;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class i extends RelativeLayout {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f70o = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(i.class, "state", "getState$storyly_release()Lcom/appsamurai/storyly/storylypresenter/cart/sheet/CartIndicatorState;", 0))};
    public final STRConfig a;
    public final v0 b;
    public STRCart c;
    public final ReadWriteProperty d;
    public Function0<Unit> e;
    public AnimatorSet f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    public static final class g extends ObservableProperty<com.appsamurai.storyly.storylypresenter.cart.sheet.a> {
        public final /* synthetic */ i a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, i iVar) {
            super(obj);
            this.a = iVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.storylypresenter.cart.sheet.a aVar, com.appsamurai.storyly.storylypresenter.cart.sheet.a aVar2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            i.a(this.a, aVar2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, AttributeSet attributeSet, int i, STRConfig sTRConfig, v0 v0Var, STRCart sTRCart) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(sTRCart, "");
        this.a = sTRConfig;
        this.b = v0Var;
        this.c = sTRCart;
        Delegates delegates = Delegates.INSTANCE;
        this.d = new g(com.appsamurai.storyly.storylypresenter.cart.sheet.a.Default, this);
        this.e = e.a;
        this.g = LazyKt.lazy(new h(context));
        this.h = LazyKt.lazy(new j(context, this));
        this.i = LazyKt.lazy(new f(context));
        this.j = LazyKt.lazy(new C0178i(context, this));
        this.k = LazyKt.lazy(new d(context, this));
        this.l = LazyKt.lazy(new a(context, this));
        this.m = LazyKt.lazy(new c(context, this));
        this.n = LazyKt.lazy(new b(context));
        setId(View.generateViewId());
        setBackgroundColor(-1);
        b();
    }

    public static final void a(i iVar, com.appsamurai.storyly.storylypresenter.cart.sheet.a aVar) {
        boolean z = aVar == com.appsamurai.storyly.storylypresenter.cart.sheet.a.Default;
        int i = z ? R.drawable.st_right_arrow_icon : R.drawable.st_load_icon;
        iVar.getButtonContainer().setClickable(z);
        iVar.getButtonContainer().setEnabled(z);
        iVar.getButtonImage().setImageResource(i);
        if (z) {
            iVar.a();
            return;
        }
        AnimatorSet animatorSet = iVar.f;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    private final LinearLayout getButtonContainer() {
        return (LinearLayout) this.l.getValue();
    }

    private final AppCompatImageView getButtonImage() {
        return (AppCompatImageView) this.n.getValue();
    }

    private final AppCompatTextView getButtonText() {
        return (AppCompatTextView) this.m.getValue();
    }

    private final AppCompatTextView getOldTotalPriceTextView() {
        return (AppCompatTextView) this.k.getValue();
    }

    private final LinearLayout getPriceContainer() {
        return (LinearLayout) this.i.getValue();
    }

    private final LinearLayout getTotalContainer() {
        return (LinearLayout) this.g.getValue();
    }

    private final AppCompatTextView getTotalPriceTextView() {
        return (AppCompatTextView) this.j.getValue();
    }

    private final AppCompatTextView getTotalTextView() {
        return (AppCompatTextView) this.h.getValue();
    }

    public final void b() {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getButtonImage(), "rotation", 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Unit unit = Unit.INSTANCE;
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.setDuration(1000L);
        Unit unit2 = Unit.INSTANCE;
        this.f = animatorSet;
    }

    public final void c() {
        double dHeight = (float) (((double) o.b().height()) * 0.137d);
        double d2 = 0.136d * dHeight;
        int i = (int) d2;
        float f2 = (float) (0.1d * dHeight);
        double d3 = 0.181d * dHeight;
        int i2 = (int) d3;
        float f3 = (float) (0.159d * dHeight);
        int i3 = (int) (0.091d * dHeight);
        float f4 = (float) d2;
        float f5 = (float) d3;
        LinearLayout buttonContainer = getButtonContainer();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf((int) (0.465d * dHeight)));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(15);
        layoutParams2.addRule(21);
        layoutParams2.setMarginEnd(i);
        Unit unit = Unit.INSTANCE;
        addView(buttonContainer, layoutParams);
        LinearLayout totalContainer = getTotalContainer();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.addRule(16, getButtonContainer().getId());
        layoutParams4.addRule(15);
        layoutParams4.addRule(20);
        Unit unit2 = Unit.INSTANCE;
        addView(totalContainer, layoutParams3);
        LinearLayout totalContainer2 = getTotalContainer();
        AppCompatTextView totalTextView = getTotalTextView();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.setMarginStart(i);
        layoutParams6.bottomMargin = (int) (0.045d * dHeight);
        Unit unit3 = Unit.INSTANCE;
        totalContainer2.addView(totalTextView, layoutParams5);
        LinearLayout priceContainer = getPriceContainer();
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        Unit unit4 = Unit.INSTANCE;
        totalContainer2.addView(priceContainer, layoutParams7);
        LinearLayout priceContainer2 = getPriceContainer();
        AppCompatTextView totalPriceTextView = getTotalPriceTextView();
        ViewGroup.LayoutParams layoutParams8 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams8, "");
        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) layoutParams8;
        layoutParams9.addRule(15);
        layoutParams9.addRule(20);
        layoutParams9.setMarginEnd((int) (dHeight * 0.09d));
        layoutParams9.setMarginStart(i);
        Unit unit5 = Unit.INSTANCE;
        priceContainer2.addView(totalPriceTextView, layoutParams8);
        AppCompatTextView oldTotalPriceTextView = getOldTotalPriceTextView();
        ViewGroup.LayoutParams layoutParams10 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams10, "");
        RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) layoutParams10;
        layoutParams11.addRule(15);
        layoutParams11.addRule(20);
        Unit unit6 = Unit.INSTANCE;
        priceContainer2.addView(oldTotalPriceTextView, layoutParams10);
        LinearLayout buttonContainer2 = getButtonContainer();
        AppCompatTextView buttonText = getButtonText();
        ViewGroup.LayoutParams layoutParams12 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams12, "");
        LinearLayout.LayoutParams layoutParams13 = (LinearLayout.LayoutParams) layoutParams12;
        layoutParams13.setMarginEnd(i3);
        layoutParams13.setMarginStart(i2);
        Unit unit7 = Unit.INSTANCE;
        buttonContainer2.addView(buttonText, layoutParams12);
        AppCompatImageView buttonImage = getButtonImage();
        ViewGroup.LayoutParams layoutParams14 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i2), Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(layoutParams14, "");
        ((LinearLayout.LayoutParams) layoutParams14).setMarginEnd(i2);
        Unit unit8 = Unit.INSTANCE;
        buttonContainer2.addView(buttonImage, layoutParams14);
        getButtonContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, -16777216, r7 / 2, -16777216, 0));
        AppCompatTextView buttonText2 = getButtonText();
        buttonText2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        buttonText2.setTextSize(0, f3);
        AppCompatTextView totalTextView2 = getTotalTextView();
        totalTextView2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        totalTextView2.setTextSize(0, f4);
        AppCompatTextView totalPriceTextView2 = getTotalPriceTextView();
        totalPriceTextView2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        totalPriceTextView2.setTextSize(0, f5);
        AppCompatTextView oldTotalPriceTextView2 = getOldTotalPriceTextView();
        oldTotalPriceTextView2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        oldTotalPriceTextView2.setTextSize(0, f4);
        oldTotalPriceTextView2.setVisibility((this.c.getOldTotalPrice() == null || Intrinsics.areEqual(this.c.getOldTotalPrice(), 0.0f)) ? 4 : 0);
        setElevation(f2);
    }

    public final com.appsamurai.storyly.storylypresenter.cart.sheet.a getState$storyly_release() {
        return (com.appsamurai.storyly.storylypresenter.cart.sheet.a) this.d.getValue(this, f70o[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
    }

    public final void setState$storyly_release(com.appsamurai.storyly.storylypresenter.cart.sheet.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.d.setValue(this, f70o[0], aVar);
    }

    public static final class a extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            final i iVar = this.b;
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.i$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.a.m630instrumented$0$a$LandroidwidgetLinearLayout(iVar, view);
                }
            });
            return linearLayout;
        }

        public static final void a(i iVar, View view) {
            Intrinsics.checkNotNullParameter(iVar, "");
            iVar.getOnGoToCheckout$storyly_release().invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroid-widget-LinearLayout-, reason: not valid java name */
        public static /* synthetic */ void m630instrumented$0$a$LandroidwidgetLinearLayout(i iVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(iVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public final void a() {
        ArrayList<Animator> childAnimations;
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).removeAllListeners();
            }
        }
        AnimatorSet animatorSet2 = this.f;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = this.f;
        if (animatorSet3 != null) {
            animatorSet3.end();
        }
        AnimatorSet animatorSet4 = this.f;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        getButtonImage().clearAnimation();
    }

    public final void a(STRCart sTRCart) {
        if (sTRCart == null) {
            return;
        }
        this.c = sTRCart;
        AppCompatTextView totalPriceTextView = getTotalPriceTextView();
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release = this.a.getProduct().getPriceFormatter$storyly_release();
        totalPriceTextView.setText(priceFormatter$storyly_release == null ? null : priceFormatter$storyly_release.a(Float.valueOf(sTRCart.getTotalPrice()), sTRCart.getCurrency()));
        AppCompatTextView oldTotalPriceTextView = getOldTotalPriceTextView();
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release2 = this.a.getProduct().getPriceFormatter$storyly_release();
        oldTotalPriceTextView.setText(priceFormatter$storyly_release2 != null ? priceFormatter$storyly_release2.a(sTRCart.getOldTotalPrice(), sTRCart.getCurrency()) : null);
        getOldTotalPriceTextView().setVisibility(Intrinsics.areEqual(sTRCart.getOldTotalPrice(), sTRCart.getTotalPrice()) ^ true ? 0 : 8);
    }

    public static final class e extends Lambda implements Function0<Unit> {
        public static final e a = new e();

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }

        public e() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setImageResource(R.drawable.st_right_arrow_icon);
            appCompatImageView.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            i iVar = this.b;
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setIncludeFontPadding(false);
            v0 v0Var = iVar.b;
            appCompatTextView.setText(v0Var == null ? null : v0Var.f55x);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(-1);
            appCompatTextView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            i iVar = this.b;
            com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release = iVar.a.getProduct().getPriceFormatter$storyly_release();
            String strA = priceFormatter$storyly_release == null ? null : priceFormatter$storyly_release.a(iVar.c.getOldTotalPrice(), iVar.c.getCurrency());
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setText(strA);
            appCompatTextView.setVisibility((Intrinsics.areEqual(iVar.c.getTotalPrice(), iVar.c.getOldTotalPrice()) || strA == null) ? 8 : 0);
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextColor(Color.parseColor("#757575"));
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final class f extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(15);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.cart.sheet.i$i, reason: collision with other inner class name */
    public static final class C0178i extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            String strA;
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            i iVar = this.b;
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setTextColor(-16777216);
            com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release = iVar.a.getProduct().getPriceFormatter$storyly_release();
            if (priceFormatter$storyly_release == null) {
                strA = null;
            } else {
                strA = priceFormatter$storyly_release.a(Float.valueOf(iVar.c.getTotalPrice()), iVar.c.getCurrency());
            }
            appCompatTextView.setText(strA);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0178i(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public static final class j extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            i iVar = this.b;
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            v0 v0Var = iVar.b;
            appCompatTextView.setText(v0Var == null ? null : v0Var.y);
            appCompatTextView.setTextColor(Color.parseColor("#757575"));
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    public final void setOnGoToCheckout$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.e = function0;
    }

    public final Function0<Unit> getOnGoToCheckout$storyly_release() {
        return this.e;
    }
}
