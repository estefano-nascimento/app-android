package com.appsamurai.storyly.data.managers.conditional;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements Function1<Map<String, a>, Unit> {
    public final /* synthetic */ Ref.ObjectRef<Map<String, a>> a;

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, a> map) {
        Map<String, a> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        Ref.ObjectRef<Map<String, a>> objectRef = this.a;
        Set<Map.Entry<String, a>> setEntrySet = map2.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getKey(), ((a) entry.getValue()).a());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        objectRef.element = MapsKt.toMutableMap(linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Ref.ObjectRef<Map<String, a>> objectRef) {
        super(1);
        this.a = objectRef;
    }
}
