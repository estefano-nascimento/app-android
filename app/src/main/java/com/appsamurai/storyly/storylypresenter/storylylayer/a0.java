package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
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

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends RecyclerView {
    public static final /* synthetic */ KProperty<Object>[] y = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a0.class, "stories", "getStories()Ljava/util/List;", 0))};
    public final StorylyConfig a;
    public final com.appsamurai.storyly.analytics.f b;
    public final com.appsamurai.storyly.localization.a c;
    public com.appsamurai.storyly.data.i0 d;
    public final ReadWriteProperty e;
    public int f;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> g;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> h;
    public Function0<Unit> i;
    public Function0<Unit> j;
    public Function1<? super Integer, Unit> k;
    public Function0<Unit> l;
    public Function0<Unit> m;
    public Function0<Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function0<Unit> f79o;
    public Function0<Unit> p;
    public Function1<? super Long, Unit> q;
    public Function1<? super Boolean, Unit> r;
    public Function0<Unit> s;
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> t;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> u;
    public Function1<? super MotionEvent, Unit> v;
    public Function1<? super List<Pair<Integer, Float>>, Unit> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Lazy f80x;

    public final class a extends RecyclerView.Adapter<C0197a> implements b {
        public final /* synthetic */ a0 a;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.storylylayer.a0$a$a, reason: collision with other inner class name */
        public final class C0197a extends RecyclerView.ViewHolder {
            public final d0 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0197a(a aVar, d0 d0Var) {
                super(d0Var);
                Intrinsics.checkNotNullParameter(aVar, "");
                Intrinsics.checkNotNullParameter(d0Var, "");
                this.a = d0Var;
            }
        }

        public a(a0 a0Var) {
            Intrinsics.checkNotNullParameter(a0Var, "");
            this.a = a0Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.a.getStories().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            C0197a c0197a = (C0197a) viewHolder;
            Intrinsics.checkNotNullParameter(c0197a, "");
            c0197a.a.setStorylyGroupItem$storyly_release(this.a.d);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            Intrinsics.checkNotNullParameter(viewGroup, "");
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            a0 a0Var = this.a;
            d0 d0Var = new d0(context, a0Var.a, a0Var.b, a0Var.c);
            d0Var.setOnProductsRequested$storyly_release(new b0(this.a));
            Class cls = Integer.TYPE;
            ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) ViewGroup.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -1);
            Intrinsics.checkNotNullExpressionValue(layoutParams, "");
            Unit unit = Unit.INSTANCE;
            d0Var.setLayoutParams(layoutParams);
            return new C0197a(this, d0Var);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            C0197a c0197a = (C0197a) viewHolder;
            Intrinsics.checkNotNullParameter(c0197a, "");
            super.onViewAttachedToWindow(c0197a);
            com.appsamurai.storyly.data.m0 m0Var = (com.appsamurai.storyly.data.m0) com.appsamurai.storyly.util.f.a(this.a.getStories(), Integer.valueOf(c0197a.getBindingAdapterPosition()));
            if (m0Var != null) {
                Integer storylyCurrentIndex$storyly_release = this.a.getStorylyCurrentIndex$storyly_release();
                int bindingAdapterPosition = c0197a.getBindingAdapterPosition();
                if (storylyCurrentIndex$storyly_release != null && storylyCurrentIndex$storyly_release.intValue() == bindingAdapterPosition) {
                    this.a.setCallbacks(c0197a.a);
                }
                c0197a.a.a(m0Var);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            C0197a c0197a = (C0197a) viewHolder;
            Intrinsics.checkNotNullParameter(c0197a, "");
            super.onViewDetachedFromWindow(c0197a);
            c0197a.a.b();
            a0 a0Var = this.a;
            d0 d0Var = c0197a.a;
            KProperty<Object>[] kPropertyArr = a0.y;
            a0Var.a(d0Var);
        }
    }

    public interface b {
    }

    public static final class d extends ObservableProperty<List<com.appsamurai.storyly.data.m0>> {
        public final /* synthetic */ a0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a0 a0Var) {
            super(obj);
            this.a = a0Var;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, List<com.appsamurai.storyly.data.m0> list, List<com.appsamurai.storyly.data.m0> list2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            List<com.appsamurai.storyly.data.m0> list3 = list2;
            List<com.appsamurai.storyly.data.m0> list4 = list;
            RecyclerView.Adapter adapter = this.a.getAdapter();
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.appsamurai.storyly.storylypresenter.storylylayer.StorylyLayerContainerRecyclerView.StorylyLayerContainerAdapter");
            }
            a aVar = (a) adapter;
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            Intrinsics.checkNotNullParameter(list4, "");
            Intrinsics.checkNotNullParameter(list3, "");
            DiffUtil.DiffResult diffResultColorUtilsCompanion = DiffUtil.ColorUtilsCompanion(new c0(list4, list3, aVar));
            Intrinsics.checkNotNullExpressionValue(diffResultColorUtilsCompanion, "");
            diffResultColorUtilsCompanion.IsEnabledMessage(new AdapterListUpdateCallback(aVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, StorylyConfig storylyConfig, com.appsamurai.storyly.analytics.f fVar, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(storylyConfig, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = storylyConfig;
        this.b = fVar;
        this.c = aVar;
        Delegates delegates = Delegates.INSTANCE;
        this.e = new d(new ArrayList(), this);
        this.f80x = LazyKt.lazy(new c(context));
        setId(R.id.st_storyly_layer_container_recycler_view);
        setBackgroundColor(0);
        b();
        setHasFixedSize(true);
        setItemViewCacheSize(0);
        setImportantForAccessibility(2);
        setContentDescription("");
        setLayoutManager(getLinearLayoutManager());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setAdapter(new a(this));
        setLayoutDirection(storylyConfig.getLayoutDirection().getLayoutDirection$storyly_release());
    }

    private final StorylyLayerContainerRecyclerView$linearLayoutManager$2$1 getLinearLayoutManager() {
        return (StorylyLayerContainerRecyclerView$linearLayoutManager$2$1) this.f80x.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCallbacks(d0 d0Var) {
        if (d0Var != null) {
            d0Var.setOnUserActionClicked$storyly_release(getOnUserActionClicked$storyly_release());
            d0Var.setOnUserReaction$storyly_release(getOnUserReaction$storyly_release());
            d0Var.setOnUserInteractionStarted$storyly_release(getOnUserInteractionStarted$storyly_release());
            d0Var.setOnUserInteractionEnded$storyly_release(getOnUserInteractionEnded$storyly_release());
            d0Var.setOnMetadataPartsReady$storyly_release(getOnMetadataPartsReady$storyly_release());
            d0Var.setOnAllLayersAdded$storyly_release(getOnAllLayersAdded$storyly_release());
            d0Var.setOnAllLayersLoaded$storyly_release(getOnAllLayersLoaded$storyly_release());
            d0Var.setOnLayerLoadFail$storyly_release(getOnLayerLoadFail$storyly_release());
            d0Var.setOnBufferStart$storyly_release(getOnBufferStart$storyly_release());
            d0Var.setOnBufferEnd$storyly_release(getOnBufferEnd$storyly_release());
            d0Var.setOnNextClick$storyly_release(getOnNextClick$storyly_release());
            d0Var.setOnSessionTimeUpdated$storyly_release(getOnSessionTimeUpdated$storyly_release());
            d0Var.setOnCompleted$storyly_release(getOnCompleted$storyly_release());
            d0Var.setOnLayerLoadBegin$storyly_release(getOnLayerLoadBegin$storyly_release());
            d0Var.setOnWishlistUpdate$storyly_release(getOnWishlistUpdate$storyly_release());
        }
    }

    public final void b() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.a0$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return a0.a(this.f$0, view, motionEvent);
            }
        });
    }

    public final com.appsamurai.storyly.data.q0 getCurrentSwipeActionLayerItem() {
        d0 d0VarA = a(getStorylyCurrentIndex$storyly_release());
        if (d0VarA == null) {
            return null;
        }
        return d0VarA.getCurrentSwipeActionLayerItem$storyly_release();
    }

    public final Function1<Integer, Unit> getOnAllLayersAdded$storyly_release() {
        Function1 function1 = this.k;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnAllLayersLoaded$storyly_release() {
        Function0<Unit> function0 = this.l;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnBufferEnd$storyly_release() {
        Function0<Unit> function0 = this.f79o;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnBufferStart$storyly_release() {
        Function0<Unit> function0 = this.n;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        Function0<Unit> function0 = this.p;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnLayerLoadBegin$storyly_release() {
        Function0<Unit> function0 = this.s;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnLayerLoadFail$storyly_release() {
        Function0<Unit> function0 = this.m;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<List<Pair<Integer, Float>>, Unit> getOnMetadataPartsReady$storyly_release() {
        Function1 function1 = this.w;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Boolean, Unit> getOnNextClick$storyly_release() {
        Function1 function1 = this.r;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Long, Unit> getOnSessionTimeUpdated$storyly_release() {
        Function1 function1 = this.q;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked$storyly_release() {
        Function3 function3 = this.h;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        Function0<Unit> function0 = this.i;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.g;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<MotionEvent, Unit> getOnUserTouchEvent$storyly_release() {
        Function1 function1 = this.v;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final List<com.appsamurai.storyly.data.m0> getStories() {
        return (List) this.e.getValue(this, y[0]);
    }

    public final Integer getStorylyCurrentIndex$storyly_release() {
        return Integer.valueOf(this.f);
    }

    public final Bitmap getTransparentLayersBitmap() {
        d0 d0VarA = a(getStorylyCurrentIndex$storyly_release());
        if (d0VarA == null) {
            return null;
        }
        return d0VarA.getTransparentLayersBitmap();
    }

    public final File getVideoFile() {
        d0 d0VarA = a(getStorylyCurrentIndex$storyly_release());
        if (d0VarA == null) {
            return null;
        }
        return d0VarA.getVideoFile();
    }

    public final void setStories(List<com.appsamurai.storyly.data.m0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.e.setValue(this, y[0], list);
    }

    public final void setStorylyCurrentIndex$storyly_release(Integer num) {
        if (num == null) {
            return;
        }
        a(a(Integer.valueOf(this.f)));
        this.f = num.intValue();
        setLayoutManager(getLinearLayoutManager());
        scrollToPosition(num.intValue());
        setCallbacks(a(num));
    }

    public static final boolean a(a0 a0Var, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(a0Var, "");
        a0Var.onTouchEvent(motionEvent);
        a0Var.getOnUserTouchEvent$storyly_release().invoke(motionEvent);
        return false;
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

    public final void a(d0 d0Var) {
        if (d0Var != null) {
            d0Var.setOnUserActionClicked$storyly_release(null);
            d0Var.setOnUserReaction$storyly_release(null);
            d0Var.setOnUserInteractionStarted$storyly_release(null);
            d0Var.setOnUserInteractionEnded$storyly_release(null);
            d0Var.setOnMetadataPartsReady$storyly_release(null);
            d0Var.setOnAllLayersAdded$storyly_release(null);
            d0Var.setOnAllLayersLoaded$storyly_release(null);
            d0Var.setOnLayerLoadFail$storyly_release(null);
            d0Var.setOnBufferStart$storyly_release(null);
            d0Var.setOnBufferEnd$storyly_release(null);
            d0Var.setOnNextClick$storyly_release(null);
            d0Var.setOnSessionTimeUpdated$storyly_release(null);
            d0Var.setOnCompleted$storyly_release(null);
            d0Var.setOnLayerLoadBegin$storyly_release(null);
            d0Var.setOnWishlistUpdate$storyly_release(null);
        }
    }

    public final void a() {
        this.f = 0;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.a0$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                a0.a(this.f$0);
            }
        });
    }

    public static final void a(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "");
        a0Var.getLinearLayoutManager().removeAllViews();
        a0Var.setStories(new ArrayList());
    }

    public final d0 a(Integer num) {
        if (num == null) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return null;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(num.intValue());
        if (viewFindViewByPosition instanceof d0) {
            return (d0) viewFindViewByPosition;
        }
        return null;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.u = function4;
    }

    public final void setOnUserTouchEvent$storyly_release(Function1<? super MotionEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.v = function1;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.g = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.i = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.j = function0;
    }

    public final void setOnUserActionClicked$storyly_release(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.h = function3;
    }

    public final void setOnSessionTimeUpdated$storyly_release(Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.q = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.t = function2;
    }

    public final void setOnNextClick$storyly_release(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.r = function1;
    }

    public final void setOnMetadataPartsReady$storyly_release(Function1<? super List<Pair<Integer, Float>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.w = function1;
    }

    public final void setOnLayerLoadFail$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.m = function0;
    }

    public final void setOnLayerLoadBegin$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.s = function0;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.p = function0;
    }

    public final void setOnBufferStart$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.n = function0;
    }

    public final void setOnBufferEnd$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.f79o = function0;
    }

    public final void setOnAllLayersLoaded$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.l = function0;
    }

    public final void setOnAllLayersAdded$storyly_release(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.k = function1;
    }

    public static final class c extends Lambda implements Function0<StorylyLayerContainerRecyclerView$linearLayoutManager$2$1> {
        public final /* synthetic */ Context a;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.appsamurai.storyly.storylypresenter.storylylayer.StorylyLayerContainerRecyclerView$linearLayoutManager$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public final StorylyLayerContainerRecyclerView$linearLayoutManager$2$1 invoke() {
            final Context context = this.a;
            return new LinearLayoutManager(context) { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.StorylyLayerContainerRecyclerView$linearLayoutManager$2$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager
                public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                    Intrinsics.checkNotNullParameter(state, "");
                    Intrinsics.checkNotNullParameter(iArr, "");
                    iArr[0] = com.appsamurai.storyly.util.o.b().width();
                    iArr[1] = com.appsamurai.storyly.util.o.b().width();
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            };
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.u;
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.t;
    }
}
