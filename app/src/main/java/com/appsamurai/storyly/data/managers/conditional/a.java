package com.appsamurai.storyly.data.managers.conditional;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public String a;
    public Integer b;
    public final Set<d> c;

    public a(String str, Integer num, Set<d> set) {
        Intrinsics.checkNotNullParameter(set, "");
        this.a = str;
        this.b = num;
        this.c = set;
    }

    public final a a() {
        String str = this.a;
        Integer num = this.b;
        Set<d> set = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (d dVar : set) {
            arrayList.add(new d(dVar.a, dVar.b));
        }
        return new a(str, num, CollectionsKt.toMutableSet(arrayList));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConditionalInteractive(type=");
        sb.append((Object) this.a);
        sb.append(", reaction=");
        sb.append(this.b);
        sb.append(", affectedStories=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.b;
        return (((iHashCode * 31) + (num != null ? num.hashCode() : 0)) * 31) + this.c.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c);
    }
}
