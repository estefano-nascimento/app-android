package com.appsamurai.storyly.storylypresenter.product.variant;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends LinearLayout {
    public final STRConfig a;
    public STRProductVariant b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.a = sTRConfig;
        this.c = LazyKt.lazy(new b(context));
        this.d = LazyKt.lazy(new a(context));
        this.e = LazyKt.lazy(new d(context));
        this.f = LazyKt.lazy(new e(context));
        this.g = LazyKt.lazy(new c(context));
        setOrientation(1);
        setGravity(17);
    }

    private final ImageView getDisabledView() {
        return (ImageView) this.d.getValue();
    }

    private final ImageView getImageView() {
        return (ImageView) this.c.getValue();
    }

    private final View getSelectedIndicator() {
        return (View) this.g.getValue();
    }

    private final STRCardView getVariantContainer() {
        return (STRCardView) this.e.getValue();
    }

    private final AppCompatTextView getVariantLabel() {
        return (AppCompatTextView) this.f.getValue();
    }

    public final void a(STRProductVariant sTRProductVariant, int i, boolean z) {
        int color;
        int color2;
        RequestOptions requestOptionsIsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(sTRProductVariant, "");
        this.b = sTRProductVariant;
        setClickable(sTRProductVariant.getIsEnabled());
        setEnabled(sTRProductVariant.getIsEnabled());
        if (sTRProductVariant.getSourceType() == com.appsamurai.storyly.data.managers.product.d.Color) {
            try {
                color = Color.parseColor(sTRProductVariant.getValue());
            } catch (Exception unused) {
                color = -1;
            }
        } else {
            color = 0;
        }
        int i2 = z ? -1 : color;
        int color3 = z ? -16777216 : Color.parseColor("#EEEEEE");
        float f = i;
        int i3 = (int) (0.1f * f);
        int i4 = (int) (f * 0.04f);
        int i5 = i / 2;
        float f2 = i5;
        View selectedIndicator = getSelectedIndicator();
        selectedIndicator.setVisibility((z && sTRProductVariant.getIsEnabled()) ? 0 : 8);
        selectedIndicator.setBackground(com.appsamurai.storyly.util.ui.b.a(selectedIndicator, -16777216, i3 / 2, null, 0, 4));
        STRCardView variantContainer = getVariantContainer();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i), Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(variantContainer, layoutParams);
        View selectedIndicator2 = getSelectedIndicator();
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i3), Integer.valueOf(i3));
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = i3;
        Unit unit2 = Unit.INSTANCE;
        addView(selectedIndicator2, layoutParams2);
        STRCardView variantContainer2 = getVariantContainer();
        ImageView imageView = getImageView();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i), Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        Unit unit3 = Unit.INSTANCE;
        variantContainer2.addView(imageView, layoutParams3);
        if (sTRProductVariant.getSourceType() == com.appsamurai.storyly.data.managers.product.d.ImageUrl) {
            String value = sTRProductVariant.getValue();
            if (i5 > 0) {
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCorners(i5)), true);
            } else {
                requestOptionsIsEnabledMessageCompanion = new RequestOptions().IsEnabledMessageCompanion((Transformation<Bitmap>) new CenterCrop(), true);
            }
            Intrinsics.checkNotNullExpressionValue(requestOptionsIsEnabledMessageCompanion, "");
            Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(value).ColorUtils(DiskCacheStrategy.IsEnabledMessage).IsEnabledMessageCompanion(requestOptionsIsEnabledMessageCompanion).ColorUtils(getImageView());
        }
        if (sTRProductVariant.getIsEnabled()) {
            getImageView().setAlpha(1.0f);
            getVariantContainer().setForeground(a(Integer.valueOf(color), i4, Integer.valueOf(color3), i4 * 2, Integer.valueOf(i2), f2));
            return;
        }
        if (sTRProductVariant.getSourceType() == com.appsamurai.storyly.data.managers.product.d.Color) {
            try {
                color2 = Color.parseColor(sTRProductVariant.getValue());
            } catch (Exception unused2) {
                color2 = -1;
            }
        } else {
            color2 = -1;
        }
        getImageView().setAlpha(0.7f);
        getDisabledView().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.st_variant_disabled));
        STRCardView variantContainer3 = getVariantContainer();
        ImageView disabledView = getDisabledView();
        Class cls2 = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls2, cls2).newInstance(Integer.valueOf(i), Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams4, "");
        Unit unit4 = Unit.INSTANCE;
        variantContainer3.addView(disabledView, layoutParams4);
        getVariantContainer().setRadius(f2);
        getVariantContainer().setForeground(com.appsamurai.storyly.util.ui.b.a(this, ColorUtils.IsEnabledMessageCompanion(color2, 75), f2, Integer.valueOf(ColorUtils.IsEnabledMessageCompanion(-16777216, 75)), i4));
    }

    public final void b(STRProductVariant sTRProductVariant, int i, boolean z) {
        Intrinsics.checkNotNullParameter(sTRProductVariant, "");
        this.b = sTRProductVariant;
        float f = i;
        int i2 = (int) (0.4f * f);
        int i3 = (int) (f * 0.3f);
        int i4 = (int) (0.1f * f);
        int i5 = z ? (int) (f * 0.04f) : 0;
        float f2 = i / 2;
        getVariantContainer().setRadius(f2);
        setClickable(sTRProductVariant.getIsEnabled());
        setEnabled(sTRProductVariant.getIsEnabled());
        getVariantContainer().setMinimumWidth(i);
        STRCardView variantContainer = getVariantContainer();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(variantContainer, layoutParams);
        View selectedIndicator = getSelectedIndicator();
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i4), Integer.valueOf(i4));
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = i4;
        Unit unit2 = Unit.INSTANCE;
        addView(selectedIndicator, layoutParams2);
        STRCardView variantContainer2 = getVariantContainer();
        AppCompatTextView variantLabel = getVariantLabel();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.leftMargin = i3;
        layoutParams4.rightMargin = i3;
        layoutParams4.gravity = 17;
        Unit unit3 = Unit.INSTANCE;
        variantContainer2.addView(variantLabel, layoutParams3);
        AppCompatTextView variantLabel2 = getVariantLabel();
        variantLabel2.setText(sTRProductVariant.getValue());
        variantLabel2.setTypeface(getConfig().getStory().getInteractiveTypeface$storyly_release());
        variantLabel2.setTextSize(0, i2 * 0.75f);
        View selectedIndicator2 = getSelectedIndicator();
        selectedIndicator2.setVisibility((z && sTRProductVariant.getIsEnabled()) ? 0 : 8);
        selectedIndicator2.setBackground(com.appsamurai.storyly.util.ui.b.a(selectedIndicator2, -16777216, i4 / 2, null, 0, 4));
        if (sTRProductVariant.getIsEnabled()) {
            getVariantLabel().setAlpha(1.0f);
            getVariantContainer().setCardBackgroundColor(Color.parseColor("#EEEEEE"));
            getVariantContainer().setForeground(a(0, i5, -16777216, i5 * 2, -1, f2));
            return;
        }
        getVariantLabel().setAlpha(0.3f);
        getDisabledView().setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.st_variant_disabled));
        STRCardView variantContainer3 = getVariantContainer();
        ImageView disabledView = getDisabledView();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i), Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        ((FrameLayout.LayoutParams) layoutParams5).gravity = 17;
        Unit unit4 = Unit.INSTANCE;
        variantContainer3.addView(disabledView, layoutParams5);
        getVariantContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, ColorUtils.IsEnabledMessageCompanion(Color.parseColor("#EEEEEE"), 178), f2, Integer.valueOf(ColorUtils.IsEnabledMessageCompanion(-16777216, 75)), (int) (f * 0.04f)));
    }

    public final void a() {
        removeAllViews();
        getVariantContainer().removeAllViews();
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getImageView()));
    }

    public final LayerDrawable a(Integer num, int i, Integer num2, int i2, Integer num3, float f) {
        return new LayerDrawable(new GradientDrawable[]{com.appsamurai.storyly.util.ui.b.a(this, num == null ? 0 : num.intValue(), f, num3, i2), com.appsamurai.storyly.util.ui.b.a(this, 0, f, num2, i, 1)});
    }

    public final void setVariantItem(STRProductVariant sTRProductVariant) {
        this.b = sTRProductVariant;
    }

    public static final class a extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            View view = new View(this.a);
            view.setVisibility(8);
            view.setBackgroundColor(-16777216);
            return view;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            sTRCardView.setCardBackgroundColor(0);
            sTRCardView.setElevation(0.0f);
            return sTRCardView;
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
            appCompatTextView.setSingleLine(true);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextAlignment(4);
            appCompatTextView.setTextColor(Color.parseColor("#484848"));
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setTextColor(-16777216);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final STRProductVariant getVariantItem() {
        return this.b;
    }

    public final STRConfig getConfig() {
        return this.a;
    }
}
