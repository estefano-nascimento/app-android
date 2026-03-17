package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements Function1<f0, List<? extends i0>> {
    public static final h a = new h();

    @Override // kotlin.jvm.functions.Function1
    public final List<? extends i0> invoke(f0 f0Var) {
        List<i0> list;
        f0 f0Var2 = f0Var;
        if (f0Var2 == null || (list = f0Var2.a) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((i0) it.next()).a());
        }
        return arrayList;
    }

    public h() {
        super(1);
    }
}
