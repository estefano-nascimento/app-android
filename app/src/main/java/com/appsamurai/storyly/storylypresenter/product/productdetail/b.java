package com.appsamurai.storyly.storylypresenter.product.productdetail;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.h1;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.storylypresenter.product.productdetail.b;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends RelativeLayout {
    public static final /* synthetic */ KProperty<Object>[] w = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "state", "getState$storyly_release()Lcom/appsamurai/storyly/storylypresenter/product/productdetail/ProductDetailIndicatorState;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, FirebaseAnalytics.Param.QUANTITY, "getQuantity$storyly_release()I", 0))};
    public final STRConfig a;
    public final v0 b;
    public final ReadWriteProperty c;
    public final ReadWriteProperty d;
    public AnimatorSet e;
    public AnimatorSet f;
    public Toast g;
    public STRProductItem h;
    public Function0<Unit> i;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f74o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    public static final class l extends Lambda implements Function1<STRWishlistEventResult, Unit> {
        public final void a(final STRWishlistEventResult sTRWishlistEventResult) {
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult, "");
            final b bVar = b.this;
            bVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.b$l$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    b.l.a(bVar, sTRWishlistEventResult);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(STRWishlistEventResult sTRWishlistEventResult) {
            a(sTRWishlistEventResult);
            return Unit.INSTANCE;
        }

        public static final void a(b bVar, STRWishlistEventResult sTRWishlistEventResult) {
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult, "");
            bVar.getWishlistContainer().setClickable(true);
            bVar.getWishlistContainer().setEnabled(true);
            bVar.a(bVar.f, bVar.getWishlistIcon());
            bVar.a(bVar.getProduct$storyly_release(), bVar.getLayer().c(), false);
            STRProductItem product$storyly_release = bVar.getProduct$storyly_release();
            int i = (product$storyly_release == null || !Intrinsics.areEqual(product$storyly_release.getWishlist(), Boolean.TRUE)) ? bVar.getLayer().c().a : bVar.getLayer().c().b;
            Context context = bVar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            b.a(bVar, context, sTRWishlistEventResult.getMessage(), Integer.valueOf(i));
        }

        public l() {
            super(1);
        }
    }

    public static final class m extends Lambda implements Function1<STRProductItem, Unit> {
        public final void a(final STRProductItem sTRProductItem) {
            final b bVar = b.this;
            bVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.b$m$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    b.m.a(sTRProductItem, bVar);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(STRProductItem sTRProductItem) {
            a(sTRProductItem);
            return Unit.INSTANCE;
        }

        public static final void a(STRProductItem sTRProductItem, b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "");
            String productId = sTRProductItem == null ? null : sTRProductItem.getProductId();
            STRProductItem product$storyly_release = bVar.getProduct$storyly_release();
            if (Intrinsics.areEqual(productId, product$storyly_release == null ? null : product$storyly_release.getProductId())) {
                bVar.getWishlistContainer().setClickable(true);
                bVar.getWishlistContainer().setEnabled(true);
                STRProductItem product$storyly_release2 = bVar.getProduct$storyly_release();
                if (product$storyly_release2 != null) {
                    product$storyly_release2.setWishlist(sTRProductItem != null ? sTRProductItem.getWishlist() : null);
                }
                bVar.a(bVar.f, bVar.getWishlistIcon());
                bVar.a(bVar.getProduct$storyly_release(), bVar.getLayer().c(), false);
                int i = (sTRProductItem == null || !Intrinsics.areEqual(sTRProductItem.getWishlist(), Boolean.TRUE)) ? bVar.getLayer().c().a : bVar.getLayer().c().b;
                String str = (sTRProductItem == null || !Intrinsics.areEqual(sTRProductItem.getWishlist(), Boolean.TRUE)) ? bVar.getLayer().A : bVar.getLayer().B;
                Context context = bVar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                b.a(bVar, context, str, Integer.valueOf(i));
            }
        }

        public m() {
            super(1);
        }
    }

    public static final class n extends ObservableProperty<com.appsamurai.storyly.storylypresenter.product.productdetail.c> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.storylypresenter.product.productdetail.c cVar, com.appsamurai.storyly.storylypresenter.product.productdetail.c cVar2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            b.a(this.a, cVar2);
        }
    }

    public static final class o extends ObservableProperty<Integer> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            int iIntValue = num2.intValue();
            this.a.getIndicatorLabel().setText(String.valueOf(iIntValue));
            this.a.a(iIntValue, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AttributeSet attributeSet, int i2, STRConfig sTRConfig, v0 v0Var) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(v0Var, "");
        this.a = sTRConfig;
        this.b = v0Var;
        Delegates delegates = Delegates.INSTANCE;
        this.c = new n(com.appsamurai.storyly.storylypresenter.product.productdetail.c.Default, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.d = new o(1, this);
        this.i = h.a;
        this.k = LazyKt.lazy(new j(context));
        this.l = LazyKt.lazy(new i(context));
        this.m = LazyKt.lazy(new k(context));
        this.n = LazyKt.lazy(new a(context, this));
        this.f74o = LazyKt.lazy(new C0182b(context, this));
        this.p = LazyKt.lazy(new c(context, this));
        this.q = LazyKt.lazy(new f(context, this));
        this.r = LazyKt.lazy(new d(context, this));
        this.s = LazyKt.lazy(new e(context, this));
        this.t = LazyKt.lazy(new p(context));
        this.u = LazyKt.lazy(new q(context));
        this.v = LazyKt.lazy(new g(context, this));
        this.e = a(getActionButtonIcon());
        this.f = a(getWishlistIcon());
        setId(View.generateViewId());
        setBackgroundColor(-1);
    }

    private final LinearLayout getActionButtonContainer() {
        return (LinearLayout) this.n.getValue();
    }

    private final AppCompatImageView getActionButtonIcon() {
        return (AppCompatImageView) this.f74o.getValue();
    }

    private final AppCompatTextView getActionButtonText() {
        return (AppCompatTextView) this.p.getValue();
    }

    private final AppCompatImageView getDecreaseIcon() {
        return (AppCompatImageView) this.r.getValue();
    }

    private final AppCompatImageView getIncreaseIcon() {
        return (AppCompatImageView) this.s.getValue();
    }

    private final LinearLayout getIndicatorContainer() {
        return (LinearLayout) this.q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatTextView getIndicatorLabel() {
        return (AppCompatTextView) this.v.getValue();
    }

    private final LinearLayout getPriceContainer() {
        return (LinearLayout) this.l.getValue();
    }

    private final AppCompatTextView getPriceTextView() {
        return (AppCompatTextView) this.k.getValue();
    }

    private final AppCompatTextView getSalesPriceTextView() {
        return (AppCompatTextView) this.m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getWishlistContainer() {
        return (LinearLayout) this.t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatImageView getWishlistIcon() {
        return (AppCompatImageView) this.u.getValue();
    }

    public final int getQuantity$storyly_release() {
        return ((Number) this.d.getValue(this, w[1])).intValue();
    }

    public final com.appsamurai.storyly.storylypresenter.product.productdetail.c getState$storyly_release() {
        return (com.appsamurai.storyly.storylypresenter.product.productdetail.c) this.c.getValue(this, w[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Toast toast = this.g;
        if (toast != null) {
            toast.cancel();
        }
        a(this.e, getActionButtonIcon());
        a(this.f, getWishlistIcon());
    }

    public final void setQuantity$storyly_release(int i2) {
        this.d.setValue(this, w[1], Integer.valueOf(i2));
    }

    public final void setState$storyly_release(com.appsamurai.storyly.storylypresenter.product.productdetail.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "");
        this.c.setValue(this, w[0], cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double a() {
        /*
            Method dump skipped, instruction units count: 1434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.product.productdetail.b.a():double");
    }

    public static final class e extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final b bVar = this.b;
            appCompatImageView.setImageResource(R.drawable.st_incrase_icon);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.b$e$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.e.m644x3cefcf1e(bVar, view);
                }
            });
            return appCompatImageView;
        }

        public static final void a(b bVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            bVar.setQuantity$storyly_release(bVar.getQuantity$storyly_release() + 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView-, reason: not valid java name */
        public static /* synthetic */ void m644x3cefcf1e(b bVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(bVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class a extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            final b bVar = this.b;
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.b$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a.m642instrumented$0$a$LandroidwidgetLinearLayout(bVar, view);
                }
            });
            return linearLayout;
        }

        public static final void a(b bVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            b.a(bVar, com.appsamurai.storyly.storylypresenter.product.productdetail.c.Loading);
            bVar.getOnBuyNowClick$storyly_release().invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroid-widget-LinearLayout-, reason: not valid java name */
        public static /* synthetic */ void m642instrumented$0$a$LandroidwidgetLinearLayout(b bVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(bVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final b bVar = this.b;
            appCompatImageView.setImageResource(R.drawable.st_decrease_icon);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setEnabled(false);
            appCompatImageView.setAlpha(0.3f);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.b$d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.d.m643x3cefcf1e(bVar, view);
                }
            });
            return appCompatImageView;
        }

        public static final void a(b bVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            bVar.setQuantity$storyly_release(bVar.getQuantity$storyly_release() - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView-, reason: not valid java name */
        public static /* synthetic */ void m643x3cefcf1e(b bVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(bVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final void a(b bVar, Function1 function1, Function1 function12, View view) {
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        STRProductItem product$storyly_release = bVar.getProduct$storyly_release();
        StorylyEvent storylyEvent = (product$storyly_release == null || !Intrinsics.areEqual(product$storyly_release.getWishlist(), Boolean.TRUE)) ? StorylyEvent.StoryWishlistAdded : StorylyEvent.StoryWishlistRemoved;
        bVar.getWishlistContainer().setClickable(false);
        bVar.getWishlistContainer().setEnabled(false);
        bVar.a(bVar.getProduct$storyly_release(), bVar.getLayer().c(), true);
        AnimatorSet animatorSet = bVar.f;
        if (animatorSet != null) {
            animatorSet.start();
        }
        Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> onWishlistUpdate$storyly_release = bVar.getOnWishlistUpdate$storyly_release();
        if (onWishlistUpdate$storyly_release != null) {
            onWishlistUpdate$storyly_release.invoke(storylyEvent, bVar.getProduct$storyly_release(), function1, function12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.data.managers.product.STRProductItem r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            r4.h = r5
            com.appsamurai.storyly.config.STRConfig r0 = r4.a
            com.appsamurai.storyly.config.StorylyProductConfig r0 = r0.getProduct()
            com.appsamurai.storyly.util.formatter.f r0 = r0.getPriceFormatter$storyly_release()
            r1 = 0
            if (r0 != 0) goto L14
            r0 = r1
            goto L2f
        L14:
            java.lang.Float r2 = r5.getSalesPrice()
            if (r2 != 0) goto L1f
            float r2 = r5.getPrice()
            goto L23
        L1f:
            float r2 = r2.floatValue()
        L23:
            java.lang.String r3 = r5.getCurrency()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.String r0 = r0.a(r2, r3)
        L2f:
            com.appsamurai.storyly.config.STRConfig r2 = r4.a
            com.appsamurai.storyly.config.StorylyProductConfig r2 = r2.getProduct()
            com.appsamurai.storyly.util.formatter.f r2 = r2.getPriceFormatter$storyly_release()
            if (r2 == 0) goto L4b
            float r1 = r5.getPrice()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r3 = r5.getCurrency()
            java.lang.String r1 = r2.a(r1, r3)
        L4b:
            androidx.appcompat.widget.AppCompatTextView r2 = r4.getSalesPriceTextView()
            if (r0 != 0) goto L52
            r0 = r1
        L52:
            r2.setText(r0)
            androidx.appcompat.widget.AppCompatTextView r0 = r4.getPriceTextView()
            r0.setText(r1)
            androidx.appcompat.widget.AppCompatTextView r0 = r4.getPriceTextView()
            boolean r1 = r5.hasSpecialPrice$storyly_release()
            r2 = 0
            if (r1 == 0) goto L7b
            com.appsamurai.storyly.data.v0 r1 = r4.b
            boolean r3 = r1.k
            if (r3 == 0) goto L7b
            boolean r1 = r1.j
            if (r1 == 0) goto L7b
            com.appsamurai.storyly.storylypresenter.product.productdetail.c r1 = r4.getState$storyly_release()
            com.appsamurai.storyly.storylypresenter.product.productdetail.c r3 = com.appsamurai.storyly.storylypresenter.product.productdetail.c.Disabled
            if (r1 == r3) goto L7b
            r1 = r2
            goto L7c
        L7b:
            r1 = 4
        L7c:
            r0.setVisibility(r1)
            android.animation.AnimatorSet r0 = r4.f
            androidx.appcompat.widget.AppCompatImageView r1 = r4.getWishlistIcon()
            r4.a(r0, r1)
            com.appsamurai.storyly.data.v0 r0 = r4.b
            com.appsamurai.storyly.data.h1 r0 = r0.c()
            r4.a(r5, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.product.productdetail.b.a(com.appsamurai.storyly.data.managers.product.STRProductItem):void");
    }

    public final void a(int i2, boolean z) {
        getDecreaseIcon().setEnabled(i2 > 1 && z);
        getDecreaseIcon().setAlpha((i2 <= 1 || !z) ? 0.3f : 1.0f);
        getIncreaseIcon().setEnabled(z);
        getIncreaseIcon().setAlpha(z ? 1.0f : 0.3f);
    }

    public static final void a(b bVar, com.appsamurai.storyly.storylypresenter.product.productdetail.c cVar) {
        int iA;
        if (cVar == com.appsamurai.storyly.storylypresenter.product.productdetail.c.Disabled) {
            bVar.getIndicatorContainer().setVisibility(8);
            bVar.getActionButtonContainer().setClickable(false);
            bVar.getActionButtonContainer().setEnabled(false);
            bVar.getActionButtonContainer().setAlpha(0.3f);
            return;
        }
        boolean z = cVar == com.appsamurai.storyly.storylypresenter.product.productdetail.c.Default;
        if (z) {
            v0 v0Var = bVar.b;
            iA = v0Var.a(v0Var.g);
        } else {
            iA = R.drawable.st_load_icon;
        }
        bVar.a(bVar.getQuantity$storyly_release(), z);
        bVar.getActionButtonContainer().setClickable(z);
        bVar.getActionButtonContainer().setEnabled(z);
        bVar.getActionButtonText().setVisibility(z ? 0 : 8);
        bVar.getActionButtonIcon().setImageResource(iA);
        if (!z) {
            bVar.getActionButtonIcon().setVisibility(0);
            AnimatorSet animatorSet = bVar.e;
            if (animatorSet != null) {
                animatorSet.start();
                return;
            }
            return;
        }
        bVar.getActionButtonIcon().setVisibility(bVar.b.f ? 0 : 8);
        bVar.a(bVar.e, bVar.getActionButtonIcon());
    }

    public final AnimatorSet a(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        Unit unit = Unit.INSTANCE;
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.setDuration(1000L);
        return animatorSet;
    }

    public final void a(AnimatorSet animatorSet, View view) {
        ArrayList<Animator> childAnimations;
        if (animatorSet != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).removeAllListeners();
            }
        }
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        if (animatorSet != null) {
            animatorSet.end();
        }
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        view.clearAnimation();
    }

    public final void a(STRProductItem sTRProductItem, h1 h1Var, boolean z) {
        Integer numValueOf;
        if (z) {
            getWishlistIcon().setImageResource(R.drawable.st_wishlist_load);
            return;
        }
        if (sTRProductItem != null && Intrinsics.areEqual(sTRProductItem.getWishlist(), Boolean.TRUE)) {
            AppCompatImageView wishlistIcon = getWishlistIcon();
            numValueOf = h1Var != null ? Integer.valueOf(h1Var.b) : null;
            wishlistIcon.setImageResource(numValueOf == null ? R.drawable.st_wishlist_heart_filled : numValueOf.intValue());
        } else {
            AppCompatImageView wishlistIcon2 = getWishlistIcon();
            numValueOf = h1Var != null ? Integer.valueOf(h1Var.a) : null;
            wishlistIcon2.setImageResource(numValueOf == null ? R.drawable.st_wishlist_heart : numValueOf.intValue());
        }
    }

    public static final void a(b bVar, Context context, String str, Integer num) {
        Toast toast = bVar.g;
        if (toast != null) {
            toast.cancel();
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.notification_toast_view, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        View viewFindViewById = viewInflate.findViewById(R.id.toast_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        ((TextView) viewFindViewById).setText(str);
        View viewFindViewById2 = viewInflate.findViewById(R.id.toast_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "");
        ImageView imageView = (ImageView) viewFindViewById2;
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        Toast toast2 = new Toast(context);
        bVar.g = toast2;
        toast2.setDuration(0);
        Toast toast3 = bVar.g;
        if (toast3 != null) {
            toast3.setGravity(55, 0, (int) com.appsamurai.storyly.util.o.a(16));
        }
        Toast toast4 = bVar.g;
        if (toast4 != null) {
            toast4.setView(viewInflate);
        }
        Toast toast5 = bVar.g;
        if (toast5 != null) {
            toast5.show();
        }
    }

    public final void setProduct$storyly_release(STRProductItem sTRProductItem) {
        this.h = sTRProductItem;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.j = function4;
    }

    public final void setOnBuyNowClick$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.i = function0;
    }

    public final STRProductItem getProduct$storyly_release() {
        return this.h;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.j;
    }

    public final Function0<Unit> getOnBuyNowClick$storyly_release() {
        return this.i;
    }

    public final v0 getLayer() {
        return this.b;
    }

    public static final class h extends Lambda implements Function0<Unit> {
        public static final h a = new h();

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }

        public h() {
            super(0);
        }
    }

    public final STRConfig getConfig() {
        return this.a;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.product.productdetail.b$b, reason: collision with other inner class name */
    public static final class C0182b extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            b bVar = this.b;
            appCompatImageView.setImageResource(bVar.getLayer().a(bVar.getLayer().g));
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setColorFilter(bVar.getLayer().e.a, PorterDuff.Mode.SRC_IN);
            appCompatImageView.setVisibility(!bVar.getLayer().f ? 8 : 0);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0182b(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class c extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            b bVar = this.b;
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setText(bVar.getLayer().c);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(bVar.getLayer().e.a);
            appCompatTextView.setTextAlignment(1);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class f extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            b bVar = this.b;
            linearLayout.setId(View.generateViewId());
            linearLayout.setGravity(17);
            linearLayout.setOrientation(0);
            linearLayout.setVisibility(bVar.getLayer().h ? 0 : 8);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            b bVar = this.b;
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setText(String.valueOf(bVar.getQuantity$storyly_release()));
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(8388613);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextColor(-16777216);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class i extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(0);
            linearLayout.setId(RelativeLayout.generateViewId());
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setGravity(15);
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(15);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class p extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setGravity(17);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class q extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$--D, reason: not valid java name */
    public static /* synthetic */ void m641instrumented$0$a$D(b bVar, Function1 function1, Function1 function12, View view) {
        Callback.onClick_enter(view);
        try {
            a(bVar, function1, function12, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
