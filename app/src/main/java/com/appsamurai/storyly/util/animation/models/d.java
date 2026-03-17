package com.appsamurai.storyly.util.animation.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public float a;
    public float b;

    public d(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static d a(d dVar, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = dVar.a;
        }
        if ((i & 2) != 0) {
            f2 = dVar.b;
        }
        return new d(f, f2);
    }

    public /* synthetic */ d(float f, float f2, int i) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
    }

    public final void a(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "");
        this.a += dVar.a;
        this.b += dVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vector(x=");
        sb.append(this.a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual((Object) Float.valueOf(this.a), (Object) Float.valueOf(dVar.a)) && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(dVar.b));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        float f = 0.0f;
        this(f, f, 3);
    }
}
