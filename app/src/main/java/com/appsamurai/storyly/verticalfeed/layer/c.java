package com.appsamurai.storyly.verticalfeed.layer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedPresenterView;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.layer.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends RecyclerView {
    public static final /* synthetic */ KProperty<Object>[] E = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "stories", "getStories()Ljava/util/List;", 0))};
    public Function1<? super MotionEvent, Unit> A;
    public boolean B;
    public int C;
    public final Lazy D;
    public final StorylyVerticalFeedConfig a;
    public final com.appsamurai.storyly.localization.a b;
    public com.appsamurai.storyly.analytics.f c;
    public com.appsamurai.storyly.data.i0 d;
    public final ReadWriteProperty e;
    public int f;
    public Function0<Unit> g;
    public Function0<Unit> h;
    public Function1<? super Integer, Unit> i;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> j;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> k;
    public Function0<Unit> l;
    public Function0<Unit> m;
    public Function1<? super Integer, Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function0<Unit> f117o;
    public Function0<Unit> p;
    public Function0<Unit> q;
    public Function0<Unit> r;
    public Function0<Unit> s;
    public Function1<? super Long, Unit> t;
    public Function1<? super Boolean, Unit> u;
    public Function0<Unit> v;
    public Function0<Unit> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> f118x;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> y;
    public Function1<? super List<Pair<Integer, Float>>, Unit> z;

    public final class a extends RecyclerView.Adapter<C0214a> implements b {
        public final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.layer.c$a$a, reason: collision with other inner class name */
        public final class C0214a extends RecyclerView.ViewHolder {
            public final h a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0214a(a aVar, h hVar) {
                super(hVar);
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(hVar, "");
                this.a = hVar;
            }
        }

        public a(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "");
            this.a = cVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.getStories().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C0214a c0214a = (C0214a) viewHolder;
            Intrinsics.checkNotNullParameter(c0214a, "");
            c0214a.a.setStorylyGroupItem$storyly_release(this.a.getStorylyGroupItem$storyly_release());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            c cVar = this.a;
            h hVar = new h(context, cVar.a, cVar.getStorylyTracker(), this.a.b);
            hVar.setOnProductsRequested$storyly_release(new com.appsamurai.storyly.verticalfeed.layer.d(this.a));
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            hVar.setLayoutParams(layoutParams);
            return new C0214a(this, hVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            C0214a c0214a = (C0214a) viewHolder;
            Intrinsics.checkNotNullParameter(c0214a, "");
            super.onViewAttachedToWindow(c0214a);
            com.appsamurai.storyly.data.m0 m0Var = (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(this.a.getStories(), Integer.valueOf(c0214a.getBindingAdapterPosition()));
            if (m0Var != null) {
                Integer storylyCurrentIndex$storyly_release = this.a.getStorylyCurrentIndex$storyly_release();
                int bindingAdapterPosition = c0214a.getBindingAdapterPosition();
                if (storylyCurrentIndex$storyly_release != null && storylyCurrentIndex$storyly_release.intValue() == bindingAdapterPosition) {
                    this.a.setCallbacks(c0214a.a);
                }
                c0214a.a.a(m0Var);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            C0214a c0214a = (C0214a) viewHolder;
            Intrinsics.checkNotNullParameter(c0214a, "");
            super.onViewDetachedFromWindow(c0214a);
            c0214a.a.b();
            c cVar = this.a;
            h hVar = c0214a.a;
            KProperty<Object>[] kPropertyArr = c.E;
            cVar.a(hVar);
        }
    }

    public interface b {
    }

    public static final class d extends ObservableProperty<List<com.appsamurai.storyly.data.m0>> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, c cVar) {
            super(obj);
            this.a = cVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<com.appsamurai.storyly.data.m0> list, List<com.appsamurai.storyly.data.m0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<com.appsamurai.storyly.data.m0> list3 = list2;
            List<com.appsamurai.storyly.data.m0> list4 = list;
            RecyclerView.Adapter adapter = this.a.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.appsamurai.storyly.verticalfeed.layer.ReelsLayerContainerRecyclerView.StorylyGroupAdapter");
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
    public c(Context context, StorylyVerticalFeedConfig storylyVerticalFeedConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyVerticalFeedConfig;
        this.b = aVar;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new d(new ArrayList(), this);
        this.D = LazyKt.lazy(new C0215c(context, this));
        setId(R.id.st_storyly_group_recycler_view);
        setBackgroundColor(0);
        setHasFixedSize(true);
        setItemViewCacheSize(0);
        setImportantForAccessibility(2);
        setContentDescription("");
        setLayoutManager(getLinearLayoutManager());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        this.B = false;
        setAdapter(new a(this));
        new PagerSnapHelper().IsEnabledMessage(this);
        setLayoutDirection(storylyVerticalFeedConfig.getLayoutDirection().getLayoutDirection$storyly_release());
    }

    private final ReelsLayerContainerRecyclerView$linearLayoutManager$2$1 getLinearLayoutManager() {
        return (ReelsLayerContainerRecyclerView$linearLayoutManager$2$1) this.D.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCallbacks(h hVar) {
        if (hVar != null) {
            hVar.setOnUserActionClicked$storyly_release(getOnUserActionClicked$storyly_release());
            hVar.setOnUserReaction$storyly_release(getOnUserReaction$storyly_release());
            hVar.setOnUserInteractionStarted$storyly_release(getOnUserInteractionStarted$storyly_release());
            hVar.setOnUserInteractionEnded$storyly_release(getOnUserInteractionEnded$storyly_release());
            hVar.setOnMetadataPartsReady$storyly_release(getOnMetadataPartsReady$storyly_release());
            hVar.setOnAllLayersAdded$storyly_release(getOnAllLayersAdded$storyly_release());
            hVar.setOnAllLayersLoaded$storyly_release(getOnAllLayersLoaded$storyly_release());
            hVar.setOnLayerLoadFail$storyly_release(getOnLayerLoadFail$storyly_release());
            hVar.setOnBufferStart$storyly_release(getOnBufferStart$storyly_release());
            hVar.setOnBufferEnd$storyly_release(getOnBufferEnd$storyly_release());
            hVar.setOnNextClick$storyly_release(getOnNextClick$storyly_release());
            hVar.setOnSessionTimeUpdated$storyly_release(getOnSessionTimeUpdated$storyly_release());
            hVar.setOnCompleted$storyly_release(getOnCompleted$storyly_release());
            hVar.setOnLayerLoadBegin$storyly_release(getOnLayerLoadBegin$storyly_release());
            hVar.setOnWishlistUpdate$storyly_release(getOnWishlistUpdate$storyly_release());
        }
    }

    public final Function1<Integer, Unit> getOnAllLayersAdded$storyly_release() {
        Function1 function1 = this.n;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnAllLayersLoaded$storyly_release() {
        Function0<Unit> function0 = this.f117o;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnBufferEnd$storyly_release() {
        Function0<Unit> function0 = this.r;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnBufferStart$storyly_release() {
        Function0<Unit> function0 = this.q;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Integer, Unit> getOnCurrentIndexChanged$storyly_release() {
        Function1 function1 = this.i;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnDismissed$storyly_release() {
        Function0<Unit> function0 = this.w;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnLayerLoadBegin$storyly_release() {
        Function0<Unit> function0 = this.v;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnLayerLoadFail$storyly_release() {
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<List<Pair<Integer, Float>>, Unit> getOnMetadataPartsReady$storyly_release() {
        Function1 function1 = this.z;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Boolean, Unit> getOnNextClick$storyly_release() {
        Function1 function1 = this.u;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnPause$storyly_release() {
        Function0<Unit> function0 = this.g;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnResume$storyly_release() {
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Long, Unit> getOnSessionTimeUpdated$storyly_release() {
        Function1 function1 = this.t;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked$storyly_release() {
        Function3 function3 = this.k;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.m;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.j;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<MotionEvent, Unit> getOnUserTouchEvent$storyly_release() {
        Function1 function1 = this.A;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final List<com.appsamurai.storyly.data.m0> getStories() {
        return (List) this.e.getValue(this, E[0]);
    }

    public final Integer getStorylyCurrentIndex$storyly_release() {
        return Integer.valueOf(this.f);
    }

    public final com.appsamurai.storyly.analytics.f getStorylyTracker() {
        com.appsamurai.storyly.analytics.f fVar = this.c;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof StorylyVerticalFeedPresenterView) {
                setOnTouchListener(new View.OnTouchListener() { // from class: com.appsamurai.storyly.verticalfeed.layer.c$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return c.a(this.f$0, view, motionEvent);
                    }
                });
                return;
            }
        }
        com.appsamurai.storyly.util.ui.l lVar = new com.appsamurai.storyly.util.ui.l(this);
        lVar.h = new f(this);
        lVar.f = new g(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 2) {
            this.C = i;
            return;
        }
        if (i == 0) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(this).iterator();
            while (it.hasNext()) {
                com.appsamurai.storyly.util.ui.a.a(it.next());
            }
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            Integer num = null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null || linearLayoutManager.findFirstCompletelyVisibleItemPosition() != -1) {
                this.B = false;
            }
            if (this.C == 2) {
                RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager2 != null) {
                    Integer numValueOf = Integer.valueOf(com.appsamurai.storyly.util.m.a(this) ? linearLayoutManager2.findFirstVisibleItemPosition() : linearLayoutManager2.findLastVisibleItemPosition());
                    if (numValueOf.intValue() != -1) {
                        num = numValueOf;
                    }
                }
                if (num == null) {
                    return;
                }
                int iIntValue = num.intValue();
                setStorylyCurrentIndex$storyly_release(Integer.valueOf(iIntValue));
                Integer storylyCurrentIndex$storyly_release = getStorylyCurrentIndex$storyly_release();
                if (storylyCurrentIndex$storyly_release == null || iIntValue != storylyCurrentIndex$storyly_release.intValue()) {
                    setStorylyCurrentIndex$storyly_release(Integer.valueOf(iIntValue));
                } else if (getStories().size() > 1) {
                    getOnResume$storyly_release().invoke();
                }
                Integer storylyCurrentIndex$storyly_release2 = getStorylyCurrentIndex$storyly_release();
                if (storylyCurrentIndex$storyly_release2 != null) {
                    getOnCurrentIndexChanged$storyly_release().invoke(Integer.valueOf(storylyCurrentIndex$storyly_release2.intValue()));
                }
                this.B = false;
            }
        } else if (i == 1 && getStories().size() > 1) {
            getOnPause$storyly_release().invoke();
        }
        this.C = i;
    }

    public final void setLayerVisibility(boolean z) {
        h hVarA = a(getStorylyCurrentIndex$storyly_release());
        if (hVarA != null) {
            hVarA.setLayerVisibility$storyly_release(z);
        }
    }

    public final void setStories(List<com.appsamurai.storyly.data.m0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.e.setValue(this, E[0], list);
    }

    public final void setStorylyCurrentIndex$storyly_release(Integer num) {
        if (num == null) {
            return;
        }
        a(a(Integer.valueOf(this.f)));
        this.f = num.intValue();
        setLayoutManager(getLinearLayoutManager());
        setCallbacks(a(num));
        scrollToPosition(num.intValue());
    }

    public static final boolean a(c cVar, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(cVar, "");
        cVar.setHorizontalScrollActive$storyly_release(true);
        cVar.getOnUserTouchEvent$storyly_release().invoke(motionEvent);
        return false;
    }

    public final void b() {
        this.f = 0;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.layer.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                c.a(this.f$0);
            }
        });
    }

    public final void setupGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        List<com.appsamurai.storyly.data.m0> list;
        this.d = i0Var;
        List<com.appsamurai.storyly.data.m0> mutableList = (i0Var == null || (list = i0Var.f) == null) ? null : CollectionsKt.toMutableList((Collection) list);
        if (mutableList == null) {
            mutableList = new ArrayList<>();
        }
        setStories(mutableList);
    }

    public final void a(h hVar) {
        if (hVar != null) {
            hVar.setOnUserActionClicked$storyly_release(null);
            hVar.setOnUserReaction$storyly_release(null);
            hVar.setOnUserInteractionStarted$storyly_release(null);
            hVar.setOnUserInteractionEnded$storyly_release(null);
            hVar.setOnMetadataPartsReady$storyly_release(null);
            hVar.setOnAllLayersAdded$storyly_release(null);
            hVar.setOnAllLayersLoaded$storyly_release(null);
            hVar.setOnLayerLoadFail$storyly_release(null);
            hVar.setOnBufferStart$storyly_release(null);
            hVar.setOnBufferEnd$storyly_release(null);
            hVar.setOnNextClick$storyly_release(null);
            hVar.setOnSessionTimeUpdated$storyly_release(null);
            hVar.setOnCompleted$storyly_release(null);
            hVar.setOnLayerLoadBegin$storyly_release(null);
            hVar.setOnWishlistUpdate$storyly_release(null);
        }
    }

    public final void a() {
        h hVarA = a(getStorylyCurrentIndex$storyly_release());
        if (hVarA != null) {
            hVarA.v = false;
            h.b bVar = hVarA.z;
            if (bVar != null) {
                bVar.b(x1.a);
            }
        }
    }

    public final void a(long j) {
        h.b bVar;
        h hVarA = a(getStorylyCurrentIndex$storyly_release());
        if (hVarA == null || (bVar = hVarA.z) == null) {
            return;
        }
        bVar.b(new z1(j));
    }

    public static final void a(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "");
        cVar.getLinearLayoutManager().removeAllViews();
        cVar.setStories(new ArrayList());
    }

    public final h a(Integer num) {
        if (num == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue());
        if (viewFindViewByPosition instanceof h) {
            return (h) viewFindViewByPosition;
        }
        return null;
    }

    public final void setStorylyTracker(com.appsamurai.storyly.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        this.c = fVar;
    }

    public final void setStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.d = i0Var;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.y = function4;
    }

    public final void setOnUserTouchEvent$storyly_release(Function1<? super MotionEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.A = function1;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.j = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.l = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.m = function0;
    }

    public final void setOnUserActionClicked$storyly_release(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.k = function3;
    }

    public final void setOnSessionTimeUpdated$storyly_release(Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.t = function1;
    }

    public final void setOnResume$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.h = function0;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.f118x = function2;
    }

    public final void setOnPause$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.g = function0;
    }

    public final void setOnNextClick$storyly_release(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.u = function1;
    }

    public final void setOnMetadataPartsReady$storyly_release(Function1<? super List<Pair<Integer, Float>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.z = function1;
    }

    public final void setOnLayerLoadFail$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.p = function0;
    }

    public final void setOnLayerLoadBegin$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.v = function0;
    }

    public final void setOnDismissed$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.w = function0;
    }

    public final void setOnCurrentIndexChanged$storyly_release(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.i = function1;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.s = function0;
    }

    public final void setOnBufferStart$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.q = function0;
    }

    public final void setOnBufferEnd$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.r = function0;
    }

    public final void setOnAllLayersLoaded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.f117o = function0;
    }

    public final void setOnAllLayersAdded$storyly_release(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.n = function1;
    }

    public final void setHorizontalScrollActive$storyly_release(boolean z) {
        this.B = z;
    }

    public final com.appsamurai.storyly.data.i0 getStorylyGroupItem$storyly_release() {
        return this.d;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.layer.c$c, reason: collision with other inner class name */
    public static final class C0215c extends Lambda implements Function0<ReelsLayerContainerRecyclerView$linearLayoutManager$2$1> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ c b;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.appsamurai.storyly.verticalfeed.layer.ReelsLayerContainerRecyclerView$linearLayoutManager$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final ReelsLayerContainerRecyclerView$linearLayoutManager$2$1 invoke() {
            final c cVar = this.b;
            final Context context = this.a;
            return new LinearLayoutManager(context) { // from class: com.appsamurai.storyly.verticalfeed.layer.ReelsLayerContainerRecyclerView$linearLayoutManager$2$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager
                public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                    Intrinsics.checkNotNullParameter(state, "");
                    Intrinsics.checkNotNullParameter(iArr, "");
                    iArr[0] = com.appsamurai.storyly.util.o.b().width();
                    iArr[1] = com.appsamurai.storyly.util.o.b().width();
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return cVar.B;
                }
            };
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0215c(Context context, c cVar) {
            super(0);
            this.a = context;
            this.b = cVar;
        }
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.y;
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.f118x;
    }
}
