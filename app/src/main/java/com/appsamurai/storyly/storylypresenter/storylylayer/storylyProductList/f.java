package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.h1;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.f;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.dynatrace.android.callback.Callback;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends RelativeLayout {
    public final STRConfig a;
    public AnimatorSet b;
    public h1 c;
    public STRProductItem d;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> e;
    public Function2<? super String, ? super Integer, Unit> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f100o;
    public final Lazy p;

    public static final class h extends Lambda implements Function1<STRWishlistEventResult, Unit> {
        public final /* synthetic */ STRProductItem b;
        public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a c;

        public final void a(final STRWishlistEventResult sTRWishlistEventResult) {
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult, "");
            final f fVar = f.this;
            final STRProductItem sTRProductItem = this.b;
            final com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar = this.c;
            fVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.f$h$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    f.h.a(fVar, sTRProductItem, aVar, sTRWishlistEventResult);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(STRWishlistEventResult sTRWishlistEventResult) {
            a(sTRWishlistEventResult);
            return Unit.INSTANCE;
        }

        public static final void a(f fVar, STRProductItem sTRProductItem, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar, STRWishlistEventResult sTRWishlistEventResult) {
            int i;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(fVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult, "");
            fVar.getWishlistContainer().setClickable(true);
            fVar.getWishlistContainer().setEnabled(true);
            f.a(fVar);
            fVar.a(sTRProductItem, aVar.n, false);
            if (Intrinsics.areEqual(sTRProductItem.getWishlist(), Boolean.TRUE)) {
                h1 h1Var = aVar.n;
                if (h1Var != null) {
                    i = h1Var.b;
                    numValueOf = Integer.valueOf(i);
                }
                numValueOf = null;
            } else {
                h1 h1Var2 = aVar.n;
                if (h1Var2 != null) {
                    i = h1Var2.a;
                    numValueOf = Integer.valueOf(i);
                }
                numValueOf = null;
            }
            Function2<String, Integer, Unit> onShowToast$storyly_release = fVar.getOnShowToast$storyly_release();
            if (onShowToast$storyly_release != null) {
                onShowToast$storyly_release.invoke(sTRWishlistEventResult.getMessage(), numValueOf);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(STRProductItem sTRProductItem, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar) {
            super(1);
            this.b = sTRProductItem;
            this.c = aVar;
        }
    }

    public static final class i extends Lambda implements Function1<STRProductItem, Unit> {
        public final /* synthetic */ STRProductItem b;
        public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a c;

        public final void a(final STRProductItem sTRProductItem) {
            final f fVar = f.this;
            final STRProductItem sTRProductItem2 = this.b;
            final com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar = this.c;
            fVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.f$i$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    f.i.a(fVar, sTRProductItem2, sTRProductItem, aVar);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(STRProductItem sTRProductItem) {
            a(sTRProductItem);
            return Unit.INSTANCE;
        }

        public static final void a(f fVar, STRProductItem sTRProductItem, STRProductItem sTRProductItem2, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar) {
            int i;
            Intrinsics.checkNotNullParameter(fVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            fVar.getWishlistContainer().setClickable(true);
            fVar.getWishlistContainer().setEnabled(true);
            Integer numValueOf = null;
            sTRProductItem.setWishlist(sTRProductItem2 == null ? null : sTRProductItem2.getWishlist());
            f.a(fVar);
            fVar.a(sTRProductItem, aVar.n, false);
            if (sTRProductItem2 == null || !Intrinsics.areEqual(sTRProductItem2.getWishlist(), Boolean.TRUE)) {
                h1 h1Var = aVar.n;
                if (h1Var != null) {
                    i = h1Var.a;
                    numValueOf = Integer.valueOf(i);
                }
            } else {
                h1 h1Var2 = aVar.n;
                if (h1Var2 != null) {
                    i = h1Var2.b;
                    numValueOf = Integer.valueOf(i);
                }
            }
            String str = (sTRProductItem2 == null || !Intrinsics.areEqual(sTRProductItem2.getWishlist(), Boolean.TRUE)) ? aVar.l : aVar.m;
            Function2<String, Integer, Unit> onShowToast$storyly_release = fVar.getOnShowToast$storyly_release();
            if (onShowToast$storyly_release != null) {
                onShowToast$storyly_release.invoke(str, numValueOf);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(STRProductItem sTRProductItem, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar) {
            super(1);
            this.b = sTRProductItem;
            this.c = aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, AttributeSet attributeSet, int i2, STRConfig sTRConfig) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        this.g = LazyKt.lazy(new c(context, this));
        this.h = LazyKt.lazy(new d(context));
        this.i = LazyKt.lazy(new b(context));
        this.j = LazyKt.lazy(new j(context));
        this.k = LazyKt.lazy(new C0203f(context));
        this.l = LazyKt.lazy(new e(context));
        this.m = LazyKt.lazy(new g(context));
        this.n = LazyKt.lazy(new a(context));
        this.f100o = LazyKt.lazy(new k(context));
        this.p = LazyKt.lazy(new l(context));
        this.b = a(getWishlistIcon());
    }

    private final AppCompatButton getActionButton() {
        return (AppCompatButton) this.n.getValue();
    }

    private final View getImageBorder() {
        return (View) this.i.getValue();
    }

    private final FrameLayout getImageContainer() {
        return (FrameLayout) this.g.getValue();
    }

    private final AppCompatImageView getImageView() {
        return (AppCompatImageView) this.h.getValue();
    }

    private final AppCompatTextView getOldPriceTextView() {
        return (AppCompatTextView) this.l.getValue();
    }

    private final LinearLayout getPriceContainer() {
        return (LinearLayout) this.k.getValue();
    }

    private final AppCompatTextView getPriceTextView() {
        return (AppCompatTextView) this.m.getValue();
    }

    private final AppCompatTextView getTitleTextView() {
        return (AppCompatTextView) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getWishlistContainer() {
        return (LinearLayout) this.f100o.getValue();
    }

    private final AppCompatImageView getWishlistIcon() {
        return (AppCompatImageView) this.p.getValue();
    }

    public final void a(int i2, final STRProductItem sTRProductItem, final com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar) {
        int i3;
        int i4;
        double d2;
        int i5;
        int i6;
        int i7;
        int i8;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        String str;
        Intrinsics.checkNotNullParameter(aVar, "");
        if (sTRProductItem == null) {
            return;
        }
        this.d = sTRProductItem;
        float f = i2;
        int i9 = (int) (0.011f * f);
        int i10 = (int) (0.09f * f);
        int i11 = (int) (0.36f * f);
        int i12 = (int) (0.175f * f);
        double d3 = i12;
        int i13 = (int) (0.82f * f);
        float f2 = f * 0.125f;
        int i14 = (int) (i13 * 0.02f);
        int i15 = (int) (0.34f * f);
        double d4 = f * 0.165f;
        int i16 = (int) (((double) i2) * 0.024d);
        int i17 = (int) (0.15f * f);
        int i18 = (int) (0.012f * f);
        int i19 = (int) (0.17f * f);
        int i20 = (int) (f * 0.135f);
        int i21 = (int) (d3 * 0.925d);
        double d5 = i21;
        String strProvideFormattedSalesPrice$storyly_release = sTRProductItem.provideFormattedSalesPrice$storyly_release(this.a);
        String strProvideFormattedPrice$storyly_release = sTRProductItem.provideFormattedPrice$storyly_release(this.a);
        List<String> imageUrls = sTRProductItem.getImageUrls();
        boolean z = (imageUrls == null || (str = (String) CollectionsKt.firstOrNull((List) imageUrls)) == null || str.length() == 0) ? false : true;
        setBackground(com.appsamurai.storyly.util.ui.b.a(this, aVar.b, f * 0.18f, Integer.valueOf(aVar.a), i9));
        if (z) {
            FrameLayout imageContainer = getImageContainer();
            Class cls = Integer.TYPE;
            d2 = d5;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i13), Integer.valueOf(i13));
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMarginStart(i10);
            layoutParams2.addRule(13);
            layoutParams2.addRule(20);
            Unit unit = Unit.INSTANCE;
            addView(imageContainer, layoutParams);
            FrameLayout imageContainer2 = getImageContainer();
            AppCompatImageView imageView = getImageView();
            i4 = i21;
            ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i13), Integer.valueOf(i13));
            Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
            Unit unit2 = Unit.INSTANCE;
            imageContainer2.addView(imageView, layoutParams3);
            FrameLayout imageContainer3 = getImageContainer();
            View imageBorder = getImageBorder();
            ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) RelativeLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i13), Integer.valueOf(i13));
            Intrinsics.checkNotNullExpressionValue(layoutParams4, "");
            Unit unit3 = Unit.INSTANCE;
            imageContainer3.addView(imageBorder, layoutParams4);
            i5 = i19;
            i6 = i20;
            i7 = i18;
            getImageBorder().setBackground(com.appsamurai.storyly.util.ui.b.a(this, 0, f2, Integer.valueOf(Color.parseColor("#EEEEEE")), i14, 1));
            List<String> imageUrls2 = sTRProductItem.getImageUrls();
            String str2 = imageUrls2 == null ? null : (String) CollectionsKt.firstOrNull((List) imageUrls2);
            if (f2 > 0.0f) {
                i3 = 2;
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCorners((int) f2)), true);
            } else {
                i3 = 2;
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new CenterCrop(), true);
            }
            Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
            Glide.ColorUtilsCompanion(this).IsEnabledMessageCompanion(str2).ColorUtils(DiskCacheStrategy.IsEnabledMessage).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion).ColorUtils(getImageView());
        } else {
            i3 = 2;
            i4 = i21;
            d2 = d5;
            i5 = i19;
            i6 = i20;
            i7 = i18;
        }
        LinearLayout wishlistContainer = getWishlistContainer();
        Class cls2 = Integer.TYPE;
        Class[] clsArr = new Class[i3];
        clsArr[0] = cls2;
        clsArr[1] = cls2;
        Constructor constructor = RelativeLayout.LayoutParams.class.getConstructor(clsArr);
        Integer numValueOf = Integer.valueOf(i11);
        Object[] objArr = new Object[i3];
        objArr[0] = -2;
        objArr[1] = numValueOf;
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) constructor.newInstance(objArr);
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(6, getImageContainer().getId());
        layoutParams6.addRule(21);
        layoutParams6.setMarginEnd(i10);
        Unit unit4 = Unit.INSTANCE;
        addView(wishlistContainer, layoutParams5);
        AppCompatTextView titleTextView = getTitleTextView();
        Class[] clsArr2 = new Class[i3];
        clsArr2[0] = cls2;
        clsArr2[1] = cls2;
        Constructor constructor2 = RelativeLayout.LayoutParams.class.getConstructor(clsArr2);
        Integer numValueOf2 = Integer.valueOf(i11);
        Object[] objArr2 = new Object[i3];
        objArr2[0] = -2;
        objArr2[1] = numValueOf2;
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) constructor2.newInstance(objArr2);
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
        if (z) {
            layoutParams8.addRule(17, getImageContainer().getId());
        } else {
            layoutParams8.addRule(20);
            layoutParams8.setMarginStart(i10);
            layoutParams8.topMargin = i10;
        }
        layoutParams8.addRule(6, getImageContainer().getId());
        layoutParams8.addRule(16, getWishlistContainer().getId());
        layoutParams8.setMarginStart(i10);
        layoutParams8.setMarginEnd(i10);
        Unit unit5 = Unit.INSTANCE;
        addView(titleTextView, layoutParams7);
        LinearLayout wishlistContainer2 = getWishlistContainer();
        AppCompatImageView wishlistIcon = getWishlistIcon();
        Class[] clsArr3 = new Class[i3];
        clsArr3[0] = cls2;
        clsArr3[1] = cls2;
        Constructor constructor3 = RelativeLayout.LayoutParams.class.getConstructor(clsArr3);
        Integer numValueOf3 = Integer.valueOf(i17);
        Integer numValueOf4 = Integer.valueOf(i17);
        Object[] objArr3 = new Object[i3];
        objArr3[0] = numValueOf3;
        objArr3[1] = numValueOf4;
        ViewGroup.LayoutParams layoutParams9 = (ViewGroup.LayoutParams) constructor3.newInstance(objArr3);
        Intrinsics.checkNotNullExpressionValue(layoutParams9, "");
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
        layoutParams10.setMarginStart(i5);
        layoutParams10.setMarginEnd(i5);
        Unit unit6 = Unit.INSTANCE;
        wishlistContainer2.addView(wishlistIcon, layoutParams9);
        Unit unit7 = Unit.INSTANCE;
        AppCompatButton actionButton = getActionButton();
        Class[] clsArr4 = new Class[i3];
        clsArr4[0] = cls2;
        clsArr4[1] = cls2;
        Constructor constructor4 = RelativeLayout.LayoutParams.class.getConstructor(clsArr4);
        Integer numValueOf5 = Integer.valueOf(i15);
        Object[] objArr4 = new Object[i3];
        objArr4[0] = -2;
        objArr4[1] = numValueOf5;
        ViewGroup.LayoutParams layoutParams11 = (ViewGroup.LayoutParams) constructor4.newInstance(objArr4);
        Intrinsics.checkNotNullExpressionValue(layoutParams11, "");
        RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
        layoutParams12.addRule(12);
        layoutParams12.addRule(21);
        layoutParams12.bottomMargin = i10;
        layoutParams12.setMarginEnd(i10);
        Unit unit8 = Unit.INSTANCE;
        addView(actionButton, layoutParams11);
        LinearLayout priceContainer = getPriceContainer();
        Class[] clsArr5 = new Class[i3];
        clsArr5[0] = cls2;
        clsArr5[1] = cls2;
        Constructor constructor5 = RelativeLayout.LayoutParams.class.getConstructor(clsArr5);
        Object[] objArr5 = new Object[i3];
        objArr5[0] = -2;
        objArr5[1] = -2;
        ViewGroup.LayoutParams layoutParams13 = (ViewGroup.LayoutParams) constructor5.newInstance(objArr5);
        Intrinsics.checkNotNullExpressionValue(layoutParams13, "");
        RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) layoutParams13;
        String str3 = aVar.g;
        if (str3 == null || str3.length() == 0) {
            layoutParams14.addRule(12);
            layoutParams14.addRule(21);
            i8 = i6;
            layoutParams14.bottomMargin = i8;
        } else {
            layoutParams14.addRule(6, getActionButton().getId());
            layoutParams14.addRule(17, getImageContainer().getId());
            layoutParams14.addRule(16, getActionButton().getId());
            layoutParams14.addRule(8, getActionButton().getId());
            i8 = i6;
        }
        layoutParams14.setMarginStart(i8);
        layoutParams14.setMarginEnd(i8);
        Unit unit9 = Unit.INSTANCE;
        addView(priceContainer, layoutParams13);
        LinearLayout priceContainer2 = getPriceContainer();
        if (aVar.h) {
            AppCompatTextView priceTextView = getPriceTextView();
            Class[] clsArr6 = new Class[i3];
            clsArr6[0] = cls2;
            clsArr6[1] = cls2;
            Constructor constructor6 = ViewGroup.LayoutParams.class.getConstructor(clsArr6);
            Object[] objArr6 = new Object[i3];
            objArr6[0] = -2;
            objArr6[1] = -2;
            ViewGroup.LayoutParams layoutParams15 = (ViewGroup.LayoutParams) constructor6.newInstance(objArr6);
            Intrinsics.checkNotNullExpressionValue(layoutParams15, "");
            Unit unit10 = Unit.INSTANCE;
            priceContainer2.addView(priceTextView, layoutParams15);
        }
        if (sTRProductItem.hasSpecialPrice$storyly_release() && aVar.i) {
            AppCompatTextView oldPriceTextView = getOldPriceTextView();
            Class[] clsArr7 = new Class[i3];
            clsArr7[0] = cls2;
            clsArr7[1] = cls2;
            Constructor constructor7 = ViewGroup.LayoutParams.class.getConstructor(clsArr7);
            Object[] objArr7 = new Object[i3];
            objArr7[0] = -2;
            objArr7[1] = -2;
            ViewGroup.LayoutParams layoutParams16 = (ViewGroup.LayoutParams) constructor7.newInstance(objArr7);
            Intrinsics.checkNotNullExpressionValue(layoutParams16, "");
            Unit unit11 = Unit.INSTANCE;
            priceContainer2.addView(oldPriceTextView, layoutParams16);
        }
        Unit unit12 = Unit.INSTANCE;
        AppCompatTextView titleTextView2 = getTitleTextView();
        titleTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        titleTextView2.setText(sTRProductItem.getTitle());
        titleTextView2.setTextColor(aVar.c);
        titleTextView2.setLineHeight(i12);
        float f3 = (float) (d3 * 0.85d);
        titleTextView2.setTextSize(0, f3);
        titleTextView2.setVisibility((sTRProductItem.getTitle().length() == 0 || !aVar.j) ? 8 : 0);
        Unit unit13 = Unit.INSTANCE;
        AppCompatButton actionButton2 = getActionButton();
        String str4 = aVar.g;
        actionButton2.setVisibility((str4 == null || str4.length() == 0) ? 8 : 0);
        actionButton2.setPadding(i10, 0, i10, 0);
        actionButton2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        actionButton2.setText(aVar.g);
        actionButton2.setTextSize(0, (float) (d4 * 0.85d));
        actionButton2.setTextColor(aVar.e);
        actionButton2.setMaxWidth((int) (f * 1.25f));
        actionButton2.setGravity(17);
        actionButton2.setBackground(com.appsamurai.storyly.util.ui.b.a(actionButton2, aVar.d, i15 / 2, Integer.valueOf(com.appsamurai.storyly.util.g.a(aVar.e, 0.1f)), i16));
        Unit unit14 = Unit.INSTANCE;
        AppCompatTextView priceTextView2 = getPriceTextView();
        priceTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        if (strProvideFormattedSalesPrice$storyly_release == null) {
            strProvideFormattedSalesPrice$storyly_release = strProvideFormattedPrice$storyly_release;
        }
        priceTextView2.setText(strProvideFormattedSalesPrice$storyly_release);
        priceTextView2.setLineHeight(i12);
        priceTextView2.setTextColor(aVar.c);
        priceTextView2.setTextSize(0, f3);
        Unit unit15 = Unit.INSTANCE;
        AppCompatTextView oldPriceTextView2 = getOldPriceTextView();
        oldPriceTextView2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        oldPriceTextView2.setText(strProvideFormattedPrice$storyly_release);
        oldPriceTextView2.setLineHeight(i4);
        oldPriceTextView2.setTextColor(aVar.f);
        oldPriceTextView2.setTextSize(0, (float) (d2 * 0.85d));
        Unit unit16 = Unit.INSTANCE;
        getWishlistContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, -1, i11 / 2, Integer.valueOf(Color.parseColor("#E0E0E0")), i7));
        final i iVar = new i(sTRProductItem, aVar);
        final h hVar = new h(sTRProductItem, aVar);
        getWishlistContainer().setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.f$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.m694x6b4cc857(sTRProductItem, this, aVar, iVar, hVar, view);
            }
        });
        LinearLayout wishlistContainer3 = getWishlistContainer();
        Boolean bool = aVar.k;
        wishlistContainer3.setVisibility((bool == null || !bool.booleanValue()) ? 8 : 0);
        a(sTRProductItem, aVar.n, false);
    }

    public static final void a(STRProductItem sTRProductItem, f fVar, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar, Function1 function1, Function1 function12, View view) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        StorylyEvent storylyEvent = Intrinsics.areEqual(sTRProductItem.getWishlist(), Boolean.TRUE) ? StorylyEvent.StoryWishlistRemoved : StorylyEvent.StoryWishlistAdded;
        fVar.getWishlistContainer().setClickable(false);
        fVar.getWishlistContainer().setEnabled(false);
        fVar.a(sTRProductItem, aVar.n, true);
        AnimatorSet animatorSet = fVar.b;
        if (animatorSet != null) {
            animatorSet.start();
        }
        Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> onWishlistUpdate$storyly_release = fVar.getOnWishlistUpdate$storyly_release();
        if (onWishlistUpdate$storyly_release != null) {
            onWishlistUpdate$storyly_release.invoke(storylyEvent, sTRProductItem, function1, function12);
        }
    }

    public final void a(STRProductItem sTRProductItem, h1 h1Var, boolean z) {
        Integer numValueOf;
        this.c = h1Var;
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

    public static final void a(f fVar) {
        ArrayList<Animator> childAnimations;
        AnimatorSet animatorSet = fVar.b;
        if (animatorSet != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            Iterator<T> it = childAnimations.iterator();
            while (it.hasNext()) {
                ((Animator) it.next()).removeAllListeners();
            }
        }
        AnimatorSet animatorSet2 = fVar.b;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = fVar.b;
        if (animatorSet3 != null) {
            animatorSet3.end();
        }
        AnimatorSet animatorSet4 = fVar.b;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        fVar.getWishlistIcon().clearAnimation();
    }

    public final void a() {
        Glide.ColorUtilsCompanion(this).ColorUtils(new RequestManager.ClearTarget(getImageView()));
        removeAllViews();
        getPriceContainer().removeAllViews();
        getImageContainer().removeAllViews();
    }

    public final void setWishlistIconResource$storyly_release(h1 h1Var) {
        this.c = h1Var;
    }

    public final void setProductItem$storyly_release(STRProductItem sTRProductItem) {
        this.d = sTRProductItem;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.e = function4;
    }

    public final void setOnShowToast$storyly_release(Function2<? super String, ? super Integer, Unit> function2) {
        this.f = function2;
    }

    public final h1 getWishlistIconResource$storyly_release() {
        return this.c;
    }

    public final STRProductItem getProductItem$storyly_release() {
        return this.d;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.e;
    }

    public final Function2<String, Integer, Unit> getOnShowToast$storyly_release() {
        return this.f;
    }

    public final STRConfig getConfig() {
        return this.a;
    }

    public static final class a extends Lambda implements Function0<AppCompatButton> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatButton invoke() {
            AppCompatButton appCompatButton = new AppCompatButton(this.a);
            appCompatButton.setId(View.generateViewId());
            appCompatButton.setAllCaps(false);
            appCompatButton.setClickable(false);
            appCompatButton.setStateListAnimator(null);
            appCompatButton.setEllipsize(TextUtils.TruncateAt.END);
            appCompatButton.setSingleLine(true);
            appCompatButton.setTextAlignment(1);
            return appCompatButton;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return new View(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ f b;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            this.b.setGravity(13);
            frameLayout.setId(View.generateViewId());
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, f fVar) {
            super(0);
            this.a = context;
            this.b = fVar;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setGravity(8388613);
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.f$f, reason: collision with other inner class name */
    public static final class C0203f extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(8388613);
            linearLayout.setVerticalGravity(16);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0203f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(8388613);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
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
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setMaxLines(2);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextAlignment(5);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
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
            linearLayout.setGravity(17);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class l extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-ILcom-appsamurai-storyly-data-managers-product-STRProductItem-Lcom-appsamurai-storyly-storylypresenter-storylylayer-storylyProductList-a--V, reason: not valid java name */
    public static /* synthetic */ void m694x6b4cc857(STRProductItem sTRProductItem, f fVar, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.a aVar, Function1 function1, Function1 function12, View view) {
        Callback.onClick_enter(view);
        try {
            a(sTRProductItem, fVar, aVar, function1, function12, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
