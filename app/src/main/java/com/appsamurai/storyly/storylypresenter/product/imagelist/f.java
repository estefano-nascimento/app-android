package com.appsamurai.storyly.storylypresenter.product.imagelist;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends FrameLayout {
    public Target<?> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.b = LazyKt.lazy(new a(context));
        this.c = LazyKt.lazy(new c(context));
        this.d = LazyKt.lazy(new b(context));
    }

    public final STRCardView getCardView() {
        return (STRCardView) this.b.getValue();
    }

    public final View getImageBorder() {
        return (View) this.d.getValue();
    }

    public final ImageView getImageView() {
        return (ImageView) this.c.getValue();
    }

    public final void setupView(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        int iWidth = (int) (((double) o.b().width()) * 0.435d);
        float f = iWidth;
        float f2 = (int) (0.065f * f);
        getCardView().setRadius(1.1f * f2);
        getImageBorder().setBackground(com.appsamurai.storyly.util.ui.b.a(this, 0, f2, Integer.valueOf(Color.parseColor("#EEEEEE")), (int) (f * 0.01f), 1));
        STRCardView cardView = getCardView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(iWidth));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        Unit unit = Unit.INSTANCE;
        addView(cardView, layoutParams);
        d dVar = new d(iWidth, str);
        RequestBuilder<Bitmap> requestBuilderColorUtilsCompanion = Glide.ColorUtils(getContext().getApplicationContext()).ColorUtilsCompanion();
        requestBuilderColorUtilsCompanion.ColorUtilsCompanion = str;
        requestBuilderColorUtilsCompanion.ColorUtils = true;
        g gVar = new g(dVar);
        requestBuilderColorUtilsCompanion.IsEnabledMessage = null;
        RequestBuilder<Bitmap> requestBuilderIsEnabledMessage = requestBuilderColorUtilsCompanion.IsEnabledMessage(gVar);
        this.a = requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError());
    }

    public final void a() {
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getImageView()));
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(this.a);
        getCardView().removeAllViews();
        removeAllViews();
    }

    public static final void a(f fVar, String str) {
        Glide.ColorUtils(fVar.getContext().getApplicationContext()).IsEnabledMessageCompanion(str).ColorUtils(DiskCacheStrategy.IsEnabledMessage).ColorUtils(fVar.getImageView());
    }

    public static final class a extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            sTRCardView.setCardElevation(0.0f);
            return sTRCardView;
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

    public static final class c extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function1<Float, Unit> {
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Float f) {
            Float f2 = f;
            f.this.getCardView().removeAllViews();
            int iFloatValue = f2 != null ? (int) (this.b / f2.floatValue()) : this.b;
            STRCardView cardView = f.this.getCardView();
            ImageView imageView = f.this.getImageView();
            int i = this.b;
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iFloatValue), Integer.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            cardView.addView(imageView, layoutParams);
            STRCardView cardView2 = f.this.getCardView();
            View imageBorder = f.this.getImageBorder();
            ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iFloatValue), Integer.valueOf(this.b));
            Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
            Unit unit2 = Unit.INSTANCE;
            cardView2.addView(imageBorder, layoutParams2);
            f.a(f.this, this.c);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, String str) {
            super(1);
            this.b = i;
            this.c = str;
        }
    }
}
