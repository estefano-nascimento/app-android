package com.appsamurai.storyly.storylylist;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 {
    public final n a;
    public final float b;

    public g0(n nVar, float f) {
        Intrinsics.checkNotNullParameter(nVar, "");
        this.a = nVar;
        this.b = f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ViewParams(size=");
        sb.append(this.a);
        sb.append(", ratio=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + Float.floatToIntBits(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual(this.a, g0Var.a) && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(g0Var.b));
    }
}
