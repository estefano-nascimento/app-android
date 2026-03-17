package com.appsamurai.storyly.verticalfeed.group;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.util.share.a;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.layer.a2;
import com.appsamurai.storyly.verticalfeed.layer.b2;
import com.appsamurai.storyly.verticalfeed.layer.h;
import com.appsamurai.storyly.verticalfeed.layer.x1;
import com.appsamurai.storyly.verticalfeed.layer.y1;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends RelativeLayout {
    public static final /* synthetic */ KProperty<Object>[] G = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(g.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(g.class, "storylyCurrentIndex", "getStorylyCurrentIndex()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(g.class, "storylyItem", "getStorylyItem()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final com.appsamurai.storyly.analytics.f a;
    public final StorylyVerticalFeedConfig b;
    public final com.appsamurai.storyly.localization.a c;
    public final com.appsamurai.storyly.databinding.h d;
    public a e;
    public boolean f;
    public Map<Integer, com.appsamurai.storyly.data.m0> g;
    public List<com.appsamurai.storyly.data.i0> h;
    public final ReadWriteProperty i;
    public com.appsamurai.storyly.data.i0 j;
    public STRCart k;
    public final ReadWriteProperty l;
    public final ReadWriteProperty m;
    public Function0<Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1<? super Story, Unit> f113o;
    public Function0<Unit> p;
    public Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> q;
    public Function1<? super com.appsamurai.storyly.data.m0, Boolean> r;
    public Function1<? super com.appsamurai.storyly.data.i0, Unit> s;
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> t;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> u;
    public com.appsamurai.storyly.external.a v;
    public final Lazy w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Lazy f114x;
    public final Lazy y;
    public final Lazy z;

    public enum a {
        Idle,
        Started,
        Paused
    }

    public static final class q extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;
        public final /* synthetic */ com.appsamurai.storyly.data.v0 c;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.a(this.b, this.c);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(com.appsamurai.storyly.data.q0 q0Var, com.appsamurai.storyly.data.v0 v0Var) {
            super(0);
            this.b = q0Var;
            this.c = v0Var;
        }
    }

    public static final class t extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            if (g.this.b.getProduct().isCartEnabled$storyly_release()) {
                g.this.a(this.b);
            }
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.Y, gVar.getStorylyGroupItem$storyly_release(), g.this.getStorylyItem(), this.b, null, null, null, null, null, g.this.getCart$storyly_release(), null, 1520);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(com.appsamurai.storyly.data.q0 q0Var) {
            super(0);
            this.b = q0Var;
        }
    }

    public static final class v extends ObservableProperty<com.appsamurai.storyly.data.i0> {
        public final /* synthetic */ g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Object obj, g gVar) {
            super(null);
            this.a = gVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.i0 i0Var2) {
            List<com.appsamurai.storyly.data.m0> list;
            List<com.appsamurai.storyly.data.m0> list2;
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = this.a.getStorylyGroupItem$storyly_release();
            if (storylyGroupItem$storyly_release != null && (list2 = storylyGroupItem$storyly_release.f) != null) {
                int i = 0;
                for (Object obj : list2) {
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    com.appsamurai.storyly.data.m0 m0Var = (com.appsamurai.storyly.data.m0) obj;
                    if (!m0Var.r) {
                        this.a.g.put(Integer.valueOf(i), m0Var);
                    }
                    i++;
                }
            }
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = this.a.getStorylyGroupItem$storyly_release();
            if (storylyGroupItem$storyly_release2 != null && (list = storylyGroupItem$storyly_release2.f) != null) {
                CollectionsKt.removeAll((List) list, (Function1) b0.a);
            }
            this.a.getReelsFooterView().l = this.a.getStorylyGroupItem$storyly_release();
            this.a.getReelsLayerContainerView().setupGroupItem$storyly_release(this.a.getStorylyGroupItem$storyly_release());
            e1 storylyHeaderView = this.a.getStorylyHeaderView();
            storylyHeaderView.e.setValue(storylyHeaderView, e1.h[0], this.a.getStorylyGroupItem$storyly_release());
            this.a.setStorylyCurrentIndex(0);
        }
    }

    public static final class w extends ObservableProperty<com.appsamurai.storyly.data.m0> {
        public final /* synthetic */ g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(Object obj, g gVar) {
            super(null);
            this.a = gVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.m0 m0Var, com.appsamurai.storyly.data.m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (m0Var != m0Var2) {
                this.a.l();
            }
        }
    }

    public static final class x extends ObservableProperty<Integer> {
        public final /* synthetic */ g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(Object obj, g gVar) {
            super(null);
            this.a = gVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final boolean beforeChange(KProperty<?> kProperty, Integer num, Integer num2) {
            List<STRCartItem> items;
            List<com.appsamurai.storyly.data.m0> list;
            List<com.appsamurai.storyly.data.m0> list2;
            List<com.appsamurai.storyly.data.m0> list3;
            Intrinsics.checkNotNullParameter(kProperty, "");
            Integer num3 = num2;
            Integer numValueOf = null;
            if (num3 != null) {
                int iIntValue = num3.intValue();
                com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = this.a.getStorylyGroupItem$storyly_release();
                if (iIntValue <= ((storylyGroupItem$storyly_release == null || (list3 = storylyGroupItem$storyly_release.f) == null) ? Integer.MIN_VALUE : list3.size())) {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = this.a.getStorylyGroupItem$storyly_release();
                    if (((storylyGroupItem$storyly_release2 == null || (list2 = storylyGroupItem$storyly_release2.f) == null) ? null : (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list2, num3)) != null) {
                        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = this.a.getStorylyGroupItem$storyly_release();
                        if (storylyGroupItem$storyly_release3 != null) {
                            int iIntValue2 = num3.intValue();
                            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release4 = this.a.getStorylyGroupItem$storyly_release();
                            storylyGroupItem$storyly_release3.w = (storylyGroupItem$storyly_release4 == null || (list = storylyGroupItem$storyly_release4.f) == null) ? null : (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list, Integer.valueOf(iIntValue2));
                        }
                        g gVar = this.a;
                        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release5 = gVar.getStorylyGroupItem$storyly_release();
                        gVar.setStorylyItem(storylyGroupItem$storyly_release5 == null ? null : storylyGroupItem$storyly_release5.w);
                        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = this.a.getReelsFooterView();
                        reelsFooterView.n.setValue(reelsFooterView, com.appsamurai.storyly.verticalfeed.group.footer.a.q[1], num3);
                        e1 storylyHeaderView = this.a.getStorylyHeaderView();
                        storylyHeaderView.f.setValue(storylyHeaderView, e1.h[1], num3);
                        g gVar2 = this.a;
                        STRCart cart$storyly_release = gVar2.getCart$storyly_release();
                        if (cart$storyly_release != null && (items = cart$storyly_release.getItems()) != null) {
                            numValueOf = Integer.valueOf(items.size());
                        }
                        gVar2.setCartView(numValueOf);
                        return true;
                    }
                }
            }
            com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView2 = this.a.getReelsFooterView();
            reelsFooterView2.n.setValue(reelsFooterView2, com.appsamurai.storyly.verticalfeed.group.footer.a.q[1], null);
            e1 storylyHeaderView2 = this.a.getStorylyHeaderView();
            storylyHeaderView2.f.setValue(storylyHeaderView2, e1.h[1], null);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, com.appsamurai.storyly.analytics.f fVar, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = fVar;
        this.b = storylyVerticalFeedConfig;
        this.c = aVar;
        com.appsamurai.storyly.databinding.h hVarA = com.appsamurai.storyly.databinding.h.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(hVarA, "");
        this.d = hVarA;
        this.e = a.Idle;
        this.g = new LinkedHashMap();
        Delegates delegates = Delegates.INSTANCE;
        this.i = new v(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.l = new x(null, this);
        Delegates delegates3 = Delegates.INSTANCE;
        this.m = new w(null, this);
        this.w = LazyKt.lazy(new c());
        this.f114x = LazyKt.lazy(new c0());
        this.y = LazyKt.lazy(new j(context));
        this.z = LazyKt.lazy(new f());
        this.A = LazyKt.lazy(new z());
        this.B = LazyKt.lazy(new a0());
        this.C = LazyKt.lazy(new C0213g());
        this.D = LazyKt.lazy(new h());
        this.E = LazyKt.lazy(new i(context, this));
        this.F = LazyKt.lazy(e.a);
        addView(hVarA.a());
        FrameLayout frameLayout = hVarA.j;
        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = getReelsLayerContainerView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(reelsLayerContainerView, layoutParams);
        getReelsLayerContainerView().setStorylyTracker(fVar);
        setImportantForAccessibility(2);
        setContentDescription("");
        FrameLayout frameLayout2 = hVarA.i;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        this.v = new com.appsamurai.storyly.util.ui.e(frameLayout2, context);
        hVarA.e.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.m713x5fc56f18(this.f$0, view);
            }
        });
    }

    private final Handler getImpressionHandler() {
        return (Handler) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.verticalfeed.group.footer.a getReelsFooterView() {
        return (com.appsamurai.storyly.verticalfeed.group.footer.a) this.z.getValue();
    }

    private final com.appsamurai.storyly.verticalfeed.group.a getReelsGroupPlayIconView() {
        return (com.appsamurai.storyly.verticalfeed.group.a) this.C.getValue();
    }

    private final com.appsamurai.storyly.verticalfeed.group.f getReelsGroupVideoDurationView() {
        return (com.appsamurai.storyly.verticalfeed.group.f) this.D.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.verticalfeed.layer.c getReelsLayerContainerView() {
        return (com.appsamurai.storyly.verticalfeed.layer.c) this.E.getValue();
    }

    private final h1 getReelsSidebarView() {
        return (h1) this.y.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.cart.b getStorylyCartView() {
        return (com.appsamurai.storyly.storylypresenter.cart.b) this.A.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.storylycenter.a getStorylyCenterView() {
        return (com.appsamurai.storyly.storylypresenter.storylycenter.a) this.B.getValue();
    }

    private final Integer getStorylyCurrentIndex() {
        return (Integer) this.l.getValue(this, G[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e1 getStorylyHeaderView() {
        return (e1) this.f114x.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.m0 getStorylyItem() {
        return (com.appsamurai.storyly.data.m0) this.m.getValue(this, G[2]);
    }

    public static final void k(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "");
        gVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCartView(final Integer num) {
        post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                g.c(this.f$0, num);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStorylyCurrentIndex(Integer num) {
        this.l.setValue(this, G[1], num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStorylyItem(com.appsamurai.storyly.data.m0 m0Var) {
        this.m.setValue(this, G[2], m0Var);
    }

    public final void f() {
        if (this.e != a.Started) {
            return;
        }
        this.e = a.Paused;
        getReelsLayerContainerView().a();
        g1 g1VarB = getReelsFooterView().b();
        g1VarB.f = false;
        com.appsamurai.storyly.util.q qVar = g1VarB.c;
        if (qVar != null) {
            qVar.c();
        }
        com.appsamurai.storyly.analytics.f.a(this.a, com.appsamurai.storyly.analytics.a.p, getStorylyGroupItem$storyly_release(), getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
    }

    public final void g() {
        f();
        getReelsFooterView().b().c();
        com.appsamurai.storyly.verticalfeed.layer.h hVarA = getReelsLayerContainerView().a(getStorylyCurrentIndex());
        if (hVarA != null) {
            hVarA.a();
        }
    }

    public final com.appsamurai.storyly.verticalfeed.util.a getActionManager$storyly_release() {
        return (com.appsamurai.storyly.verticalfeed.util.a) this.w.getValue();
    }

    public final Function0<Unit> getOnClosed$storyly_release() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnDismissed$storyly_release() {
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.m0, Boolean> getOnStoryConditionCheck$storyly_release() {
        Function1 function1 = this.r;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<StoryGroup, Story, StoryComponent, Unit> getOnStoryLayerInteraction$storyly_release() {
        Function3 function3 = this.q;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Story, Unit> getOnStorylyActionClicked$storyly_release() {
        Function1 function1 = this.f113o;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final com.appsamurai.storyly.data.i0 getStorylyGroupItem$storyly_release() {
        return (com.appsamurai.storyly.data.i0) this.i.getValue(this, G[0]);
    }

    public final void h() {
        getImpressionHandler().removeCallbacksAndMessages(null);
        this.d.a.setBackgroundResource(0);
        this.e = a.Idle;
        getReelsFooterView().b().c();
        getStorylyCartView().f();
        getReelsGroupVideoDurationView().a(false);
        getReelsGroupPlayIconView().a(false);
        getReelsLayerContainerView().a();
        com.appsamurai.storyly.verticalfeed.layer.h hVarA = getReelsLayerContainerView().a(getStorylyCurrentIndex());
        if (hVarA != null) {
            hVarA.a();
        }
    }

    public final void i() {
        if (this.e != a.Paused) {
            return;
        }
        this.e = a.Started;
        com.appsamurai.storyly.analytics.f.a(this.a, com.appsamurai.storyly.analytics.a.q, getStorylyGroupItem$storyly_release(), getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = getReelsLayerContainerView();
        com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (hVarA != null) {
            hVarA.v = true;
            h.b bVar = hVarA.z;
            if (bVar != null) {
                bVar.b(y1.a);
            }
        }
        g1 g1VarB = getReelsFooterView().b();
        g1VarB.f = true;
        com.appsamurai.storyly.util.q qVar = g1VarB.c;
        if (qVar != null) {
            qVar.d();
        }
        getReelsGroupPlayIconView().a(false);
    }

    public final void j() {
        Function1<com.appsamurai.storyly.data.i0, Unit> onStorylyGroupStart$storyly_release;
        a aVar = this.e;
        a aVar2 = a.Started;
        if (aVar == aVar2) {
            return;
        }
        if (!this.f) {
            this.f = true;
            return;
        }
        this.e = aVar2;
        com.appsamurai.storyly.analytics.f.a(this.a, com.appsamurai.storyly.analytics.a.l, getStorylyGroupItem$storyly_release(), getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        Handler impressionHandler = getImpressionHandler();
        Runnable runnable = new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                g.l(this.f$0);
            }
        };
        com.appsamurai.storyly.data.m0 storylyItem = getStorylyItem();
        impressionHandler.postDelayed(runnable, (storylyItem == null ? null : storylyItem.j) == StoryType.Video ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : 1000L);
        com.appsamurai.storyly.data.m0 storylyItem2 = getStorylyItem();
        if (storylyItem2 != null) {
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
            storylyItem2.p = (storylyGroupItem$storyly_release == null ? null : storylyGroupItem$storyly_release.g) != StoryGroupType.Live;
        }
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = getStorylyGroupItem$storyly_release();
        if (storylyGroupItem$storyly_release2 != null && (onStorylyGroupStart$storyly_release = getOnStorylyGroupStart$storyly_release()) != null) {
            onStorylyGroupStart$storyly_release.invoke(storylyGroupItem$storyly_release2);
        }
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = getReelsFooterView();
        com.appsamurai.storyly.data.m0 storylyItem3 = getStorylyItem();
        Long l2 = storylyItem3 != null ? storylyItem3.i : null;
        KProperty<Object>[] kPropertyArr = com.appsamurai.storyly.verticalfeed.group.footer.a.q;
        if (reelsFooterView.d()) {
            reelsFooterView.b().a(l2, 0L);
        }
        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = getReelsLayerContainerView();
        com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (hVarA != null) {
            hVarA.v = true;
            h.b bVar = hVarA.z;
            if (bVar != null) {
                bVar.b(a2.a);
            }
        }
    }

    public final void l() {
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = getReelsFooterView();
        reelsFooterView.m.setValue(reelsFooterView, com.appsamurai.storyly.verticalfeed.group.footer.a.q[0], getStorylyItem());
        com.appsamurai.storyly.storylypresenter.storylycenter.a storylyCenterView = getStorylyCenterView();
        storylyCenterView.e.setValue(storylyCenterView, com.appsamurai.storyly.storylypresenter.storylycenter.a.f[0], getStorylyItem());
        h1 reelsSidebarView = getReelsSidebarView();
        reelsSidebarView.h.setValue(reelsSidebarView, h1.i[0], getStorylyGroupItem$storyly_release());
        com.appsamurai.storyly.verticalfeed.util.a actionManager$storyly_release = getActionManager$storyly_release();
        actionManager$storyly_release.c.setValue(actionManager$storyly_release, com.appsamurai.storyly.verticalfeed.util.a.i[0], getStorylyItem());
    }

    public final void setStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.i.setValue(this, G[0], i0Var);
    }

    public final void c() {
        com.appsamurai.storyly.data.m0 storylyItem;
        String str;
        if (this.e == a.Idle && (storylyItem = getStorylyItem()) != null) {
            String str2 = "";
            if (storylyItem.a() != null) {
                if (storylyItem.j == StoryType.LongVideo) {
                    l();
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.appsamurai.storyly.util.o.c().width(), -1);
                layoutParams.addRule(14);
                this.d.j.setLayoutParams(layoutParams);
                com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = getReelsLayerContainerView();
                Intrinsics.checkNotNullParameter(storylyItem, "");
                com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
                if (hVarA != null) {
                    hVarA.a(storylyItem);
                    return;
                }
                return;
            }
            com.appsamurai.storyly.analytics.f fVar = this.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            StringBuilder sb = new StringBuilder("StoryLazyParseFailed-sg:");
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = getStorylyGroupItem$storyly_release();
            if (storylyGroupItem$storyly_release2 != null && (str = storylyGroupItem$storyly_release2.a) != null) {
                str2 = str;
            }
            sb.append(str2);
            sb.append("-s:");
            sb.append((Object) storylyItem.a);
            sb.append("-error:");
            sb.append((Object) storylyItem.u);
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb.toString());
            Unit unit = Unit.INSTANCE;
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    g.k(this.f$0);
                }
            }, 400L);
        }
    }

    public final void d() {
        List<com.appsamurai.storyly.data.m0> list;
        Integer storylyCurrentIndex$storyly_release = getReelsLayerContainerView().getStorylyCurrentIndex$storyly_release();
        Integer numValueOf = storylyCurrentIndex$storyly_release == null ? null : Integer.valueOf(storylyCurrentIndex$storyly_release.intValue() + 1);
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        if (Intrinsics.areEqual(numValueOf, (storylyGroupItem$storyly_release == null || (list = storylyGroupItem$storyly_release.f) == null) ? null : Integer.valueOf(list.size()))) {
            return;
        }
        h();
        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = getReelsLayerContainerView();
        Integer storylyCurrentIndex$storyly_release2 = getReelsLayerContainerView().getStorylyCurrentIndex$storyly_release();
        reelsLayerContainerView.setStorylyCurrentIndex$storyly_release(storylyCurrentIndex$storyly_release2 != null ? Integer.valueOf(storylyCurrentIndex$storyly_release2.intValue() + 1) : null);
        setStorylyCurrentIndex(getReelsLayerContainerView().getStorylyCurrentIndex$storyly_release());
        c();
    }

    public final void e() {
        com.appsamurai.storyly.analytics.f fVar = this.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.i;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem = getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.FlutterError(jsonObjectBuilder, "back_button_pressed", Boolean.TRUE);
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
        getOnDismissed$storyly_release().invoke();
    }

    public final void k() {
        getReelsLayerContainerView().b();
        this.f = false;
        h();
    }

    public final void setCart$storyly_release(STRCart sTRCart) {
        List<STRCartItem> items;
        this.k = sTRCart;
        setCartView((sTRCart == null || (items = sTRCart.getItems()) == null) ? null : Integer.valueOf(items.size()));
    }

    public static final void b(g gVar, Long l2) {
        String string;
        if (gVar.getReelsFooterView().d == com.appsamurai.storyly.verticalfeed.core.a.HIDE) {
            com.appsamurai.storyly.verticalfeed.group.f reelsGroupVideoDurationView = gVar.getReelsGroupVideoDurationView();
            TextView textView = reelsGroupVideoDurationView.c.b;
            com.appsamurai.storyly.localization.a aVar = reelsGroupVideoDurationView.b;
            int i2 = R.string.st_long_video_time_text;
            Object[] objArr = new Object[1];
            if (l2 == null) {
                string = aVar.a(R.string.st_default_long_video_time_text, (2 & 2) != 0 ? new Object[0] : null);
            } else {
                int iLongValue = (int) ((l2.longValue() / 1000.0f) % 60.0f);
                StringBuilder sb = new StringBuilder();
                sb.append((int) ((l2.longValue() / 1000.0f) / 60.0f));
                sb.append(':');
                sb.append(iLongValue < 10 ? Intrinsics.stringPlus(AdkSettings.PLATFORM_TYPE_MOBILE, Integer.valueOf(iLongValue)) : String.valueOf(iLongValue));
                string = sb.toString();
            }
            objArr[0] = string;
            textView.setText(aVar.a(i2, objArr));
        }
    }

    public static final void a(g gVar, Long l2) {
        com.appsamurai.storyly.data.m0 storylyItem;
        if (l2 == null || (storylyItem = gVar.getStorylyItem()) == null) {
            return;
        }
        storylyItem.t = l2.longValue();
    }

    public static final void g(g gVar) {
        if (gVar.e == a.Started) {
            com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.m, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
            com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = gVar.getReelsLayerContainerView();
            com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
            if (hVarA != null) {
                hVarA.b();
            }
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var, List<STRProductItem> list) {
        com.appsamurai.storyly.data.v0 v0Var = q0Var.k;
        if (v0Var == null) {
            return;
        }
        com.appsamurai.storyly.analytics.f fVar = this.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.T;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem = getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new n(list, this));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, q0Var, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, this.k, null, 1488);
        f();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        final com.appsamurai.storyly.storylypresenter.product.productdetail.i iVar = new com.appsamurai.storyly.storylypresenter.product.productdetail.i(context, list == null ? CollectionsKt.emptyList() : list, this.b, new s(), v0Var, this.c);
        iVar.setOnProductSelected$storyly_release(new o(q0Var));
        iVar.setOnBuyNowClick$storyly_release(new p(q0Var));
        iVar.setOnBuyNowSuccess$storyly_release(new q(q0Var, v0Var));
        iVar.setOnWishlistUpdate$storyly_release(new r());
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit2 = Unit.INSTANCE;
        addView(iVar, layoutParams);
        iVar.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                g.a(iVar);
            }
        });
    }

    public static final void f(g gVar) {
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = gVar.getReelsFooterView();
        if (reelsFooterView.d == com.appsamurai.storyly.verticalfeed.core.a.SHOW) {
            FrameLayout frameLayout = reelsFooterView.e.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            reelsFooterView.b(frameLayout);
        } else {
            FrameLayout frameLayout2 = reelsFooterView.e.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            reelsFooterView.c(frameLayout2);
        }
    }

    public static final void l(g gVar) {
        ArrayList arrayList;
        com.appsamurai.storyly.data.o0 o0VarA;
        List<com.appsamurai.storyly.data.q0> list;
        Intrinsics.checkNotNullParameter(gVar, "");
        com.appsamurai.storyly.analytics.f fVar = gVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.k;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem = gVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        com.appsamurai.storyly.data.m0 storylyItem2 = gVar.getStorylyItem();
        List listFlatten = null;
        if (storylyItem2 == null || (o0VarA = storylyItem2.a()) == null || (list = o0VarA.a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (com.appsamurai.storyly.data.q0 q0Var : list) {
                com.appsamurai.storyly.data.v0 v0Var = q0Var == null ? null : q0Var.k;
                if (v0Var != null) {
                    arrayList.add(v0Var);
                }
            }
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((com.appsamurai.storyly.data.v0) it.next()).a.values());
            }
            List listFlatten2 = CollectionsKt.flatten(arrayList2);
            if (listFlatten2 != null) {
                listFlatten = CollectionsKt.flatten(listFlatten2);
            }
        }
        if (listFlatten != null && !listFlatten.isEmpty()) {
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new y(listFlatten, gVar));
        }
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
    }

    public static final void i(g gVar) {
        gVar.getReelsGroupVideoDurationView().a(true);
        gVar.getReelsGroupPlayIconView().a(false);
        gVar.getReelsFooterView().a(false);
        gVar.getStorylyHeaderView().a(false);
        gVar.getReelsSidebarView().a(false);
        gVar.getReelsLayerContainerView().setLayerVisibility(false);
        gVar.f();
    }

    public static final void h(g gVar) {
        gVar.getReelsGroupVideoDurationView().a(false);
        gVar.getReelsGroupPlayIconView().a(false);
        gVar.getReelsFooterView().a(true);
        gVar.getStorylyHeaderView().a(true);
        gVar.getReelsSidebarView().a(true);
        gVar.getReelsLayerContainerView().setLayerVisibility(true);
        gVar.i();
    }

    public final void b() {
        List<com.appsamurai.storyly.data.m0> list;
        List<com.appsamurai.storyly.data.m0> list2;
        int size = this.g.size();
        for (Map.Entry<Integer, com.appsamurai.storyly.data.m0> entry : this.g.entrySet()) {
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
            if (storylyGroupItem$storyly_release != null && (list2 = storylyGroupItem$storyly_release.f) != null) {
                list2.add(entry.getKey().intValue(), entry.getValue());
            }
        }
        Iterator<Map.Entry<Integer, com.appsamurai.storyly.data.m0>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            com.appsamurai.storyly.data.m0 value = it.next().getValue();
            if (!value.r && getOnStoryConditionCheck$storyly_release().invoke(value).booleanValue()) {
                it.remove();
            }
        }
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = getStorylyGroupItem$storyly_release();
        if (storylyGroupItem$storyly_release2 != null && (list = storylyGroupItem$storyly_release2.f) != null) {
            CollectionsKt.removeAll((List) list, (Function1) d.a);
        }
        final int size2 = size - this.g.size();
        if (size2 > 0) {
            getReelsLayerContainerView().setupGroupItem$storyly_release(getStorylyGroupItem$storyly_release());
            new Handler().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    g.a(this.f$0, size2);
                }
            }, 100L);
        }
    }

    public static final void j(g gVar) {
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = gVar.getReelsFooterView();
        com.appsamurai.storyly.data.m0 storylyItem = gVar.getStorylyItem();
        Long l2 = storylyItem == null ? null : storylyItem.i;
        if (reelsFooterView.d()) {
            reelsFooterView.b().a(l2, 0L);
        }
        gVar.getReelsLayerContainerView().a(0L);
        com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.m, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
    }

    public static final void a(g gVar, View view) {
        Intrinsics.checkNotNullParameter(gVar, "");
        com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.Z, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), null, null, null, null, null, null, gVar.getCart$storyly_release(), null, 1528);
        gVar.a((com.appsamurai.storyly.data.q0) null);
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.cart.sheet.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "");
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = dVar.f;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.product.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = bVar.e;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    public static final void a(g gVar, com.appsamurai.storyly.data.q0 q0Var, String str, List list) {
        STRProductItem sTRProductItem;
        com.appsamurai.storyly.data.m0 storylyItem;
        STRProductItem sTRProductItem2;
        com.appsamurai.storyly.data.m0 storylyItem2 = gVar.getStorylyItem();
        com.appsamurai.storyly.data.o0 o0VarA = storylyItem2 == null ? null : storylyItem2.a();
        if (o0VarA != null) {
            o0VarA.b = str;
        }
        if (list != null && (sTRProductItem2 = (STRProductItem) CollectionsKt.firstOrNull(list)) != null) {
            com.appsamurai.storyly.data.m0 storylyItem3 = gVar.getStorylyItem();
            com.appsamurai.storyly.data.o0 o0VarA2 = storylyItem3 == null ? null : storylyItem3.a();
            if (o0VarA2 != null) {
                o0VarA2.c = CollectionsKt.listOf(sTRProductItem2);
            }
        }
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
        if ((storylyGroupItem$storyly_release != null ? storylyGroupItem$storyly_release.g : null) != StoryGroupType.Ad && (storylyItem = gVar.getStorylyItem()) != null) {
            gVar.getOnStorylyActionClicked$storyly_release().invoke(storylyItem.b());
        }
        com.appsamurai.storyly.analytics.f fVar = gVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.t;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = gVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem4 = gVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "click_url", str);
        if (list != null && (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull(list)) != null) {
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new com.appsamurai.storyly.verticalfeed.group.o(sTRProductItem, gVar));
        }
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release2, storylyItem4, q0Var, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2000);
    }

    public static final void e(g gVar) {
        com.appsamurai.storyly.data.m0 m0Var;
        if (gVar.e != a.Idle) {
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            Boolean boolValueOf = null;
            StoryType storyType = (storylyGroupItem$storyly_release == null || (m0Var = storylyGroupItem$storyly_release.w) == null) ? null : m0Var.j;
            int i2 = storyType == null ? -1 : b.$EnumSwitchMapping$0[storyType.ordinal()];
            if (i2 == 1 || i2 == 2) {
                com.appsamurai.storyly.verticalfeed.group.a reelsGroupPlayIconView = gVar.getReelsGroupPlayIconView();
                if (reelsGroupPlayIconView.b == com.appsamurai.storyly.verticalfeed.core.a.SHOW) {
                    reelsGroupPlayIconView.b(reelsGroupPlayIconView.a);
                } else {
                    reelsGroupPlayIconView.c(reelsGroupPlayIconView.a);
                }
                g1 g1VarB = gVar.getReelsFooterView().b();
                if (g1VarB.f) {
                    g1VarB.f = false;
                    com.appsamurai.storyly.util.q qVar = g1VarB.c;
                    if (qVar != null) {
                        qVar.c();
                    }
                } else {
                    g1VarB.f = true;
                    com.appsamurai.storyly.util.q qVar2 = g1VarB.c;
                    if (qVar2 != null) {
                        qVar2.d();
                    }
                }
                com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = gVar.getReelsLayerContainerView();
                com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
                if (hVarA != null) {
                    if (hVarA.v) {
                        hVarA.v = false;
                        h.b bVar = hVarA.z;
                        if (bVar != null) {
                            bVar.b(x1.a);
                        }
                    } else {
                        hVarA.v = true;
                        h.b bVar2 = hVarA.z;
                        if (bVar2 != null) {
                            bVar2.b(y1.a);
                        }
                    }
                    boolValueOf = Boolean.valueOf(hVarA.v);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.q, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
                    } else {
                        com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.p, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
                    }
                }
            }
        }
    }

    public static final void c(g gVar, Integer num) {
        Intrinsics.checkNotNullParameter(gVar, "");
        com.appsamurai.storyly.storylypresenter.cart.b storylyCartView = gVar.getStorylyCartView();
        com.appsamurai.storyly.data.m0 storylyItem = gVar.getStorylyItem();
        storylyCartView.a.setVisibility((storylyItem != null && storylyItem.q && gVar.b.getProduct().isCartEnabled$storyly_release()) ? 0 : 8);
        com.appsamurai.storyly.storylypresenter.cart.b storylyCartView2 = gVar.getStorylyCartView();
        storylyCartView2.c.setValue(storylyCartView2, com.appsamurai.storyly.storylypresenter.cart.b.i[0], num);
    }

    public final void a() {
        getReelsLayerContainerView().setHorizontalScrollActive$storyly_release(false);
        getActionManager$storyly_release().a();
    }

    public static final void a(g gVar, long j2) {
        com.appsamurai.storyly.data.m0 storylyItem = gVar.getStorylyItem();
        long j3 = storylyItem == null ? 0L : storylyItem.s;
        com.appsamurai.storyly.analytics.f fVar = gVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.M;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem2 = gVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "current_time", Long.valueOf(j3));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "target_time", Long.valueOf(j2));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem2, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
        a aVar2 = gVar.e;
        if (aVar2 == a.Paused || aVar2 == a.Started) {
            gVar.getReelsLayerContainerView().a(j2);
            g1 g1VarB = gVar.getReelsFooterView().b();
            g1VarB.c();
            com.appsamurai.storyly.data.m0 m0VarB = g1VarB.b();
            g1VarB.a(m0VarB == null ? null : m0VarB.i, j2);
        }
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.product.productdetail.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "");
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = iVar.f;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    public static final void a(g gVar, long j2, long j3) {
        com.appsamurai.storyly.data.m0 storylyItem = gVar.getStorylyItem();
        if (storylyItem != null) {
            storylyItem.s = j2;
        }
        com.appsamurai.storyly.data.m0 storylyItem2 = gVar.getStorylyItem();
        if (storylyItem2 != null) {
            storylyItem2.i = Long.valueOf(j3);
        }
        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = gVar.getReelsLayerContainerView();
        com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (hVarA != null) {
            hVarA.a(Long.valueOf(j2), Long.valueOf(j3));
        }
    }

    public static final void a(g gVar, boolean z2) {
        gVar.getReelsGroupPlayIconView().a(false);
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = gVar.getReelsFooterView();
        if (z2) {
            FrameLayout frameLayout = reelsFooterView.e.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            reelsFooterView.c(frameLayout);
        } else {
            FrameLayout frameLayout2 = reelsFooterView.e.a;
            Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
            reelsFooterView.b(frameLayout2);
        }
        gVar.getStorylyHeaderView().a(z2);
        gVar.getReelsSidebarView().a(z2);
    }

    public static final void a(g gVar, com.appsamurai.storyly.storylypresenter.share.c cVar) throws PackageManager.NameNotFoundException {
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release;
        Bitmap bitmapA;
        List<com.appsamurai.storyly.data.m0> list;
        Integer storylyCurrentIndex = gVar.getStorylyCurrentIndex();
        if (storylyCurrentIndex != null) {
            int iIntValue = storylyCurrentIndex.intValue();
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 m0Var = (storylyGroupItem$storyly_release2 == null || (list = storylyGroupItem$storyly_release2.f) == null) ? null : list.get(iIntValue);
            if (m0Var == null || (storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release()) == null) {
                return;
            }
            String str = m0Var.a;
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(gVar.b.getShare().getUrl$storyly_release(), "{story_id}", str, false, 4, (Object) null), "{story_group_id}", storylyGroupItem$storyly_release.a, false, 4, (Object) null);
            Context context = gVar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            a.C0206a c0206a = new a.C0206a(new com.appsamurai.storyly.util.share.a(context), strReplace$default);
            switch (cVar.ordinal()) {
                case 0:
                    c0206a.a(str);
                    break;
                case 1:
                    com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = gVar.getReelsLayerContainerView();
                    com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
                    bitmapA = hVarA != null ? hVarA.a(false) : null;
                    Context context2 = gVar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    new a.b(new com.appsamurai.storyly.util.share.a(context2), bitmapA).a(str, gVar.b.getShare().isAppLogoVisible$storyly_release());
                    break;
                case 2:
                    Context context3 = gVar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "");
                    com.appsamurai.storyly.util.h.a(context3, "shareUrl", strReplace$default);
                    break;
                case 3:
                    String facebookAppID$storyly_release = gVar.b.getShare().getFacebookAppID$storyly_release();
                    if (facebookAppID$storyly_release != null) {
                        com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView2 = gVar.getReelsLayerContainerView();
                        com.appsamurai.storyly.verticalfeed.layer.h hVarA2 = reelsLayerContainerView2.a(reelsLayerContainerView2.getStorylyCurrentIndex$storyly_release());
                        bitmapA = hVarA2 != null ? hVarA2.a(false) : null;
                        Context context4 = gVar.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "");
                        new a.b(new com.appsamurai.storyly.util.share.a(context4), bitmapA).b(facebookAppID$storyly_release, gVar.b.getShare().isAppLogoVisible$storyly_release());
                    }
                    break;
                case 4:
                    c0206a.b("com.instagram.android");
                    break;
                case 5:
                    c0206a.b("com.whatsapp");
                    break;
                case 6:
                    c0206a.b("com.twitter.android");
                    break;
                case 7:
                    c0206a.b("com.facebook.katana");
                    break;
            }
            com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.r, gVar.getStorylyGroupItem$storyly_release(), m0Var, null, null, null, null, null, null, null, null, 2040);
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var, com.appsamurai.storyly.data.v0 v0Var) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        final com.appsamurai.storyly.storylypresenter.product.b bVar = new com.appsamurai.storyly.storylypresenter.product.b(context, this.b, v0Var, new t(q0Var), new u());
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(bVar, layoutParams);
        bVar.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                g.a(bVar);
            }
        });
    }

    public static final void a(g gVar, int i2) {
        List<com.appsamurai.storyly.data.m0> list;
        Intrinsics.checkNotNullParameter(gVar, "");
        com.appsamurai.storyly.verticalfeed.group.footer.a reelsFooterView = gVar.getReelsFooterView();
        Integer numValueOf = Integer.valueOf(i2);
        com.appsamurai.storyly.verticalfeed.group.footer.b bVarA = reelsFooterView.a();
        Integer numValueOf2 = null;
        if (numValueOf != null) {
            com.appsamurai.storyly.verticalfeed.group.footer.c cVar = (com.appsamurai.storyly.verticalfeed.group.footer.c) com.appsamurai.storyly.util.f.a(bVarA.e, bVarA.a());
            Long lValueOf = cVar == null ? null : Long.valueOf(cVar.getCurrentPlayTime$storyly_release());
            if (lValueOf != null) {
                bVarA.c = lValueOf.longValue();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f / (bVarA.e.size() + numValueOf.intValue()));
                layoutParams.setMargins(bVarA.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_left_padding), bVarA.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_top_padding), bVarA.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_right_padding), bVarA.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_gap_bottom_padding));
                layoutParams.height = bVarA.a.getResources().getDimensionPixelSize(R.dimen.reels_progress_bar_height);
                int iIntValue = numValueOf.intValue();
                for (int i3 = 0; i3 < iIntValue; i3++) {
                    com.appsamurai.storyly.verticalfeed.group.footer.c cVar2 = new com.appsamurai.storyly.verticalfeed.group.footer.c(new ContextThemeWrapper(bVarA.a.getContext(), R.style.StorylyConfig), null, android.R.attr.progressBarStyleHorizontal, bVarA.b);
                    bVarA.e.add(cVar2);
                    bVarA.a.addView(cVar2);
                }
                Iterator<T> it = bVarA.e.iterator();
                while (it.hasNext()) {
                    ((com.appsamurai.storyly.verticalfeed.group.footer.c) it.next()).setLayoutParams(layoutParams);
                }
            }
        }
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
        if (storylyGroupItem$storyly_release != null && (list = storylyGroupItem$storyly_release.f) != null) {
            numValueOf2 = Integer.valueOf(CollectionsKt.indexOf((List<? extends com.appsamurai.storyly.data.m0>) list, gVar.getStorylyItem()));
        }
        gVar.setStorylyCurrentIndex(numValueOf2);
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        ArrayList arrayList;
        List<STRCartItem> items;
        com.appsamurai.storyly.data.o0 o0VarA;
        List<com.appsamurai.storyly.data.q0> list;
        List<com.appsamurai.storyly.data.m0> list2;
        f();
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 m0Var = (storylyGroupItem$storyly_release == null || (list2 = storylyGroupItem$storyly_release.f) == null) ? null : (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list2, getStorylyCurrentIndex());
        if (m0Var == null || (o0VarA = m0Var.a()) == null || (list = o0VarA.a) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (com.appsamurai.storyly.data.q0 q0Var2 : list) {
                com.appsamurai.storyly.data.v0 v0Var = q0Var2 == null ? null : q0Var2.k;
                if (v0Var != null) {
                    arrayList.add(v0Var);
                }
            }
        }
        com.appsamurai.storyly.data.v0 v0Var2 = arrayList != null ? (com.appsamurai.storyly.data.v0) CollectionsKt.firstOrNull((List) arrayList) : null;
        STRCart sTRCart = this.k;
        if (sTRCart == null || (items = sTRCart.getItems()) == null || !(!items.isEmpty())) {
            if (v0Var2 != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                new com.appsamurai.storyly.storylypresenter.cart.sheet.j(context, this.b, v0Var2.f54o, new w0(this), this.c).show();
                return;
            }
            return;
        }
        STRCart sTRCart2 = this.k;
        if (sTRCart2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            final com.appsamurai.storyly.storylypresenter.cart.sheet.d dVar = new com.appsamurai.storyly.storylypresenter.cart.sheet.d(context2, this.b, sTRCart2, v0Var2, new m());
            dVar.setOnUpdateCart$storyly_release(new k(q0Var));
            dVar.setOnGoToCheckout$storyly_release(new l(q0Var));
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            addView(dVar, layoutParams);
            dVar.post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.g$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    g.a(dVar);
                }
            });
        }
    }

    public final void a(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, Unit> function1, Function1<? super STRWishlistEventResult, Unit> function12, boolean z2) {
        e0 e0Var = new e0(storylyEvent, this, z2, function1, sTRProductItem);
        d0 d0Var = new d0(function12, sTRProductItem);
        Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4 = this.u;
        if (function4 != null) {
            function4.invoke(storylyEvent, sTRProductItem, e0Var, d0Var);
        }
    }

    public final void setTempStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.j = i0Var;
    }

    public final void setStorylyGroupItems$storyly_release(List<com.appsamurai.storyly.data.i0> list) {
        this.h = list;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.u = function4;
    }

    public final void setOnStorylyGroupStart$storyly_release(Function1<? super com.appsamurai.storyly.data.i0, Unit> function1) {
        this.s = function1;
    }

    public final void setOnStorylyActionClicked$storyly_release(Function1<? super Story, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.f113o = function1;
    }

    public final void setOnStoryLayerInteraction$storyly_release(Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.q = function3;
    }

    public final void setOnStoryConditionCheck$storyly_release(Function1<? super com.appsamurai.storyly.data.m0, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.r = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.t = function2;
    }

    public final void setOnDismissed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.p = function0;
    }

    public final void setOnClosed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.n = function0;
    }

    public final void setCurrentState$storyly_release(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.e = aVar;
    }

    public final com.appsamurai.storyly.data.i0 getTempStorylyGroupItem$storyly_release() {
        return this.j;
    }

    public final List<com.appsamurai.storyly.data.i0> getStorylyGroupItems$storyly_release() {
        return this.h;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.u;
    }

    public final Function1<com.appsamurai.storyly.data.i0, Unit> getOnStorylyGroupStart$storyly_release() {
        return this.s;
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.t;
    }

    public final a getCurrentState$storyly_release() {
        return this.e;
    }

    public static final class b0 extends Lambda implements Function1<com.appsamurai.storyly.data.m0, Boolean> {
        public static final b0 a = new b0();

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(com.appsamurai.storyly.data.m0 m0Var) {
            Intrinsics.checkNotNullParameter(m0Var, "");
            return Boolean.valueOf(!r2.r);
        }

        public b0() {
            super(1);
        }
    }

    public static final class d extends Lambda implements Function1<com.appsamurai.storyly.data.m0, Boolean> {
        public static final d a = new d();

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(com.appsamurai.storyly.data.m0 m0Var) {
            Intrinsics.checkNotNullParameter(m0Var, "");
            return Boolean.valueOf(!r2.r);
        }

        public d() {
            super(1);
        }
    }

    public static final class e extends Lambda implements Function0<Handler> {
        public static final e a = new e();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public e() {
            super(0);
        }
    }

    public final STRCart getCart$storyly_release() {
        return this.k;
    }

    public static final class a0 extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylycenter.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylycenter.a invoke() {
            FrameLayout frameLayout = g.this.d.f;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.storylypresenter.storylycenter.a(frameLayout, g.this.c);
        }

        public a0() {
            super(0);
        }
    }

    public final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[StoryType.values().length];
            iArr[StoryType.Video.ordinal()] = 1;
            iArr[StoryType.LongVideo.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.appsamurai.storyly.storylypresenter.share.c.values().length];
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[6] = 3;
            iArr2[5] = 4;
            iArr2[4] = 5;
            iArr2[7] = 6;
            iArr2[3] = 7;
            iArr2[2] = 8;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final class c extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.util.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.util.a invoke() {
            com.appsamurai.storyly.verticalfeed.util.a aVar = new com.appsamurai.storyly.verticalfeed.util.a();
            g gVar = g.this;
            com.appsamurai.storyly.verticalfeed.group.h hVar = new com.appsamurai.storyly.verticalfeed.group.h(gVar);
            Intrinsics.checkNotNullParameter(hVar, "");
            aVar.g = hVar;
            com.appsamurai.storyly.verticalfeed.group.i iVar = new com.appsamurai.storyly.verticalfeed.group.i(gVar);
            Intrinsics.checkNotNullParameter(iVar, "");
            aVar.h = iVar;
            Intrinsics.checkNotNullParameter(new com.appsamurai.storyly.verticalfeed.group.j(gVar), "");
            com.appsamurai.storyly.verticalfeed.group.k kVar = new com.appsamurai.storyly.verticalfeed.group.k(gVar);
            Intrinsics.checkNotNullParameter(kVar, "");
            aVar.d = kVar;
            com.appsamurai.storyly.verticalfeed.group.l lVar = new com.appsamurai.storyly.verticalfeed.group.l(gVar);
            Intrinsics.checkNotNullParameter(lVar, "");
            aVar.e = lVar;
            com.appsamurai.storyly.verticalfeed.group.m mVar = new com.appsamurai.storyly.verticalfeed.group.m(gVar);
            Intrinsics.checkNotNullParameter(mVar, "");
            aVar.f = mVar;
            Intrinsics.checkNotNullParameter(new com.appsamurai.storyly.verticalfeed.group.n(gVar), "");
            return aVar;
        }

        public c() {
            super(0);
        }
    }

    public static final class c0 extends Lambda implements Function0<e1> {
        @Override // kotlin.jvm.functions.Function0
        public final e1 invoke() {
            FrameLayout frameLayout = g.this.d.h;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            g gVar = g.this;
            e1 e1Var = new e1(frameLayout, gVar.b, gVar.c);
            b1 b1Var = new b1(g.this);
            Intrinsics.checkNotNullParameter(b1Var, "");
            e1Var.g = b1Var;
            return e1Var;
        }

        public c0() {
            super(0);
        }
    }

    public static final class d0 extends Lambda implements Function1<STRWishlistEventResult, Unit> {
        public final /* synthetic */ Function1<STRWishlistEventResult, Unit> b;
        public final /* synthetic */ STRProductItem c;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRWishlistEventResult sTRWishlistEventResult) {
            STRWishlistEventResult sTRWishlistEventResult2 = sTRWishlistEventResult;
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult2, "");
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f fVar = gVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.c0;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = g.this.getStorylyItem();
            STRProductItem sTRProductItem = this.c;
            g gVar2 = g.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new c1(sTRProductItem, gVar2));
            Unit unit = Unit.INSTANCE;
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
            Function1<STRWishlistEventResult, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(sTRWishlistEventResult2);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(Function1<? super STRWishlistEventResult, Unit> function1, STRProductItem sTRProductItem) {
            super(1);
            this.b = function1;
            this.c = sTRProductItem;
        }
    }

    public static final class e0 extends Lambda implements Function1<STRProductItem, Unit> {
        public final /* synthetic */ StorylyEvent a;
        public final /* synthetic */ g b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Function1<STRProductItem, Unit> d;
        public final /* synthetic */ STRProductItem e;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRProductItem sTRProductItem) {
            h.b bVar;
            STRProductItem sTRProductItem2 = sTRProductItem;
            com.appsamurai.storyly.analytics.a aVar = this.a == StorylyEvent.StoryWishlistAdded ? com.appsamurai.storyly.analytics.a.d0 : com.appsamurai.storyly.analytics.a.b0;
            g gVar = this.b;
            com.appsamurai.storyly.analytics.f fVar = gVar.a;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = this.b.getStorylyItem();
            STRProductItem sTRProductItem3 = this.e;
            g gVar2 = this.b;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new d1(sTRProductItem3, gVar2));
            Unit unit = Unit.INSTANCE;
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
            if (this.c) {
                com.appsamurai.storyly.verticalfeed.layer.c reelsLayerContainerView = this.b.getReelsLayerContainerView();
                com.appsamurai.storyly.verticalfeed.layer.h hVarA = reelsLayerContainerView.a(reelsLayerContainerView.getStorylyCurrentIndex$storyly_release());
                if (hVarA != null && (bVar = hVarA.z) != null) {
                    bVar.b(new b2(sTRProductItem2));
                }
            }
            Function1<STRProductItem, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(sTRProductItem2);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e0(StorylyEvent storylyEvent, g gVar, boolean z, Function1<? super STRProductItem, Unit> function1, STRProductItem sTRProductItem) {
            super(1);
            this.a = storylyEvent;
            this.b = gVar;
            this.c = z;
            this.d = function1;
            this.e = sTRProductItem;
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.group.footer.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.group.footer.a invoke() {
            FrameLayout frameLayout = g.this.d.g;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            g gVar = g.this;
            com.appsamurai.storyly.verticalfeed.group.footer.a aVar = new com.appsamurai.storyly.verticalfeed.group.footer.a(frameLayout, gVar.c, gVar.b);
            g gVar2 = g.this;
            com.appsamurai.storyly.verticalfeed.group.p pVar = new com.appsamurai.storyly.verticalfeed.group.p(gVar2);
            Intrinsics.checkNotNullParameter(pVar, "");
            aVar.f = pVar;
            com.appsamurai.storyly.verticalfeed.group.q qVar = new com.appsamurai.storyly.verticalfeed.group.q(gVar2);
            Intrinsics.checkNotNullParameter(qVar, "");
            aVar.g = qVar;
            com.appsamurai.storyly.verticalfeed.group.r rVar = new com.appsamurai.storyly.verticalfeed.group.r(gVar2);
            Intrinsics.checkNotNullParameter(rVar, "");
            aVar.i = rVar;
            com.appsamurai.storyly.verticalfeed.group.s sVar = new com.appsamurai.storyly.verticalfeed.group.s(gVar2);
            Intrinsics.checkNotNullParameter(sVar, "");
            aVar.h = sVar;
            com.appsamurai.storyly.verticalfeed.group.t tVar = new com.appsamurai.storyly.verticalfeed.group.t(gVar2);
            Intrinsics.checkNotNullParameter(tVar, "");
            aVar.j = tVar;
            com.appsamurai.storyly.verticalfeed.group.u uVar = new com.appsamurai.storyly.verticalfeed.group.u(gVar2);
            Intrinsics.checkNotNullParameter(uVar, "");
            aVar.k = uVar;
            return aVar;
        }

        public f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.group.g$g, reason: collision with other inner class name */
    public static final class C0213g extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.group.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.group.a invoke() {
            FrameLayout frameLayout = g.this.d.d;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.verticalfeed.group.a(frameLayout);
        }

        public C0213g() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.group.f> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.group.f invoke() {
            FrameLayout frameLayout = g.this.d.c;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.verticalfeed.group.f(frameLayout, g.this.c);
        }

        public h() {
            super(0);
        }
    }

    public static final class i extends Lambda implements Function0<com.appsamurai.storyly.verticalfeed.layer.c> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ g b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.verticalfeed.layer.c invoke() {
            Context context = this.a;
            g gVar = this.b;
            com.appsamurai.storyly.verticalfeed.layer.c cVar = new com.appsamurai.storyly.verticalfeed.layer.c(context, gVar.b, gVar.c);
            g gVar2 = this.b;
            cVar.setOnDismissed$storyly_release(new f0(gVar2));
            cVar.setOnUserTouchEvent$storyly_release(new i0(gVar2));
            cVar.setOnPause$storyly_release(new j0(gVar2));
            cVar.setOnResume$storyly_release(new k0(gVar2));
            cVar.setOnCurrentIndexChanged$storyly_release(new l0(gVar2));
            cVar.setOnUserActionClicked$storyly_release(new m0(gVar2));
            cVar.setOnUserReaction$storyly_release(new n0(gVar2));
            cVar.setOnUserInteractionStarted$storyly_release(new o0(gVar2));
            cVar.setOnUserInteractionEnded$storyly_release(new p0(gVar2));
            cVar.setOnMetadataPartsReady$storyly_release(com.appsamurai.storyly.verticalfeed.group.v.a);
            cVar.setOnAllLayersAdded$storyly_release(new com.appsamurai.storyly.verticalfeed.group.w(gVar2));
            cVar.setOnAllLayersLoaded$storyly_release(new com.appsamurai.storyly.verticalfeed.group.x(gVar2));
            cVar.setOnLayerLoadFail$storyly_release(new com.appsamurai.storyly.verticalfeed.group.y(gVar2));
            cVar.setOnNextClick$storyly_release(com.appsamurai.storyly.verticalfeed.group.z.a);
            cVar.setOnBufferStart$storyly_release(com.appsamurai.storyly.verticalfeed.group.a0.a);
            cVar.setOnBufferEnd$storyly_release(com.appsamurai.storyly.verticalfeed.group.b0.a);
            cVar.setOnSessionTimeUpdated$storyly_release(new com.appsamurai.storyly.verticalfeed.group.c0(gVar2));
            cVar.setOnCompleted$storyly_release(new com.appsamurai.storyly.verticalfeed.group.d0(gVar2));
            cVar.setOnLayerLoadBegin$storyly_release(new com.appsamurai.storyly.verticalfeed.group.e0(gVar2));
            cVar.setOnProductsRequested$storyly_release(new g0(gVar2));
            cVar.setOnWishlistUpdate$storyly_release(new h0(gVar2));
            return cVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context, g gVar) {
            super(0);
            this.a = context;
            this.b = gVar;
        }
    }

    public static final class j extends Lambda implements Function0<h1> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final h1 invoke() {
            FrameLayout frameLayout = g.this.d.b;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            h1 h1Var = new h1(frameLayout, g.this.b);
            g gVar = g.this;
            r0 r0Var = new r0(gVar, this.b);
            Intrinsics.checkNotNullParameter(r0Var, "");
            h1Var.f = r0Var;
            s0 s0Var = new s0(gVar);
            Intrinsics.checkNotNullParameter(s0Var, "");
            h1Var.g = s0Var;
            return h1Var;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.b = context;
        }
    }

    public static final class k extends Lambda implements Function4<STRCartItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(STRCartItem sTRCartItem, Integer num, Function1<? super STRCart, ? extends Unit> function1, Function1<? super STRCartEventResult, ? extends Unit> function12) {
            STRCartItem sTRCartItem2 = sTRCartItem;
            int iIntValue = num.intValue();
            Function1<? super STRCart, ? extends Unit> function13 = function1;
            Function1<? super STRCartEventResult, ? extends Unit> function14 = function12;
            Intrinsics.checkNotNullParameter(function13, "");
            Intrinsics.checkNotNullParameter(function14, "");
            com.appsamurai.storyly.analytics.a aVar = (sTRCartItem2 == null || sTRCartItem2.getQuantity() != 0) ? com.appsamurai.storyly.analytics.a.V : com.appsamurai.storyly.analytics.a.W;
            v0 v0Var = new v0(aVar, sTRCartItem2, function13, g.this, iIntValue, this.b);
            u0 u0Var = new u0(aVar, sTRCartItem2, function14, g.this, iIntValue, this.b);
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f fVar = gVar.a;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = g.this.getStorylyItem();
            STRCart cart$storyly_release = g.this.getCart$storyly_release();
            g gVar2 = g.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new t0(sTRCartItem2, gVar2));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, v0Var, u0Var, cart$storyly_release, sTRCartItem2, 80);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(com.appsamurai.storyly.data.q0 q0Var) {
            super(4);
            this.b = q0Var;
        }
    }

    public static final class l extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.i();
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.X, gVar.getStorylyGroupItem$storyly_release(), g.this.getStorylyItem(), this.b, null, null, null, null, null, g.this.getCart$storyly_release(), null, 1520);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(com.appsamurai.storyly.data.q0 q0Var) {
            super(0);
            this.b = q0Var;
        }
    }

    public static final class m extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.i();
            return Unit.INSTANCE;
        }

        public m() {
            super(0);
        }
    }

    public static final class n extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ g b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            STRProductItem sTRProductItem;
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            List<STRProductItem> list = this.a;
            g gVar = this.b;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            if (list != null && (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull((List) list)) != null) {
                sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : gVar.b.getLanguage(), (24 & 4) != 0 ? null : gVar.b.getCountry(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            }
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullParameter(jsonObject, "");
            jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<STRProductItem> list, g gVar) {
            super(1);
            this.a = list;
            this.b = gVar;
        }
    }

    public static final class o extends Lambda implements Function1<STRProductItem, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRProductItem sTRProductItem) {
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f fVar = gVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.a0;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = g.this.getStorylyItem();
            STRCart cart$storyly_release = g.this.getCart$storyly_release();
            g gVar2 = g.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new x0(sTRProductItem, gVar2));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, cart$storyly_release, null, 1488);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(com.appsamurai.storyly.data.q0 q0Var) {
            super(1);
            this.b = q0Var;
        }
    }

    public static final class p extends Lambda implements Function4<STRProductItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(STRProductItem sTRProductItem, Integer num, Function1<? super STRCart, ? extends Unit> function1, Function1<? super STRCartEventResult, ? extends Unit> function12) {
            STRProductItem sTRProductItem2 = sTRProductItem;
            int iIntValue = num.intValue();
            Function1<? super STRCart, ? extends Unit> function13 = function1;
            Function1<? super STRCartEventResult, ? extends Unit> function14 = function12;
            Intrinsics.checkNotNullParameter(sTRProductItem2, "");
            Intrinsics.checkNotNullParameter(function13, "");
            Intrinsics.checkNotNullParameter(function14, "");
            STRCartItem sTRCartItem = new STRCartItem(sTRProductItem2, iIntValue, null, null);
            a1 a1Var = new a1(g.this, sTRCartItem, iIntValue, this.b, function13);
            z0 z0Var = new z0(g.this, sTRCartItem, iIntValue, this.b, function14);
            g gVar = g.this;
            com.appsamurai.storyly.analytics.f fVar = gVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.U;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = g.this.getStorylyItem();
            STRCart cart$storyly_release = g.this.getCart$storyly_release();
            g gVar2 = g.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new y0(sTRProductItem2, gVar2, iIntValue));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, a1Var, z0Var, cart$storyly_release, sTRCartItem, 80);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(com.appsamurai.storyly.data.q0 q0Var) {
            super(4);
            this.b = q0Var;
        }
    }

    public static final class r extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
            StorylyEvent storylyEvent2 = storylyEvent;
            Intrinsics.checkNotNullParameter(storylyEvent2, "");
            g.this.a(storylyEvent2, sTRProductItem, function1, function12, true);
            return Unit.INSTANCE;
        }

        public r() {
            super(4);
        }
    }

    public static final class s extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.i();
            return Unit.INSTANCE;
        }

        public s() {
            super(0);
        }
    }

    public static final class u extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.this.i();
            return Unit.INSTANCE;
        }

        public u() {
            super(0);
        }
    }

    public static final class y extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ g b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            List<STRProductItem> list = this.a;
            g gVar = this.b;
            for (STRProductItem sTRProductItem : list) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : gVar.b.getLanguage(), (24 & 4) != 0 ? null : gVar.b.getCountry(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullParameter(jsonObject, "");
                jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(List<STRProductItem> list, g gVar) {
            super(1);
            this.a = list;
            this.b = gVar;
        }
    }

    public static final class z extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.cart.b> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.cart.b invoke() {
            FrameLayout frameLayout = g.this.d.e;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.storylypresenter.cart.b(frameLayout, g.this.b);
        }

        public z() {
            super(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Lcom-appsamurai-storyly-analytics-f-Lcom-appsamurai-storyly-verticalfeed-config-StorylyVerticalFeedConfig-Lcom-appsamurai-storyly-localization-a--V, reason: not valid java name */
    public static /* synthetic */ void m713x5fc56f18(g gVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(gVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
