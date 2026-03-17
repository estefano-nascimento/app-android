package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import com.appsamurai.storyly.storylypresenter.storylylayer.d3;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.dynatrace.android.callback.Callback;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d3 extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public final STRConfig h;
    public com.appsamurai.storyly.data.t0 i;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> j;
    public Function0<Unit> k;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> l;
    public float m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f85o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public static final class f implements RequestListener<Drawable> {
        public f() {
        }

        public static final void a(d3 d3Var) {
            Intrinsics.checkNotNullParameter(d3Var, "");
            d3Var.getOnLayerLoadFail$storyly_release().invoke();
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onLoadFailed(GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
            Handler handler = new Handler(Looper.getMainLooper());
            final d3 d3Var = d3.this;
            handler.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.d3$f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    d3.f.a(d3Var);
                }
            });
            return false;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public final boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
            d3.this.getOnLayerLoad$storyly_release().invoke();
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.n = LazyKt.lazy(new e(context, this));
        this.f85o = LazyKt.lazy(new a(context));
        this.p = LazyKt.lazy(new g(context));
        this.q = LazyKt.lazy(new b(context));
        this.r = LazyKt.lazy(new d(context));
        this.s = LazyKt.lazy(new c(context));
    }

    private final AppCompatImageView getImageView() {
        return (AppCompatImageView) this.f85o.getValue();
    }

    private final AppCompatTextView getOldPriceTextView() {
        return (AppCompatTextView) this.q.getValue();
    }

    private final ImageView getPointButton() {
        return (ImageView) this.s.getValue();
    }

    private final AppCompatTextView getPriceTextView() {
        return (AppCompatTextView) this.r.getValue();
    }

    private final RelativeLayout getProductCardView() {
        return (RelativeLayout) this.n.getValue();
    }

    private final AppCompatTextView getTitleTextView() {
        return (AppCompatTextView) this.p.getValue();
    }

    private final void setImageFromSource(String str) {
        RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(str);
        f fVar = new f();
        requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
        RequestBuilder<Drawable> requestBuilderIsEnabledMessage = requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(fVar);
        requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError());
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        removeAllViews();
        getProductCardView().removeAllViews();
    }

    public final Function0<Unit> getOnImageReady$storyly_release() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.l;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.j;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public static final class e extends Lambda implements Function0<RelativeLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d3 b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RelativeLayout invoke() {
            RelativeLayout relativeLayout = new RelativeLayout(this.a);
            final d3 d3Var = this.b;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.d3$e$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d3.e.m670instrumented$0$a$LandroidwidgetRelativeLayout(d3Var, view);
                }
            });
            return relativeLayout;
        }

        public static final void a(d3 d3Var, View view) {
            Intrinsics.checkNotNullParameter(d3Var, "");
            d3Var.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.G, d3Var.getStorylyLayerItem$storyly_release(), null, null, null);
            a.C0196a.a(d3Var, d3Var.getStorylyLayerItem$storyly_release(), null, null, 6, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroid-widget-RelativeLayout-, reason: not valid java name */
        public static /* synthetic */ void m670instrumented$0$a$LandroidwidgetRelativeLayout(d3 d3Var, View view) {
            Callback.onClick_enter(view);
            try {
                a(d3Var, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, d3 d3Var) {
            super(0);
            this.a = context;
            this.b = d3Var;
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.t0 t0Var = null;
        com.appsamurai.storyly.data.t0 t0Var2 = p0Var instanceof com.appsamurai.storyly.data.t0 ? (com.appsamurai.storyly.data.t0) p0Var : null;
        if (t0Var2 == null) {
            return;
        }
        this.i = t0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        setStorylyProductLayerItem$storyly_release(q0Var.k);
        setRotation(q0Var.h);
        com.appsamurai.storyly.data.t0 t0Var3 = this.i;
        if (t0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            t0Var = t0Var3;
        }
        setImageFromSource(t0Var.a);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        Map<com.appsamurai.storyly.data.p, List<STRProductItem>> map;
        Collection<List<STRProductItem>> collectionValues;
        List list;
        Intrinsics.checkNotNullParameter(fVar, "");
        float fB = fVar.b();
        float fA = fVar.a();
        int iRoundToInt = MathKt.roundToInt(((double) fB) * (((double) getStorylyLayerItem$storyly_release().d) / 100.0d));
        int iRoundToInt2 = MathKt.roundToInt(((double) fA) * (((double) getStorylyLayerItem$storyly_release().e) / 100.0d));
        float f2 = iRoundToInt;
        com.appsamurai.storyly.data.t0 t0Var = this.i;
        if (t0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var = null;
        }
        float f3 = t0Var.b / 100.0f;
        int i = (int) (0.01f * f2);
        float f4 = (int) (0.14f * f2);
        int i2 = (int) (0.071f * f2);
        int i3 = iRoundToInt - (i2 * 2);
        float f5 = i3;
        com.appsamurai.storyly.data.t0 t0Var2 = this.i;
        if (t0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var2 = null;
        }
        this.m = ((t0Var2.b - 1.0f) / 100.0f) * f5;
        com.appsamurai.storyly.data.t0 t0Var3 = this.i;
        if (t0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var3 = null;
        }
        float f6 = t0Var3.b / 100.0f;
        int i4 = (int) (0.08f * f2);
        int i5 = (int) (iRoundToInt2 * 0.025f);
        float f7 = f4 * 0.85f;
        int i6 = (int) (f4 * 2.0f);
        int i7 = (int) (f4 * 0.7f);
        int i8 = (int) (f2 * 0.55f);
        int i9 = (int) f4;
        int i10 = (int) (f2 * 0.211f);
        com.appsamurai.storyly.data.t0 t0Var4 = this.i;
        if (t0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var4 = null;
        }
        float f8 = t0Var4.b > 0.0f ? i10 * 0.3f : 0.0f;
        AppCompatImageView imageView = getImageView();
        com.appsamurai.storyly.data.t0 t0Var5 = this.i;
        if (t0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var5 = null;
        }
        com.appsamurai.storyly.data.f fVar2 = t0Var5.s;
        Integer numValueOf = fVar2 == null ? null : Integer.valueOf(fVar2.a);
        float f9 = f8;
        int i11 = (int) (f5 * 0.0104f);
        com.appsamurai.storyly.data.t0 t0Var6 = this.i;
        if (t0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var6 = null;
        }
        com.appsamurai.storyly.data.f fVarB = t0Var6.t;
        if (fVarB == null) {
            fVarB = com.appsamurai.storyly.config.styling.a.COLOR_EEEEEE.b();
        }
        imageView.setBackground(a(numValueOf, i11, Integer.valueOf(fVarB.a), f5 * f6));
        com.appsamurai.storyly.data.t0 t0Var7 = this.i;
        if (t0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var7 = null;
        }
        String str = t0Var7.a;
        if (this.m > 0.0f) {
            requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCorners((int) this.m)), true);
        } else {
            requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new CenterCrop(), true);
        }
        Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
        RequestBuilder requestBuilderColorUtils = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(str).ColorUtils(DiskCacheStrategy.IsEnabledMessage);
        e3 e3Var = new e3(this);
        requestBuilderColorUtils.IsEnabledMessage = null;
        requestBuilderColorUtils.IsEnabledMessage(e3Var).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion).ColorUtils(getImageView());
        getImageView().setPadding(i11, i11, i11, i11);
        setLayoutParams(a(new FrameLayout.LayoutParams(iRoundToInt, iRoundToInt2), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d()));
        RelativeLayout productCardView = getProductCardView();
        com.appsamurai.storyly.data.t0 t0Var8 = this.i;
        if (t0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var8 = null;
        }
        com.appsamurai.storyly.data.f fVar3 = t0Var8.s;
        if (fVar3 == null && (fVar3 = t0Var8.r) == null) {
            fVar3 = new com.appsamurai.storyly.data.f(-1);
        }
        int i12 = fVar3.a;
        com.appsamurai.storyly.data.t0 t0Var9 = this.i;
        if (t0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var9 = null;
        }
        com.appsamurai.storyly.data.f fVarB2 = t0Var9.t;
        if (fVarB2 == null) {
            fVarB2 = com.appsamurai.storyly.config.styling.a.COLOR_EEEEEE.b();
        }
        productCardView.setBackground(a(Integer.valueOf(i12), i, Integer.valueOf(fVarB2.a), f2 * f3));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.data.v0 storylyProductLayerItem$storyly_release = getStorylyProductLayerItem$storyly_release();
        STRProductItem sTRProductItem = (storylyProductLayerItem$storyly_release == null || (map = storylyProductLayerItem$storyly_release.a) == null || (collectionValues = map.values()) == null || (list = (List) CollectionsKt.firstOrNull(collectionValues)) == null) ? null : (STRProductItem) CollectionsKt.firstOrNull(list);
        com.appsamurai.storyly.data.t0 t0Var10 = this.i;
        if (t0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var10 = null;
        }
        com.appsamurai.storyly.data.t0 t0Var11 = this.i;
        if (t0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var11 = null;
        }
        String strA = t0Var10.a(sTRProductItem, t0Var11.c);
        AppCompatTextView titleTextView = getTitleTextView();
        titleTextView.setVisibility(StringsKt.isBlank(strA) ? 8 : 0);
        titleTextView.setLineHeight(i9);
        titleTextView.setTextSize(0, f7);
        titleTextView.setText(strA);
        com.appsamurai.storyly.data.t0 t0Var12 = this.i;
        if (t0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var12 = null;
        }
        com.appsamurai.storyly.data.f fVarB3 = t0Var12.d;
        if (fVarB3 == null && (fVarB3 = t0Var12.q) == null) {
            fVarB3 = com.appsamurai.storyly.config.styling.a.COLOR_212121.b();
        }
        titleTextView.setTextColor(fVarB3.a);
        titleTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        titleTextView.setPadding(0, 0, 0, 0);
        titleTextView.setLineSpacing(0.0f, 1.0f);
        Unit unit2 = Unit.INSTANCE;
        com.appsamurai.storyly.data.t0 t0Var13 = this.i;
        if (t0Var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var13 = null;
        }
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release = this.h.getProduct().getPriceFormatter$storyly_release();
        com.appsamurai.storyly.data.t0 t0Var14 = this.i;
        if (t0Var14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var14 = null;
        }
        String strA2 = t0Var13.a(sTRProductItem, priceFormatter$storyly_release, t0Var14.k);
        AppCompatTextView oldPriceTextView = getOldPriceTextView();
        oldPriceTextView.setVisibility(StringsKt.isBlank(strA2) ? 8 : 0);
        oldPriceTextView.setText(strA2);
        oldPriceTextView.setLineHeight(i7);
        oldPriceTextView.setTextSize(0, f7 * 0.85f);
        com.appsamurai.storyly.data.t0 t0Var15 = this.i;
        if (t0Var15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var15 = null;
        }
        com.appsamurai.storyly.data.f fVarB4 = t0Var15.n;
        if (fVarB4 == null) {
            fVarB4 = com.appsamurai.storyly.config.styling.a.COLOR_757575.b();
        }
        oldPriceTextView.setTextColor(fVarB4.a);
        oldPriceTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.t0 t0Var16 = this.i;
        if (t0Var16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var16 = null;
        }
        boolean z = t0Var16.l;
        com.appsamurai.storyly.data.t0 t0Var17 = this.i;
        if (t0Var17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var17 = null;
        }
        com.appsamurai.storyly.util.d.a(oldPriceTextView, z, t0Var17.m);
        oldPriceTextView.setPadding(0, 0, 0, 0);
        oldPriceTextView.setLineSpacing(0.0f, 1.0f);
        Unit unit3 = Unit.INSTANCE;
        com.appsamurai.storyly.data.t0 t0Var18 = this.i;
        if (t0Var18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var18 = null;
        }
        com.appsamurai.storyly.util.formatter.f priceFormatter$storyly_release2 = this.h.getProduct().getPriceFormatter$storyly_release();
        com.appsamurai.storyly.data.t0 t0Var19 = this.i;
        if (t0Var19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var19 = null;
        }
        String strB = t0Var18.b(sTRProductItem, priceFormatter$storyly_release2, t0Var19.g);
        AppCompatTextView priceTextView = getPriceTextView();
        priceTextView.setVisibility(StringsKt.isBlank(strB) ? 4 : 0);
        priceTextView.setGravity(16);
        priceTextView.setLineHeight(i9);
        priceTextView.setText(strB);
        priceTextView.setTextSize(0, f7);
        com.appsamurai.storyly.data.t0 t0Var20 = this.i;
        if (t0Var20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var20 = null;
        }
        com.appsamurai.storyly.data.f fVarB5 = t0Var20.j;
        if (fVarB5 == null && (fVarB5 = t0Var20.q) == null) {
            fVarB5 = com.appsamurai.storyly.config.styling.a.COLOR_212121.b();
        }
        priceTextView.setTextColor(fVarB5.a);
        priceTextView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        com.appsamurai.storyly.data.t0 t0Var21 = this.i;
        if (t0Var21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var21 = null;
        }
        boolean z2 = t0Var21.h;
        com.appsamurai.storyly.data.t0 t0Var22 = this.i;
        if (t0Var22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var22 = null;
        }
        com.appsamurai.storyly.util.d.a(priceTextView, z2, t0Var22.i);
        priceTextView.setPadding(0, 0, 0, 0);
        priceTextView.setLineSpacing(0.0f, 1.0f);
        Unit unit4 = Unit.INSTANCE;
        ImageView pointButton = getPointButton();
        int i13 = (int) (i9 * 0.3f);
        pointButton.setPadding(i13, 0, i13, 0);
        Context context = pointButton.getContext();
        if (this.i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        pointButton.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.st_right_arrow_icon));
        com.appsamurai.storyly.data.t0 t0Var23 = this.i;
        if (t0Var23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            t0Var23 = null;
        }
        com.appsamurai.storyly.data.f fVarB6 = t0Var23.p;
        if (fVarB6 == null) {
            fVarB6 = com.appsamurai.storyly.config.styling.a.COLOR_F5F5F5.b();
        }
        pointButton.setBackground(a(Integer.valueOf(fVarB6.a), 0, null, f9));
        Unit unit5 = Unit.INSTANCE;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i3);
        layoutParams2.setMargins(i2, i2, i2, 0);
        Unit unit6 = Unit.INSTANCE;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iRoundToInt, i6);
        layoutParams3.addRule(3, getImageView().getId());
        layoutParams3.addRule(20);
        layoutParams3.setMarginStart(i4);
        layoutParams3.topMargin = i5;
        layoutParams3.setMarginEnd(i4);
        Unit unit7 = Unit.INSTANCE;
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(i8, i7);
        layoutParams4.addRule(2, getPriceTextView().getId());
        layoutParams4.addRule(20);
        layoutParams4.setMarginStart(i4);
        Unit unit8 = Unit.INSTANCE;
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(i8, i9);
        layoutParams5.addRule(8, getPointButton().getId());
        layoutParams5.addRule(6, getPointButton().getId());
        layoutParams5.addRule(20);
        layoutParams5.setMarginStart(i4);
        Unit unit9 = Unit.INSTANCE;
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams6.addRule(21);
        layoutParams6.addRule(12);
        layoutParams6.setMarginEnd(i4);
        layoutParams6.bottomMargin = i4;
        Unit unit10 = Unit.INSTANCE;
        e();
        addView(getProductCardView(), layoutParams);
        getProductCardView().addView(getImageView(), layoutParams2);
        getProductCardView().addView(getTitleTextView(), layoutParams3);
        getProductCardView().addView(getPriceTextView(), layoutParams5);
        getProductCardView().addView(getOldPriceTextView(), layoutParams4);
        getProductCardView().addView(getPointButton(), layoutParams6);
    }

    public final GradientDrawable a(Integer num, int i, Integer num2, float f2) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawable != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawable).mutate();
            if (num != null) {
                gradientDrawable.setColor(num.intValue());
            }
            if (num2 != null) {
                gradientDrawable.setStroke(i, num2.intValue());
            }
            gradientDrawable.setCornerRadius(f2);
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.j = function5;
    }

    public static final class a extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setId(View.generateViewId());
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setMaxLines(1);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setLineSpacing(0.0f, 0.0f);
            appCompatTextView.setPaintFlags(appCompatTextView.getPaintFlags() | 16);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setId(View.generateViewId());
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setId(View.generateViewId());
            appCompatTextView.setMaxLines(1);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setTextAlignment(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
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
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.l = function3;
    }

    public final void setOnImageReady$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.k = function0;
    }
}
