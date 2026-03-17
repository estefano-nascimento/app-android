package com.appsamurai.storyly.storylypresenter.cart.list;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.storylypresenter.cart.list.d;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends RelativeLayout {
    public static final /* synthetic */ KProperty<Object>[] r = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(d.class, FirebaseAnalytics.Param.QUANTITY, "getQuantity()I", 0))};
    public final STRConfig a;
    public Function3<? super STRCartItem, ? super Integer, ? super Function0<Unit>, Unit> b;
    public STRCartItem c;
    public Target<?> d;
    public final ReadWriteProperty e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f68o;
    public final Lazy p;
    public final Lazy q;

    public static final class n extends ObservableProperty<Integer> {
        public final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object obj, d dVar) {
            super(obj);
            this.a = dVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Integer num, Integer num2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            int iIntValue = num2.intValue();
            this.a.getIndicatorLabel().setText(String.valueOf(iIntValue));
            this.a.getDecreaseIcon().setEnabled(iIntValue > 0);
            this.a.getDecreaseIcon().setAlpha(iIntValue > 0 ? 1.0f : 0.3f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new n(1, this);
        this.f = LazyKt.lazy(new e(context));
        this.g = LazyKt.lazy(new f(context));
        this.h = LazyKt.lazy(new C0176d(context));
        this.i = LazyKt.lazy(new o(context));
        this.j = LazyKt.lazy(new p(context));
        this.k = LazyKt.lazy(new h(context));
        this.l = LazyKt.lazy(new b(context, this));
        this.m = LazyKt.lazy(new g(context, this));
        this.n = LazyKt.lazy(new i(context, this));
        this.f68o = LazyKt.lazy(new k(context));
        this.p = LazyKt.lazy(new j(context));
        this.q = LazyKt.lazy(new l(context));
        setId(View.generateViewId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatImageView getDecreaseIcon() {
        return (AppCompatImageView) this.l.getValue();
    }

    private final View getImageBorder() {
        return (View) this.h.getValue();
    }

    private final FrameLayout getImageContainer() {
        return (FrameLayout) this.f.getValue();
    }

    private final ImageView getImageView() {
        return (ImageView) this.g.getValue();
    }

    private final AppCompatImageView getIncreaseIcon() {
        return (AppCompatImageView) this.m.getValue();
    }

    private final LinearLayout getIndicatorContainer() {
        return (LinearLayout) this.k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppCompatTextView getIndicatorLabel() {
        return (AppCompatTextView) this.n.getValue();
    }

    private final AppCompatTextView getOldPriceTextView() {
        return (AppCompatTextView) this.p.getValue();
    }

    private final LinearLayout getPriceContainer() {
        return (LinearLayout) this.f68o.getValue();
    }

    private final AppCompatTextView getPriceTextView() {
        return (AppCompatTextView) this.q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getQuantity() {
        return ((Number) this.e.getValue(this, r[0])).intValue();
    }

    private final AppCompatTextView getTitleTextView() {
        return (AppCompatTextView) this.i.getValue();
    }

    private final AppCompatTextView getVariantTextView() {
        return (AppCompatTextView) this.j.getValue();
    }

    private final void setQuantity(int i2) {
        this.e.setValue(this, r[0], Integer.valueOf(i2));
    }

    public static final void a(d dVar, com.appsamurai.storyly.storylypresenter.cart.list.a aVar, boolean z) {
        dVar.getDecreaseIcon().setEnabled(false);
        dVar.getIncreaseIcon().setEnabled(false);
        boolean z2 = aVar == com.appsamurai.storyly.storylypresenter.cart.list.a.Default;
        AppCompatImageView increaseIcon = z ? dVar.getIncreaseIcon() : dVar.getDecreaseIcon();
        int i2 = z ? R.drawable.st_incrase_icon : R.drawable.st_decrease_icon;
        if (!z2) {
            i2 = R.drawable.st_load_icon;
        }
        increaseIcon.setImageResource(i2);
        if (z2) {
            dVar.getDecreaseIcon().setAlpha(dVar.getQuantity() > 0 ? 1.0f : 0.3f);
            dVar.getDecreaseIcon().setEnabled(dVar.getQuantity() > 0);
            dVar.getIncreaseIcon().setEnabled(true);
            dVar.getIncreaseIcon().clearAnimation();
            dVar.getDecreaseIcon().clearAnimation();
            return;
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatCount(-1);
        increaseIcon.startAnimation(rotateAnimation);
    }

    public final void setupView$storyly_release(STRCartItem sTRCartItem) {
        int i2;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        String strA;
        STRProductItem item;
        String strA2;
        STRProductItem item2;
        Intrinsics.checkNotNullParameter(sTRCartItem, "");
        this.c = sTRCartItem;
        double dHeight = ((double) com.appsamurai.storyly.util.o.b().height()) * 0.189d;
        double d = 0.132d * dHeight;
        int i3 = (int) (0.01d * dHeight);
        int i4 = (int) (0.8d * dHeight);
        int i5 = (int) (0.082d * dHeight);
        double d2 = 0.1d * dHeight;
        int i6 = (int) d2;
        int i7 = (int) (0.33d * dHeight);
        int i8 = (int) (0.198d * dHeight);
        float f2 = (float) (dHeight * 0.115d);
        int i9 = (int) (dHeight * 0.066d);
        int i10 = (int) d;
        float f3 = (float) (dHeight * 0.107d);
        int i11 = (int) (dHeight * 0.033d);
        float f4 = (float) d2;
        FrameLayout imageContainer = getImageContainer();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i4), Integer.valueOf(i4));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(15);
        layoutParams2.addRule(18, getId());
        layoutParams2.setMarginStart(i6);
        layoutParams2.setMarginEnd(i6);
        Unit unit = Unit.INSTANCE;
        addView(imageContainer, layoutParams);
        FrameLayout imageContainer2 = getImageContainer();
        ImageView imageView = getImageView();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i4), Integer.valueOf(i4));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        Unit unit2 = Unit.INSTANCE;
        imageContainer2.addView(imageView, layoutParams3);
        View imageBorder = getImageBorder();
        ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i4), Integer.valueOf(i4));
        Intrinsics.checkNotNullExpressionValue(layoutParams4, "");
        Unit unit3 = Unit.INSTANCE;
        imageContainer2.addView(imageBorder, layoutParams4);
        Unit unit4 = Unit.INSTANCE;
        AppCompatTextView titleTextView = getTitleTextView();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(10);
        layoutParams6.addRule(17, getImageContainer().getId());
        layoutParams6.addRule(21);
        layoutParams6.topMargin = i10;
        Unit unit5 = Unit.INSTANCE;
        addView(titleTextView, layoutParams5);
        AppCompatTextView variantTextView = getVariantTextView();
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        layoutParams8.addRule(3, getTitleTextView().getId());
        layoutParams8.addRule(17, getImageContainer().getId());
        layoutParams8.addRule(21);
        layoutParams8.topMargin = i11;
        Unit unit6 = Unit.INSTANCE;
        addView(variantTextView, layoutParams7);
        LinearLayout indicatorContainer = getIndicatorContainer();
        ViewGroup.LayoutParams layoutParams9 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i7));
        Intrinsics.checkNotNullExpressionValue(layoutParams9, "");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        layoutParams10.addRule(21);
        layoutParams10.addRule(12);
        layoutParams10.bottomMargin = i6;
        layoutParams10.setMarginEnd(i6);
        Unit unit7 = Unit.INSTANCE;
        addView(indicatorContainer, layoutParams9);
        LinearLayout indicatorContainer2 = getIndicatorContainer();
        AppCompatImageView decreaseIcon = getDecreaseIcon();
        ViewGroup.LayoutParams layoutParams11 = (ViewGroup.LayoutParams) ConstraintLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i8), Integer.valueOf(i8));
        Intrinsics.checkNotNullExpressionValue(layoutParams11, "");
        ConstraintLayout.LayoutParams layoutParams12 = (ConstraintLayout.LayoutParams) layoutParams11;
        layoutParams12.setMarginStart(i9);
        layoutParams12.setMarginEnd(i9);
        Unit unit8 = Unit.INSTANCE;
        indicatorContainer2.addView(decreaseIcon, layoutParams11);
        indicatorContainer2.addView(getIndicatorLabel());
        AppCompatImageView increaseIcon = getIncreaseIcon();
        ViewGroup.LayoutParams layoutParams13 = (ViewGroup.LayoutParams) ConstraintLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i8), Integer.valueOf(i8));
        Intrinsics.checkNotNullExpressionValue(layoutParams13, "");
        ConstraintLayout.LayoutParams layoutParams14 = (ConstraintLayout.LayoutParams) layoutParams13;
        layoutParams14.setMarginStart(i9);
        layoutParams14.setMarginEnd(i9);
        Unit unit9 = Unit.INSTANCE;
        indicatorContainer2.addView(increaseIcon, layoutParams13);
        Unit unit10 = Unit.INSTANCE;
        LinearLayout priceContainer = getPriceContainer();
        ViewGroup.LayoutParams layoutParams15 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams15, "");
        RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) layoutParams15;
        layoutParams16.addRule(16, getIndicatorContainer().getId());
        layoutParams16.addRule(17, getImageContainer().getId());
        layoutParams16.addRule(6, getIndicatorContainer().getId());
        layoutParams16.addRule(8, getIndicatorContainer().getId());
        Unit unit11 = Unit.INSTANCE;
        addView(priceContainer, layoutParams15);
        LinearLayout priceContainer2 = getPriceContainer();
        AppCompatTextView oldPriceTextView = getOldPriceTextView();
        ViewGroup.LayoutParams layoutParams17 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams17, "");
        ((RelativeLayout.LayoutParams) layoutParams17).bottomMargin = i11;
        Unit unit12 = Unit.INSTANCE;
        priceContainer2.addView(oldPriceTextView, layoutParams17);
        AppCompatTextView priceTextView = getPriceTextView();
        ViewGroup.LayoutParams layoutParams18 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams18, "");
        Unit unit13 = Unit.INSTANCE;
        priceContainer2.addView(priceTextView, layoutParams18);
        Unit unit14 = Unit.INSTANCE;
        setQuantity(sTRCartItem.getQuantity());
        List<String> imageUrls = sTRCartItem.getItem().getImageUrls();
        String str = imageUrls == null ? null : (String) CollectionsKt.firstOrNull((List) imageUrls);
        if (i5 > 0) {
            i2 = i5;
            requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCorners(i2)), true);
        } else {
            i2 = i5;
            requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new CenterCrop(), true);
        }
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
        Glide.ColorUtils(getContext()).IsEnabledMessageCompanion(str).ColorUtils(DiskCacheStrategy.IsEnabledMessage).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion).ColorUtils(getImageView());
        setBackground(com.appsamurai.storyly.util.ui.b.a(this, -1, (float) d, Integer.valueOf(Color.parseColor("#EEEEEE")), i3));
        getImageBorder().setBackground(com.appsamurai.storyly.util.ui.b.a(this, 0, i2, Integer.valueOf(Color.parseColor("#EEEEEE")), i3, 1));
        getIndicatorContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, -1, i7 / 2, Integer.valueOf(Color.parseColor("#E0E0E0")), i3));
        AppCompatTextView titleTextView2 = getTitleTextView();
        titleTextView2.setText(sTRCartItem.getItem().getTitle());
        titleTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        titleTextView2.setTextSize(0, f2);
        Unit unit15 = Unit.INSTANCE;
        AppCompatTextView variantTextView2 = getVariantTextView();
        a(0, new SpannableStringBuilder(), f3, sTRCartItem.getItem().getVariants(), new m(variantTextView2));
        variantTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        variantTextView2.setTextSize(0, f3);
        Unit unit16 = Unit.INSTANCE;
        AppCompatTextView indicatorLabel = getIndicatorLabel();
        indicatorLabel.setText(String.valueOf(getQuantity()));
        indicatorLabel.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        indicatorLabel.setTextSize(0, f2);
        Unit unit17 = Unit.INSTANCE;
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release = this.a.getProduct().getPriceFormatter$storyly_release();
        if (priceFormatter$storyly_release == null) {
            strA = null;
        } else {
            STRCartItem sTRCartItem2 = this.c;
            Float totalPrice = sTRCartItem2 == null ? null : sTRCartItem2.getTotalPrice();
            STRCartItem sTRCartItem3 = this.c;
            strA = priceFormatter$storyly_release.a(totalPrice, (sTRCartItem3 == null || (item = sTRCartItem3.getItem()) == null) ? null : item.getCurrency());
        }
        AppCompatTextView priceTextView2 = getPriceTextView();
        priceTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.util.d.a(priceTextView2, true, false);
        priceTextView2.setTextSize(0, f2);
        priceTextView2.setText(strA);
        priceTextView2.setVisibility(strA != null ? 0 : 8);
        Unit unit18 = Unit.INSTANCE;
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release2 = this.a.getProduct().getPriceFormatter$storyly_release();
        if (priceFormatter$storyly_release2 == null) {
            strA2 = null;
        } else {
            STRCartItem sTRCartItem4 = this.c;
            Float oldTotalPrice = sTRCartItem4 == null ? null : sTRCartItem4.getOldTotalPrice();
            STRCartItem sTRCartItem5 = this.c;
            strA2 = priceFormatter$storyly_release2.a(oldTotalPrice, (sTRCartItem5 == null || (item2 = sTRCartItem5.getItem()) == null) ? null : item2.getCurrency());
        }
        AppCompatTextView oldPriceTextView2 = getOldPriceTextView();
        oldPriceTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        oldPriceTextView2.setTextSize(0, f4);
        oldPriceTextView2.setText(strA2);
        STRCartItem sTRCartItem6 = this.c;
        Float totalPrice2 = sTRCartItem6 == null ? null : sTRCartItem6.getTotalPrice();
        STRCartItem sTRCartItem7 = this.c;
        oldPriceTextView2.setVisibility((Intrinsics.areEqual(totalPrice2, sTRCartItem7 != null ? sTRCartItem7.getOldTotalPrice() : null) || strA2 == null) ? 8 : 0);
        Unit unit19 = Unit.INSTANCE;
    }

    public static final class b extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        public static final void a(d dVar, View view) {
            Intrinsics.checkNotNullParameter(dVar, "");
            STRCartItem sTRCartItem = dVar.c;
            if (sTRCartItem == null) {
                return;
            }
            d.a(dVar, com.appsamurai.storyly.storylypresenter.cart.list.a.Loading, false);
            Function3<STRCartItem, Integer, Function0<Unit>, Unit> onUpdateCart$storyly_release = dVar.getOnUpdateCart$storyly_release();
            if (onUpdateCart$storyly_release != null) {
                onUpdateCart$storyly_release.invoke(STRCartItem.copy$default(sTRCartItem, null, sTRCartItem.getQuantity() - 1, null, null, 13, null), -1, new a(dVar));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final d dVar = this.b;
            appCompatImageView.setImageResource(R.drawable.st_decrease_icon);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setEnabled(false);
            appCompatImageView.setAlpha(0.3f);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.list.d$b$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.b.m626x3cefcf1e(dVar, view);
                }
            });
            return appCompatImageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView-, reason: not valid java name */
        public static /* synthetic */ void m626x3cefcf1e(d dVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(dVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        public static final class a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ d a;

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                d.a(this.a, com.appsamurai.storyly.storylypresenter.cart.list.a.Default, false);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar) {
                super(0);
                this.a = dVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        public static final void a(d dVar, View view) {
            Intrinsics.checkNotNullParameter(dVar, "");
            STRCartItem sTRCartItem = dVar.c;
            if (sTRCartItem == null) {
                return;
            }
            d.a(dVar, com.appsamurai.storyly.storylypresenter.cart.list.a.Loading, true);
            Function3<STRCartItem, Integer, Function0<Unit>, Unit> onUpdateCart$storyly_release = dVar.getOnUpdateCart$storyly_release();
            if (onUpdateCart$storyly_release != null) {
                onUpdateCart$storyly_release.invoke(STRCartItem.copy$default(sTRCartItem, null, sTRCartItem.getQuantity() + 1, null, null, 13, null), 1, new a(dVar));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final d dVar = this.b;
            appCompatImageView.setImageResource(R.drawable.st_incrase_icon);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.list.d$g$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.g.m627x3cefcf1e(dVar, view);
                }
            });
            return appCompatImageView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView-, reason: not valid java name */
        public static /* synthetic */ void m627x3cefcf1e(d dVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(dVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        public static final class a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ d a;

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                d.a(this.a, com.appsamurai.storyly.storylypresenter.cart.list.a.Default, true);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar) {
                super(0);
                this.a = dVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
        }
    }

    public final void a(int i2, SpannableStringBuilder spannableStringBuilder, float f2, List<STRProductVariant> list, Function1<? super SpannableStringBuilder, Unit> function1) {
        STRProductVariant sTRProductVariant;
        int i3;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        int i4 = i2;
        while (true) {
            sTRProductVariant = (STRProductVariant) com.appsamurai.storyly.util.f.a(list, Integer.valueOf(i4));
            if (sTRProductVariant == null) {
                function1.invoke(spannableStringBuilder);
            }
            com.appsamurai.storyly.data.managers.product.d sourceType$storyly_release = sTRProductVariant == null ? null : sTRProductVariant.getSourceType();
            i3 = sourceType$storyly_release == null ? -1 : a.$EnumSwitchMapping$0[sourceType$storyly_release.ordinal()];
            if (i3 == 1) {
                spannableStringBuilder.append((CharSequence) sTRProductVariant.getValue());
                if (i4 != CollectionsKt.getLastIndex(list)) {
                    spannableStringBuilder.append(", ");
                }
            } else {
                if (i3 != 2) {
                    break;
                }
                a(Intrinsics.stringPlus("PLACE_HOLDER", Integer.valueOf(i4)), spannableStringBuilder, f2, com.appsamurai.storyly.util.ui.b.a(this, Color.parseColor(sTRProductVariant.getValue()), f2 / 2.0f, null, 0, 12));
                if (i4 != CollectionsKt.getLastIndex(list)) {
                    spannableStringBuilder.append(", ");
                }
            }
            i4++;
        }
        if (i3 == 3) {
            String value = sTRProductVariant.getValue();
            float f3 = f2 / 2.0f;
            c cVar = new c(i4, list, spannableStringBuilder, this, f2, function1);
            if (f3 > 0.0f) {
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCorners((int) f3)), true);
            } else {
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new CenterCrop(), true);
            }
            Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
            int i5 = (int) f2;
            RequestBuilder requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext()).IsEnabledMessageCompanion(value).ColorUtilsCompanion(i5, i5).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion);
            com.appsamurai.storyly.storylypresenter.cart.list.e eVar = new com.appsamurai.storyly.storylypresenter.cart.list.e(cVar);
            requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
            RequestBuilder requestBuilderIsEnabledMessage = requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(eVar);
            this.d = requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError());
        }
    }

    public final void a(String str, SpannableStringBuilder spannableStringBuilder, float f2, Drawable drawable) {
        spannableStringBuilder.append((CharSequence) str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null);
        int length = str.length();
        int i2 = (int) f2;
        drawable.setBounds(0, 0, i2, i2);
        spannableStringBuilder.setSpan(new ImageSpan(drawable, 2), iIndexOf$default, length + iIndexOf$default, 17);
    }

    public final void a() {
        Target<?> target = this.d;
        if (target != null) {
            Glide.ColorUtils(getContext()).ColorUtils(target);
        }
        this.d = null;
        Glide.ColorUtils(getContext()).ColorUtils(new RequestManager.ClearTarget(getImageView()));
        getImageContainer().removeAllViews();
        getIndicatorContainer().removeAllViews();
        getPriceContainer().removeAllViews();
        removeAllViews();
    }

    public final void setOnUpdateCart$storyly_release(Function3<? super STRCartItem, ? super Integer, ? super Function0<Unit>, Unit> function3) {
        this.b = function3;
    }

    public final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.appsamurai.storyly.data.managers.product.d.values().length];
            iArr[2] = 1;
            iArr[0] = 2;
            iArr[1] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class c extends Lambda implements Function1<Drawable, Unit> {
        public final /* synthetic */ int a;
        public final /* synthetic */ List<STRProductVariant> b;
        public final /* synthetic */ SpannableStringBuilder c;
        public final /* synthetic */ d d;
        public final /* synthetic */ float e;
        public final /* synthetic */ Function1<SpannableStringBuilder, Unit> f;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Drawable drawable) {
            Drawable drawable2 = drawable;
            if (drawable2 != null) {
                d dVar = this.d;
                int i = this.a;
                dVar.a(Intrinsics.stringPlus("PLACE_HOLDER", Integer.valueOf(i)), this.c, this.e, drawable2);
            }
            if (this.a != CollectionsKt.getLastIndex(this.b)) {
                this.c.append((CharSequence) ", ");
            }
            this.d.a(this.a + 1, this.c, this.e, this.b, this.f);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i, List<STRProductVariant> list, SpannableStringBuilder spannableStringBuilder, d dVar, float f, Function1<? super SpannableStringBuilder, Unit> function1) {
            super(1);
            this.a = i;
            this.b = list;
            this.c = spannableStringBuilder;
            this.d = dVar;
            this.e = f;
            this.f = function1;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.cart.list.d$d, reason: collision with other inner class name */
    public static final class C0176d extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return new View(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0176d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setId(View.generateViewId());
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return imageView;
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
            linearLayout.setGravity(17);
            linearLayout.setOrientation(0);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            d dVar = this.b;
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setText(String.valueOf(dVar.getQuantity()));
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(8388613);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextColor(-16777216);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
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
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            appCompatTextView.setTextColor(Color.parseColor("#757575"));
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(16);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class l extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class m extends Lambda implements Function1<SpannableStringBuilder, Unit> {
        public final /* synthetic */ AppCompatTextView a;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(SpannableStringBuilder spannableStringBuilder) {
            SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
            Intrinsics.checkNotNullParameter(spannableStringBuilder2, "");
            this.a.setText(spannableStringBuilder2);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(AppCompatTextView appCompatTextView) {
            super(1);
            this.a = appCompatTextView;
        }
    }

    public static final class o extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setTextAlignment(5);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class p extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setTextColor(Color.parseColor("#616161"));
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextAlignment(5);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final Function3<STRCartItem, Integer, Function0<Unit>, Unit> getOnUpdateCart$storyly_release() {
        return this.b;
    }

    public final STRConfig getConfig() {
        return this.a;
    }
}
