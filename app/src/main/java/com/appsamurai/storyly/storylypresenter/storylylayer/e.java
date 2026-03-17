package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public List<com.appsamurai.storyly.data.q0> a;
    public List<com.appsamurai.storyly.data.q0> b;
    public Function1<? super List<Pair<Integer, Float>>, Unit> c;
    public Function2<? super List<com.appsamurai.storyly.data.q0>, ? super List<com.appsamurai.storyly.data.q0>, Unit> d;
    public boolean e;

    public e(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.b = new ArrayList();
    }

    public final void a(com.appsamurai.storyly.data.m0 m0Var) {
        List<com.appsamurai.storyly.data.q0> list;
        List<com.appsamurai.storyly.data.q0> list2;
        Intrinsics.checkNotNullParameter(m0Var, "");
        this.e = false;
        this.b = new ArrayList();
        com.appsamurai.storyly.data.o0 o0VarA = m0Var.a();
        if (o0VarA == null || (list = o0VarA.a) == null || list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((com.appsamurai.storyly.data.q0) it.next()) != null) {
                com.appsamurai.storyly.data.o0 o0VarA2 = m0Var.a();
                this.a = (o0VarA2 == null || (list2 = o0VarA2.a) == null) ? null : CollectionsKt.filterNotNull(list2);
                a(0L);
                return;
            }
        }
    }

    public final float a(String str) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(str, "");
        List<com.appsamurai.storyly.data.q0> list = this.a;
        if (list == null) {
            numberValueOf = Float.valueOf(0.0f);
        } else {
            Iterator<com.appsamurai.storyly.data.q0> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().i, str)) {
                    break;
                }
                i++;
            }
            numberValueOf = Integer.valueOf(i);
        }
        if (Intrinsics.areEqual((Object) numberValueOf, (Object) (-1))) {
            return 0.0f;
        }
        return numberValueOf.floatValue();
    }

    public final void a(long j) {
        ArrayList arrayList = new ArrayList();
        List<com.appsamurai.storyly.data.q0> list = this.a;
        if (list != null) {
            for (com.appsamurai.storyly.data.q0 q0Var : list) {
                Long l = q0Var.l;
                if ((l == null ? Long.MIN_VALUE : l.longValue()) < j) {
                    Long l2 = q0Var.m;
                    if ((l2 == null ? Long.MAX_VALUE : l2.longValue()) > j) {
                        arrayList.add(q0Var);
                    }
                }
            }
        }
        List<com.appsamurai.storyly.data.q0> list2 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (!arrayList.contains((com.appsamurai.storyly.data.q0) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!this.b.contains((com.appsamurai.storyly.data.q0) obj2)) {
                arrayList3.add(obj2);
            }
        }
        this.b = arrayList;
        if ((!arrayList3.isEmpty()) || (!arrayList2.isEmpty())) {
            Function2<? super List<com.appsamurai.storyly.data.q0>, ? super List<com.appsamurai.storyly.data.q0>, Unit> function2 = this.d;
            if (function2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function2 = null;
            }
            function2.invoke(arrayList3, arrayList2);
        }
    }

    public final void a(long j, long j2) {
        List<com.appsamurai.storyly.data.q0> list;
        int iLongValue;
        int iMin;
        if (!this.e && (list = this.a) != null) {
            ArrayList arrayList = new ArrayList(100);
            for (int i = 0; i < 100; i++) {
                arrayList.add(0);
            }
            for (com.appsamurai.storyly.data.q0 q0Var : list) {
                Long l = q0Var.l;
                if (l != null && q0Var.m != null && (iLongValue = (int) ((l.longValue() * 100) / j2)) < (iMin = Math.min(99, (int) ((q0Var.m.longValue() * 100) / j2)) + 1)) {
                    while (true) {
                        int i2 = iLongValue + 1;
                        arrayList.set(iLongValue, 1);
                        if (i2 < iMin) {
                            iLongValue = i2;
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            float size = 0.0f;
            List list2 = arrayList;
            while (list2.size() > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list2) {
                    if (((Number) obj).intValue() != ((Number) list2.get(0)).intValue()) {
                        break;
                    } else {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                boolean z = false;
                for (Object obj2 : list2) {
                    if (z) {
                        arrayList4.add(obj2);
                    } else if (((Number) obj2).intValue() != ((Number) list2.get(0)).intValue()) {
                        arrayList4.add(obj2);
                        z = true;
                    }
                }
                List mutableList = CollectionsKt.toMutableList((Collection) arrayList4);
                arrayList2.add(new Pair(arrayList3.get(0), Float.valueOf((arrayList3.size() / 100.0f) + size)));
                size += arrayList3.size() / 100.0f;
                list2 = mutableList;
            }
            Function1<? super List<Pair<Integer, Float>>, Unit> function1 = this.c;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function1 = null;
            }
            function1.invoke(arrayList2);
            this.e = true;
        }
        a(j);
    }
}
