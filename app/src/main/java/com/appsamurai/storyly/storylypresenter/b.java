package com.appsamurai.storyly.storylypresenter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.appsamurai.storyly.PlayMode;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.appsamurai.storyly.core.a {
    public static final /* synthetic */ KProperty<Object>[] i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "cart", "getCart()Lcom/appsamurai/storyly/data/managers/product/STRCart;", 0))};
    public final Lazy a;
    public final ReadWriteProperty b;
    public PlayMode c;
    public final ReadWriteProperty d;
    public com.appsamurai.storyly.databinding.u e;
    public View f;
    public final Lazy g;
    public boolean h;

    public static final class e extends ObservableProperty<List<? extends com.appsamurai.storyly.data.i0>> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<? extends com.appsamurai.storyly.data.i0> list, List<? extends com.appsamurai.storyly.data.i0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.storylypresenter.c cVarD = this.a.d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((com.appsamurai.storyly.data.i0) obj).g != StoryGroupType.Redirect) {
                    arrayList.add(obj);
                }
            }
            cVarD.setStorylyGroupItems(CollectionsKt.toMutableList((Collection) arrayList));
        }
    }

    public static final class f extends ObservableProperty<STRCart> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, b bVar) {
            super(null);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, STRCart sTRCart, STRCart sTRCart2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            this.a.d().setCart(sTRCart2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, int i2, com.appsamurai.storyly.analytics.f fVar, StorylyConfig storylyConfig, com.appsamurai.storyly.localization.a aVar, Function1<? super com.appsamurai.storyly.data.i0, Unit> function1, Function1<? super Story, Unit> function12, Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3, Function1<? super com.appsamurai.storyly.data.m0, Boolean> function13, Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2, Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        Intrinsics.checkNotNullParameter(function3, "");
        Intrinsics.checkNotNullParameter(function13, "");
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(function4, "");
        this.a = LazyKt.lazy(new g(context, storylyConfig, aVar));
        Delegates delegates = Delegates.INSTANCE;
        this.b = new e(new ArrayList(), this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.d = new f(null, this);
        this.g = LazyKt.lazy(new d(context));
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        com.appsamurai.storyly.databinding.u uVarA = com.appsamurai.storyly.databinding.u.a(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(uVarA, "");
        this.e = uVarA;
        setContentView(uVarA.a());
        this.e.c.addView(d(), -1, -1);
        d().setOnClosed$storyly_release(new a());
        d().setOnCompleted$storyly_release(new C0172b());
        d().setOnDismissed$storyly_release(new c());
        d().setOnWishlistUpdate$storyly_release(function4);
        d().setOnProductsRequested$storyly_release(function2);
        d().setOnStorylyActionClicked$storyly_release(function12);
        d().setOnStorylyGroupShown$storyly_release(function1);
        d().setStorylyTracker(fVar);
        com.appsamurai.storyly.storylypresenter.c cVarD = d();
        FrameLayout frameLayout = this.e.c;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        cVarD.setBackgroundLayout(frameLayout);
        d().setOnStoryLayerInteraction$storyly_release(function3);
        d().setOnStoryConditionCheck$storyly_release(function13);
    }

    public final void a(List<com.appsamurai.storyly.data.i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.b.setValue(this, i[0], list);
    }

    @Override // com.appsamurai.storyly.core.a
    public final void b() {
        d().b();
        d().f();
    }

    public final List<com.appsamurai.storyly.data.i0> c() {
        return (List) this.b.getValue(this, i[0]);
    }

    public final com.appsamurai.storyly.storylypresenter.c d() {
        return (com.appsamurai.storyly.storylypresenter.c) this.a.getValue();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT < 28 || !((Boolean) this.g.getValue()).booleanValue()) {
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
        com.appsamurai.storyly.storylypresenter.c cVarD = d();
        m mVarA = cVarD.a(cVarD.getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.d();
        }
        super.onBackPressed();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!this.h || !z) {
            if (z) {
                return;
            }
            d().d();
            this.h = true;
            return;
        }
        if (this.f == null && this.e.b.getChildCount() == 0) {
            d().f();
            this.h = false;
        }
    }

    public final void a(Integer num) {
        com.appsamurai.storyly.data.i0 i0Var = (com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(c(), num);
        Iterator<com.appsamurai.storyly.data.i0> it = d().getStorylyGroupItems().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else {
                if (Intrinsics.areEqual(it.next().a, i0Var == null ? null : i0Var.a)) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        final com.appsamurai.storyly.storylypresenter.c cVarD = d();
        cVarD.setSelectedStorylyGroupIndex(Integer.valueOf(i2));
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                b.a(cVarD);
            }
        }, 150L);
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "");
        cVar.b();
        m mVarA = cVar.a(cVar.getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.j();
        }
    }

    public final void a(boolean z, Integer num) {
        if (z) {
            this.h = true;
            d().d();
        }
        View view = this.f;
        if (view != null) {
            this.e.c.removeView(view);
            b();
            this.f = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            Window window = getWindow();
            if (window != null) {
                window.setWindowAnimations(iIntValue);
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.b$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                b.a(this.f$0);
            }
        });
        if (z) {
            return;
        }
        d().e();
    }

    public static final void a(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        bVar.dismiss();
    }

    @Override // com.appsamurai.storyly.core.a
    public final void a() {
        d().d();
        d().a();
    }

    public static final class a extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.a(false, null);
            return Unit.INSTANCE;
        }

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.b$b, reason: collision with other inner class name */
    public static final class C0172b extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.a(false, null);
            return Unit.INSTANCE;
        }

        public C0172b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b.this.a(false, null);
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
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.b.d.invoke():java.lang.Object");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.c> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyConfig b;
        public final /* synthetic */ com.appsamurai.storyly.localization.a c;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.c invoke() {
            return new com.appsamurai.storyly.storylypresenter.c(this.a, this.b, this.c);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, StorylyConfig storylyConfig, com.appsamurai.storyly.localization.a aVar) {
            super(0);
            this.a = context;
            this.b = storylyConfig;
            this.c = aVar;
        }
    }
}
