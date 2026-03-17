package com.appsamurai.storyly.data.managers.processing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final String a;
    public final com.appsamurai.storyly.data.managers.network.f b;
    public final b c;
    public final boolean d;

    public a(String str, com.appsamurai.storyly.data.managers.network.f fVar, b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = str;
        this.b = fVar;
        this.c = bVar;
        this.d = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InternalData(data=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", metaData=");
        sb.append(this.c);
        sb.append(", hasWritten=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int iHashCode2 = this.b.hashCode();
        b bVar = this.c;
        int iHashCode3 = bVar == null ? 0 : bVar.hashCode();
        boolean z = this.d;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.a, aVar.a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d;
    }
}
