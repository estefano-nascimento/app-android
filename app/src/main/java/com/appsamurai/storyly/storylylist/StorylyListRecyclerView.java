package com.appsamurai.storyly.storylylist;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.storylylist.StorylyListRecyclerView;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class StorylyListRecyclerView extends RecyclerView {
    public final StorylyConfig a;
    public final j b;
    public final com.appsamurai.storyly.analytics.f c;
    public final com.appsamurai.storyly.localization.a d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public Function2<? super i0, ? super Integer, Unit> i;
    public c j;
    public List<i0> k;
    public boolean l;
    public List<String> m;
    public Function0<Boolean> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function0<Unit> f60o;

    public static final class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "");
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                StorylyListRecyclerView.this.e();
                StorylyListRecyclerView.this.getStoryGroupVideoPlayer().a(StorylyListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), StorylyListRecyclerView.this.getVisibleStorylyGroupItems());
            }
        }
    }

    public final class b extends RecyclerView.ItemDecoration {
        public final /* synthetic */ StorylyListRecyclerView a;

        public b(StorylyListRecyclerView storylyListRecyclerView) {
            Intrinsics.checkNotNullParameter(storylyListRecyclerView, "");
            this.a = storylyListRecyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "");
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(state, "");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            StorylyListRecyclerView storylyListRecyclerView = this.a;
            com.appsamurai.storyly.storylylist.a aVar = storylyListRecyclerView.b.c;
            int i = aVar.b;
            int i2 = aVar.c;
            int i3 = aVar.d;
            int i4 = childAdapterPosition % i;
            if (aVar.a == StoryGroupListOrientation.Horizontal) {
                rect.top = (i4 * i3) / i;
                rect.bottom = i3 - (((i4 + 1) * i3) / i);
                if (childAdapterPosition >= i) {
                    if (com.appsamurai.storyly.util.m.a(storylyListRecyclerView)) {
                        rect.left = i2;
                        return;
                    } else {
                        rect.right = i2;
                        return;
                    }
                }
                return;
            }
            if (com.appsamurai.storyly.util.m.a(storylyListRecyclerView)) {
                rect.left = (i4 * i2) / i;
                rect.right = i2 - (((i4 + 1) * i2) / i);
            } else {
                rect.right = (i4 * i2) / i;
                rect.left = i2 - (((i4 + 1) * i2) / i);
            }
            if (childAdapterPosition >= i) {
                rect.top = i3;
            }
        }
    }

    public interface d {
    }

    public static final class e extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(StorylyListRecyclerView.this.b.b != l.Energized);
        }

        public e() {
            super(0);
        }
    }

    public static final class f extends Lambda implements Function0<Long> {
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return StorylyListRecyclerView.this.b.b == l.Energized ? 7000L : null;
        }

        public f() {
            super(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyListRecyclerView(Context context, StorylyConfig storylyConfig, j jVar, com.appsamurai.storyly.analytics.f fVar, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(jVar, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyConfig;
        this.b = jVar;
        this.c = fVar;
        this.d = aVar;
        this.e = LazyKt.lazy(new e());
        this.f = LazyKt.lazy(new f());
        this.g = LazyKt.lazy(new g());
        this.h = LazyKt.lazy(new h(context, this));
        this.m = new ArrayList();
        StoryGroupListOrientation storyGroupListOrientationE = jVar.a().e();
        StoryGroupListOrientation storyGroupListOrientation = StoryGroupListOrientation.Horizontal;
        setLayoutParams(storyGroupListOrientationE == storyGroupListOrientation ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1));
        jVar.b();
        setId(R.id.st_storyly_list_recycler_view);
        setBackgroundColor(0);
        setHasFixedSize(true);
        c cVar = new c(this);
        cVar.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY);
        Unit unit = Unit.INSTANCE;
        this.j = cVar;
        setItemAnimator(new com.appsamurai.storyly.util.recyclerview.a(new com.appsamurai.storyly.util.recyclerview.g() { // from class: com.appsamurai.storyly.storylylist.StorylyListRecyclerView$$ExternalSyntheticLambda0
            @Override // com.appsamurai.storyly.util.recyclerview.g
            public final void a(Exception exc) {
                StorylyListRecyclerView.a(this.f$0, exc);
            }
        }));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, jVar.a().f()) { // from class: com.appsamurai.storyly.storylylist.StorylyListRecyclerView.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public final boolean getReverseLayout() {
                return true;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView, "");
                super.onItemsMoved(recyclerView, i, i2, i3);
                StorylyListRecyclerView.this.getStoryGroupVideoPlayer().a(StorylyListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), StorylyListRecyclerView.this.getVisibleStorylyGroupItems());
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                if (StorylyListRecyclerView.this.getScrollState() == 0) {
                    StorylyListRecyclerView.this.e();
                    if (StorylyListRecyclerView.this.getStoryGroupVideoPlayer().c == null) {
                        StorylyListRecyclerView.this.getStoryGroupVideoPlayer().a(StorylyListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), StorylyListRecyclerView.this.getVisibleStorylyGroupItems());
                    }
                }
                StorylyListRecyclerView storylyListRecyclerView = StorylyListRecyclerView.this;
                List<i0> list = storylyListRecyclerView.k;
                if (list != null) {
                    storylyListRecyclerView.k = null;
                    storylyListRecyclerView.setStorylyAdapterData$storyly_release(list);
                }
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean supportsPredictiveItemAnimations() {
                return false;
            }
        };
        gridLayoutManager.setOrientation(jVar.a().e() == storyGroupListOrientation ? 0 : 1);
        Unit unit2 = Unit.INSTANCE;
        setLayoutManager(gridLayoutManager);
        addItemDecoration(new b(this));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setAdapter(this.j);
        setLayoutDirection(storylyConfig.getLayoutDirection().getLayoutDirection$storyly_release());
        setClipToPadding(false);
        if (jVar.a().e() != storyGroupListOrientation) {
            setPadding(0, jVar.a().d(), 0, jVar.a().a());
        } else if (com.appsamurai.storyly.util.m.a(this)) {
            setPadding(jVar.a().c(), 0, jVar.a().b(), 0);
        } else {
            setPadding(jVar.a().b(), 0, jVar.a().c(), 0);
        }
        addOnScrollListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getAnimationSkipImage() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Long getMaxPreviewDuration() {
        return (Long) this.f.getValue();
    }

    private final com.appsamurai.storyly.analytics.e getStoryGroupImpressionManager() {
        return (com.appsamurai.storyly.analytics.e) this.g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q getStoryGroupVideoPlayer() {
        return (q) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<i0> getVisibleStorylyGroupItems() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        Integer numValueOf = gridLayoutManager == null ? null : Integer.valueOf(gridLayoutManager.findFirstVisibleItemPosition());
        if (numValueOf == null) {
            return CollectionsKt.emptyList();
        }
        int iIntValue = numValueOf.intValue();
        RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
        GridLayoutManager gridLayoutManager2 = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
        Integer numValueOf2 = gridLayoutManager2 != null ? Integer.valueOf(gridLayoutManager2.findLastVisibleItemPosition()) : null;
        if (numValueOf2 == null) {
            return CollectionsKt.emptyList();
        }
        int iIntValue2 = numValueOf2.intValue();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getStorylyGroupItems$storyly_release());
        if (RangesKt.until(0, arrayList.size()).contains(iIntValue2) && RangesKt.until(0, arrayList.size()).contains(iIntValue)) {
            List listSlice = CollectionsKt.slice((List) arrayList, new IntRange(iIntValue, iIntValue2));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listSlice) {
                if (obj instanceof i0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
        return CollectionsKt.emptyList();
    }

    public final void e() {
        getStoryGroupImpressionManager().a(getVisibleStorylyGroupItems());
        Function0<Unit> function0 = this.f60o;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final i0 getFirstFocusableGroupItem$storyly_release() {
        Object next;
        List<i0> visibleStorylyGroupItems = getVisibleStorylyGroupItems();
        if (!getAnimationSkipImage()) {
            return (i0) CollectionsKt.firstOrNull((List) visibleStorylyGroupItems);
        }
        Iterator<T> it = visibleStorylyGroupItems.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((i0) next).d != null) {
                break;
            }
        }
        return (i0) next;
    }

    public final List<i0> getStorylyGroupItems$storyly_release() {
        return this.j.a();
    }

    public final void setStorylyAdapterData$storyly_release(List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        if (isComputingLayout()) {
            this.k = list;
            return;
        }
        this.k = null;
        c cVar = this.j;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (i0 i0Var : list) {
            arrayList.add(i0Var == null ? null : i0Var.a());
        }
        Intrinsics.checkNotNullParameter(arrayList, "");
        cVar.a.setValue(cVar, c.c[0], arrayList);
    }

    public static final void a(StorylyListRecyclerView storylyListRecyclerView, Exception exc) {
        Intrinsics.checkNotNullParameter(storylyListRecyclerView, "");
        Intrinsics.checkNotNullParameter(exc, "");
        com.appsamurai.storyly.analytics.f fVar = storylyListRecyclerView.c;
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.P;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, Intrinsics.stringPlus("SafeDefaultItemAnimator, ", exc.getLocalizedMessage()));
        Unit unit = Unit.INSTANCE;
        com.appsamurai.storyly.analytics.f.a(fVar, aVar, null, null, null, null, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null, 2008);
    }

    public final void b() {
        for (View view : ViewGroupKt.IsEnabledMessageCompanion(this)) {
            b0 b0Var = view instanceof b0 ? (b0) view : null;
            StoryGroupView storyGroupView$storyly_release = b0Var == null ? null : b0Var.getStoryGroupView$storyly_release();
            o oVar = storyGroupView$storyly_release instanceof o ? (o) storyGroupView$storyly_release : null;
            if (oVar != null) {
                oVar.b();
            }
        }
    }

    public final void c() {
        getStoryGroupVideoPlayer().b();
    }

    public final void d() {
        getStoryGroupVideoPlayer().e();
    }

    public final class c extends RecyclerView.Adapter<a> implements d {
        public static final /* synthetic */ KProperty<Object>[] c = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0))};
        public final ReadWriteProperty a;
        public final /* synthetic */ StorylyListRecyclerView b;

        public final class a extends RecyclerView.ViewHolder {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, b0 b0Var) {
                super(b0Var);
                Intrinsics.checkNotNullParameter(cVar, "");
                Intrinsics.checkNotNullParameter(b0Var, "");
            }
        }

        public static final class b extends ObservableProperty<List<? extends i0>> {
            public final /* synthetic */ c a;
            public final /* synthetic */ StorylyListRecyclerView b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Object obj, c cVar, StorylyListRecyclerView storylyListRecyclerView) {
                super(obj);
                this.a = cVar;
                this.b = storylyListRecyclerView;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, List<? extends i0> list, List<? extends i0> list2) {
                Intrinsics.checkNotNullParameter(kProperty, "");
                List<? extends i0> list3 = list2;
                List<? extends i0> list4 = list;
                if (c.a(this.a, list4, list3)) {
                    StorylyListRecyclerView storylyListRecyclerView = this.b;
                    List<i0> list5 = storylyListRecyclerView.k;
                    if (list5 != null) {
                        storylyListRecyclerView.k = null;
                        storylyListRecyclerView.setStorylyAdapterData$storyly_release(list5);
                        return;
                    }
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
                Parcelable parcelableOnSaveInstanceState = layoutManager != null ? layoutManager.onSaveInstanceState() : null;
                c cVar = this.a;
                c cVar2 = this.b.j;
                Intrinsics.checkNotNullParameter(cVar, "");
                Intrinsics.checkNotNullParameter(cVar2, "");
                Intrinsics.checkNotNullParameter(list4, "");
                Intrinsics.checkNotNullParameter(list3, "");
                DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new w(list4, list3, cVar));
                Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
                diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(cVar2));
                RecyclerView.LayoutManager layoutManager2 = this.b.getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.onRestoreInstanceState(parcelableOnSaveInstanceState);
                }
            }
        }

        public c(StorylyListRecyclerView storylyListRecyclerView) {
            Intrinsics.checkNotNullParameter(storylyListRecyclerView, "");
            this.b = storylyListRecyclerView;
            Delegates delegates = Delegates.INSTANCE;
            this.a = new b(CollectionsKt.emptyList(), this, storylyListRecyclerView);
        }

        public final boolean a(i0 i0Var, i0 i0Var2) {
            Intrinsics.checkNotNullParameter(this, "");
            if (Intrinsics.areEqual(i0Var == null ? null : i0Var.a, i0Var2 == null ? null : i0Var2.a)) {
                if (Intrinsics.areEqual(i0Var == null ? null : Boolean.valueOf(i0Var.u), i0Var2 == null ? null : Boolean.valueOf(i0Var2.u))) {
                    if (Intrinsics.areEqual(i0Var == null ? null : i0Var.b, i0Var2 == null ? null : i0Var2.b)) {
                        if (Intrinsics.areEqual(i0Var == null ? null : i0Var.c, i0Var2 == null ? null : i0Var2.c)) {
                            if (Intrinsics.areEqual(i0Var == null ? null : i0Var.d, i0Var2 == null ? null : i0Var2.d)) {
                                if (Intrinsics.areEqual(i0Var == null ? null : i0Var.e, i0Var2 == null ? null : i0Var2.e)) {
                                    if (Intrinsics.areEqual(i0Var == null ? null : Boolean.valueOf(i0Var.h), i0Var2 != null ? Boolean.valueOf(i0Var2.h) : null)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return a().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a aVar = (a) viewHolder;
            Intrinsics.checkNotNullParameter(aVar, "");
            View view = aVar.itemView;
            b0 b0Var = view instanceof b0 ? (b0) view : null;
            if (b0Var != null) {
                i0 i0Var = a().get(i);
                StoryGroupView storyGroupView$storyly_release = b0Var.getStoryGroupView$storyly_release();
                o oVar = storyGroupView$storyly_release instanceof o ? (o) storyGroupView$storyly_release : null;
                if (oVar != null) {
                    oVar.setStorylyGroupItem(i0Var);
                }
                b0Var.setStorylyGroupItem(i0Var);
                StorylyListRecyclerView storylyListRecyclerView = this.b;
                View view2 = aVar.itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "");
                Intrinsics.checkNotNullParameter(view2, "");
                if (view2 instanceof b0) {
                    StoryGroupView storyGroupView$storyly_release2 = ((b0) view2).getStoryGroupView$storyly_release();
                    o oVar2 = storyGroupView$storyly_release2 instanceof o ? (o) storyGroupView$storyly_release2 : null;
                    boolean z = storylyListRecyclerView.b.d.f61o == StoryGroupAnimation.Disabled;
                    boolean zContains = storylyListRecyclerView.m.contains(i0Var == null ? null : i0Var.a);
                    if (z) {
                        return;
                    }
                    if (storylyListRecyclerView.l || zContains) {
                        if (oVar2 != null) {
                            oVar2.b();
                        }
                    } else {
                        if (oVar2 != null) {
                            oVar2.f();
                        }
                        storylyListRecyclerView.m.add(i0Var != null ? i0Var.a : null);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return a(viewGroup);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            a aVar = (a) viewHolder;
            Intrinsics.checkNotNullParameter(aVar, "");
            super.onViewDetachedFromWindow(aVar);
            View view = aVar.itemView;
            b0 b0Var = view instanceof b0 ? (b0) view : null;
            if (b0Var != null) {
                StoryGroupView storyGroupView$storyly_release = b0Var.getStoryGroupView$storyly_release();
                o oVar = storyGroupView$storyly_release instanceof o ? (o) storyGroupView$storyly_release : null;
                if (oVar != null) {
                    oVar.d();
                }
                i0 storylyGroupItem = b0Var.getStorylyGroupItem();
                if (storylyGroupItem != null) {
                    this.b.getStoryGroupVideoPlayer().a(storylyGroupItem);
                }
            }
        }

        public static final boolean a(c cVar, List list, List list2) {
            if (list.size() != list2.size()) {
                return false;
            }
            int size = list.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (!cVar.a((i0) list.get(i), (i0) list2.get(i))) {
                        return false;
                    }
                    if (i2 > size) {
                        break;
                    }
                    i = i2;
                }
            }
            return true;
        }

        public final List<i0> a() {
            return (List) this.a.getValue(this, c[0]);
        }

        public final a a(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            StorylyListRecyclerView storylyListRecyclerView = this.b;
            final b0 b0Var = new b0(context, null, 0, storylyListRecyclerView.a, storylyListRecyclerView.b);
            final StorylyListRecyclerView storylyListRecyclerView2 = this.b;
            b0Var.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylylist.StorylyListRecyclerView$c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StorylyListRecyclerView.c.m625x37f4627b(b0Var, this, storylyListRecyclerView2, view);
                }
            });
            com.appsamurai.storyly.util.ui.n.a(b0Var, new com.appsamurai.storyly.util.ui.g(new v(this)));
            return new a(this, b0Var);
        }

        public static final void a(b0 b0Var, c cVar, StorylyListRecyclerView storylyListRecyclerView, View view) {
            Intrinsics.checkNotNullParameter(b0Var, "");
            Intrinsics.checkNotNullParameter(cVar, "");
            Intrinsics.checkNotNullParameter(storylyListRecyclerView, "");
            i0 storylyGroupItem = b0Var.getStorylyGroupItem();
            if (storylyGroupItem != null) {
                Iterator<i0> it = cVar.a().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    i0 next = it.next();
                    if (Intrinsics.areEqual(next == null ? null : next.a, storylyGroupItem.a)) {
                        break;
                    } else {
                        i++;
                    }
                }
                int i2 = i;
                m0 m0Var = storylyGroupItem.f.get(storylyGroupItem.b());
                com.appsamurai.storyly.analytics.f fVar = storylyListRecyclerView.c;
                com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.b;
                cVar.a();
                StorylyConfig storylyConfig = storylyListRecyclerView.a;
                Intrinsics.checkNotNullParameter(storylyGroupItem, "");
                Intrinsics.checkNotNullParameter(storylyConfig, "");
                com.appsamurai.storyly.analytics.f.a(fVar, aVar, storylyGroupItem, m0Var, null, null, new JsonObject(new JsonObjectBuilder().IsEnabledMessageCompanion), null, null, null, null, null, 2008);
                Function2<i0, Integer, Unit> onStorylyGroupSelected$storyly_release = storylyListRecyclerView.getOnStorylyGroupSelected$storyly_release();
                if (onStorylyGroupSelected$storyly_release != null) {
                    onStorylyGroupSelected$storyly_release.invoke(storylyGroupItem, Integer.valueOf(i2));
                }
                if (storylyListRecyclerView.l) {
                    return;
                }
                storylyListRecyclerView.l = true;
                storylyListRecyclerView.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$-Landroid-view-ViewGroup--Lcom-appsamurai-storyly-storylylist-StorylyListRecyclerView$c$a-, reason: not valid java name */
        public static /* synthetic */ void m625x37f4627b(b0 b0Var, c cVar, StorylyListRecyclerView storylyListRecyclerView, View view) {
            Callback.onClick_enter(view);
            try {
                a(b0Var, cVar, storylyListRecyclerView, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static final o a(StorylyListRecyclerView storylyListRecyclerView, i0 i0Var) {
        Iterator<i0> it = storylyListRecyclerView.getStorylyGroupItems$storyly_release().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            i0 next = it.next();
            if (Intrinsics.areEqual(next == null ? null : next.a, i0Var == null ? null : i0Var.a)) {
                break;
            }
            i++;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = storylyListRecyclerView.findViewHolderForAdapterPosition(i);
        View view = viewHolderFindViewHolderForAdapterPosition == null ? null : viewHolderFindViewHolderForAdapterPosition.itemView;
        b0 b0Var = view instanceof b0 ? (b0) view : null;
        StoryGroupView storyGroupView$storyly_release = b0Var == null ? null : b0Var.getStoryGroupView$storyly_release();
        if (storyGroupView$storyly_release instanceof o) {
            return (o) storyGroupView$storyly_release;
        }
        return null;
    }

    public final void a() {
        getStoryGroupVideoPlayer().a();
    }

    public final void setOnStorylyViewVisibilityCheck$storyly_release(Function0<Boolean> function0) {
        this.n = function0;
    }

    public final void setOnStorylyGroupSelected$storyly_release(Function2<? super i0, ? super Integer, Unit> function2) {
        this.i = function2;
    }

    public final void setOnBarViewed$storyly_release(Function0<Unit> function0) {
        this.f60o = function0;
    }

    public final Function0<Boolean> getOnStorylyViewVisibilityCheck$storyly_release() {
        return this.n;
    }

    public static final class g extends Lambda implements Function0<com.appsamurai.storyly.analytics.e> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.e invoke() {
            com.appsamurai.storyly.analytics.e eVar = new com.appsamurai.storyly.analytics.e(StorylyListRecyclerView.this.c);
            eVar.c = new x(StorylyListRecyclerView.this);
            return eVar;
        }

        public g() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<q> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ StorylyListRecyclerView b;

        @Override // kotlin.jvm.functions.Function0
        public final q invoke() {
            q qVar = new q(this.a);
            StorylyListRecyclerView storylyListRecyclerView = this.b;
            qVar.i = storylyListRecyclerView.getAnimationSkipImage();
            qVar.j = storylyListRecyclerView.getMaxPreviewDuration();
            qVar.d = new y(storylyListRecyclerView, qVar);
            qVar.e = new z(storylyListRecyclerView);
            qVar.f = new a0(storylyListRecyclerView);
            qVar.f();
            return qVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, StorylyListRecyclerView storylyListRecyclerView) {
            super(0);
            this.a = context;
            this.b = storylyListRecyclerView;
        }
    }

    public final Function2<i0, Integer, Unit> getOnStorylyGroupSelected$storyly_release() {
        return this.i;
    }

    public final Function0<Unit> getOnBarViewed$storyly_release() {
        return this.f60o;
    }
}
