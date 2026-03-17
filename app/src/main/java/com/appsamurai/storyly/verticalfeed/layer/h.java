package com.appsamurai.storyly.verticalfeed.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewGroupKt;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.appsamurai.storyly.storylypresenter.storylylayer.b3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends FrameLayout {
    public static final /* synthetic */ int F = 0;
    public Integer A;
    public boolean B;
    public Integer C;
    public com.appsamurai.storyly.data.m0 D;
    public final Lazy E;
    public final Context a;
    public final STRConfig b;
    public final com.appsamurai.storyly.localization.a c;
    public com.appsamurai.storyly.data.i0 d;
    public a e;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> f;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> g;
    public Function0<Unit> h;
    public Function0<Unit> i;
    public Function1<? super Integer, Unit> j;
    public Function0<Unit> k;
    public Function0<Unit> l;
    public Function0<Unit> m;
    public Function0<Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function0<Unit> f119o;
    public Function1<? super Long, Unit> p;
    public Function1<? super Boolean, Unit> q;
    public Function0<Unit> r;
    public Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> s;
    public Function1<? super List<Pair<Integer, Float>>, Unit> t;
    public Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> u;
    public boolean v;
    public AtomicInteger w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public AtomicInteger f120x;
    public boolean y;
    public b z;

    public enum a {
        Initiated,
        Buffering,
        Loaded,
        LoadFailed
    }

    public final class b {
        public List<b3> a;
        public Map<String, b3> b;

        public b(h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "");
            this.a = new ArrayList();
            this.b = new LinkedHashMap();
        }

        public final void a(Function1<? super List<b3>, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "");
            synchronized (this.a) {
                function1.invoke(this.a);
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void b(Function1<? super Map<String, b3>, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "");
            synchronized (this.b) {
                function1.invoke(this.b);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, STRConfig sTRConfig, com.appsamurai.storyly.analytics.f fVar, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = context;
        this.b = sTRConfig;
        this.c = aVar;
        this.e = a.Initiated;
        this.v = true;
        this.w = new AtomicInteger(0);
        this.f120x = new AtomicInteger(0);
        this.y = true;
        this.C = Integer.valueOf(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        this.E = LazyKt.lazy(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.appsamurai.storyly.storylypresenter.storylylayer.e getLayerMetadataManager() {
        return (com.appsamurai.storyly.storylypresenter.storylylayer.e) this.E.getValue();
    }

    public final void b() {
        this.e = a.Initiated;
        this.C = Integer.valueOf(AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        this.y = true;
        this.B = false;
        this.A = null;
        b bVar = this.z;
        if (bVar != null) {
            bVar.a(C0216h.a);
        }
        this.z = null;
        com.appsamurai.storyly.storylypresenter.storylylayer.e layerMetadataManager = getLayerMetadataManager();
        layerMetadataManager.a = null;
        layerMetadataManager.b.clear();
        removeAllViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    public final void setLayerVisibility$storyly_release(boolean z) {
        b bVar = this.z;
        if (bVar != null) {
            bVar.b(new i(z));
        }
    }

    public static /* synthetic */ void a(h hVar, b3 b3Var, Integer num, Boolean bool, int i2) {
        if ((i2 & 4) != 0) {
            bool = null;
        }
        hVar.a(b3Var, null, bool);
    }

    public final void a(b3 b3Var, Integer num, Boolean bool) {
        Unit unit;
        if (this.y && num != null) {
            int iIntValue = num.intValue();
            Integer num2 = this.A;
            if (num2 == null) {
                unit = null;
            } else {
                this.A = Integer.valueOf(Math.max(iIntValue, num2.intValue()));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.A = Integer.valueOf(iIntValue);
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.f120x.decrementAndGet();
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            this.w.decrementAndGet();
        } else if (bool == null) {
            this.f120x.decrementAndGet();
            this.w.decrementAndGet();
        }
        if (!this.y) {
            a(b3Var);
            return;
        }
        synchronized (this) {
            if (this.w.get() == 0 && !this.B) {
                Function0<Unit> function0 = this.k;
                if (function0 != null) {
                    function0.invoke();
                }
                b bVar = this.z;
                if (bVar != null) {
                    bVar.a(new com.appsamurai.storyly.verticalfeed.layer.i(this));
                }
                this.B = true;
            }
            if (this.f120x.get() == 0 && this.B) {
                com.appsamurai.storyly.data.m0 m0Var = this.D;
                if (m0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    m0Var = null;
                }
                if (m0Var.j == StoryType.Image) {
                    this.A = null;
                }
                if (this.e == a.Buffering) {
                    this.e = a.Loaded;
                    Integer num3 = this.A;
                    this.C = num3;
                    Function1<? super Integer, Unit> function1 = this.j;
                    if (function1 != null) {
                        function1.invoke(num3);
                    }
                    this.y = false;
                }
            }
        }
    }

    public final void a(final b3 b3Var) {
        if (b3Var.getParent() != null) {
            return;
        }
        b3Var.setZ(getLayerMetadataManager().a(b3Var.getStorylyLayerItem$storyly_release().i));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.appsamurai.storyly.verticalfeed.layer.h$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                h.a(this.f$0, b3Var);
            }
        });
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var, b3 b3Var) {
        b bVar = this.z;
        if (bVar != null) {
            bVar.b(new c(q0Var, b3Var));
        }
        b bVar2 = this.z;
        if (bVar2 != null) {
            bVar2.a(new d(b3Var));
        }
    }

    public final void a(com.appsamurai.storyly.data.m0 m0Var) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(m0Var, "");
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 0) {
            this.D = m0Var;
            this.z = new b(this);
            this.e = a.Buffering;
            Function0<Unit> function02 = this.r;
            if (function02 != null) {
                function02.invoke();
            }
            Intrinsics.checkExpressionValueIsNotNull(OneShotPreDrawListener.ColorUtils(this, new f(this, this, m0Var)), "");
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3 || (function0 = this.l) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        Function1<? super Integer, Unit> function1 = this.j;
        if (function1 != null) {
            function1.invoke(this.C);
        }
    }

    public final void a() {
        getLayerMetadataManager().a(0L);
        b bVar = this.z;
        if (bVar != null) {
            bVar.b(g.a);
        }
    }

    public final void a(Long l, Long l2) {
        if (l == null || l2 == null) {
            return;
        }
        getLayerMetadataManager().a(l.longValue(), l2.longValue());
    }

    public static final void a(h hVar, b3 b3Var) {
        Intrinsics.checkNotNullParameter(hVar, "");
        Intrinsics.checkNotNullParameter(b3Var, "");
        hVar.addView(b3Var);
        float measuredWidth = hVar.getMeasuredWidth();
        float measuredHeight = hVar.getMeasuredHeight();
        if (hVar.getMeasuredHeight() / hVar.getMeasuredWidth() >= 1.7777778f) {
            measuredHeight = hVar.getMeasuredWidth() * 1.7777778f;
        } else {
            measuredWidth = hVar.getMeasuredHeight() / 1.7777778f;
        }
        b3Var.setSafeFrame$storyly_release(new com.appsamurai.storyly.storylypresenter.storylylayer.f(new Pair(Float.valueOf(measuredWidth), Float.valueOf(measuredHeight)), new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f))));
        if (!hVar.y && hVar.j != null) {
            b3Var.h();
        }
        com.appsamurai.storyly.data.i0 i0Var = hVar.d;
        View view = null;
        if ((i0Var == null ? null : i0Var.g) == StoryGroupType.Ad) {
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(hVar).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                View next = it.next();
                if (next instanceof com.appsamurai.storyly.storylypresenter.storylylayer.i) {
                    view = next;
                    break;
                }
            }
            View view2 = view;
            if (view2 != null) {
                Map<String, ? extends View> mapMapOf = MapsKt.mapOf(TuplesKt.to("cta", view2));
                for (View view3 : ViewGroupKt.IsEnabledMessageCompanion(hVar)) {
                    if (view3 instanceof com.appsamurai.storyly.storylypresenter.storylylayer.h) {
                        ((com.appsamurai.storyly.storylypresenter.storylylayer.h) view3).setLayers(mapMapOf);
                    }
                }
            }
        }
    }

    public final Bitmap a(boolean z) {
        View view;
        if (z) {
            ViewParent parent = getParent();
            view = parent instanceof RelativeLayout ? (RelativeLayout) parent : null;
        } else {
            view = this;
        }
        if (view == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.draw(canvas);
        b bVar = this.z;
        if (bVar != null) {
            bVar.a(new w1(canvas));
        }
        return bitmapCreateBitmap;
    }

    public final void setStorylyGroupItem$storyly_release(com.appsamurai.storyly.data.i0 i0Var) {
        this.d = i0Var;
    }

    public final void setStoryDuration$storyly_release(Integer num) {
        this.C = num;
    }

    public final void setOnWishlistUpdate$storyly_release(Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4) {
        this.u = function4;
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        this.f = function5;
    }

    public final void setOnUserInteractionStarted$storyly_release(Function0<Unit> function0) {
        this.h = function0;
    }

    public final void setOnUserInteractionEnded$storyly_release(Function0<Unit> function0) {
        this.i = function0;
    }

    public final void setOnUserActionClicked$storyly_release(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        this.g = function3;
    }

    public final void setOnSessionTimeUpdated$storyly_release(Function1<? super Long, Unit> function1) {
        this.p = function1;
    }

    public final void setOnProductsRequested$storyly_release(Function2<? super com.appsamurai.storyly.data.i0, ? super com.appsamurai.storyly.data.m0, Unit> function2) {
        this.s = function2;
    }

    public final void setOnNextClick$storyly_release(Function1<? super Boolean, Unit> function1) {
        this.q = function1;
    }

    public final void setOnMetadataPartsReady$storyly_release(Function1<? super List<Pair<Integer, Float>>, Unit> function1) {
        this.t = function1;
    }

    public final void setOnLayerLoadFail$storyly_release(Function0<Unit> function0) {
        this.l = function0;
    }

    public final void setOnLayerLoadBegin$storyly_release(Function0<Unit> function0) {
        this.r = function0;
    }

    public final void setOnCompleted$storyly_release(Function0<Unit> function0) {
        this.f119o = function0;
    }

    public final void setOnBufferStart$storyly_release(Function0<Unit> function0) {
        this.m = function0;
    }

    public final void setOnBufferEnd$storyly_release(Function0<Unit> function0) {
        this.n = function0;
    }

    public final void setOnAllLayersLoaded$storyly_release(Function0<Unit> function0) {
        this.k = function0;
    }

    public final void setOnAllLayersAdded$storyly_release(Function1<? super Integer, Unit> function1) {
        this.j = function1;
    }

    public final void setCurrentState$storyly_release(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.e = aVar;
    }

    public final com.appsamurai.storyly.data.i0 getStorylyGroupItem$storyly_release() {
        return this.d;
    }

    public final Integer getStoryDuration$storyly_release() {
        return this.C;
    }

    public final Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> getOnWishlistUpdate$storyly_release() {
        return this.u;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        return this.f;
    }

    public final Function0<Unit> getOnUserInteractionStarted$storyly_release() {
        return this.h;
    }

    public final Function0<Unit> getOnUserInteractionEnded$storyly_release() {
        return this.i;
    }

    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked$storyly_release() {
        return this.g;
    }

    public final Function1<Long, Unit> getOnSessionTimeUpdated$storyly_release() {
        return this.p;
    }

    public final Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> getOnProductsRequested$storyly_release() {
        return this.s;
    }

    public final Function1<Boolean, Unit> getOnNextClick$storyly_release() {
        return this.q;
    }

    public final Function1<List<Pair<Integer, Float>>, Unit> getOnMetadataPartsReady$storyly_release() {
        return this.t;
    }

    public final Function0<Unit> getOnLayerLoadFail$storyly_release() {
        return this.l;
    }

    public final Function0<Unit> getOnLayerLoadBegin$storyly_release() {
        return this.r;
    }

    public final Function0<Unit> getOnCompleted$storyly_release() {
        return this.f119o;
    }

    public final Function0<Unit> getOnBufferStart$storyly_release() {
        return this.m;
    }

    public final Function0<Unit> getOnBufferEnd$storyly_release() {
        return this.n;
    }

    public static final class g extends Lambda implements Function1<Map<String, b3>, Unit> {
        public static final g a = new g();

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, b3> map) {
            Map<String, b3> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            Iterator<T> it = map2.values().iterator();
            while (it.hasNext()) {
                ((b3) it.next()).d();
            }
            return Unit.INSTANCE;
        }

        public g() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.layer.h$h, reason: collision with other inner class name */
    public static final class C0216h extends Lambda implements Function1<List<b3>, Unit> {
        public static final C0216h a = new C0216h();

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<b3> list) {
            List<b3> list2 = list;
            Intrinsics.checkNotNullParameter(list2, "");
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                ((b3) it.next()).e();
            }
            return Unit.INSTANCE;
        }

        public C0216h() {
            super(1);
        }
    }

    public final Function0<Unit> getOnAllLayersLoaded$storyly_release() {
        return this.k;
    }

    public static final class c extends Lambda implements Function1<Map<String, b3>, Unit> {
        public final /* synthetic */ com.appsamurai.storyly.data.q0 a;
        public final /* synthetic */ b3 b;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, b3> map) {
            Map<String, b3> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            map2.put(this.a.i, this.b);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.appsamurai.storyly.data.q0 q0Var, b3 b3Var) {
            super(1);
            this.a = q0Var;
            this.b = b3Var;
        }
    }

    public static final class d extends Lambda implements Function1<List<b3>, Unit> {
        public final /* synthetic */ b3 a;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<b3> list) {
            List<b3> list2 = list;
            Intrinsics.checkNotNullParameter(list2, "");
            list2.add(this.a);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b3 b3Var) {
            super(1);
            this.a = b3Var;
        }
    }

    public static final class e extends Lambda implements Function0<com.appsamurai.storyly.storylypresenter.storylylayer.e> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.storylypresenter.storylylayer.e invoke() {
            com.appsamurai.storyly.storylypresenter.storylylayer.e eVar = new com.appsamurai.storyly.storylypresenter.storylylayer.e(h.this.a);
            h hVar = h.this;
            j jVar = new j(hVar);
            Intrinsics.checkNotNullParameter(jVar, "");
            eVar.d = jVar;
            k kVar = new k(hVar);
            Intrinsics.checkNotNullParameter(kVar, "");
            eVar.c = kVar;
            return eVar;
        }

        public e() {
            super(0);
        }
    }

    public static final class f implements Runnable {
        public final /* synthetic */ h a;
        public final /* synthetic */ com.appsamurai.storyly.data.m0 b;

        @Override // java.lang.Runnable
        public final void run() {
            Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> onProductsRequested$storyly_release = this.a.getOnProductsRequested$storyly_release();
            if (onProductsRequested$storyly_release != null) {
                onProductsRequested$storyly_release.invoke(this.a.getStorylyGroupItem$storyly_release(), this.b);
            }
            this.a.getLayerMetadataManager().a(this.b);
        }

        public f(View view, h hVar, com.appsamurai.storyly.data.m0 m0Var) {
            this.a = hVar;
            this.b = m0Var;
        }
    }

    public static final class i extends Lambda implements Function1<Map<String, b3>, Unit> {
        public final /* synthetic */ boolean a;

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, b3> map) {
            com.appsamurai.storyly.data.k0 storylyLayer$storyly_release;
            Map<String, b3> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            Collection<b3> collectionValues = map2.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                b3 b3Var = (b3) obj;
                com.appsamurai.storyly.storylypresenter.storylylayer.x xVar = b3Var instanceof com.appsamurai.storyly.storylypresenter.storylylayer.x ? (com.appsamurai.storyly.storylypresenter.storylylayer.x) b3Var : null;
                if (xVar == null || (storylyLayer$storyly_release = xVar.getStorylyLayer$storyly_release()) == null || !storylyLayer$storyly_release.i) {
                    if (!(b3Var instanceof com.appsamurai.storyly.storylypresenter.storylylayer.s)) {
                        arrayList.add(obj);
                    }
                }
            }
            boolean z = this.a;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((b3) it.next()).setVisibility(z ? 0 : 8);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z) {
            super(1);
            this.a = z;
        }
    }

    public final Function1<Integer, Unit> getOnAllLayersAdded$storyly_release() {
        return this.j;
    }

    public final a getCurrentState$storyly_release() {
        return this.e;
    }
}
