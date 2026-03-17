package com.appsamurai.storyly.data.managers.network;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final Map<String, String> b;
    public final int c;
    public final Long d;

    public b(String str, Map<String, String> map, int i, Long l) {
        this.a = str;
        this.b = map;
        this.c = i;
        this.d = l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HTTPResponse(response=");
        sb.append((Object) this.a);
        sb.append(", header=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", cacheControlMaxAge=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        Map<String, String> map = this.b;
        int iHashCode2 = map == null ? 0 : map.hashCode();
        int i = this.c;
        Long l = this.d;
        return (((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + (l != null ? l.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d);
    }
}
