package com.appsamurai.storyly.data.managers.ad;

import com.appsamurai.storyly.ShareType;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.ad.StorylyAdView;
import com.appsamurai.storyly.ad.StorylyAdViewListener;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.o0;
import com.appsamurai.storyly.util.f;
import com.dynatrace.android.agent.AdkSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final Function1<StorylyAdViewListener, Unit> a;
    public final Function2<i0, i0, Unit> b;
    public List<i0> c;
    public int d;
    public int e;
    public com.appsamurai.storyly.data.a f;
    public List<String> g;
    public List<StorylyAdView> h;

    public static final class a implements StorylyAdViewListener {
        public final /* synthetic */ i0 b;
        public final /* synthetic */ int c;

        public a(i0 i0Var, int i) {
            this.b = i0Var;
            this.c = i;
        }

        @Override // com.appsamurai.storyly.ad.StorylyAdViewListener
        public final void onLoad(StorylyAdView storylyAdView) {
            o0 o0Var;
            Object next;
            Intrinsics.checkNotNullParameter(storylyAdView, "");
            c.this.h.add(storylyAdView);
            c cVar = c.this;
            i0 i0Var = this.b;
            int i = this.c;
            synchronized (cVar) {
                int i2 = cVar.e;
                if (i <= i2) {
                    cVar.a(cVar.d, i2);
                }
                if (!cVar.g.contains(i0Var.a)) {
                    Iterator<T> it = cVar.c.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (Intrinsics.areEqual(((i0) next).a, CollectionsKt.firstOrNull((List) cVar.g))) {
                                break;
                            }
                        }
                    }
                    i0Var = (i0) next;
                }
                if (i0Var != null) {
                    cVar.g.remove(i0Var.a);
                }
            }
            if (i0Var == null) {
                return;
            }
            com.appsamurai.storyly.data.a aVar = c.this.f;
            Lazy lazy = b.a;
            Intrinsics.checkNotNullParameter(storylyAdView, "");
            String title = storylyAdView.getTitle();
            String string = storylyAdView.getIcon().toString();
            m0[] m0VarArr = new m0[1];
            Intrinsics.checkNotNullParameter(storylyAdView, "");
            m0 m0Var = new m0(AdkSettings.PLATFORM_TYPE_MOBILE, storylyAdView.getTitle(), null, null, null, null, null, ShareType.Disabled, 7000L, StoryType.Image, null, null, null, new JsonObject(MapsKt.emptyMap()));
            try {
                o0Var = new o0(b.a(storylyAdView, aVar, storylyAdView.getCustomData()));
            } catch (Exception unused) {
                o0Var = new o0(new ArrayList());
            }
            m0Var.y = o0Var;
            m0VarArr[0] = m0Var;
            c.this.b.invoke(i0Var, new i0(AdkSettings.PLATFORM_TYPE_MOBILE, title, string, null, null, CollectionsKt.mutableListOf(m0VarArr), StoryGroupType.Ad, false, null, null, null, null, false, null, null, null, 0L, 0L, 0L));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(Function1<? super StorylyAdViewListener, Unit> function1, Function2<? super i0, ? super i0, Unit> function2) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function2, "");
        this.a = function1;
        this.b = function2;
        this.c = CollectionsKt.emptyList();
        this.d = -1;
        this.e = -1;
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a(com.appsamurai.storyly.data.a aVar, List<i0> list, int i) {
        Intrinsics.checkNotNullParameter(list, "");
        if (aVar == null) {
            return;
        }
        this.f = aVar;
        this.c = list;
        this.d = i;
        this.e = i;
        this.g = new ArrayList();
        this.h = new ArrayList();
        Integer num = aVar.a;
        int iIntValue = num == null ? 1 : num.intValue();
        Integer num2 = aVar.c;
        int iIntValue2 = num2 == null ? Integer.MAX_VALUE : num2.intValue();
        Integer num3 = aVar.b;
        int iIntValue3 = num3 != null ? num3.intValue() : 1;
        int i2 = i + iIntValue;
        i0 i0Var = (i0) f.a(list, Integer.valueOf(i2 - 1));
        int i3 = 0;
        while (i3 < iIntValue2 && i0Var != null) {
            this.g.add(i0Var.a);
            i2 += iIntValue3;
            i3++;
            i0Var = (i0) f.a(list, Integer.valueOf(i2 - 1));
        }
    }

    public final void a() {
        Iterator<T> it = this.h.iterator();
        while (it.hasNext()) {
            ((StorylyAdView) it.next()).destroy();
        }
        this.h.clear();
    }

    public final void a(i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "");
        Iterator<i0> it = this.c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().a, i0Var.a)) {
                break;
            } else {
                i++;
            }
        }
        this.e = Math.max(this.e, i);
        a(this.d, i);
        if (this.g.contains(i0Var.a)) {
            this.a.invoke(new a(i0Var, i));
        }
    }

    public final void a(int i, int i2) {
        if (i >= i2) {
            return;
        }
        while (true) {
            int i3 = i + 1;
            this.g.remove(this.c.get(i).a);
            if (i3 >= i2) {
                return;
            } else {
                i = i3;
            }
        }
    }
}
