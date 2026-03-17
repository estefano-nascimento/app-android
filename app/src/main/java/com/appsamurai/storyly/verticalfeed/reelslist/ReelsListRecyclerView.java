package com.appsamurai.storyly.verticalfeed.reelslist;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.config.styling.group.StoryGroupView;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView;
import com.dynatrace.android.callback.Callback;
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

/* JADX INFO: loaded from: classes9.dex */
public final class ReelsListRecyclerView extends RecyclerView {
    public final StorylyVerticalFeedConfig a;
    public final g b;
    public final com.appsamurai.storyly.analytics.f c;
    public final com.appsamurai.storyly.localization.a d;
    public final Lazy e;
    public final Lazy f;
    public Function2<? super i0, ? super Integer, Unit> g;
    public b h;
    public List<i0> i;
    public Function0<Boolean> j;
    public Function0<Unit> k;

    public static final class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "");
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                ReelsListRecyclerView.this.d();
                ReelsListRecyclerView.this.getStoryGroupVideoPlayer().a(ReelsListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), ReelsListRecyclerView.this.getVisibleStorylyGroupItems());
            }
        }
    }

    public final class b extends RecyclerView.Adapter<a> implements d {
        public static final /* synthetic */ KProperty<Object>[] c = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(b.class, "storylyGroupItems", "getStorylyGroupItems()Ljava/util/List;", 0))};
        public final ReadWriteProperty a;
        public final /* synthetic */ ReelsListRecyclerView b;

        public final class a extends RecyclerView.ViewHolder {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, n nVar) {
                super(nVar);
                Intrinsics.checkNotNullParameter(bVar, "");
                Intrinsics.checkNotNullParameter(nVar, "");
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView$b$b, reason: collision with other inner class name */
        public static final class C0217b extends ObservableProperty<List<? extends i0>> {
            public final /* synthetic */ b a;
            public final /* synthetic */ ReelsListRecyclerView b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0217b(Object obj, b bVar, ReelsListRecyclerView reelsListRecyclerView) {
                super(obj);
                this.a = bVar;
                this.b = reelsListRecyclerView;
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> kProperty, List<? extends i0> list, List<? extends i0> list2) {
                Intrinsics.checkNotNullParameter(kProperty, "");
                List<? extends i0> list3 = list2;
                List<? extends i0> list4 = list;
                if (b.a(this.a, list4, list3)) {
                    ReelsListRecyclerView reelsListRecyclerView = this.b;
                    List<i0> list5 = reelsListRecyclerView.i;
                    if (list5 != null) {
                        reelsListRecyclerView.i = null;
                        reelsListRecyclerView.setStorylyAdapterData$storyly_release(list5);
                        return;
                    }
                    return;
                }
                RecyclerView.LayoutManager layoutManager = this.b.getLayoutManager();
                Parcelable parcelableOnSaveInstanceState = layoutManager != null ? layoutManager.onSaveInstanceState() : null;
                b bVar = this.a;
                b bVar2 = this.b.h;
                Intrinsics.checkNotNullParameter(bVar, "");
                Intrinsics.checkNotNullParameter(bVar2, "");
                Intrinsics.checkNotNullParameter(list4, "");
                Intrinsics.checkNotNullParameter(list3, "");
                DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new i(list4, list3, bVar));
                Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
                diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(bVar2));
                RecyclerView.LayoutManager layoutManager2 = this.b.getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.onRestoreInstanceState(parcelableOnSaveInstanceState);
                }
            }
        }

        public b(ReelsListRecyclerView reelsListRecyclerView) {
            Intrinsics.checkNotNullParameter(reelsListRecyclerView, "");
            this.b = reelsListRecyclerView;
            Delegates delegates = Delegates.INSTANCE;
            ArrayList arrayList = new ArrayList(4);
            for (int i = 0; i < 4; i++) {
                arrayList.add(null);
            }
            this.a = new C0217b(arrayList, this, this.b);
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
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            a aVar = (a) viewHolder;
            Intrinsics.checkNotNullParameter(aVar, "");
            View view = aVar.itemView;
            n nVar = view instanceof n ? (n) view : null;
            if (nVar != null) {
                i0 i0Var = a().get(i);
                StoryGroupView storyGroupView$storyly_release = nVar.getStoryGroupView$storyly_release();
                com.appsamurai.storyly.verticalfeed.reelslist.a aVar2 = storyGroupView$storyly_release instanceof com.appsamurai.storyly.verticalfeed.reelslist.a ? (com.appsamurai.storyly.verticalfeed.reelslist.a) storyGroupView$storyly_release : null;
                if (aVar2 != null) {
                    aVar2.setStorylyGroupItem(i0Var);
                }
                nVar.setStorylyGroupItem(i0Var);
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
            n nVar = view instanceof n ? (n) view : null;
            if (nVar != null) {
                StoryGroupView storyGroupView$storyly_release = nVar.getStoryGroupView$storyly_release();
                com.appsamurai.storyly.verticalfeed.reelslist.a aVar2 = storyGroupView$storyly_release instanceof com.appsamurai.storyly.verticalfeed.reelslist.a ? (com.appsamurai.storyly.verticalfeed.reelslist.a) storyGroupView$storyly_release : null;
                if (aVar2 != null) {
                    aVar2.h();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            Integer maxItemCount = this.b.a.getMaxItemCount();
            return maxItemCount == null ? a().size() : maxItemCount.intValue();
        }

        public static final boolean a(b bVar, List list, List list2) {
            if (list.size() != list2.size()) {
                return false;
            }
            int size = list.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (!bVar.a((i0) list.get(i), (i0) list2.get(i))) {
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
            ReelsListRecyclerView reelsListRecyclerView = this.b;
            g gVar = reelsListRecyclerView.b;
            StorylyVerticalFeedConfig storylyVerticalFeedConfig = reelsListRecyclerView.a;
            Intrinsics.checkNotNullExpressionValue(context, "");
            final n nVar = new n(context, null, 0, storylyVerticalFeedConfig, gVar);
            final ReelsListRecyclerView reelsListRecyclerView2 = this.b;
            nVar.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView$b$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReelsListRecyclerView.b.m719xcefe0de5(nVar, this, reelsListRecyclerView2, view);
                }
            });
            com.appsamurai.storyly.util.ui.n.a(nVar, new com.appsamurai.storyly.util.ui.g(new h(this)));
            return new a(this, nVar);
        }

        public static final void a(n nVar, b bVar, ReelsListRecyclerView reelsListRecyclerView, View view) {
            Intrinsics.checkNotNullParameter(nVar, "");
            Intrinsics.checkNotNullParameter(bVar, "");
            Intrinsics.checkNotNullParameter(reelsListRecyclerView, "");
            i0 storylyGroupItem = nVar.getStorylyGroupItem();
            if (storylyGroupItem != null) {
                Iterator<i0> it = bVar.a().iterator();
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
                com.appsamurai.storyly.analytics.f.a(reelsListRecyclerView.c, com.appsamurai.storyly.analytics.a.b, storylyGroupItem, storylyGroupItem.f.get(storylyGroupItem.b()), null, null, null, null, null, null, null, null, 2040);
                Function2<i0, Integer, Unit> onStorylyGroupSelected$storyly_release = reelsListRecyclerView.getOnStorylyGroupSelected$storyly_release();
                if (onStorylyGroupSelected$storyly_release != null) {
                    onStorylyGroupSelected$storyly_release.invoke(storylyGroupItem, Integer.valueOf(i2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$-Landroid-view-ViewGroup--Lcom-appsamurai-storyly-verticalfeed-reelslist-ReelsListRecyclerView$b$a-, reason: not valid java name */
        public static /* synthetic */ void m719xcefe0de5(n nVar, b bVar, ReelsListRecyclerView reelsListRecyclerView, View view) {
            Callback.onClick_enter(view);
            try {
                a(nVar, bVar, reelsListRecyclerView, view);
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final class c extends RecyclerView.ItemDecoration {
        public final /* synthetic */ ReelsListRecyclerView a;

        public c(ReelsListRecyclerView reelsListRecyclerView) {
            Intrinsics.checkNotNullParameter(reelsListRecyclerView, "");
            this.a = reelsListRecyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(rect, "");
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(recyclerView, "");
            Intrinsics.checkNotNullParameter(state, "");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int section$storyly_release = this.a.a.getBar().getSection$storyly_release();
            int horizontalPaddingBetweenItems$storyly_release = this.a.a.getBar().getHorizontalPaddingBetweenItems$storyly_release();
            int verticalPaddingBetweenItems$storyly_release = this.a.a.getBar().getVerticalPaddingBetweenItems$storyly_release();
            int section$storyly_release2 = childAdapterPosition % this.a.a.getBar().getSection$storyly_release();
            ReelsListRecyclerView reelsListRecyclerView = this.a;
            if (reelsListRecyclerView.b.b.a == StoryGroupListOrientation.Horizontal) {
                rect.top = (section$storyly_release2 * verticalPaddingBetweenItems$storyly_release) / section$storyly_release;
                rect.bottom = verticalPaddingBetweenItems$storyly_release - (((section$storyly_release2 + 1) * verticalPaddingBetweenItems$storyly_release) / section$storyly_release);
                if (childAdapterPosition >= section$storyly_release) {
                    if (com.appsamurai.storyly.util.m.a(reelsListRecyclerView)) {
                        rect.left = horizontalPaddingBetweenItems$storyly_release;
                        return;
                    } else {
                        rect.right = horizontalPaddingBetweenItems$storyly_release;
                        return;
                    }
                }
                return;
            }
            if (com.appsamurai.storyly.util.m.a(reelsListRecyclerView)) {
                rect.left = (section$storyly_release2 * horizontalPaddingBetweenItems$storyly_release) / section$storyly_release;
                rect.right = horizontalPaddingBetweenItems$storyly_release - (((section$storyly_release2 + 1) * horizontalPaddingBetweenItems$storyly_release) / section$storyly_release);
            } else {
                rect.right = (section$storyly_release2 * horizontalPaddingBetweenItems$storyly_release) / section$storyly_release;
                rect.left = horizontalPaddingBetweenItems$storyly_release - (((section$storyly_release2 + 1) * horizontalPaddingBetweenItems$storyly_release) / section$storyly_release);
            }
            if (childAdapterPosition >= section$storyly_release) {
                rect.top = verticalPaddingBetweenItems$storyly_release;
            }
        }
    }

    public interface d {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelsListRecyclerView(Context context, StorylyVerticalFeedConfig storylyVerticalFeedConfig, g gVar, com.appsamurai.storyly.analytics.f fVar, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedConfig, "");
        Intrinsics.checkNotNullParameter(gVar, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyVerticalFeedConfig;
        this.b = gVar;
        this.c = fVar;
        this.d = aVar;
        this.e = LazyKt.lazy(new e());
        this.f = LazyKt.lazy(new f(context, this));
        StoryGroupListOrientation storyGroupListOrientationE = gVar.a().e();
        StoryGroupListOrientation storyGroupListOrientation = StoryGroupListOrientation.Horizontal;
        setLayoutParams(storyGroupListOrientationE == storyGroupListOrientation ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1));
        setId(R.id.st_storyly_list_recycler_view);
        setBackgroundColor(0);
        setHasFixedSize(true);
        b bVar = new b(this);
        bVar.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY);
        Unit unit = Unit.INSTANCE;
        this.h = bVar;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, gVar.a().f()) { // from class: com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public final boolean getReverseLayout() {
                return true;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView, "");
                super.onItemsMoved(recyclerView, i, i2, i3);
                ReelsListRecyclerView.this.getStoryGroupVideoPlayer().a(ReelsListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), ReelsListRecyclerView.this.getVisibleStorylyGroupItems());
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                super.onLayoutCompleted(state);
                if (ReelsListRecyclerView.this.getScrollState() == 0) {
                    ReelsListRecyclerView.this.d();
                    if (ReelsListRecyclerView.this.getStoryGroupVideoPlayer().c == null) {
                        ReelsListRecyclerView.this.getStoryGroupVideoPlayer().a(ReelsListRecyclerView.this.getFirstFocusableGroupItem$storyly_release(), ReelsListRecyclerView.this.getVisibleStorylyGroupItems());
                    }
                }
                ReelsListRecyclerView reelsListRecyclerView = ReelsListRecyclerView.this;
                List<i0> list = reelsListRecyclerView.i;
                if (list != null) {
                    reelsListRecyclerView.i = null;
                    reelsListRecyclerView.setStorylyAdapterData$storyly_release(list);
                }
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean supportsPredictiveItemAnimations() {
                return false;
            }
        };
        gridLayoutManager.setOrientation(gVar.a().e() == storyGroupListOrientation ? 0 : 1);
        Unit unit2 = Unit.INSTANCE;
        setLayoutManager(gridLayoutManager);
        addItemDecoration(new c(this));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setAdapter(this.h);
        setLayoutDirection(storylyVerticalFeedConfig.getLayoutDirection().getLayoutDirection$storyly_release());
        setClipToPadding(false);
        if (gVar.a().e() != storyGroupListOrientation) {
            setPadding(0, gVar.a().d(), 0, gVar.a().a());
        } else if (com.appsamurai.storyly.util.m.a(this)) {
            setPadding(gVar.a().c(), 0, gVar.a().b(), 0);
        } else {
            setPadding(gVar.a().b(), 0, gVar.a().c(), 0);
        }
        addOnScrollListener(new a());
    }

    private final com.appsamurai.storyly.analytics.e getStoryGroupImpressionManager() {
        return (com.appsamurai.storyly.analytics.e) this.e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylylist.q getStoryGroupVideoPlayer() {
        return (com.appsamurai.storyly.storylylist.q) this.f.getValue();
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

    public final void c() {
        getStoryGroupVideoPlayer().e();
    }

    public final void d() {
        getStoryGroupImpressionManager().a(getVisibleStorylyGroupItems());
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final i0 getFirstFocusableGroupItem$storyly_release() {
        Object next;
        Iterator<T> it = getVisibleStorylyGroupItems().iterator();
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
        return this.h.a();
    }

    public final void setStorylyAdapterData$storyly_release(List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        if (isComputingLayout()) {
            this.i = list;
            return;
        }
        this.i = null;
        b bVar = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (i0 i0Var : list) {
            arrayList.add(i0Var == null ? null : i0Var.a());
        }
        Intrinsics.checkNotNullParameter(arrayList, "");
        bVar.a.setValue(bVar, b.c[0], arrayList);
    }

    public static final com.appsamurai.storyly.verticalfeed.reelslist.a a(ReelsListRecyclerView reelsListRecyclerView, i0 i0Var) {
        Iterator<i0> it = reelsListRecyclerView.getStorylyGroupItems$storyly_release().iterator();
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
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = reelsListRecyclerView.findViewHolderForAdapterPosition(i);
        View view = viewHolderFindViewHolderForAdapterPosition == null ? null : viewHolderFindViewHolderForAdapterPosition.itemView;
        n nVar = view instanceof n ? (n) view : null;
        StoryGroupView storyGroupView$storyly_release = nVar == null ? null : nVar.getStoryGroupView$storyly_release();
        if (storyGroupView$storyly_release instanceof com.appsamurai.storyly.verticalfeed.reelslist.a) {
            return (com.appsamurai.storyly.verticalfeed.reelslist.a) storyGroupView$storyly_release;
        }
        return null;
    }

    public final void b() {
        getStoryGroupVideoPlayer().b();
    }

    public final void a() {
        getStoryGroupVideoPlayer().a();
    }

    public final void setOnVisibilityCheck$storyly_release(Function0<Boolean> function0) {
        this.j = function0;
    }

    public final void setOnStorylyGroupSelected$storyly_release(Function2<? super i0, ? super Integer, Unit> function2) {
        this.g = function2;
    }

    public final void setOnBarViewed$storyly_release(Function0<Unit> function0) {
        this.k = function0;
    }

    public final Function0<Boolean> getOnVisibilityCheck$storyly_release() {
        return this.j;
    }

    public static final class e extends Lambda implements Function0<com.appsamurai.storyly.analytics.e> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.analytics.e invoke() {
            com.appsamurai.storyly.analytics.e eVar = new com.appsamurai.storyly.analytics.e(ReelsListRecyclerView.this.c);
            eVar.c = new j(ReelsListRecyclerView.this);
            return eVar;
        }

        public e() {
            super(0);
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.storylylist.q> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ ReelsListRecyclerView b;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylylist.q invoke() {
            com.appsamurai.storyly.storylylist.q qVar = new com.appsamurai.storyly.storylylist.q(this.a);
            ReelsListRecyclerView reelsListRecyclerView = this.b;
            qVar.f();
            qVar.j = null;
            qVar.i = true;
            qVar.d = new k(reelsListRecyclerView, qVar);
            qVar.e = new l(reelsListRecyclerView);
            qVar.f = new m(reelsListRecyclerView);
            return qVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, ReelsListRecyclerView reelsListRecyclerView) {
            super(0);
            this.a = context;
            this.b = reelsListRecyclerView;
        }
    }

    public final Function2<i0, Integer, Unit> getOnStorylyGroupSelected$storyly_release() {
        return this.g;
    }

    public final Function0<Unit> getOnBarViewed$storyly_release() {
        return this.k;
    }
}
