package com.appsamurai.storyly.data.managers.product.feed;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {
    public final String c;
    public final int d;
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, int i, int i2) {
        super(str, f.Products);
        Intrinsics.checkNotNullParameter(str, "");
        this.c = str;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.c, hVar.c) && this.d == hVar.d && this.e == hVar.e;
    }

    public final int hashCode() {
        return (((this.c.hashCode() * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductsField(field=");
        sb.append(this.c);
        sb.append(", minProductCount=");
        sb.append(this.d);
        sb.append(", maxProductCount=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    @Override // com.appsamurai.storyly.data.managers.product.feed.c
    public final String a() {
        return this.c;
    }
}
