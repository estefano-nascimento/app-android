package com.appsamurai.storyly.util.animation.models;

import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final int a;
    public final float b;

    public c(int i, float f) {
        this.a = i;
        this.b = f;
        if (!(f == 0.0f)) {
            return;
        }
        StringBuilder sb = new StringBuilder("mass=");
        sb.append(a());
        sb.append(" must be != 0");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final float b() {
        return this.a * Resources.getSystem().getDisplayMetrics().density;
    }

    public /* synthetic */ c(int i, float f, int i2) {
        this(i, (i2 & 2) != 0 ? 5.0f : f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Size(sizeInDp=");
        sb.append(this.a);
        sb.append(", mass=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a * 31) + Float.floatToIntBits(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && Intrinsics.areEqual((Object) Float.valueOf(this.b), (Object) Float.valueOf(cVar.b));
    }

    public final float a() {
        return this.b;
    }
}
