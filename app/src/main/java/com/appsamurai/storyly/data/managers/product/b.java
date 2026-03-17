package com.appsamurai.storyly.data.managers.product;

import com.appsamurai.storyly.data.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends Lambda implements Function1<Set<p>, List<? extends STRProductInformation>> {
    public static final b a = new b();

    @Override // kotlin.jvm.functions.Function1
    public final List<? extends STRProductInformation> invoke(Set<p> set) {
        Set<p> set2 = set;
        Intrinsics.checkNotNullParameter(set2, "");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
        for (p pVar : set2) {
            arrayList.add(new STRProductInformation(pVar.b, pVar.c));
        }
        return arrayList;
    }

    public b() {
        super(1);
    }
}
