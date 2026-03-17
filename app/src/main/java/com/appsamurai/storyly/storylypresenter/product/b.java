package com.appsamurai.storyly.storylypresenter.product;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.databinding.k;
import com.appsamurai.storyly.storylypresenter.product.b;
import com.appsamurai.storyly.util.o;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends FrameLayout {
    public final STRConfig a;
    public final v0 b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public BottomSheetBehavior<FrameLayout> e;
    public k f;
    public com.appsamurai.storyly.storylypresenter.product.a g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f73o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, STRConfig sTRConfig, v0 v0Var, Function0<Unit> function0, Function0<Unit> function02) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(v0Var, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function02, "");
        this.a = sTRConfig;
        this.b = v0Var;
        this.c = function0;
        this.d = function02;
        k kVarA = k.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(kVarA, "");
        this.f = kVarA;
        this.g = com.appsamurai.storyly.storylypresenter.product.a.Default;
        this.h = LazyKt.lazy(new e(context));
        this.i = LazyKt.lazy(new g(context));
        this.j = LazyKt.lazy(new h(context, this));
        this.k = LazyKt.lazy(new i(context));
        this.l = LazyKt.lazy(new a(context, this));
        this.m = LazyKt.lazy(new c(context, this));
        this.n = LazyKt.lazy(new C0180b(context, this));
        this.f73o = LazyKt.lazy(new d(context, this));
        a();
        b();
    }

    public static final void a(b bVar, View view) {
        Intrinsics.checkNotNullParameter(bVar, "");
        a(bVar, null, 1);
    }

    private final LinearLayout getBasketButtonContainer() {
        return (LinearLayout) this.l.getValue();
    }

    private final AppCompatImageView getBasketButtonIcon() {
        return (AppCompatImageView) this.n.getValue();
    }

    private final AppCompatTextView getBasketButtonText() {
        return (AppCompatTextView) this.m.getValue();
    }

    private final AppCompatButton getCloseButton() {
        return (AppCompatButton) this.f73o.getValue();
    }

    private final LinearLayout getContainer() {
        return (LinearLayout) this.h.getValue();
    }

    private final LinearLayout getSuccessMessageContainer() {
        return (LinearLayout) this.i.getValue();
    }

    private final AppCompatImageView getSuccessMessageIcon() {
        return (AppCompatImageView) this.j.getValue();
    }

    private final AppCompatTextView getSuccessMessageText() {
        return (AppCompatTextView) this.k.getValue();
    }

    public final void b() {
        int iWidth = (int) (((double) o.b().width()) * 0.388d);
        int iWidth2 = (int) (((double) o.b().width()) * 0.0445d);
        int iWidth3 = (int) (((double) o.b().width()) * 0.07d);
        double d2 = iWidth;
        float f2 = (float) (0.1d * d2);
        float fWidth = (float) (((double) o.b().width()) * 0.033d);
        double d3 = d2 * 0.135d;
        int i2 = (int) (d2 * 0.28d);
        int i3 = (int) (((double) i2) * 0.3d);
        int iWidth4 = (int) (((double) o.b().width()) * 0.07d);
        int iWidth5 = (int) (((double) o.b().width()) * 0.0445d);
        int iWidth6 = (int) (((double) o.b().width()) * 0.11388888888d);
        double d4 = iWidth6;
        int i4 = (int) (d4 * 0.2d);
        int i5 = (int) (d4 * 0.4d);
        int i6 = (int) (d4 * 0.024d);
        int iWidth7 = (int) (((double) o.b().width()) * 0.027265d);
        this.f.b.setBackground(com.appsamurai.storyly.util.ui.b.a(this, (96 & 1) != 0 ? 0 : -1, fWidth, fWidth, 0.0f, 0.0f, null, (96 & 64) != 0 ? 0 : 0));
        RelativeLayout relativeLayout = this.f.a;
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(relativeLayout, layoutParams);
        FrameLayout frameLayout = this.f.b;
        LinearLayout container = getContainer();
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(container, layoutParams2);
        LinearLayout container2 = getContainer();
        LinearLayout successMessageContainer = getSuccessMessageContainer();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = iWidth3;
        layoutParams4.bottomMargin = iWidth3;
        layoutParams4.leftMargin = iWidth2;
        layoutParams4.rightMargin = iWidth2;
        Unit unit3 = Unit.INSTANCE;
        container2.addView(successMessageContainer, layoutParams3);
        LinearLayout container3 = getContainer();
        LinearLayout basketButtonContainer = getBasketButtonContainer();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth6));
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) layoutParams5;
        layoutParams6.leftMargin = iWidth5;
        layoutParams6.rightMargin = iWidth5;
        Unit unit4 = Unit.INSTANCE;
        container3.addView(basketButtonContainer, layoutParams5);
        LinearLayout basketButtonContainer2 = getBasketButtonContainer();
        AppCompatImageView basketButtonIcon = getBasketButtonIcon();
        ViewGroup.LayoutParams layoutParams7 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i5), Integer.valueOf(i5));
        Intrinsics.checkNotNullExpressionValue(layoutParams7, "");
        ((FrameLayout.LayoutParams) layoutParams7).setMarginEnd(i4);
        Unit unit5 = Unit.INSTANCE;
        basketButtonContainer2.addView(basketButtonIcon, layoutParams7);
        AppCompatTextView basketButtonText = getBasketButtonText();
        ViewGroup.LayoutParams layoutParams8 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams8, "");
        Unit unit6 = Unit.INSTANCE;
        basketButtonContainer2.addView(basketButtonText, layoutParams8);
        Unit unit7 = Unit.INSTANCE;
        LinearLayout container4 = getContainer();
        AppCompatButton closeButton = getCloseButton();
        ViewGroup.LayoutParams layoutParams9 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth6));
        Intrinsics.checkNotNullExpressionValue(layoutParams9, "");
        FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) layoutParams9;
        layoutParams10.bottomMargin = iWidth4;
        layoutParams10.topMargin = iWidth7;
        layoutParams10.leftMargin = iWidth5;
        layoutParams10.rightMargin = iWidth5;
        Unit unit8 = Unit.INSTANCE;
        container4.addView(closeButton, layoutParams9);
        LinearLayout successMessageContainer2 = getSuccessMessageContainer();
        AppCompatImageView successMessageIcon = getSuccessMessageIcon();
        ViewGroup.LayoutParams layoutParams11 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i2), Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(layoutParams11, "");
        ((FrameLayout.LayoutParams) layoutParams11).topMargin = i3;
        Unit unit9 = Unit.INSTANCE;
        successMessageContainer2.addView(successMessageIcon, layoutParams11);
        AppCompatTextView successMessageText = getSuccessMessageText();
        ViewGroup.LayoutParams layoutParams12 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams12, "");
        LinearLayout.LayoutParams layoutParams13 = (LinearLayout.LayoutParams) layoutParams12;
        layoutParams13.weight = 1.0f;
        int i7 = iWidth2 * 2;
        layoutParams13.leftMargin = i7;
        layoutParams13.rightMargin = i7;
        Unit unit10 = Unit.INSTANCE;
        successMessageContainer2.addView(successMessageText, layoutParams12);
        Unit unit11 = Unit.INSTANCE;
        LinearLayout successMessageContainer3 = getSuccessMessageContainer();
        successMessageContainer3.setBackground(com.appsamurai.storyly.util.ui.b.a(successMessageContainer3, Color.parseColor("#F5F5F5"), f2, Integer.valueOf(Color.parseColor("#F5F5F5")), 0));
        Unit unit12 = Unit.INSTANCE;
        AppCompatTextView successMessageText2 = getSuccessMessageText();
        successMessageText2.setText(getLayer().p);
        successMessageText2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        successMessageText2.setLineHeight((int) d3);
        successMessageText2.setTextSize(0, (float) (d3 * 0.85d));
        Unit unit13 = Unit.INSTANCE;
        LinearLayout basketButtonContainer3 = getBasketButtonContainer();
        float f3 = iWidth6 / 2;
        basketButtonContainer3.setBackground(com.appsamurai.storyly.util.ui.b.a(basketButtonContainer3, getLayer().r.a, f3, Integer.valueOf(com.appsamurai.storyly.util.g.a(getLayer().s.a, 0.1f)), i6));
        Unit unit14 = Unit.INSTANCE;
        AppCompatTextView basketButtonText2 = getBasketButtonText();
        basketButtonText2.setForeground(null);
        basketButtonText2.setText(getLayer().n);
        basketButtonText2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        float f4 = (float) (0.414d * d4 * 0.85d);
        basketButtonText2.setTextSize(0, f4);
        Unit unit15 = Unit.INSTANCE;
        AppCompatButton closeButton2 = getCloseButton();
        closeButton2.setText(getLayer().f54o);
        closeButton2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        closeButton2.setTextSize(0, f4);
        closeButton2.setBackground(com.appsamurai.storyly.util.ui.b.a(closeButton2, getLayer().w.a, f3, Integer.valueOf(com.appsamurai.storyly.util.g.a(getLayer().v.a, 0.1f)), i6));
        Unit unit16 = Unit.INSTANCE;
        this.f.a.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.b$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.m638instrumented$0$b$V(this.f$0, view);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSuccessMessageContainer().removeAllViews();
        getContainer().removeAllViews();
    }

    public final void a() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.f.b);
        bottomSheetBehaviorFrom.setPeekHeight((int) (((double) o.b().height()) * 0.9d));
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setState(5);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new f(bottomSheetBehaviorFrom, this));
        Unit unit = Unit.INSTANCE;
        this.e = bottomSheetBehaviorFrom;
    }

    public static final class a extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            final b bVar = this.b;
            linearLayout.setOrientation(0);
            linearLayout.setGravity(17);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.b$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.a.m639instrumented$0$a$LandroidwidgetLinearLayout(bVar, view);
                }
            });
            return linearLayout;
        }

        public static final void a(b bVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            bVar.g = com.appsamurai.storyly.storylypresenter.product.a.WithGoToCart;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = bVar.e;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(5);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroid-widget-LinearLayout-, reason: not valid java name */
        public static /* synthetic */ void m639instrumented$0$a$LandroidwidgetLinearLayout(b bVar, View view) {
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

    public static final class d extends Lambda implements Function0<AppCompatButton> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatButton invoke() {
            AppCompatButton appCompatButton = new AppCompatButton(this.a);
            final b bVar = this.b;
            appCompatButton.setAllCaps(false);
            appCompatButton.setMaxLines(1);
            appCompatButton.setMinLines(1);
            appCompatButton.setEllipsize(TextUtils.TruncateAt.END);
            appCompatButton.setIncludeFontPadding(false);
            appCompatButton.setHorizontallyScrolling(false);
            appCompatButton.setGravity(17);
            appCompatButton.setTextColor(bVar.getLayer().v.a);
            appCompatButton.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatButton);
            appCompatButton.setStateListAnimator(null);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.product.b$d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.d.m640instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(bVar, view);
                }
            });
            return appCompatButton;
        }

        public static final void a(b bVar, View view) {
            Intrinsics.checkNotNullParameter(bVar, "");
            b.a(bVar, null, 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatButton-, reason: not valid java name */
        public static /* synthetic */ void m640instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(b bVar, View view) {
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

    public static void a(b bVar, com.appsamurai.storyly.storylypresenter.product.a aVar, int i2) {
        bVar.g = (i2 & 1) != 0 ? com.appsamurai.storyly.storylypresenter.product.a.Default : null;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = bVar.e;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
    }

    public final void setResume(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.d = function0;
    }

    public final void setOnBasketButtonClicked(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.c = function0;
    }

    public final Function0<Unit> getResume() {
        return this.d;
    }

    public final Function0<Unit> getOnBasketButtonClicked() {
        return this.c;
    }

    public final v0 getLayer() {
        return this.b;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.product.b$b, reason: collision with other inner class name */
    public static final class C0180b extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            b bVar = this.b;
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setImageResource(bVar.getLayer().a(bVar.getLayer().u));
            appCompatImageView.setColorFilter(bVar.getLayer().s.a, PorterDuff.Mode.SRC_IN);
            appCompatImageView.setVisibility(!bVar.getLayer().t ? 8 : 0);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0180b(Context context, b bVar) {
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
            appCompatTextView.setMaxLines(1);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(bVar.getLayer().s.a);
            appCompatTextView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class e extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends BottomSheetBehavior.BottomSheetCallback {
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> a;
        public final /* synthetic */ b b;

        public f(BottomSheetBehavior<FrameLayout> bottomSheetBehavior, b bVar) {
            this.a = bottomSheetBehavior;
            this.b = bVar;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onStateChanged(View view, int i) {
            Intrinsics.checkNotNullParameter(view, "");
            if (this.a.getState() == 5) {
                ViewParent parent = this.b.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.b);
                }
                b bVar = this.b;
                if (bVar.g == com.appsamurai.storyly.storylypresenter.product.a.WithGoToCart) {
                    bVar.getOnBasketButtonClicked().invoke();
                } else {
                    bVar.getResume().invoke();
                }
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view, float f) {
            Intrinsics.checkNotNullParameter(view, "");
        }
    }

    public static final class g extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ b b;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            b bVar = this.b;
            appCompatImageView.setImageResource(R.drawable.st_success);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setVisibility(!bVar.getLayer().q ? 8 : 0);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, b bVar) {
            super(0);
            this.a = context;
            this.b = bVar;
        }
    }

    public static final class i extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setMaxLines(3);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$b$--V, reason: not valid java name */
    public static /* synthetic */ void m638instrumented$0$b$V(b bVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(bVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
