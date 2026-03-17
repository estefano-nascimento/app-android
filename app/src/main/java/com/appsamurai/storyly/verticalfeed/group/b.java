package com.appsamurai.storyly.verticalfeed.group;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.group.g;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends RecyclerView {
    public static final /* synthetic */ KProperty<Object>[] u = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0))};
    public final StorylyVerticalFeedConfig a;
    public final com.appsamurai.storyly.localization.a b;
    public FrameLayout c;
    public com.appsamurai.storyly.analytics.f d;
    public Function0<Unit> e;
    public final ReadWriteProperty f;
    public int g;
    public STRCart h;
    public Function0<Unit> i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public Function1<? super com.appsamurai.storyly.data.i0, Unit> l;
    public Function1<? super com.appsamurai.storyly.data.i0, Unit> m;
    public Function1<? super Story, Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> f111o;
    public Function1<? super com.appsamurai.storyly.data.m0, Boolean> p;
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> q;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> r;
    public int s;
    public final Lazy t;

    public final class a extends RecyclerView.Adapter<C0209a> implements InterfaceC0210b {
        public final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.group.b$a$a, reason: collision with other inner class name */
        public final class C0209a extends RecyclerView.ViewHolder {
            public final g a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0209a(a aVar, g gVar) {
                super(gVar);
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(gVar, "");
                this.a = gVar;
            }
        }

        public a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "");
            this.a = bVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.getStorylyGroupItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C0209a c0209a = (C0209a) viewHolder;
            Intrinsics.checkNotNullParameter(c0209a, "");
            c0209a.a.setStorylyGroupItems$storyly_release(this.a.getStorylyGroupItems());
            c0209a.a.setTempStorylyGroupItem$storyly_release((com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(this.a.getStorylyGroupItems(), Integer.valueOf(i)));
            c0209a.a.setCart$storyly_release(this.a.getCart());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            com.appsamurai.storyly.analytics.f storylyTracker = this.a.getStorylyTracker();
            b bVar = this.a;
            g gVar = new g(context, storylyTracker, bVar.a, bVar.b);
            gVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            gVar.setOnClosed$storyly_release(new com.appsamurai.storyly.verticalfeed.group.c(this.a));
            gVar.setOnDismissed$storyly_release(new com.appsamurai.storyly.verticalfeed.group.d(this.a));
            gVar.setOnStorylyActionClicked$storyly_release(this.a.getOnStorylyActionClicked$storyly_release());
            gVar.setOnStoryLayerInteraction$storyly_release(this.a.getOnStoryLayerInteraction$storyly_release());
            gVar.setOnStoryConditionCheck$storyly_release(this.a.getOnStoryConditionCheck$storyly_release());
            gVar.setOnProductsRequested$storyly_release(this.a.getOnProductsRequested$storyly_release());
            gVar.setOnWishlistUpdate$storyly_release(this.a.getOnWishlistUpdate$storyly_release());
            gVar.setOnStorylyGroupStart$storyly_release(this.a.getOnStorylyGroupStart$storyly_release());
            return new C0209a(this, gVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            C0209a c0209a = (C0209a) viewHolder;
            Intrinsics.checkNotNullParameter(c0209a, "");
            super.onViewAttachedToWindow(c0209a);
            g gVar = c0209a.a;
            gVar.setStorylyGroupItem$storyly_release(gVar.getTempStorylyGroupItem$storyly_release());
            c0209a.a.c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            List<com.appsamurai.storyly.data.m0> list;
            List<com.appsamurai.storyly.data.m0> list2;
            List<com.appsamurai.storyly.data.m0> list3;
            C0209a c0209a = (C0209a) viewHolder;
            Intrinsics.checkNotNullParameter(c0209a, "");
            super.onViewDetachedFromWindow(c0209a);
            g gVar = c0209a.a;
            Iterator<Map.Entry<Integer, com.appsamurai.storyly.data.m0>> it = gVar.g.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Integer, com.appsamurai.storyly.data.m0> next = it.next();
                com.appsamurai.storyly.data.m0 value = next.getValue();
                int iIntValue = next.getKey().intValue();
                com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = gVar.getStorylyGroupItem$storyly_release();
                if (iIntValue > ((storylyGroupItem$storyly_release == null || (list3 = storylyGroupItem$storyly_release.f) == null) ? 0 : list3.size())) {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = gVar.getStorylyGroupItem$storyly_release();
                    if (storylyGroupItem$storyly_release2 != null && (list2 = storylyGroupItem$storyly_release2.f) != null) {
                        list2.add(value);
                    }
                } else {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = gVar.getStorylyGroupItem$storyly_release();
                    if (storylyGroupItem$storyly_release3 != null && (list = storylyGroupItem$storyly_release3.f) != null) {
                        list.add(iIntValue, value);
                    }
                }
                it.remove();
            }
            c0209a.a.k();
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.group.b$b, reason: collision with other inner class name */
    public interface InterfaceC0210b {
    }

    public static final class d extends ObservableProperty<List<com.appsamurai.storyly.data.i0>> {
        public final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, b bVar) {
            super(obj);
            this.a = bVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<com.appsamurai.storyly.data.i0> list, List<com.appsamurai.storyly.data.i0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<com.appsamurai.storyly.data.i0> list3 = list2;
            List<com.appsamurai.storyly.data.i0> list4 = list;
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : list4) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                com.appsamurai.storyly.data.i0 i0Var = (com.appsamurai.storyly.data.i0) obj;
                if (i < this.a.g && i0Var.g == StoryGroupType.Ad) {
                    arrayList.add(obj);
                }
                i++;
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it = list4.iterator();
            while (it.hasNext()) {
                arrayList2.add(((com.appsamurai.storyly.data.i0) it.next()).a);
            }
            ArrayList<com.appsamurai.storyly.data.i0> arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                if (!arrayList2.contains(((com.appsamurai.storyly.data.i0) obj2).a)) {
                    arrayList3.add(obj2);
                }
            }
            for (com.appsamurai.storyly.data.i0 i0Var2 : arrayList3) {
                Iterator<com.appsamurai.storyly.data.i0> it2 = list3.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (Intrinsics.areEqual(it2.next().a, i0Var2.a)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                b bVar = this.a;
                int i3 = bVar.g;
                if (i2 <= i3 - size) {
                    bVar.g = i3 + 1;
                }
            }
            RecyclerView.Adapter adapter = this.a.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.appsamurai.storyly.verticalfeed.group.ReelsGroupRecyclerView.StorylyGroupAdapter");
            }
            a aVar = (a) adapter;
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new e(list4, list3, aVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(aVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyVerticalFeedConfig;
        this.b = aVar;
        Delegates delegates = Delegates.INSTANCE;
        this.f = new d(new ArrayList(), this);
        this.t = LazyKt.lazy(new c(context));
        setId(R.id.st_storyly_group_recycler_view);
        setBackgroundColor(0);
        setHasFixedSize(true);
        setItemViewCacheSize(0);
        setImportantForAccessibility(2);
        setContentDescription("");
        setLayoutManager(getLinearLayoutManager());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setAdapter(new a(this));
        new PagerSnapHelper().IsEnabledMessage(this);
        setLayoutDirection(storylyVerticalFeedConfig.getLayoutDirection().getLayoutDirection$storyly_release());
        if (Build.VERSION.SDK_INT >= 35) {
            ViewCompat.ColorUtilsCompanion(this, new OnApplyWindowInsetsListener() { // from class: com.appsamurai.storyly.verticalfeed.group.b$$ExternalSyntheticLambda1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return b.a(view, windowInsetsCompat);
                }
            });
        }
    }

    public static final WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insetsIsEnabledMessageCompanion = windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.Messages_gKt() | WindowInsetsCompat.Type.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(insetsIsEnabledMessageCompanion, "");
        view.setPadding(insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion, insetsIsEnabledMessageCompanion.IsEnabledMessage, insetsIsEnabledMessageCompanion.FlutterError, insetsIsEnabledMessageCompanion.ColorUtils);
        return WindowInsetsCompat.ColorUtils;
    }

    private final ReelsGroupRecyclerView$linearLayoutManager$2$1 getLinearLayoutManager() {
        return (ReelsGroupRecyclerView$linearLayoutManager$2$1) this.t.getValue();
    }

    public final void b() {
        g gVarA = a(getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.f();
        }
    }

    public final void c() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.b$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                b.a(this.f$0);
            }
        });
    }

    public final void d() {
        g gVarA = a(getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.i();
        }
    }

    public final FrameLayout getBackgroundLayout() {
        FrameLayout frameLayout = this.c;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnClosed$storyly_release() {
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnDismissed$storyly_release() {
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.m0, Boolean> getOnStoryConditionCheck$storyly_release() {
        Function1 function1 = this.p;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<StoryGroup, Story, StoryComponent, Unit> getOnStoryLayerInteraction$storyly_release() {
        Function3 function3 = this.f111o;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Story, Unit> getOnStorylyActionClicked$storyly_release() {
        Function1 function1 = this.n;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.i0, Unit> getOnStorylyGroupShown$storyly_release() {
        Function1 function1 = this.l;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Integer getSelectedStorylyGroupIndex() {
        return Integer.valueOf(this.g);
    }

    public final g.a getState() {
        g gVarA = a(getSelectedStorylyGroupIndex());
        if (gVarA == null) {
            return null;
        }
        return gVarA.getCurrentState$storyly_release();
    }

    public final List<com.appsamurai.storyly.data.i0> getStorylyGroupItems() {
        return (List) this.f.getValue(this, u[0]);
    }

    public final com.appsamurai.storyly.analytics.f getStorylyTracker() {
        com.appsamurai.storyly.analytics.f fVar = this.d;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        com.appsamurai.storyly.data.i0 i0Var;
        com.appsamurai.storyly.data.m0 m0Var;
        super.onScrollStateChanged(i);
        if (i == 2) {
            this.s = i;
            return;
        }
        if (i == 0) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this).iterator();
            while (it.hasNext()) {
                com.appsamurai.storyly.util.ui.a.a(it.next());
            }
            if (this.s == 2) {
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                Integer num = null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    Integer numValueOf = Integer.valueOf(com.appsamurai.storyly.util.m.a(this) ? linearLayoutManager.findFirstVisibleItemPosition() : linearLayoutManager.findLastVisibleItemPosition());
                    if (numValueOf.intValue() != -1) {
                        num = numValueOf;
                    }
                }
                if (num == null) {
                    return;
                }
                int iIntValue = num.intValue();
                g gVarA = a(Integer.valueOf(iIntValue));
                Integer selectedStorylyGroupIndex = getSelectedStorylyGroupIndex();
                if (selectedStorylyGroupIndex == null || iIntValue != selectedStorylyGroupIndex.intValue()) {
                    Function0<Unit> function0 = this.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Integer selectedStorylyGroupIndex2 = getSelectedStorylyGroupIndex();
                    if (selectedStorylyGroupIndex2 == null) {
                        return;
                    }
                    int iIntValue2 = selectedStorylyGroupIndex2.intValue();
                    com.appsamurai.storyly.data.i0 i0Var2 = (com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(getStorylyGroupItems(), Integer.valueOf(iIntValue2));
                    if (i0Var2 == null || (i0Var = (com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(getStorylyGroupItems(), Integer.valueOf(iIntValue))) == null || (m0Var = (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(i0Var.f, Integer.valueOf(i0Var.b()))) == null) {
                        return;
                    }
                    com.appsamurai.storyly.analytics.a aVar = iIntValue > iIntValue2 ? com.appsamurai.storyly.analytics.a.h : com.appsamurai.storyly.analytics.a.g;
                    JsonPrimitive jsonPrimitiveA = getStorylyTracker().a(i0Var);
                    JsonPrimitive jsonPrimitiveA2 = getStorylyTracker().a(m0Var);
                    com.appsamurai.storyly.analytics.f storylyTracker = getStorylyTracker();
                    com.appsamurai.storyly.data.m0 m0Var2 = i0Var2.w;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    if (jsonPrimitiveA == null) {
                        jsonPrimitiveA = JsonNull.INSTANCE;
                    }
                    Intrinsics.checkNotNullParameter("target_story_group_id", "");
                    Intrinsics.checkNotNullParameter(jsonPrimitiveA, "");
                    jsonObjectBuilder.IsEnabledMessageCompanion.put("target_story_group_id", jsonPrimitiveA);
                    if (jsonPrimitiveA2 == null) {
                        jsonPrimitiveA2 = JsonNull.INSTANCE;
                    }
                    Intrinsics.checkNotNullParameter("target_story_id", "");
                    Intrinsics.checkNotNullParameter(jsonPrimitiveA2, "");
                    jsonObjectBuilder.IsEnabledMessageCompanion.put("target_story_id", jsonPrimitiveA2);
                    Unit unit = Unit.INSTANCE;
                    com.appsamurai.storyly.analytics.f.a(storylyTracker, aVar, i0Var2, m0Var2, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
                    setSelectedStorylyGroupIndex(Integer.valueOf(iIntValue));
                } else if (gVarA != null) {
                    gVarA.i();
                }
                a();
            } else {
                Integer selectedStorylyGroupIndex3 = getSelectedStorylyGroupIndex();
                if (selectedStorylyGroupIndex3 == null) {
                    return;
                }
                int iIntValue3 = selectedStorylyGroupIndex3.intValue();
                if (iIntValue3 > 0 && iIntValue3 < getStorylyGroupItems().size() - 1) {
                    d();
                }
                a();
            }
        } else if (i == 1) {
            b();
            g gVarA2 = a(getSelectedStorylyGroupIndex());
            if (gVarA2 != null) {
                gVarA2.getActionManager$storyly_release().a();
            }
        }
        this.s = i;
    }

    public final void setStorylyGroupItems(List<com.appsamurai.storyly.data.i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.f.setValue(this, u[0], list);
    }

    public final void setCart(STRCart sTRCart) {
        this.h = sTRCart;
        g gVarA = a(getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.setCart$storyly_release(this.h);
        }
    }

    public final void setSelectedStorylyGroupIndex(Integer num) {
        com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release;
        if (num == null || com.appsamurai.storyly.util.f.a(getStorylyGroupItems(), num) == null) {
            return;
        }
        g gVarA = a(Integer.valueOf(this.g));
        if (gVarA != null) {
            gVarA.g();
        }
        this.g = num.intValue();
        setLayoutManager(getLinearLayoutManager());
        scrollToPosition(num.intValue());
        g gVarA2 = a(getSelectedStorylyGroupIndex());
        if (gVarA2 != null) {
            gVarA2.setCart$storyly_release(this.h);
        }
        g gVarA3 = a(getSelectedStorylyGroupIndex());
        if (gVarA3 != null && (storylyGroupItem$storyly_release = gVarA3.getStorylyGroupItem$storyly_release()) != null) {
            getOnStorylyGroupShown$storyly_release().invoke(storylyGroupItem$storyly_release);
        }
        g gVarA4 = a(getSelectedStorylyGroupIndex());
        if (gVarA4 != null) {
            gVarA4.j();
        }
    }

    public final void a() {
        g gVarA = a(getSelectedStorylyGroupIndex());
        if (gVarA != null) {
            gVarA.a();
        }
    }

    public static final void a(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "");
        bVar.setLayoutManager(null);
        bVar.setStorylyGroupItems(new ArrayList());
    }

    public final g a(Integer num) {
        if (num == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue());
        if (viewFindViewByPosition instanceof g) {
            return (g) viewFindViewByPosition;
        }
        return null;
    }

    public final void a(com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.i0 i0Var2) {
        Intrinsics.checkNotNullParameter(i0Var, "");
        Intrinsics.checkNotNullParameter(i0Var2, "");
        final int iIndexOf = getStorylyGroupItems().indexOf(i0Var) + 1;
        getStorylyGroupItems().add(iIndexOf, i0Var2);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.group.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                b.a(this.f$0, iIndexOf);
            }
        });
    }

    public static final void a(b bVar, int i) {
        Intrinsics.checkNotNullParameter(bVar, "");
        RecyclerView.Adapter adapter = bVar.getAdapter();
        if (adapter != null) {
            adapter.notifyItemInserted(i);
        }
    }

    public final void setStorylyTracker(com.appsamurai.storyly.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.d = fVar;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.r = function4;
    }

    public final void setOnSwipe$storyly_release(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setOnStorylyGroupStart$storyly_release(Function1<? super com.appsamurai.storyly.data.i0, Unit> function1) {
        this.m = function1;
    }

    public final void setOnStorylyGroupShown$storyly_release(Function1<? super com.appsamurai.storyly.data.i0, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.l = function1;
    }

    public final void setOnStorylyActionClicked$storyly_release(Function1<? super Story, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.n = function1;
    }

    public final void setOnStoryLayerInteraction$storyly_release(Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.f111o = function3;
    }

    public final void setOnStoryConditionCheck$storyly_release(Function1<? super com.appsamurai.storyly.data.m0, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.p = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.q = function2;
    }

    public final void setOnDismissed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.j = function0;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.k = function0;
    }

    public final void setOnClosed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.i = function0;
    }

    public final void setBackgroundLayout(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "");
        this.c = frameLayout;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.r;
    }

    public final Function0<Unit> getOnSwipe$storyly_release() {
        return this.e;
    }

    public final Function1<com.appsamurai.storyly.data.i0, Unit> getOnStorylyGroupStart$storyly_release() {
        return this.m;
    }

    public static final class c extends Lambda implements Function0<ReelsGroupRecyclerView$linearLayoutManager$2$1> {
        public final /* synthetic */ Context a;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.appsamurai.storyly.verticalfeed.group.ReelsGroupRecyclerView$linearLayoutManager$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final ReelsGroupRecyclerView$linearLayoutManager$2$1 invoke() {
            final Context context = this.a;
            return new LinearLayoutManager(context) { // from class: com.appsamurai.storyly.verticalfeed.group.ReelsGroupRecyclerView$linearLayoutManager$2$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager
                public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                    Intrinsics.checkNotNullParameter(state, "");
                    Intrinsics.checkNotNullParameter(iArr, "");
                    iArr[0] = com.appsamurai.storyly.util.o.b().height();
                    iArr[1] = com.appsamurai.storyly.util.o.b().height();
                }
            };
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.q;
    }

    public final STRCart getCart() {
        return this.h;
    }
}
