package com.appsamurai.storyly.storylypresenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.core.content.FileProvider;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.storylypresenter.storylycenter.a;
import com.appsamurai.storyly.storylypresenter.storylyfooter.a;
import com.appsamurai.storyly.storylypresenter.storylyheader.a;
import com.appsamurai.storyly.storylypresenter.storylylayer.d0;
import com.appsamurai.storyly.storylypresenter.storylylayer.t2;
import com.appsamurai.storyly.storylypresenter.storylylayer.u2;
import com.appsamurai.storyly.storylypresenter.storylylayer.v2;
import com.appsamurai.storyly.storylypresenter.storylylayer.w2;
import com.appsamurai.storyly.storylypresenter.storylylayer.x2;
import com.appsamurai.storyly.storylypresenter.storylylayer.y2;
import com.appsamurai.storyly.util.share.a;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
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

/* JADX INFO: loaded from: classes4.dex */
public final class m extends RelativeLayout {
    public static final /* synthetic */ KProperty<Object>[] I = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(m.class, "storylyGroupItem", "getStorylyGroupItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyGroupItem;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(m.class, "storylyCurrentIndex", "getStorylyCurrentIndex()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(m.class, "storylyItem", "getStorylyItem()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public com.appsamurai.storyly.external.a A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final com.appsamurai.storyly.analytics.f a;
    public final StorylyConfig b;
    public final com.appsamurai.storyly.localization.a c;
    public final com.appsamurai.storyly.databinding.t d;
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
    public Function0<Unit> f71o;
    public Function0<Unit> p;
    public Function1<? super Story, Unit> q;
    public Function0<Unit> r;
    public Function0<Unit> s;
    public Function0<Unit> t;
    public Function1<? super Float, Unit> u;
    public Function1<? super Boolean, Unit> v;
    public Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Function1<? super com.appsamurai.storyly.data.m0, Boolean> f72x;
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> y;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> z;

    public enum a {
        Idle,
        Started,
        Paused
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.m$m, reason: collision with other inner class name */
    public static final class C0179m extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;
        public final /* synthetic */ com.appsamurai.storyly.data.v0 c;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m.this.a(this.b, this.c);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0179m(com.appsamurai.storyly.data.q0 q0Var, com.appsamurai.storyly.data.v0 v0Var) {
            super(0);
            this.b = q0Var;
            this.c = v0Var;
        }
    }

    public static final class o extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            if (m.this.b.getProduct().isCartEnabled$storyly_release()) {
                m.this.a(this.b);
            }
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.Y, mVar.getStorylyGroupItem$storyly_release(), m.this.getStorylyItem(), this.b, null, null, null, null, null, m.this.getCart$storyly_release(), null, 1520);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(com.appsamurai.storyly.data.q0 q0Var) {
            super(0);
            this.b = q0Var;
        }
    }

    public static final class q extends ObservableProperty<com.appsamurai.storyly.data.i0> {
        public final /* synthetic */ m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Object obj, m mVar) {
            super(null);
            this.a = mVar;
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
                CollectionsKt.removeAll((List) list, (Function1) x.a);
            }
            this.a.getStorylyFooterView();
            this.a.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.storylypresenter.storylyheader.a storylyHeaderView = this.a.getStorylyHeaderView();
            storylyHeaderView.h.setValue(storylyHeaderView, com.appsamurai.storyly.storylypresenter.storylyheader.a.n[0], this.a.getStorylyGroupItem$storyly_release());
            this.a.getStorylyLayerContainerView().setupGroupItem$storyly_release(this.a.getStorylyGroupItem$storyly_release());
            m mVar = this.a;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = mVar.getStorylyGroupItem$storyly_release();
            mVar.setStorylyCurrentIndex(storylyGroupItem$storyly_release3 == null ? null : Integer.valueOf(storylyGroupItem$storyly_release3.d()));
        }
    }

    public static final class r extends ObservableProperty<com.appsamurai.storyly.data.m0> {
        public final /* synthetic */ m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Object obj, m mVar) {
            super(null);
            this.a = mVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.m0 m0Var, com.appsamurai.storyly.data.m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (m0Var != m0Var2) {
                this.a.l();
            }
        }
    }

    public static final class s extends ObservableProperty<Integer> {
        public final /* synthetic */ m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Object obj, m mVar) {
            super(null);
            this.a = mVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final boolean beforeChange(KProperty<?> kProperty, Integer num, Integer num2) {
            List<com.appsamurai.storyly.data.i0> list;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release;
            List<STRCartItem> items;
            String str;
            List<com.appsamurai.storyly.data.m0> list2;
            List<com.appsamurai.storyly.data.m0> list3;
            List<com.appsamurai.storyly.data.m0> list4;
            Intrinsics.checkNotNullParameter(kProperty, "");
            Integer num3 = num2;
            int i = 0;
            if (num3 != null) {
                int iIntValue = num3.intValue();
                com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = this.a.getStorylyGroupItem$storyly_release();
                if (iIntValue <= ((storylyGroupItem$storyly_release2 == null || (list4 = storylyGroupItem$storyly_release2.f) == null) ? Integer.MIN_VALUE : list4.size())) {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = this.a.getStorylyGroupItem$storyly_release();
                    if (((storylyGroupItem$storyly_release3 == null || (list3 = storylyGroupItem$storyly_release3.f) == null) ? null : (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list3, num3)) != null) {
                        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release4 = this.a.getStorylyGroupItem$storyly_release();
                        if (storylyGroupItem$storyly_release4 != null) {
                            int iIntValue2 = num3.intValue();
                            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release5 = this.a.getStorylyGroupItem$storyly_release();
                            storylyGroupItem$storyly_release4.w = (storylyGroupItem$storyly_release5 == null || (list2 = storylyGroupItem$storyly_release5.f) == null) ? null : (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list2, Integer.valueOf(iIntValue2));
                        }
                        m mVar = this.a;
                        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release6 = mVar.getStorylyGroupItem$storyly_release();
                        mVar.setStorylyItem(storylyGroupItem$storyly_release6 == null ? null : storylyGroupItem$storyly_release6.w);
                        com.appsamurai.storyly.data.m0 storylyItem = this.a.getStorylyItem();
                        if ((storylyItem == null ? null : storylyItem.a()) == null) {
                            com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
                            StringBuilder sb = new StringBuilder("StoryLazyParseFailed-sg:");
                            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release7 = this.a.getStorylyGroupItem$storyly_release();
                            if (storylyGroupItem$storyly_release7 == null || (str = storylyGroupItem$storyly_release7.a) == null) {
                                str = "";
                            }
                            sb.append(str);
                            sb.append("-s:");
                            com.appsamurai.storyly.data.m0 storylyItem2 = this.a.getStorylyItem();
                            sb.append((Object) (storylyItem2 == null ? null : storylyItem2.a));
                            sb.append("-error:");
                            com.appsamurai.storyly.data.m0 storylyItem3 = this.a.getStorylyItem();
                            sb.append((Object) (storylyItem3 == null ? null : storylyItem3.u));
                            aVar.c(sb.toString());
                        }
                        com.appsamurai.storyly.storylypresenter.storylyheader.a storylyHeaderView = this.a.getStorylyHeaderView();
                        storylyHeaderView.i.setValue(storylyHeaderView, com.appsamurai.storyly.storylypresenter.storylyheader.a.n[1], num3);
                        com.appsamurai.storyly.storylypresenter.storylyfooter.a storylyFooterView = this.a.getStorylyFooterView();
                        storylyFooterView.e.setValue(storylyFooterView, com.appsamurai.storyly.storylypresenter.storylyfooter.a.k[1], num3);
                        this.a.getStorylyLayerContainerView().setStorylyCurrentIndex$storyly_release(num3);
                        m mVar2 = this.a;
                        STRCart cart$storyly_release = mVar2.getCart$storyly_release();
                        mVar2.setCartView((cart$storyly_release == null || (items = cart$storyly_release.getItems()) == null) ? null : Integer.valueOf(items.size()));
                        m mVar3 = this.a;
                        int iIntValue3 = num3.intValue();
                        Context context = mVar3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "");
                        if (!com.appsamurai.storyly.util.h.b(context) || (list = mVar3.h) == null || (storylyGroupItem$storyly_release = mVar3.getStorylyGroupItem$storyly_release()) == null) {
                            return true;
                        }
                        Object parent = mVar3.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        ImageButton imageButton = (view == null || com.appsamurai.storyly.util.m.a(view)) ? mVar3.d.i : mVar3.d.h;
                        Intrinsics.checkNotNullExpressionValue(imageButton, "");
                        Object parent2 = mVar3.getParent();
                        View view2 = parent2 instanceof View ? (View) parent2 : null;
                        ImageButton imageButton2 = (view2 == null || com.appsamurai.storyly.util.m.a(view2)) ? mVar3.d.h : mVar3.d.i;
                        Intrinsics.checkNotNullExpressionValue(imageButton2, "");
                        boolean z = list.indexOf(storylyGroupItem$storyly_release) == 0;
                        boolean z2 = list.indexOf(storylyGroupItem$storyly_release) == list.size() - 1;
                        boolean z3 = iIntValue3 == 0;
                        boolean z4 = iIntValue3 == storylyGroupItem$storyly_release.f.size() - 1;
                        imageButton2.setVisibility((z && z3) ? 8 : 0);
                        if (z2 && z4) {
                            i = 8;
                        }
                        imageButton.setVisibility(i);
                        return true;
                    }
                }
            }
            com.appsamurai.storyly.storylypresenter.storylyheader.a storylyHeaderView2 = this.a.getStorylyHeaderView();
            storylyHeaderView2.i.setValue(storylyHeaderView2, com.appsamurai.storyly.storylypresenter.storylyheader.a.n[1], null);
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, com.appsamurai.storyly.analytics.f fVar, StorylyConfig storylyConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = fVar;
        this.b = storylyConfig;
        this.c = aVar;
        com.appsamurai.storyly.databinding.t tVarA = com.appsamurai.storyly.databinding.t.a(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(tVarA, "");
        this.d = tVarA;
        this.e = a.Idle;
        this.g = new LinkedHashMap();
        Delegates delegates = Delegates.INSTANCE;
        this.i = new q(null, this);
        Delegates delegates2 = Delegates.INSTANCE;
        this.l = new s(null, this);
        Delegates delegates3 = Delegates.INSTANCE;
        this.m = new r(null, this);
        this.B = LazyKt.lazy(new b());
        this.C = LazyKt.lazy(new y(context));
        this.D = LazyKt.lazy(new w());
        this.E = LazyKt.lazy(new u());
        this.F = LazyKt.lazy(new v());
        this.G = LazyKt.lazy(new z(context, this));
        this.H = LazyKt.lazy(e.a);
        addView(tVarA.a());
        FrameLayout frameLayout = tVarA.k;
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) FrameLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(storylyLayerContainerView, layoutParams);
        setImportantForAccessibility(2);
        setContentDescription("");
        final RelativeLayout relativeLayout = tVarA.j;
        relativeLayout.setVisibility(com.appsamurai.storyly.util.h.b(context) ? 0 : 8);
        tVarA.h.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.m635x7bddf8a5(relativeLayout, this, view);
            }
        });
        tVarA.i.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.m636x69a65bc4(relativeLayout, this, view);
            }
        });
        ImageButton imageButton = tVarA.h;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        imageButton.setContentDescription(aVar.a(com.appsamurai.storyly.util.m.a(relativeLayout) ? R.string.st_desc_story_previous : R.string.st_desc_story_next, (2 & 2) != 0 ? new Object[0] : null));
        tVarA.h.setImportantForAccessibility(1);
        tVarA.i.setContentDescription(aVar.a(com.appsamurai.storyly.util.m.a(relativeLayout) ? R.string.st_desc_story_next : R.string.st_desc_story_previous, (2 & 2) != 0 ? new Object[0] : null));
        tVarA.i.setImportantForAccessibility(1);
        FrameLayout frameLayout2 = tVarA.g;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
        this.A = new com.appsamurai.storyly.util.ui.e(frameLayout2, context);
        tVarA.b.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.m637x576ebee3(this.f$0, view);
            }
        });
    }

    private final Handler getImpressionHandler() {
        return (Handler) this.H.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.cart.b getStorylyCartView() {
        return (com.appsamurai.storyly.storylypresenter.cart.b) this.E.getValue();
    }

    private final com.appsamurai.storyly.storylypresenter.storylycenter.a getStorylyCenterView() {
        return (com.appsamurai.storyly.storylypresenter.storylycenter.a) this.F.getValue();
    }

    private final Integer getStorylyCurrentIndex() {
        return (Integer) this.l.getValue(this, I[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.storylyfooter.a getStorylyFooterView() {
        return (com.appsamurai.storyly.storylypresenter.storylyfooter.a) this.D.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.storylyheader.a getStorylyHeaderView() {
        return (com.appsamurai.storyly.storylypresenter.storylyheader.a) this.C.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.data.m0 getStorylyItem() {
        return (com.appsamurai.storyly.data.m0) this.m.getValue(this, I[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.storylylayer.a0 getStorylyLayerContainerView() {
        return (com.appsamurai.storyly.storylypresenter.storylylayer.a0) this.G.getValue();
    }

    public static final void i(m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "");
        mVar.c();
    }

    public static final void k(m mVar) {
        ArrayList arrayList;
        com.appsamurai.storyly.data.o0 o0VarA;
        List<com.appsamurai.storyly.data.q0> list;
        Intrinsics.checkNotNullParameter(mVar, "");
        com.appsamurai.storyly.analytics.f fVar = mVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.k;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem = mVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        com.appsamurai.storyly.data.m0 storylyItem2 = mVar.getStorylyItem();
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
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new t(listFlatten, mVar));
        }
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCartView(final Integer num) {
        post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                m.c(this.f$0, num);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStorylyCurrentIndex(Integer num) {
        this.l.setValue(this, I[1], num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStorylyItem(com.appsamurai.storyly.data.m0 m0Var) {
        this.m.setValue(this, I[2], m0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.m.e():void");
    }

    public final void f() {
        animate().translationY(0.0f).withEndAction(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                m.j(this.f$0);
            }
        });
    }

    public final void g() {
        d0.b bVar;
        if (this.e != a.Started) {
            return;
        }
        this.e = a.Paused;
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA != null && (bVar = d0VarA.y) != null) {
            bVar.b(t2.a);
        }
        a.c cVar = getStorylyHeaderView().d;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        cVar.l();
        a.C0187a c0187a = getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.c();
            Unit unit = Unit.INSTANCE;
        }
        com.appsamurai.storyly.analytics.f.a(this.a, com.appsamurai.storyly.analytics.a.p, getStorylyGroupItem$storyly_release(), getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
    }

    public final com.appsamurai.storyly.storylypresenter.a getActionManager$storyly_release() {
        return (com.appsamurai.storyly.storylypresenter.a) this.B.getValue();
    }

    public final Function0<Unit> getOnClosed$storyly_release() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        Function0<Unit> function0 = this.f71o;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnDismissed$storyly_release() {
        Function0<Unit> function0 = this.t;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnPrevious$storyly_release() {
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Boolean, Unit> getOnPullDown$storyly_release() {
        Function1 function1 = this.v;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.m0, Boolean> getOnStoryConditionCheck$storyly_release() {
        Function1 function1 = this.f72x;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<StoryGroup, Story, StoryComponent, Unit> getOnStoryLayerInteraction$storyly_release() {
        Function3 function3 = this.w;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Story, Unit> getOnStorylyActionClicked$storyly_release() {
        Function1 function1 = this.q;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Float, Unit> getOnSwipeDown$storyly_release() {
        Function1 function1 = this.u;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnSwipeHorizontal$storyly_release() {
        Function0<Unit> function0 = this.r;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnTouchUp$storyly_release() {
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final com.appsamurai.storyly.data.i0 getStorylyGroupItem$storyly_release() {
        return (com.appsamurai.storyly.data.i0) this.i.getValue(this, I[0]);
    }

    public final void h() {
        a.c cVar = null;
        getImpressionHandler().removeCallbacksAndMessages(null);
        this.d.a.setBackgroundResource(0);
        this.e = a.Idle;
        a.c cVar2 = getStorylyHeaderView().d;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            cVar = cVar2;
        }
        cVar.m();
        if (getStorylyFooterView().c != null) {
            Unit unit = Unit.INSTANCE;
        }
        getStorylyCartView().f();
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA != null) {
            d0VarA.a();
        }
    }

    public final void j() {
        d0.b bVar;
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
        Runnable runnable = new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                m.k(this.f$0);
            }
        };
        com.appsamurai.storyly.data.m0 storylyItem = getStorylyItem();
        a.c cVar = null;
        impressionHandler.postDelayed(runnable, (storylyItem == null ? null : storylyItem.j) == StoryType.Video ? ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS : 1000L);
        com.appsamurai.storyly.data.m0 storylyItem2 = getStorylyItem();
        if (storylyItem2 != null) {
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
            storylyItem2.p = (storylyGroupItem$storyly_release == null ? null : storylyGroupItem$storyly_release.g) != StoryGroupType.Live;
        }
        com.appsamurai.storyly.storylypresenter.storylyheader.a storylyHeaderView = getStorylyHeaderView();
        com.appsamurai.storyly.data.m0 storylyItem3 = getStorylyItem();
        Long l2 = storylyItem3 == null ? null : storylyItem3.i;
        a.c cVar2 = storylyHeaderView.d;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            cVar = cVar2;
        }
        cVar.a(l2);
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA != null && (bVar = d0VarA.y) != null) {
            bVar.b(x2.a);
        }
        a.C0187a c0187a = getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.g();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void l() {
        com.appsamurai.storyly.storylypresenter.storylyfooter.a storylyFooterView = getStorylyFooterView();
        storylyFooterView.d.setValue(storylyFooterView, com.appsamurai.storyly.storylypresenter.storylyfooter.a.k[0], getStorylyItem());
        com.appsamurai.storyly.storylypresenter.storylycenter.a storylyCenterView = getStorylyCenterView();
        storylyCenterView.e.setValue(storylyCenterView, com.appsamurai.storyly.storylypresenter.storylycenter.a.f[0], getStorylyItem());
        com.appsamurai.storyly.storylypresenter.a actionManager$storyly_release = getActionManager$storyly_release();
        actionManager$storyly_release.b.setValue(actionManager$storyly_release, com.appsamurai.storyly.storylypresenter.a.s[0], getStorylyItem());
    }

    public final void setStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.i.setValue(this, I[0], i0Var);
    }

    public static final void f(m mVar) {
        if (mVar.e == a.Started) {
            com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.m, mVar.getStorylyGroupItem$storyly_release(), mVar.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
            com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = mVar.getStorylyLayerContainerView();
            com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
            if (d0VarA != null) {
                d0VarA.b();
            }
        }
    }

    public final void c() {
        List<com.appsamurai.storyly.data.m0> list;
        List<com.appsamurai.storyly.data.m0> list2;
        List<com.appsamurai.storyly.data.m0> list3;
        Integer storylyCurrentIndex = getStorylyCurrentIndex();
        com.appsamurai.storyly.data.m0 m0Var = null;
        Integer numValueOf = storylyCurrentIndex == null ? null : Integer.valueOf(storylyCurrentIndex.intValue() + 1);
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        if (Intrinsics.areEqual(numValueOf, (storylyGroupItem$storyly_release == null || (list3 = storylyGroupItem$storyly_release.f) == null) ? null : Integer.valueOf(list3.size()))) {
            getOnCompleted$storyly_release().invoke();
            return;
        }
        h();
        Integer storylyCurrentIndex2 = getStorylyCurrentIndex();
        Integer numValueOf2 = storylyCurrentIndex2 == null ? null : Integer.valueOf(storylyCurrentIndex2.intValue() + 1);
        setStorylyCurrentIndex(numValueOf2);
        if (numValueOf2 != null && Intrinsics.areEqual(getStorylyCurrentIndex(), numValueOf2)) {
            b();
            return;
        }
        StringBuilder sb = new StringBuilder("StoryIndexError: currentIndex=");
        sb.append(getStorylyCurrentIndex());
        sb.append(", newIndex=");
        sb.append(numValueOf2);
        sb.append(", currentStorySize=");
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = getStorylyGroupItem$storyly_release();
        sb.append((storylyGroupItem$storyly_release2 == null || (list2 = storylyGroupItem$storyly_release2.f) == null) ? null : Integer.valueOf(list2.size()));
        sb.append(", groupId=");
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = getStorylyGroupItem$storyly_release();
        sb.append((Object) (storylyGroupItem$storyly_release3 == null ? null : storylyGroupItem$storyly_release3.a));
        sb.append(",storyId=");
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release4 = getStorylyGroupItem$storyly_release();
        if (storylyGroupItem$storyly_release4 != null && (list = storylyGroupItem$storyly_release4.f) != null) {
            m0Var = (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(list, getStorylyCurrentIndex());
        }
        sb.append(m0Var);
        String string = sb.toString();
        com.appsamurai.storyly.analytics.f fVar = this.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release5 = getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem = getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, string);
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release5, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
        com.appsamurai.storyly.log.a.a.b(string);
        getOnCompleted$storyly_release().invoke();
    }

    public final void d() {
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

    public final void i() {
        d0.b bVar;
        if (this.e != a.Paused) {
            return;
        }
        this.e = a.Started;
        com.appsamurai.storyly.analytics.f.a(this.a, com.appsamurai.storyly.analytics.a.q, getStorylyGroupItem$storyly_release(), getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA != null && (bVar = d0VarA.y) != null) {
            bVar.b(u2.a);
        }
        a.c cVar = getStorylyHeaderView().d;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        cVar.n();
        a.C0187a c0187a = getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.d();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void setCart$storyly_release(STRCart sTRCart) {
        List<STRCartItem> items;
        this.k = sTRCart;
        setCartView((sTRCart == null || (items = sTRCart.getItems()) == null) ? null : Integer.valueOf(items.size()));
    }

    public static final void b(RelativeLayout relativeLayout, m mVar, View view) {
        Intrinsics.checkNotNullParameter(relativeLayout, "");
        Intrinsics.checkNotNullParameter(mVar, "");
        if (com.appsamurai.storyly.util.m.a(relativeLayout)) {
            mVar.a(true);
        } else {
            mVar.e();
        }
    }

    public static final void a(m mVar, Long l2) {
        com.appsamurai.storyly.data.m0 storylyItem;
        if (l2 == null || (storylyItem = mVar.getStorylyItem()) == null) {
            return;
        }
        storylyItem.t = l2.longValue();
    }

    public final void b() {
        com.appsamurai.storyly.data.m0 storylyItem;
        String str;
        if (this.e == a.Idle && (storylyItem = getStorylyItem()) != null) {
            String str2 = "";
            if (storylyItem.a() == null) {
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
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.i(this.f$0);
                    }
                }, 400L);
                return;
            }
            if (storylyItem.j == StoryType.LongVideo) {
                l();
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.appsamurai.storyly.util.o.c().width(), -1);
            layoutParams.addRule(14);
            this.d.k.setLayoutParams(layoutParams);
            com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = getStorylyLayerContainerView();
            Intrinsics.checkNotNullParameter(storylyItem, "");
            com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
            if (d0VarA != null) {
                d0VarA.a(storylyItem);
            }
        }
    }

    public static final void a(m mVar, Pair pair) {
        com.appsamurai.storyly.data.q0 currentSwipeActionLayerItem;
        if (((Number) pair.getSecond()).floatValue() <= ((double) mVar.d.e.getMeasuredHeight()) * 0.4d || (currentSwipeActionLayerItem = mVar.getStorylyLayerContainerView().getCurrentSwipeActionLayerItem()) == null) {
            return;
        }
        com.appsamurai.storyly.data.v0 v0Var = currentSwipeActionLayerItem.k;
        if (v0Var != null && v0Var.b == com.appsamurai.storyly.data.e.Sheet) {
            mVar.a(currentSwipeActionLayerItem, v0Var.a());
            return;
        }
        com.appsamurai.storyly.data.p0 p0Var = currentSwipeActionLayerItem.j;
        com.appsamurai.storyly.data.c1 c1Var = p0Var instanceof com.appsamurai.storyly.data.c1 ? (com.appsamurai.storyly.data.c1) p0Var : null;
        mVar.a(currentSwipeActionLayerItem, c1Var == null ? null : c1Var.e, v0Var != null ? v0Var.a() : null);
    }

    public static final void g(m mVar) {
        if (mVar.getStorylyHeaderView().d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        a.C0187a c0187a = mVar.getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.e();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void h(m mVar) {
        if (mVar.getStorylyHeaderView().d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        a.C0187a c0187a = mVar.getStorylyFooterView().c;
        if (c0187a != null) {
            c0187a.f();
            Unit unit = Unit.INSTANCE;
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
        JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new i(list, this));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, q0Var, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, this.k, null, 1488);
        g();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        final com.appsamurai.storyly.storylypresenter.product.productdetail.i iVar = new com.appsamurai.storyly.storylypresenter.product.productdetail.i(context, list == null ? CollectionsKt.emptyList() : list, this.b, new n(), v0Var, this.c);
        iVar.setOnProductSelected$storyly_release(new j(q0Var));
        iVar.setOnWishlistUpdate$storyly_release(new k());
        iVar.setOnBuyNowClick$storyly_release(new l(q0Var));
        iVar.setOnBuyNowSuccess$storyly_release(new C0179m(q0Var, v0Var));
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit2 = Unit.INSTANCE;
        addView(iVar, layoutParams);
        iVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                m.a(iVar);
            }
        });
    }

    public static final void j(m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "");
        mVar.i();
        mVar.getOnPullDown$storyly_release().invoke(Boolean.FALSE);
    }

    public static final void a(RelativeLayout relativeLayout, m mVar, View view) {
        Intrinsics.checkNotNullParameter(relativeLayout, "");
        Intrinsics.checkNotNullParameter(mVar, "");
        if (com.appsamurai.storyly.util.m.a(relativeLayout)) {
            mVar.e();
        } else {
            mVar.a(true);
        }
    }

    public static final void a(m mVar, View view) {
        Intrinsics.checkNotNullParameter(mVar, "");
        com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.Z, mVar.getStorylyGroupItem$storyly_release(), mVar.getStorylyItem(), null, null, null, null, null, null, mVar.getCart$storyly_release(), null, 1528);
        mVar.a((com.appsamurai.storyly.data.q0) null);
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

    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        STRProductItem sTRProductItem;
        com.appsamurai.storyly.data.m0 storylyItem;
        STRProductItem sTRProductItem2;
        com.appsamurai.storyly.data.m0 storylyItem2 = getStorylyItem();
        com.appsamurai.storyly.data.o0 o0VarA = storylyItem2 == null ? null : storylyItem2.a();
        if (o0VarA != null) {
            o0VarA.b = str;
        }
        if (list != null && (sTRProductItem2 = (STRProductItem) CollectionsKt.firstOrNull((List) list)) != null) {
            com.appsamurai.storyly.data.m0 storylyItem3 = getStorylyItem();
            com.appsamurai.storyly.data.o0 o0VarA2 = storylyItem3 == null ? null : storylyItem3.a();
            if (o0VarA2 != null) {
                o0VarA2.c = CollectionsKt.listOf(sTRProductItem2);
            }
        }
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = getStorylyGroupItem$storyly_release();
        if ((storylyGroupItem$storyly_release != null ? storylyGroupItem$storyly_release.g : null) != StoryGroupType.Ad && (storylyItem = getStorylyItem()) != null) {
            getOnStorylyActionClicked$storyly_release().invoke(storylyItem.b());
        }
        com.appsamurai.storyly.analytics.f fVar = this.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.t;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem4 = getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "click_url", str);
        if (list != null && (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull((List) list)) != null) {
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new d(sTRProductItem, this));
        }
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release2, storylyItem4, q0Var, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2000);
    }

    public static final void e(m mVar) {
        a.C0187a c0187a = mVar.getStorylyFooterView().c;
        if (c0187a != null) {
            if (c0187a.b == a.c.NotHiding) {
                c0187a.b();
            } else {
                c0187a.g();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void c(m mVar, Integer num) {
        Intrinsics.checkNotNullParameter(mVar, "");
        com.appsamurai.storyly.storylypresenter.cart.b storylyCartView = mVar.getStorylyCartView();
        com.appsamurai.storyly.data.m0 storylyItem = mVar.getStorylyItem();
        storylyCartView.a.setVisibility((storylyItem != null && storylyItem.q && mVar.b.getProduct().isCartEnabled$storyly_release()) ? 0 : 8);
        com.appsamurai.storyly.storylypresenter.cart.b storylyCartView2 = mVar.getStorylyCartView();
        storylyCartView2.c.setValue(storylyCartView2, com.appsamurai.storyly.storylypresenter.cart.b.i[0], num);
    }

    public static final void b(m mVar, long j2) {
        d0.b bVar;
        com.appsamurai.storyly.data.m0 storylyItem = mVar.getStorylyItem();
        long j3 = storylyItem == null ? 0L : storylyItem.s;
        com.appsamurai.storyly.analytics.f fVar = mVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.M;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem2 = mVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "current_time", Long.valueOf(j3));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "target_time", Long.valueOf(j2));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem2, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
        a aVar2 = mVar.e;
        if (aVar2 == a.Paused || aVar2 == a.Started) {
            com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = mVar.getStorylyLayerContainerView();
            com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
            if (d0VarA != null && (bVar = d0VarA.y) != null) {
                bVar.b(new w2(j2));
            }
            a.c cVar = mVar.getStorylyHeaderView().d;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                cVar = null;
            }
            cVar.b(j2);
        }
    }

    public final void k() {
        getStorylyLayerContainerView().a();
        this.f = false;
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r17) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.m.a(boolean):void");
    }

    public static final void a(com.appsamurai.storyly.storylypresenter.product.productdetail.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "");
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = iVar.f;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
    }

    public static final void a(m mVar, long j2) {
        d0.b bVar;
        com.appsamurai.storyly.data.m0 storylyItem = mVar.getStorylyItem();
        long j3 = storylyItem == null ? 0L : storylyItem.s;
        com.appsamurai.storyly.analytics.f fVar = mVar.a;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.M;
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
        com.appsamurai.storyly.data.m0 storylyItem2 = mVar.getStorylyItem();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "current_time", Long.valueOf(j3));
        JsonElementBuildersKt.IsEnabledMessage(jsonObjectBuilder, "target_time", Long.valueOf(j3 + j2));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem2, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
        com.appsamurai.storyly.storylypresenter.storylycenter.a storylyCenterView = mVar.getStorylyCenterView();
        if (storylyCenterView.c != null) {
            storylyCenterView.b();
            a.C0186a c0186a = storylyCenterView.c;
            if (c0186a != null) {
                c0186a.a(j2);
            }
        }
        a.c cVar = mVar.getStorylyHeaderView().d;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        cVar.a(j2);
        com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = mVar.getStorylyLayerContainerView();
        com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
        if (d0VarA == null || (bVar = d0VarA.y) == null) {
            return;
        }
        bVar.b(new v2(j2));
    }

    public static final void a(m mVar, boolean z2) {
        a.C0187a c0187a = mVar.getStorylyFooterView().c;
        if (c0187a != null) {
            if (z2) {
                c0187a.g();
            } else {
                c0187a.b();
            }
            Unit unit = Unit.INSTANCE;
        }
        a.c cVar = mVar.getStorylyHeaderView().d;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        if (z2) {
            cVar.p();
        } else {
            cVar.k();
        }
    }

    public static final void a(m mVar, com.appsamurai.storyly.storylypresenter.share.c cVar) throws PackageManager.NameNotFoundException {
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release;
        Uri uriForFile;
        PackageManager packageManager;
        List<com.appsamurai.storyly.data.m0> list;
        Integer storylyCurrentIndex = mVar.getStorylyCurrentIndex();
        if (storylyCurrentIndex != null) {
            int iIntValue = storylyCurrentIndex.intValue();
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = mVar.getStorylyGroupItem$storyly_release();
            resolveInfoResolveActivity = null;
            ResolveInfo resolveInfoResolveActivity = null;
            com.appsamurai.storyly.data.m0 m0Var = (storylyGroupItem$storyly_release2 == null || (list = storylyGroupItem$storyly_release2.f) == null) ? null : list.get(iIntValue);
            if (m0Var == null || (storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release()) == null) {
                return;
            }
            String str = m0Var.a;
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(mVar.b.getShare().getUrl$storyly_release(), "{story_id}", str, false, 4, (Object) null), "{story_group_id}", storylyGroupItem$storyly_release.a, false, 4, (Object) null);
            Context context = mVar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            a.C0206a c0206a = new a.C0206a(new com.appsamurai.storyly.util.share.a(context), strReplace$default);
            switch (cVar.ordinal()) {
                case 0:
                    c0206a.a(str);
                    break;
                case 1:
                    com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = mVar.getStorylyLayerContainerView();
                    com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
                    Bitmap bitmapA = d0VarA != null ? d0VarA.a(false) : null;
                    Context context2 = mVar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    new a.b(new com.appsamurai.storyly.util.share.a(context2), bitmapA).a(str, mVar.b.getShare().isAppLogoVisible$storyly_release());
                    break;
                case 2:
                    Context context3 = mVar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "");
                    com.appsamurai.storyly.util.h.a(context3, "shareUrl", strReplace$default);
                    break;
                case 3:
                    String facebookAppID$storyly_release = mVar.b.getShare().getFacebookAppID$storyly_release();
                    if (facebookAppID$storyly_release != null) {
                        if (m0Var.j == StoryType.Video) {
                            File videoFile = mVar.getStorylyLayerContainerView().getVideoFile();
                            if (videoFile != null) {
                                Context context4 = mVar.getContext();
                                Intrinsics.checkNotNullExpressionValue(context4, "");
                                Bitmap transparentLayersBitmap = mVar.getStorylyLayerContainerView().getTransparentLayersBitmap();
                                File file = new File(context4.getCacheDir(), "stryly_videos/sticker.png");
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                if (transparentLayersBitmap != null) {
                                    try {
                                        transparentLayersBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                        break;
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(fileOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                }
                                CloseableKt.closeFinally(fileOutputStream, null);
                                try {
                                    uriForFile = FileProvider.getUriForFile(context4, Intrinsics.stringPlus(context4.getPackageName(), ".fileprovider"), file);
                                } catch (Exception e2) {
                                    com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("Failed to retrieve URI from FileProvider: ", e2.getLocalizedMessage()));
                                    uriForFile = null;
                                }
                                Context context5 = mVar.getContext();
                                Intrinsics.checkNotNullExpressionValue(context5, "");
                                com.appsamurai.storyly.util.share.a aVar = new com.appsamurai.storyly.util.share.a(context5);
                                Intrinsics.checkNotNullParameter(aVar, "");
                                Intrinsics.checkNotNullParameter(videoFile, "");
                                Intrinsics.checkNotNullParameter(facebookAppID$storyly_release, "");
                                try {
                                    Context context6 = aVar.a;
                                    Uri uriForFile2 = FileProvider.getUriForFile(context6, Intrinsics.stringPlus(context6.getPackageName(), ".fileprovider"), videoFile);
                                    Intrinsics.checkNotNullExpressionValue(uriForFile2, "");
                                    Intent intent = new Intent("com.instagram.share.ADD_TO_STORY");
                                    intent.setFlags(1);
                                    intent.setDataAndType(uriForFile2, MimeTypes.VIDEO_MP4);
                                    intent.putExtra("interactive_asset_uri", uriForFile);
                                    intent.putExtra("source_application", facebookAppID$storyly_release);
                                    Activity activityA = com.appsamurai.storyly.util.h.a(aVar.a);
                                    if (activityA != null) {
                                        activityA.grantUriPermission("com.instagram.android", uriForFile, 1);
                                    }
                                    if (activityA != null && (packageManager = activityA.getPackageManager()) != null) {
                                        resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
                                    }
                                    if (resolveInfoResolveActivity != null) {
                                        activityA.startActivityForResult(intent, 0);
                                    }
                                } catch (Exception e3) {
                                    com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("Failed to share video to Instagram Stories: ", e3.getLocalizedMessage()));
                                }
                            }
                        } else {
                            com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView2 = mVar.getStorylyLayerContainerView();
                            com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA2 = storylyLayerContainerView2.a(storylyLayerContainerView2.getStorylyCurrentIndex$storyly_release());
                            Bitmap bitmapA2 = d0VarA2 != null ? d0VarA2.a(false) : null;
                            Context context7 = mVar.getContext();
                            Intrinsics.checkNotNullExpressionValue(context7, "");
                            new a.b(new com.appsamurai.storyly.util.share.a(context7), bitmapA2).b(facebookAppID$storyly_release, mVar.b.getShare().isAppLogoVisible$storyly_release());
                        }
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
            com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.r, mVar.getStorylyGroupItem$storyly_release(), m0Var, null, null, null, null, null, null, null, null, 2040);
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var, com.appsamurai.storyly.data.v0 v0Var) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        final com.appsamurai.storyly.storylypresenter.product.b bVar = new com.appsamurai.storyly.storylypresenter.product.b(context, this.b, v0Var, new o(q0Var), new p());
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        Unit unit = Unit.INSTANCE;
        addView(bVar, layoutParams);
        bVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                m.a(bVar);
            }
        });
    }

    public final void a() {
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
            CollectionsKt.removeAll((List) list, (Function1) c.a);
        }
        final int size2 = size - this.g.size();
        if (size2 > 0) {
            getStorylyLayerContainerView().setupGroupItem$storyly_release(getStorylyGroupItem$storyly_release());
            new Handler().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    m.a(this.f$0, size2);
                }
            }, 100L);
        }
    }

    public static final void a(m mVar, int i2) {
        List<com.appsamurai.storyly.data.m0> list;
        Intrinsics.checkNotNullParameter(mVar, "");
        a.c cVar = mVar.getStorylyHeaderView().d;
        Integer numValueOf = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            cVar = null;
        }
        cVar.a(Integer.valueOf(i2));
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
        if (storylyGroupItem$storyly_release != null && (list = storylyGroupItem$storyly_release.f) != null) {
            numValueOf = Integer.valueOf(CollectionsKt.indexOf((List<? extends com.appsamurai.storyly.data.m0>) list, mVar.getStorylyItem()));
        }
        mVar.setStorylyCurrentIndex(numValueOf);
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        ArrayList arrayList;
        List<STRCartItem> items;
        com.appsamurai.storyly.data.o0 o0VarA;
        List<com.appsamurai.storyly.data.q0> list;
        List<com.appsamurai.storyly.data.m0> list2;
        g();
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
                new com.appsamurai.storyly.storylypresenter.cart.sheet.j(context, this.b, v0Var2.f54o, new e0(this), this.c).show();
                return;
            }
            return;
        }
        STRCart sTRCart2 = this.k;
        if (sTRCart2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            final com.appsamurai.storyly.storylypresenter.cart.sheet.d dVar = new com.appsamurai.storyly.storylypresenter.cart.sheet.d(context2, this.b, sTRCart2, v0Var2, new h());
            dVar.setOnUpdateCart$storyly_release(new f(q0Var));
            dVar.setOnGoToCheckout$storyly_release(new g(q0Var));
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            addView(dVar, layoutParams);
            dVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.m$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    m.a(dVar);
                }
            });
        }
    }

    public final void a(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, Unit> function1, Function1<? super STRWishlistEventResult, Unit> function12, boolean z2) {
        b0 b0Var = new b0(storylyEvent, this, z2, function1, sTRProductItem);
        a0 a0Var = new a0(function12, sTRProductItem);
        Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4 = this.z;
        if (function4 != null) {
            function4.invoke(storylyEvent, sTRProductItem, b0Var, a0Var);
        }
    }

    public final void setTempStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.j = i0Var;
    }

    public final void setStorylyGroupItems$storyly_release(List<com.appsamurai.storyly.data.i0> list) {
        this.h = list;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.z = function4;
    }

    public final void setOnTouchUp$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.s = function0;
    }

    public final void setOnSwipeHorizontal$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.r = function0;
    }

    public final void setOnSwipeDown$storyly_release(Function1<? super Float, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.u = function1;
    }

    public final void setOnStorylyActionClicked$storyly_release(Function1<? super Story, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.q = function1;
    }

    public final void setOnStoryLayerInteraction$storyly_release(Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.w = function3;
    }

    public final void setOnStoryConditionCheck$storyly_release(Function1<? super com.appsamurai.storyly.data.m0, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.f72x = function1;
    }

    public final void setOnPullDown$storyly_release(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.v = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.y = function2;
    }

    public final void setOnPrevious$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.p = function0;
    }

    public final void setOnDismissed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.t = function0;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.f71o = function0;
    }

    public final void setOnClosed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.n = function0;
    }

    public final com.appsamurai.storyly.data.i0 getTempStorylyGroupItem$storyly_release() {
        return this.j;
    }

    public final List<com.appsamurai.storyly.data.i0> getStorylyGroupItems$storyly_release() {
        return this.h;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.z;
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.y;
    }

    public final STRCart getCart$storyly_release() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$2$new$-Landroid-content-Context-Lcom-appsamurai-storyly-analytics-f-Lcom-appsamurai-storyly-config-StorylyConfig-Lcom-appsamurai-storyly-localization-a--V, reason: not valid java name */
    public static /* synthetic */ void m637x576ebee3(m mVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(mVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$new$-Landroid-content-Context-Lcom-appsamurai-storyly-analytics-f-Lcom-appsamurai-storyly-config-StorylyConfig-Lcom-appsamurai-storyly-localization-a--V, reason: not valid java name */
    public static /* synthetic */ void m636x69a65bc4(RelativeLayout relativeLayout, m mVar, View view) {
        Callback.onClick_enter(view);
        try {
            b(relativeLayout, mVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$new$-Landroid-content-Context-Lcom-appsamurai-storyly-analytics-f-Lcom-appsamurai-storyly-config-StorylyConfig-Lcom-appsamurai-storyly-localization-a--V, reason: not valid java name */
    public static /* synthetic */ void m635x7bddf8a5(RelativeLayout relativeLayout, m mVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(relativeLayout, mVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final class c extends Lambda implements Function1<com.appsamurai.storyly.data.m0, Boolean> {
        public static final c a = new c();

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(com.appsamurai.storyly.data.m0 m0Var) {
            Intrinsics.checkNotNullParameter(m0Var, "");
            return Boolean.valueOf(!r2.r);
        }

        public c() {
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

    public static final class x extends Lambda implements Function1<com.appsamurai.storyly.data.m0, Boolean> {
        public static final x a = new x();

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(com.appsamurai.storyly.data.m0 m0Var) {
            Intrinsics.checkNotNullParameter(m0Var, "");
            return Boolean.valueOf(!r2.r);
        }

        public x() {
            super(1);
        }
    }

    public static final class a0 extends Lambda implements Function1<STRWishlistEventResult, Unit> {
        public final /* synthetic */ Function1<STRWishlistEventResult, Unit> b;
        public final /* synthetic */ STRProductItem c;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRWishlistEventResult sTRWishlistEventResult) {
            STRWishlistEventResult sTRWishlistEventResult2 = sTRWishlistEventResult;
            Intrinsics.checkNotNullParameter(sTRWishlistEventResult2, "");
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f fVar = mVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.c0;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = m.this.getStorylyItem();
            STRProductItem sTRProductItem = this.c;
            m mVar2 = m.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new m1(sTRProductItem, mVar2));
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
        public a0(Function1<? super STRWishlistEventResult, Unit> function1, STRProductItem sTRProductItem) {
            super(1);
            this.b = function1;
            this.c = sTRProductItem;
        }
    }

    public static final class b extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.a invoke() {
            com.appsamurai.storyly.storylypresenter.a aVar = new com.appsamurai.storyly.storylypresenter.a();
            m mVar = m.this;
            com.appsamurai.storyly.storylypresenter.r rVar = new com.appsamurai.storyly.storylypresenter.r(mVar);
            Intrinsics.checkNotNullParameter(rVar, "");
            aVar.j = rVar;
            com.appsamurai.storyly.storylypresenter.s sVar = new com.appsamurai.storyly.storylypresenter.s(mVar);
            Intrinsics.checkNotNullParameter(sVar, "");
            aVar.k = sVar;
            com.appsamurai.storyly.storylypresenter.t tVar = new com.appsamurai.storyly.storylypresenter.t(mVar);
            Intrinsics.checkNotNullParameter(tVar, "");
            aVar.l = tVar;
            com.appsamurai.storyly.storylypresenter.u uVar = new com.appsamurai.storyly.storylypresenter.u(mVar);
            Intrinsics.checkNotNullParameter(uVar, "");
            aVar.m = uVar;
            com.appsamurai.storyly.storylypresenter.v vVar = new com.appsamurai.storyly.storylypresenter.v(mVar);
            Intrinsics.checkNotNullParameter(vVar, "");
            aVar.n = vVar;
            Function0<Unit> onSwipeHorizontal$storyly_release = mVar.getOnSwipeHorizontal$storyly_release();
            Intrinsics.checkNotNullParameter(onSwipeHorizontal$storyly_release, "");
            aVar.e = onSwipeHorizontal$storyly_release;
            com.appsamurai.storyly.storylypresenter.w wVar = new com.appsamurai.storyly.storylypresenter.w(mVar);
            Intrinsics.checkNotNullParameter(wVar, "");
            aVar.f = wVar;
            com.appsamurai.storyly.storylypresenter.x xVar = new com.appsamurai.storyly.storylypresenter.x(mVar);
            Intrinsics.checkNotNullParameter(xVar, "");
            aVar.g = xVar;
            com.appsamurai.storyly.storylypresenter.y yVar = new com.appsamurai.storyly.storylypresenter.y(mVar);
            Intrinsics.checkNotNullParameter(yVar, "");
            aVar.h = yVar;
            com.appsamurai.storyly.storylypresenter.z zVar = new com.appsamurai.storyly.storylypresenter.z(mVar);
            Intrinsics.checkNotNullParameter(zVar, "");
            aVar.i = zVar;
            com.appsamurai.storyly.storylypresenter.n nVar = new com.appsamurai.storyly.storylypresenter.n(mVar);
            Intrinsics.checkNotNullParameter(nVar, "");
            aVar.f66o = nVar;
            com.appsamurai.storyly.storylypresenter.o oVar = new com.appsamurai.storyly.storylypresenter.o(mVar);
            Intrinsics.checkNotNullParameter(oVar, "");
            aVar.p = oVar;
            com.appsamurai.storyly.storylypresenter.p pVar = new com.appsamurai.storyly.storylypresenter.p(mVar);
            Intrinsics.checkNotNullParameter(pVar, "");
            aVar.q = pVar;
            com.appsamurai.storyly.storylypresenter.q qVar = new com.appsamurai.storyly.storylypresenter.q(mVar);
            Intrinsics.checkNotNullParameter(qVar, "");
            aVar.r = qVar;
            return aVar;
        }

        public b() {
            super(0);
        }
    }

    public static final class b0 extends Lambda implements Function1<STRProductItem, Unit> {
        public final /* synthetic */ StorylyEvent a;
        public final /* synthetic */ m b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ Function1<STRProductItem, Unit> d;
        public final /* synthetic */ STRProductItem e;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRProductItem sTRProductItem) {
            d0.b bVar;
            STRProductItem sTRProductItem2 = sTRProductItem;
            com.appsamurai.storyly.analytics.a aVar = this.a == StorylyEvent.StoryWishlistAdded ? com.appsamurai.storyly.analytics.a.d0 : com.appsamurai.storyly.analytics.a.b0;
            m mVar = this.b;
            com.appsamurai.storyly.analytics.f fVar = mVar.a;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = this.b.getStorylyItem();
            STRProductItem sTRProductItem3 = this.e;
            m mVar2 = this.b;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new n1(sTRProductItem3, mVar2));
            Unit unit = Unit.INSTANCE;
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
            if (this.c) {
                com.appsamurai.storyly.storylypresenter.storylylayer.a0 storylyLayerContainerView = this.b.getStorylyLayerContainerView();
                com.appsamurai.storyly.storylypresenter.storylylayer.d0 d0VarA = storylyLayerContainerView.a(storylyLayerContainerView.getStorylyCurrentIndex$storyly_release());
                if (d0VarA != null && (bVar = d0VarA.y) != null) {
                    bVar.b(new y2(sTRProductItem2));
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
        public b0(StorylyEvent storylyEvent, m mVar, boolean z, Function1<? super STRProductItem, Unit> function1, STRProductItem sTRProductItem) {
            super(1);
            this.a = storylyEvent;
            this.b = mVar;
            this.c = z;
            this.d = function1;
            this.e = sTRProductItem;
        }
    }

    public static final class d extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ STRProductItem a;
        public final /* synthetic */ m b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            STRProductItem sTRProductItem = this.a;
            m mVar = this.b;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : mVar.b.getLanguage(), (24 & 4) != 0 ? null : mVar.b.getCountry(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullParameter(jsonObject, "");
            jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(STRProductItem sTRProductItem, m mVar) {
            super(1);
            this.a = sTRProductItem;
            this.b = mVar;
        }
    }

    public static final class f extends Lambda implements Function4<STRCartItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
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
            d0 d0Var = new d0(aVar, sTRCartItem2, function13, m.this, iIntValue, this.b);
            c0 c0Var = new c0(aVar, sTRCartItem2, function14, m.this, iIntValue, this.b);
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f fVar = mVar.a;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = m.this.getStorylyItem();
            STRCart cart$storyly_release = m.this.getCart$storyly_release();
            m mVar2 = m.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new com.appsamurai.storyly.storylypresenter.b0(sTRCartItem2, mVar2));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, d0Var, c0Var, cart$storyly_release, sTRCartItem2, 80);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.appsamurai.storyly.data.q0 q0Var) {
            super(4);
            this.b = q0Var;
        }
    }

    public static final class g extends Lambda implements Function0<Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m.this.i();
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.X, mVar.getStorylyGroupItem$storyly_release(), m.this.getStorylyItem(), this.b, null, null, null, null, null, m.this.getCart$storyly_release(), null, 1520);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(com.appsamurai.storyly.data.q0 q0Var) {
            super(0);
            this.b = q0Var;
        }
    }

    public static final class h extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m.this.i();
            return Unit.INSTANCE;
        }

        public h() {
            super(0);
        }
    }

    public static final class i extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ m b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            STRProductItem sTRProductItem;
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            List<STRProductItem> list = this.a;
            m mVar = this.b;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            if (list != null && (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull((List) list)) != null) {
                sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : mVar.b.getLanguage(), (24 & 4) != 0 ? null : mVar.b.getCountry(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            }
            Unit unit = Unit.INSTANCE;
            JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
            Intrinsics.checkNotNullParameter(jsonObject, "");
            jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<STRProductItem> list, m mVar) {
            super(1);
            this.a = list;
            this.b = mVar;
        }
    }

    public static final class j extends Lambda implements Function1<STRProductItem, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(STRProductItem sTRProductItem) {
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f fVar = mVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.a0;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = m.this.getStorylyItem();
            STRCart cart$storyly_release = m.this.getCart$storyly_release();
            m mVar2 = m.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new f0(sTRProductItem, mVar2));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, cart$storyly_release, null, 1488);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.appsamurai.storyly.data.q0 q0Var) {
            super(1);
            this.b = q0Var;
        }
    }

    public static final class k extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
            StorylyEvent storylyEvent2 = storylyEvent;
            STRProductItem sTRProductItem2 = sTRProductItem;
            Function1<? super STRProductItem, ? extends Unit> function13 = function1;
            Intrinsics.checkNotNullParameter(storylyEvent2, "");
            m mVar = m.this;
            b0 b0Var = new b0(storylyEvent2, mVar, true, function13, sTRProductItem2);
            a0 a0Var = mVar.new a0(function12, sTRProductItem2);
            Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4 = mVar.z;
            if (function4 != null) {
                function4.invoke(storylyEvent2, sTRProductItem2, b0Var, a0Var);
            }
            return Unit.INSTANCE;
        }

        public k() {
            super(4);
        }
    }

    public static final class l extends Lambda implements Function4<STRProductItem, Integer, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, Unit> {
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
            i0 i0Var = new i0(m.this, sTRCartItem, iIntValue, this.b, function13);
            h0 h0Var = new h0(m.this, sTRCartItem, iIntValue, this.b, function14);
            m mVar = m.this;
            com.appsamurai.storyly.analytics.f fVar = mVar.a;
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.U;
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
            com.appsamurai.storyly.data.m0 storylyItem = m.this.getStorylyItem();
            STRCart cart$storyly_release = m.this.getCart$storyly_release();
            m mVar2 = m.this;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.ColorUtils(jsonObjectBuilder, "products", new g0(sTRProductItem2, mVar2, iIntValue));
            com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem$storyly_release, storylyItem, this.b, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, i0Var, h0Var, cart$storyly_release, sTRCartItem, 80);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(com.appsamurai.storyly.data.q0 q0Var) {
            super(4);
            this.b = q0Var;
        }
    }

    public static final class n extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m.this.i();
            return Unit.INSTANCE;
        }

        public n() {
            super(0);
        }
    }

    public static final class p extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m.this.i();
            return Unit.INSTANCE;
        }

        public p() {
            super(0);
        }
    }

    public static final class t extends Lambda implements Function1<JsonArrayBuilder, Unit> {
        public final /* synthetic */ List<STRProductItem> a;
        public final /* synthetic */ m b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
            JsonArrayBuilder jsonArrayBuilder2 = jsonArrayBuilder;
            Intrinsics.checkNotNullParameter(jsonArrayBuilder2, "");
            List<STRProductItem> list = this.a;
            m mVar = this.b;
            for (STRProductItem sTRProductItem : list) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                sTRProductItem.serialize$storyly_release(jsonObjectBuilder, (24 & 2) != 0 ? null : mVar.b.getLanguage(), (24 & 4) != 0 ? null : mVar.b.getCountry(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObject = new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullParameter(jsonObject, "");
                jsonArrayBuilder2.IsEnabledMessage.add(jsonObject);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(List<STRProductItem> list, m mVar) {
            super(1);
            this.a = list;
            this.b = mVar;
        }
    }

    public static final class u extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.cart.b> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.cart.b invoke() {
            FrameLayout frameLayout = m.this.d.b;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.storylypresenter.cart.b(frameLayout, m.this.b);
        }

        public u() {
            super(0);
        }
    }

    public static final class v extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylycenter.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylycenter.a invoke() {
            FrameLayout frameLayout = m.this.d.c;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            return new com.appsamurai.storyly.storylypresenter.storylycenter.a(frameLayout, m.this.c);
        }

        public v() {
            super(0);
        }
    }

    public static final class w extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylyfooter.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylyfooter.a invoke() {
            FrameLayout frameLayout = m.this.d.d;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            com.appsamurai.storyly.storylypresenter.storylyfooter.a aVar = new com.appsamurai.storyly.storylypresenter.storylyfooter.a(frameLayout, m.this.c);
            m mVar = m.this;
            j0 j0Var = new j0(mVar);
            Intrinsics.checkNotNullParameter(j0Var, "");
            aVar.f = j0Var;
            k0 k0Var = new k0(mVar);
            Intrinsics.checkNotNullParameter(k0Var, "");
            aVar.g = k0Var;
            l0 l0Var = new l0(mVar);
            Intrinsics.checkNotNullParameter(l0Var, "");
            aVar.h = l0Var;
            m0 m0Var = new m0(mVar);
            Intrinsics.checkNotNullParameter(m0Var, "");
            aVar.i = m0Var;
            n0 n0Var = new n0(mVar);
            Intrinsics.checkNotNullParameter(n0Var, "");
            aVar.j = n0Var;
            return aVar;
        }

        public w() {
            super(0);
        }
    }

    public static final class y extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylyheader.a> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylyheader.a invoke() {
            FrameLayout frameLayout = m.this.d.f;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "");
            m mVar = m.this;
            com.appsamurai.storyly.storylypresenter.storylyheader.a aVar = new com.appsamurai.storyly.storylypresenter.storylyheader.a(frameLayout, mVar.b, mVar.c);
            m mVar2 = m.this;
            Context context = this.b;
            o0 o0Var = new o0(mVar2);
            Intrinsics.checkNotNullParameter(o0Var, "");
            aVar.j = o0Var;
            p0 p0Var = new p0(mVar2);
            Intrinsics.checkNotNullParameter(p0Var, "");
            aVar.k = p0Var;
            q0 q0Var = new q0(mVar2, context);
            Intrinsics.checkNotNullParameter(q0Var, "");
            aVar.l = q0Var;
            s0 s0Var = new s0(mVar2, context);
            Intrinsics.checkNotNullParameter(s0Var, "");
            aVar.m = s0Var;
            Intrinsics.checkNotNullParameter(new t0(mVar2), "");
            return aVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(Context context) {
            super(0);
            this.b = context;
        }
    }

    public static final class z extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylylayer.a0> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ m b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylylayer.a0 invoke() {
            Context context = this.a;
            m mVar = this.b;
            com.appsamurai.storyly.storylypresenter.storylylayer.a0 a0Var = new com.appsamurai.storyly.storylypresenter.storylylayer.a0(context, mVar.b, mVar.a, mVar.c);
            m mVar2 = this.b;
            a0Var.setOnNextClick$storyly_release(new d1(mVar2));
            a0Var.setOnSessionTimeUpdated$storyly_release(new e1(mVar2));
            a0Var.setOnCompleted$storyly_release(new f1(mVar2));
            a0Var.setOnLayerLoadBegin$storyly_release(new g1(mVar2));
            a0Var.setOnNextClick$storyly_release(new h1(mVar2));
            a0Var.setOnUserTouchEvent$storyly_release(new i1(mVar2));
            a0Var.setOnUserActionClicked$storyly_release(new j1(mVar2));
            a0Var.setOnUserReaction$storyly_release(new k1(mVar2));
            a0Var.setOnUserInteractionStarted$storyly_release(new l1(mVar2));
            a0Var.setOnUserInteractionEnded$storyly_release(new u0(mVar2));
            a0Var.setOnMetadataPartsReady$storyly_release(new v0(mVar2));
            a0Var.setOnAllLayersAdded$storyly_release(new w0(mVar2));
            a0Var.setOnAllLayersLoaded$storyly_release(new x0(mVar2));
            a0Var.setOnLayerLoadFail$storyly_release(new y0(mVar2));
            a0Var.setOnBufferStart$storyly_release(new z0(mVar2));
            a0Var.setOnBufferEnd$storyly_release(new a1(mVar2));
            a0Var.setOnProductsRequested$storyly_release(new b1(mVar2));
            a0Var.setOnWishlistUpdate$storyly_release(new c1(mVar2));
            return a0Var;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(Context context, m mVar) {
            super(0);
            this.a = context;
            this.b = mVar;
        }
    }
}
