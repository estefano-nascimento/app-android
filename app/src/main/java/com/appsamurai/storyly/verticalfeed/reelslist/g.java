package com.appsamurai.storyly.verticalfeed.reelslist;

import com.appsamurai.storyly.storylylist.g0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class g {
    public final g0 a;
    public final d b;
    public final e c;

    public g(g0 g0Var, d dVar, e eVar) {
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(eVar, "");
        this.a = g0Var;
        this.b = dVar;
        this.c = eVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelsInstanceSetting(view=");
        sb.append(this.a);
        sb.append(", bar=");
        sb.append(this.b);
        sb.append(", baseCover=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        g0 g0Var = this.a;
        return ((((g0Var == null ? 0 : g0Var.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.a, gVar.a) && Intrinsics.areEqual(this.b, gVar.b) && Intrinsics.areEqual(this.c, gVar.c);
    }

    public final e b() {
        return this.c;
    }

    public final d a() {
        return this.b;
    }
}
