package com.appsamurai.storyly.storylypresenter;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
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
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.storylypresenter.c;
import com.appsamurai.storyly.util.ui.l;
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

/* JADX INFO: loaded from: classes4.dex */
public final class c extends RecyclerView {
    public static final /* synthetic */ KProperty<Object>[] t = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0))};
    public final StorylyConfig a;
    public final com.appsamurai.storyly.localization.a b;
    public FrameLayout c;
    public com.appsamurai.storyly.analytics.f d;
    public final ReadWriteProperty e;
    public int f;
    public STRCart g;
    public Function0<Unit> h;
    public Function0<Unit> i;
    public Function0<Unit> j;
    public Function1<? super com.appsamurai.storyly.data.i0, Unit> k;
    public Function1<? super Story, Unit> l;
    public Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> m;
    public Function1<? super com.appsamurai.storyly.data.m0, Boolean> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> f67o;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> p;
    public boolean q;
    public int r;
    public final Lazy s;

    public static final class a implements l.f {

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.c$a$a, reason: collision with other inner class name */
        public static final class C0173a extends com.appsamurai.storyly.util.c {
            public final /* synthetic */ m a;
            public final /* synthetic */ c b;

            public C0173a(m mVar, c cVar) {
                this.a = mVar;
                this.b = cVar;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = this.a.getStorylyGroupItem$storyly_release();
                com.appsamurai.storyly.analytics.f.a(this.b.getStorylyTracker(), com.appsamurai.storyly.analytics.a.i, this.a.getStorylyGroupItem$storyly_release(), storylyGroupItem$storyly_release == null ? null : storylyGroupItem$storyly_release.w, null, null, null, null, null, null, null, null, 2040);
                this.b.getOnDismissed$storyly_release().invoke();
            }
        }

        public a() {
        }

        @Override // com.appsamurai.storyly.util.ui.l.f
        public final void a(float f, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "");
            View childAt = c.this.getChildAt(0);
            m mVar = childAt instanceof m ? (m) childAt : null;
            if (mVar == null) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - f) <= c.this.getMeasuredWidth() * 0.35f) {
                mVar.i();
                return;
            }
            c.this.getBackgroundLayout().setBackgroundColor(0);
            Integer selectedStorylyGroupIndex = c.this.getSelectedStorylyGroupIndex();
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 0, (selectedStorylyGroupIndex == null || selectedStorylyGroupIndex.intValue() != c.this.getStorylyGroupItems().size() + (-1)) ? c.this.getWidth() : 0.0f, 0, c.this.getHeight() / 2);
            scaleAnimation.setAnimationListener(new C0173a(mVar, c.this));
            scaleAnimation.setDuration(200L);
            Unit unit = Unit.INSTANCE;
            mVar.startAnimation(scaleAnimation);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.c$c, reason: collision with other inner class name */
    public interface InterfaceC0174c {
    }

    public static final class e extends ObservableProperty<List<com.appsamurai.storyly.data.i0>> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, c cVar) {
            super(obj);
            this.a = cVar;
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
                if (i < this.a.f && i0Var.g == StoryGroupType.Ad) {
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
                c cVar = this.a;
                int i3 = cVar.f;
                if (i2 <= i3 - size) {
                    cVar.f = i3 + 1;
                }
            }
            RecyclerView.Adapter adapter = this.a.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.appsamurai.storyly.storylypresenter.StorylyGroupRecyclerView.StorylyGroupAdapter");
            }
            b bVar = (b) adapter;
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new l(list4, list3, bVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(bVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, StorylyConfig storylyConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyConfig;
        this.b = aVar;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new e(new ArrayList(), this);
        this.s = LazyKt.lazy(new d(context, this));
        setId(R.id.st_storyly_group_recycler_view);
        setBackgroundColor(0);
        setHasFixedSize(true);
        setItemViewCacheSize(0);
        setImportantForAccessibility(2);
        setContentDescription("");
        setLayoutManager(getLinearLayoutManager());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        new com.appsamurai.storyly.util.ui.l(this).a(new a());
        setAdapter(new b(this));
        new PagerSnapHelper().IsEnabledMessage(this);
        setLayoutDirection(storylyConfig.getLayoutDirection().getLayoutDirection$storyly_release());
        if (Build.VERSION.SDK_INT >= 35) {
            ViewCompat.ColorUtilsCompanion(this, new OnApplyWindowInsetsListener() { // from class: com.appsamurai.storyly.storylypresenter.c$$ExternalSyntheticLambda0
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return c.a(view, windowInsetsCompat);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StorylyGroupRecyclerView$linearLayoutManager$2$1 getLinearLayoutManager() {
        return (StorylyGroupRecyclerView$linearLayoutManager$2$1) this.s.getValue();
    }

    public final void b() {
        m mVarA = a(getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.getActionManager$storyly_release().e();
        }
    }

    public final Integer c() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(com.appsamurai.storyly.util.m.a(this) ? linearLayoutManager.findFirstVisibleItemPosition() : linearLayoutManager.findLastVisibleItemPosition());
        if (numValueOf.intValue() != -1) {
            return numValueOf;
        }
        return null;
    }

    public final void d() {
        m mVarA = a(getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.g();
        }
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.c$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                c.b(this.f$0);
            }
        });
    }

    public final void f() {
        m mVarA = a(getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.i();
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
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnDismissed$storyly_release() {
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.m0, Boolean> getOnStoryConditionCheck$storyly_release() {
        Function1 function1 = this.n;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<StoryGroup, Story, StoryComponent, Unit> getOnStoryLayerInteraction$storyly_release() {
        Function3 function3 = this.m;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Story, Unit> getOnStorylyActionClicked$storyly_release() {
        Function1 function1 = this.l;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<com.appsamurai.storyly.data.i0, Unit> getOnStorylyGroupShown$storyly_release() {
        Function1 function1 = this.k;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Integer getSelectedStorylyGroupIndex() {
        return Integer.valueOf(this.f);
    }

    public final List<com.appsamurai.storyly.data.i0> getStorylyGroupItems() {
        return (List) this.e.getValue(this, t[0]);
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
            this.r = i;
            return;
        }
        if (i == 0) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this).iterator();
            while (it.hasNext()) {
                com.appsamurai.storyly.util.ui.a.a(it.next());
            }
            if (this.r == 2) {
                Integer numC = c();
                if (numC == null) {
                    return;
                }
                int iIntValue = numC.intValue();
                m mVarA = a(Integer.valueOf(iIntValue));
                Integer selectedStorylyGroupIndex = getSelectedStorylyGroupIndex();
                if (selectedStorylyGroupIndex == null || iIntValue != selectedStorylyGroupIndex.intValue()) {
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
                } else if (mVarA != null) {
                    mVarA.i();
                }
                b();
            } else {
                Integer selectedStorylyGroupIndex3 = getSelectedStorylyGroupIndex();
                if (selectedStorylyGroupIndex3 == null) {
                    return;
                }
                int iIntValue3 = selectedStorylyGroupIndex3.intValue();
                if (iIntValue3 > 0 && iIntValue3 < getStorylyGroupItems().size() - 1) {
                    f();
                }
                b();
            }
        } else if (i == 1) {
            d();
            a();
        }
        this.r = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
        Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this).iterator();
        while (it.hasNext()) {
            com.appsamurai.storyly.util.ui.a.a(it.next(), (r0.getLeft() - i) / (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) * 1.0f));
        }
    }

    public final void setStorylyGroupItems(List<com.appsamurai.storyly.data.i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.e.setValue(this, t[0], list);
    }

    public static final WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insetsIsEnabledMessageCompanion = windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.Messages_gKt() | WindowInsetsCompat.Type.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(insetsIsEnabledMessageCompanion, "");
        view.setPadding(insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion, insetsIsEnabledMessageCompanion.IsEnabledMessage, insetsIsEnabledMessageCompanion.FlutterError, insetsIsEnabledMessageCompanion.ColorUtils);
        return WindowInsetsCompat.ColorUtils;
    }

    public final void setCart(STRCart sTRCart) {
        this.g = sTRCart;
        m mVarA = a(getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.setCart$storyly_release(this.g);
        }
    }

    public final void setSelectedStorylyGroupIndex(Integer num) {
        if (num == null || com.appsamurai.storyly.util.f.a(getStorylyGroupItems(), num) == null) {
            return;
        }
        this.f = num.intValue();
        setLayoutManager(getLinearLayoutManager());
        scrollToPosition(num.intValue());
    }

    public static final void b(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "");
        cVar.setLayoutManager(null);
        cVar.setStorylyGroupItems(new ArrayList());
    }

    public final void a() {
        m mVarA = a(getSelectedStorylyGroupIndex());
        if (mVarA != null) {
            mVarA.getActionManager$storyly_release().e();
        }
    }

    public final m a(Integer num) {
        if (num == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue());
        if (viewFindViewByPosition instanceof m) {
            return (m) viewFindViewByPosition;
        }
        return null;
    }

    public final class b extends RecyclerView.Adapter<a> implements InterfaceC0174c {
        public final /* synthetic */ c a;

        public final class a extends RecyclerView.ViewHolder {
            public final m a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, m mVar) {
                super(mVar);
                Intrinsics.checkNotNullParameter(bVar, "");
                Intrinsics.checkNotNullParameter(mVar, "");
                this.a = mVar;
            }
        }

        public b(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
            this.a = cVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onViewDetachedFromWindow(a aVar) {
            List<com.appsamurai.storyly.data.m0> list;
            List<com.appsamurai.storyly.data.m0> list2;
            List<com.appsamurai.storyly.data.m0> list3;
            Intrinsics.checkNotNullParameter(aVar, "");
            super.onViewDetachedFromWindow(aVar);
            m mVar = aVar.a;
            Iterator<Map.Entry<Integer, com.appsamurai.storyly.data.m0>> it = mVar.g.entrySet().iterator();
            while (true) {
                int size = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Integer, com.appsamurai.storyly.data.m0> next = it.next();
                com.appsamurai.storyly.data.m0 value = next.getValue();
                int iIntValue = next.getKey().intValue();
                com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = mVar.getStorylyGroupItem$storyly_release();
                if (storylyGroupItem$storyly_release != null && (list3 = storylyGroupItem$storyly_release.f) != null) {
                    size = list3.size();
                }
                if (iIntValue > size) {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release2 = mVar.getStorylyGroupItem$storyly_release();
                    if (storylyGroupItem$storyly_release2 != null && (list2 = storylyGroupItem$storyly_release2.f) != null) {
                        list2.add(value);
                    }
                } else {
                    com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release3 = mVar.getStorylyGroupItem$storyly_release();
                    if (storylyGroupItem$storyly_release3 != null && (list = storylyGroupItem$storyly_release3.f) != null) {
                        list.add(iIntValue, value);
                    }
                }
                it.remove();
            }
            aVar.a.k();
            if (this.a.getScrollState() == 1) {
                return;
            }
            this.a.q = false;
            Handler handler = new Handler(Looper.getMainLooper());
            final c cVar = this.a;
            handler.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.c$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    c.b.a(cVar);
                }
            }, 200L);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.getStorylyGroupItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a aVar = (a) viewHolder;
            Intrinsics.checkNotNullParameter(aVar, "");
            aVar.a.setStorylyGroupItems$storyly_release(this.a.getStorylyGroupItems());
            aVar.a.setTempStorylyGroupItem$storyly_release((com.appsamurai.storyly.data.i0) com.appsamurai.storyly.util.f.a(this.a.getStorylyGroupItems(), Integer.valueOf(i)));
            aVar.a.setCart$storyly_release(this.a.getCart());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            com.appsamurai.storyly.analytics.f storylyTracker = this.a.getStorylyTracker();
            c cVar = this.a;
            m mVar = new m(context, storylyTracker, cVar.a, cVar.b);
            mVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mVar.setOnClosed$storyly_release(new com.appsamurai.storyly.storylypresenter.d(this.a));
            mVar.setOnCompleted$storyly_release(new com.appsamurai.storyly.storylypresenter.e(this.a));
            mVar.setOnPrevious$storyly_release(new f(this.a));
            mVar.setOnSwipeHorizontal$storyly_release(new g(this.a));
            mVar.setOnTouchUp$storyly_release(new h(this.a));
            mVar.setOnDismissed$storyly_release(new i(this.a));
            mVar.setOnSwipeDown$storyly_release(new j(this.a));
            mVar.setOnPullDown$storyly_release(new k(this.a));
            mVar.setOnStorylyActionClicked$storyly_release(this.a.getOnStorylyActionClicked$storyly_release());
            mVar.setOnStoryLayerInteraction$storyly_release(this.a.getOnStoryLayerInteraction$storyly_release());
            mVar.setOnStoryConditionCheck$storyly_release(this.a.getOnStoryConditionCheck$storyly_release());
            mVar.setOnProductsRequested$storyly_release(this.a.getOnProductsRequested$storyly_release());
            mVar.setOnWishlistUpdate$storyly_release(this.a.getOnWishlistUpdate$storyly_release());
            return new a(this, mVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            a aVar = (a) viewHolder;
            Intrinsics.checkNotNullParameter(aVar, "");
            super.onViewAttachedToWindow(aVar);
            m mVar = aVar.a;
            mVar.setStorylyGroupItem$storyly_release(mVar.getTempStorylyGroupItem$storyly_release());
            aVar.a.setCart$storyly_release(this.a.getCart());
            com.appsamurai.storyly.data.i0 storylyGroupItem$storyly_release = aVar.a.getStorylyGroupItem$storyly_release();
            if (storylyGroupItem$storyly_release != null) {
                this.a.getOnStorylyGroupShown$storyly_release().invoke(storylyGroupItem$storyly_release);
            }
            aVar.a.b();
        }

        public static final void a(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
            m mVarA = cVar.a(cVar.getSelectedStorylyGroupIndex());
            if (mVarA != null) {
                mVarA.j();
            }
        }
    }

    public final void a(com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.i0 i0Var2) {
        Intrinsics.checkNotNullParameter(i0Var, "");
        Intrinsics.checkNotNullParameter(i0Var2, "");
        final int iIndexOf = getStorylyGroupItems().indexOf(i0Var) + 1;
        getStorylyGroupItems().add(iIndexOf, i0Var2);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.c$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.f$0, iIndexOf);
            }
        });
    }

    public static final void a(c cVar, int i) {
        Intrinsics.checkNotNullParameter(cVar, "");
        RecyclerView.Adapter adapter = cVar.getAdapter();
        if (adapter != null) {
            adapter.notifyItemInserted(i);
        }
    }

    public final void setStorylyTracker(com.appsamurai.storyly.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.d = fVar;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.p = function4;
    }

    public final void setOnStorylyGroupShown$storyly_release(Function1<? super com.appsamurai.storyly.data.i0, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.k = function1;
    }

    public final void setOnStorylyActionClicked$storyly_release(Function1<? super Story, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.l = function1;
    }

    public final void setOnStoryLayerInteraction$storyly_release(Function3<? super StoryGroup, ? super Story, ? super StoryComponent, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.m = function3;
    }

    public final void setOnStoryConditionCheck$storyly_release(Function1<? super com.appsamurai.storyly.data.m0, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.n = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.f67o = function2;
    }

    public final void setOnDismissed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.i = function0;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.j = function0;
    }

    public final void setOnClosed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.h = function0;
    }

    public final void setBackgroundLayout(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "");
        this.c = frameLayout;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.p;
    }

    public static final class d extends Lambda implements Function0<StorylyGroupRecyclerView$linearLayoutManager$2$1> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.appsamurai.storyly.storylypresenter.StorylyGroupRecyclerView$linearLayoutManager$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final StorylyGroupRecyclerView$linearLayoutManager$2$1 invoke() {
            final c cVar = this.b;
            final Context context = this.a;
            return new LinearLayoutManager(context) { // from class: com.appsamurai.storyly.storylypresenter.StorylyGroupRecyclerView$linearLayoutManager$2$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return cVar.q;
                }
            };
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.f67o;
    }

    public final STRCart getCart() {
        return this.g;
    }
}
