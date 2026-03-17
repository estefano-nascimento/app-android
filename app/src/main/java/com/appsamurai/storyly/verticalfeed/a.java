package com.appsamurai.storyly.verticalfeed;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.appsamurai.storyly.core.a {
    public static final /* synthetic */ KProperty<Object>[] k = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "cart", "getCart()Lcom/appsamurai/storyly/data/managers/product/STRCart;", 0))};
    public com.appsamurai.storyly.databinding.u a;
    public VFPlayMode b;
    public final Lazy c;
    public View d;
    public boolean e;
    public final ReadWriteProperty f;
    public final ReadWriteProperty g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public static final class f extends ObservableProperty<List<? extends i0>> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, a aVar) {
            super(obj);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends i0> list, List<? extends i0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.e().setStorylyGroupItems(CollectionsKt.toMutableList((Collection) list2));
        }
    }

    public static final class g extends ObservableProperty<STRCart> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, STRCart sTRCart, STRCart sTRCart2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.e().setCart(sTRCart2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, int i2, com.appsamurai.storyly.analytics.f fVar, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar, Function1<? super i0, Unit> function1, Function1<? super Story, Unit> function12, Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3, Function1<? super m0, Boolean> function13, Function2<? super i0, ? super m0, Unit> function2, Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        Intrinsics.checkNotNullParameter(function3, "");
        Intrinsics.checkNotNullParameter(function13, "");
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(function4, "");
        this.c = LazyKt.lazy(new d(context));
        Delegates delegates = Delegates.INSTANCE;
        this.f = new f(new ArrayList(), this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.g = new g(null, this);
        this.h = LazyKt.lazy(new h(context, storylyVerticalFeedConfig, aVar, this));
        this.i = LazyKt.lazy(new e(context));
        this.j = LazyKt.lazy(new i(context));
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        com.appsamurai.storyly.databinding.u uVarA = com.appsamurai.storyly.databinding.u.a(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(uVarA, "");
        this.a = uVarA;
        setContentView(uVarA.a());
        this.a.c.addView(e(), -1, -1);
        e().setOnClosed$storyly_release(new C0208a());
        e().setOnCompleted$storyly_release(new b());
        e().setOnDismissed$storyly_release(new c());
        e().setOnProductsRequested$storyly_release(function2);
        e().setOnWishlistUpdate$storyly_release(function4);
        e().setOnStorylyActionClicked$storyly_release(function12);
        e().setOnStorylyGroupShown$storyly_release(function1);
        e().setStorylyTracker(fVar);
        com.appsamurai.storyly.verticalfeed.group.b bVarE = e();
        FrameLayout frameLayout = this.a.c;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        bVarE.setBackgroundLayout(frameLayout);
        e().setOnStoryLayerInteraction$storyly_release(function3);
        e().setOnStoryConditionCheck$storyly_release(function13);
        if (f().b()) {
            return;
        }
        f().a(true);
        FrameLayout frameLayoutA = this.a.a();
        com.appsamurai.storyly.verticalfeed.reelslist.p pVarC = c();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        frameLayoutA.addView(pVarC, layoutParams);
    }

    public final void a(List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.f.setValue(this, k[0], list);
    }

    @Override // com.appsamurai.storyly.core.a
    public final void b() {
        e().a();
        e().d();
    }

    public final com.appsamurai.storyly.verticalfeed.reelslist.p c() {
        return (com.appsamurai.storyly.verticalfeed.reelslist.p) this.i.getValue();
    }

    public final List<i0> d() {
        return (List) this.f.getValue(this, k[0]);
    }

    public final com.appsamurai.storyly.verticalfeed.group.b e() {
        return (com.appsamurai.storyly.verticalfeed.group.b) this.h.getValue();
    }

    public final com.appsamurai.storyly.data.managers.storage.f f() {
        return (com.appsamurai.storyly.data.managers.storage.f) this.j.getValue();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (c().getParent() != null) {
            c().a();
        }
        if (Build.VERSION.SDK_INT < 28 || !((Boolean) this.c.getValue()).booleanValue()) {
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.addFlags(2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(-16777216);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        com.appsamurai.storyly.verticalfeed.group.b bVarE = e();
        com.appsamurai.storyly.verticalfeed.group.g gVarA = bVarE.a(bVarE.getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.e();
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!this.e || !z) {
            if (z) {
                return;
            }
            e().b();
            this.e = true;
            return;
        }
        if (this.d == null && this.a.b.getChildCount() == 0) {
            e().d();
            this.e = false;
        }
    }

    public final void a(Integer num) {
        final com.appsamurai.storyly.verticalfeed.group.b bVarE = e();
        bVarE.setSelectedStorylyGroupIndex(num);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(bVarE);
            }
        }, 150L);
    }

    public static final void a(com.appsamurai.storyly.verticalfeed.group.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        bVar.a();
        com.appsamurai.storyly.verticalfeed.group.g gVarA = bVar.a(bVar.getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.j();
        }
    }

    @Override // com.appsamurai.storyly.core.a
    public final void a() {
        e().b();
        com.appsamurai.storyly.verticalfeed.group.b bVarE = e();
        com.appsamurai.storyly.verticalfeed.group.g gVarA = bVarE.a(bVarE.getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.getActionManager$storyly_release().a();
        }
    }

    public final void a(boolean z, Integer num) {
        if (z) {
            this.e = true;
            e().b();
        }
        View view = this.d;
        if (view != null) {
            this.a.c.removeView(view);
            b();
            this.d = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Window window = getWindow();
            if (window != null) {
                window.setWindowAnimations(iIntValue);
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a.a(this.f$0);
            }
        });
        if (z) {
            return;
        }
        e().c();
    }

    public static final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        aVar.dismiss();
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.a$a, reason: collision with other inner class name */
    public static final class C0208a extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.this.a(false, null);
            return Unit.INSTANCE;
        }

        public C0208a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.this.a(false, null);
            return Unit.INSTANCE;
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.this.a(false, null);
            return Unit.INSTANCE;
        }

        public c() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function0<Boolean> {
        public final /* synthetic */ Context a;

        /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Boolean invoke() {
            /*
                r3 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 28
                if (r0 < r1) goto L31
                android.content.Context r0 = r3.a
                boolean r1 = r0 instanceof android.app.Activity
                r2 = 0
                if (r1 == 0) goto L10
                android.app.Activity r0 = (android.app.Activity) r0
                goto L11
            L10:
                r0 = r2
            L11:
                if (r0 != 0) goto L14
                goto L2d
            L14:
                android.view.Window r0 = r0.getWindow()
                if (r0 != 0) goto L1b
                goto L2d
            L1b:
                android.view.View r0 = r0.getDecorView()
                if (r0 != 0) goto L22
                goto L2d
            L22:
                android.view.WindowInsets r0 = r0.getRootWindowInsets()
                if (r0 != 0) goto L29
                goto L2d
            L29:
                android.view.DisplayCutout r2 = androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0.kM_(r0)
            L2d:
                if (r2 == 0) goto L31
                r0 = 1
                goto L32
            L31:
                r0 = 0
            L32:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.verticalfeed.a.d.invoke():java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.reelslist.p> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.reelslist.p invoke() {
            return new com.appsamurai.storyly.verticalfeed.reelslist.p(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.group.b> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyVerticalFeedConfig b;
        public final /* synthetic */ com.appsamurai.storyly.localization.a c;
        public final /* synthetic */ a d;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.group.b invoke() {
            com.appsamurai.storyly.verticalfeed.group.b bVar = new com.appsamurai.storyly.verticalfeed.group.b(this.a, this.b, this.c);
            bVar.setOnSwipe$storyly_release(new com.appsamurai.storyly.verticalfeed.c(this.d));
            return bVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar, a aVar2) {
            super(0);
            this.a = context;
            this.b = storylyVerticalFeedConfig;
            this.c = aVar;
            this.d = aVar2;
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.f> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.f invoke() {
            return new com.appsamurai.storyly.data.managers.storage.f(this.a, "stryly-tutorial-event");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.a = context;
        }
    }
}
