package com.appsamurai.storyly.storylypresenter.cart.sheet;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.v0;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.appsamurai.storyly.util.o;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends FrameLayout {
    public static final /* synthetic */ int w = 0;
    public final STRConfig a;
    public final STRCart b;
    public final v0 c;
    public final Function0<Unit> d;
    public com.appsamurai.storyly.databinding.k e;
    public BottomSheetBehavior<FrameLayout> f;
    public ObjectAnimator g;
    public int h;
    public Function0<Unit> i;
    public Function4<? super STRCartItem, ? super Integer, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, Unit> j;
    public com.appsamurai.storyly.storylypresenter.cart.sheet.b k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o */
    public final Lazy f69o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, STRConfig sTRConfig, STRCart sTRCart, v0 v0Var, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(sTRCart, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.a = sTRConfig;
        this.b = sTRCart;
        this.c = v0Var;
        this.d = function0;
        com.appsamurai.storyly.databinding.k kVarA = com.appsamurai.storyly.databinding.k.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(kVarA, "");
        this.e = kVarA;
        this.i = j.a;
        this.j = k.a;
        this.k = com.appsamurai.storyly.storylypresenter.cart.sheet.b.Default;
        this.l = LazyKt.lazy(new C0177d(context));
        this.m = LazyKt.lazy(new e(context));
        this.n = LazyKt.lazy(new c(context, this));
        this.f69o = LazyKt.lazy(new f(context));
        this.p = LazyKt.lazy(new l(context));
        this.q = LazyKt.lazy(new m(context));
        this.r = LazyKt.lazy(new b(context, this));
        this.s = LazyKt.lazy(new a(context, this));
        this.t = LazyKt.lazy(new g(context));
        this.u = LazyKt.lazy(new h(context));
        this.v = LazyKt.lazy(new i(context));
        b();
        a();
    }

    public final com.appsamurai.storyly.storylypresenter.cart.sheet.i getBottomIndicator() {
        return (com.appsamurai.storyly.storylypresenter.cart.sheet.i) this.s.getValue();
    }

    public final com.appsamurai.storyly.storylypresenter.cart.list.f getCartRecyclerView() {
        return (com.appsamurai.storyly.storylypresenter.cart.list.f) this.r.getValue();
    }

    private final AppCompatImageView getCloseIcon() {
        return (AppCompatImageView) this.n.getValue();
    }

    private final LinearLayout getContentContainer() {
        return (LinearLayout) this.l.getValue();
    }

    private final LinearLayout getHeaderContainer() {
        return (LinearLayout) this.m.getValue();
    }

    private final FrameLayout getHeaderSeperator() {
        return (FrameLayout) this.f69o.getValue();
    }

    public final LinearLayout getMessageContainer() {
        return (LinearLayout) this.t.getValue();
    }

    private final AppCompatImageView getMessageIcon() {
        return (AppCompatImageView) this.u.getValue();
    }

    public final AppCompatTextView getMessageText() {
        return (AppCompatTextView) this.v.getValue();
    }

    public final NestedScrollView getScrollView() {
        return (NestedScrollView) this.p.getValue();
    }

    private final LinearLayout getScrollViewContainer() {
        return (LinearLayout) this.q.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.g;
        if (objectAnimator2 != null) {
            objectAnimator2.end();
        }
        ObjectAnimator objectAnimator3 = this.g;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        this.e.d.clearAnimation();
    }

    public final void a() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this.e.b);
        bottomSheetBehaviorFrom.setPeekHeight(((int) (((double) o.b().height()) * 0.9d)) - this.h);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setState(5);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new n(bottomSheetBehaviorFrom, this));
        Unit unit = Unit.INSTANCE;
        this.f = bottomSheetBehaviorFrom;
    }

    public final void b() {
        this.h = (int) (((double) o.b().height()) * 0.137d);
        float fWidth = (float) (((double) o.b().width()) * 0.033d);
        int iWidth = (int) (((double) o.b().width()) * 0.066d);
        int iWidth2 = (int) (((double) o.b().width()) * 0.033d);
        int iWidth3 = (int) (((double) o.b().width()) * 0.033d);
        int iWidth4 = (int) (((double) o.b().width()) * 0.136d);
        int iWidth5 = (int) (((double) o.b().width()) * 0.033d);
        int iWidth6 = (int) (((double) o.b().width()) * 0.0027d);
        float fWidth2 = (float) (((double) o.b().width()) * 0.044d);
        int iWidth7 = (int) (((double) o.b().width()) * 0.027d);
        int iWidth8 = (int) (((double) o.b().width()) * 0.061d);
        int iWidth9 = (int) (((double) o.b().width()) * 0.05d);
        int iWidth10 = (int) (((double) o.b().width()) * 0.055d);
        int iWidth11 = (int) (((double) o.b().width()) * 0.038d);
        RelativeLayout relativeLayout = this.e.a;
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(relativeLayout, layoutParams);
        FrameLayout frameLayout = this.e.b;
        LinearLayout contentContainer = getContentContainer();
        ViewGroup.LayoutParams layoutParams2 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams2, "");
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(contentContainer, layoutParams2);
        LinearLayout contentContainer2 = getContentContainer();
        LinearLayout headerContainer = getHeaderContainer();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        Unit unit3 = Unit.INSTANCE;
        contentContainer2.addView(headerContainer, layoutParams3);
        LinearLayout headerContainer2 = getHeaderContainer();
        AppCompatImageView closeIcon = getCloseIcon();
        ViewGroup.LayoutParams layoutParams4 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iWidth), Integer.valueOf(iWidth));
        Intrinsics.checkNotNullExpressionValue(layoutParams4, "");
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
        layoutParams5.setMarginEnd(iWidth2);
        layoutParams5.topMargin = iWidth2;
        Unit unit4 = Unit.INSTANCE;
        headerContainer2.addView(closeIcon, layoutParams4);
        FrameLayout headerSeperator = getHeaderSeperator();
        ViewGroup.LayoutParams layoutParams6 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, 1);
        Intrinsics.checkNotNullExpressionValue(layoutParams6, "");
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) layoutParams6;
        layoutParams7.gravity = 8388613;
        layoutParams7.topMargin = iWidth3;
        Unit unit5 = Unit.INSTANCE;
        headerContainer2.addView(headerSeperator, layoutParams6);
        Unit unit6 = Unit.INSTANCE;
        NestedScrollView scrollView = getScrollView();
        ViewGroup.LayoutParams layoutParams8 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams8, "");
        Unit unit7 = Unit.INSTANCE;
        contentContainer2.addView(scrollView, layoutParams8);
        Unit unit8 = Unit.INSTANCE;
        NestedScrollView scrollView2 = getScrollView();
        LinearLayout scrollViewContainer = getScrollViewContainer();
        ViewGroup.LayoutParams layoutParams9 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams9, "");
        Unit unit9 = Unit.INSTANCE;
        scrollView2.addView(scrollViewContainer, layoutParams9);
        LinearLayout scrollViewContainer2 = getScrollViewContainer();
        LinearLayout messageContainer = getMessageContainer();
        ViewGroup.LayoutParams layoutParams10 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams10, "");
        FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) layoutParams10;
        layoutParams11.topMargin = iWidth5;
        layoutParams11.setMarginStart(iWidth4);
        layoutParams11.setMarginEnd(iWidth4);
        Unit unit10 = Unit.INSTANCE;
        scrollViewContainer2.addView(messageContainer, layoutParams10);
        LinearLayout messageContainer2 = getMessageContainer();
        AppCompatImageView messageIcon = getMessageIcon();
        ViewGroup.LayoutParams layoutParams12 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(iWidth10), Integer.valueOf(iWidth10));
        Intrinsics.checkNotNullExpressionValue(layoutParams12, "");
        ((FrameLayout.LayoutParams) layoutParams12).setMarginStart(iWidth9);
        Unit unit11 = Unit.INSTANCE;
        messageContainer2.addView(messageIcon, layoutParams12);
        AppCompatTextView messageText = getMessageText();
        ViewGroup.LayoutParams layoutParams13 = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-2, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams13, "");
        FrameLayout.LayoutParams layoutParams14 = (FrameLayout.LayoutParams) layoutParams13;
        layoutParams14.setMarginStart(iWidth7);
        layoutParams14.setMarginEnd(iWidth7);
        layoutParams14.topMargin = iWidth8;
        layoutParams14.bottomMargin = iWidth8;
        Unit unit12 = Unit.INSTANCE;
        messageContainer2.addView(messageText, layoutParams13);
        Unit unit13 = Unit.INSTANCE;
        com.appsamurai.storyly.storylypresenter.cart.list.f cartRecyclerView = getCartRecyclerView();
        ViewGroup.LayoutParams layoutParams15 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams15, "");
        Unit unit14 = Unit.INSTANCE;
        scrollViewContainer2.addView(cartRecyclerView, layoutParams15);
        Unit unit15 = Unit.INSTANCE;
        AppCompatTextView messageText2 = getMessageText();
        messageText2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        messageText2.setTextSize(0, iWidth11);
        Unit unit16 = Unit.INSTANCE;
        getMessageContainer().setBackground(com.appsamurai.storyly.util.ui.b.a(this, Color.parseColor("#E0E0E0"), fWidth2, Integer.valueOf(Color.parseColor("#E0E0E0")), iWidth6));
        this.e.b.setBackground(com.appsamurai.storyly.util.ui.b.a(this, (96 & 1) != 0 ? 0 : -1, fWidth, fWidth, 0.0f, 0.0f, null, (96 & 64) != 0 ? 0 : 0));
        FrameLayout frameLayout2 = this.e.d;
        com.appsamurai.storyly.storylypresenter.cart.sheet.i bottomIndicator = getBottomIndicator();
        ViewGroup.LayoutParams layoutParams16 = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(this.h));
        Intrinsics.checkNotNullExpressionValue(layoutParams16, "");
        Unit unit17 = Unit.INSTANCE;
        frameLayout2.addView(bottomIndicator, layoutParams16);
        this.e.c.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.d$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.m628instrumented$0$b$V(this.f$0, view);
            }
        });
        getCartRecyclerView().setup(this.b.getItems());
        getBottomIndicator().c();
    }

    public static final class c extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a */
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            final d dVar = this.b;
            appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            appCompatImageView.setImageResource(R.drawable.st_dismiss);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.d$c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.c.m629x3cefcf1e(dVar, view);
                }
            });
            return appCompatImageView;
        }

        public static final void a(d dVar, View view) {
            Intrinsics.checkNotNullParameter(dVar, "");
            int i = d.w;
            dVar.a(com.appsamurai.storyly.storylypresenter.cart.sheet.b.Default);
        }

        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatImageView- */
        public static /* synthetic */ void m629x3cefcf1e(d dVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(dVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
        }
    }

    public final void a(Function0<Unit> function0) {
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.addTarget(this.e.b);
        autoTransition.setInterpolator(new FastOutSlowInInterpolator());
        autoTransition.setDuration(600L);
        TransitionManager.ColorUtils(this.e.c, autoTransition);
        function0.invoke();
        TransitionManager.IsEnabledMessage(this.e.b);
    }

    public static final void a(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "");
        dVar.a(com.appsamurai.storyly.storylypresenter.cart.sheet.b.Default);
    }

    public final void a(com.appsamurai.storyly.storylypresenter.cart.sheet.b bVar) {
        this.k = bVar;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(5);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e.d, "alpha", 1.0f, 0.0f);
        this.g = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
        }
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    public final void setOnUpdateCart$storyly_release(Function4<? super STRCartItem, ? super Integer, ? super Function1<? super STRCart, Unit>, ? super Function1<? super STRCartEventResult, Unit>, Unit> function4) {
        this.j = function4;
    }

    public final void setOnGoToCheckout$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.i = function0;
    }

    public final Function4<STRCartItem, Integer, Function1<? super STRCart, Unit>, Function1<? super STRCartEventResult, Unit>, Unit> getOnUpdateCart$storyly_release() {
        return this.j;
    }

    public static final class g extends Lambda implements Function0<LinearLayout> {
        public static int ColorUtilsCompanion;
        public static int IsEnabledMessageCompanion;
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setVisibility(8);
            return linearLayout;
        }

        public static int ColorUtils() {
            int i = ColorUtilsCompanion;
            int i2 = i % 6680745;
            ColorUtilsCompanion = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int iMyUid = Process.myUid();
            IsEnabledMessageCompanion = iMyUid;
            return iMyUid;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class j extends Lambda implements Function0<Unit> {
        public static final j a = new j();

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }

        public j() {
            super(0);
        }
    }

    public static final class k extends Lambda implements Function4<STRCartItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
        public static final k a = new k();

        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(STRCartItem sTRCartItem, Integer num, Function1<? super STRCart, ? extends Unit> function1, Function1<? super STRCartEventResult, ? extends Unit> function12) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(function12, "");
            return Unit.INSTANCE;
        }

        public k() {
            super(4);
        }
    }

    public final Function0<Unit> getOnGoToCheckout$storyly_release() {
        return this.i;
    }

    public static final class a extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.cart.sheet.i> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.cart.sheet.i invoke() {
            Context context = this.a;
            d dVar = this.b;
            com.appsamurai.storyly.storylypresenter.cart.sheet.i iVar = new com.appsamurai.storyly.storylypresenter.cart.sheet.i(context, null, 0, dVar.a, dVar.c, dVar.b);
            iVar.setOnGoToCheckout$storyly_release(new com.appsamurai.storyly.storylypresenter.cart.sheet.c(this.b));
            return iVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
        }
    }

    public static final class b extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.cart.list.f> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ d b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.cart.list.f invoke() {
            com.appsamurai.storyly.storylypresenter.cart.list.f fVar = new com.appsamurai.storyly.storylypresenter.cart.list.f(this.a, null, 0, this.b.a);
            fVar.setOnUpdateCart$storyly_release(new com.appsamurai.storyly.storylypresenter.cart.sheet.g(this.b, fVar));
            return fVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, d dVar) {
            super(0);
            this.a = context;
            this.b = dVar;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.cart.sheet.d$d */
    public static final class C0177d extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0177d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(8388613);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function0<FrameLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            FrameLayout frameLayout = new FrameLayout(this.a);
            frameLayout.setBackgroundColor(Color.parseColor("#EEEEEE"));
            return frameLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setImageResource(R.drawable.st_round_error);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class i extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setMaxLines(3);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(8388611);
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

    public static final class l extends Lambda implements Function0<NestedScrollView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final NestedScrollView invoke() {
            return new NestedScrollView(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class m extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class n extends BottomSheetBehavior.BottomSheetCallback {
        public final /* synthetic */ BottomSheetBehavior<FrameLayout> a;
        public final /* synthetic */ d b;

        public n(BottomSheetBehavior<FrameLayout> bottomSheetBehavior, d dVar) {
            this.a = bottomSheetBehavior;
            this.b = dVar;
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
                d dVar = this.b;
                if (dVar.k == com.appsamurai.storyly.storylypresenter.cart.sheet.b.WithGoToCheckout) {
                    dVar.getOnGoToCheckout$storyly_release().invoke();
                } else {
                    dVar.d.invoke();
                }
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public final void onSlide(View view, float f) {
            Intrinsics.checkNotNullParameter(view, "");
        }
    }

    /* JADX INFO: renamed from: instrumented$0$b$--V */
    public static /* synthetic */ void m628instrumented$0$b$V(d dVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(dVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
