package com.appsamurai.storyly.data;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 {
    public final int a;
    public final int b;

    public h1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WishlistIconResource(wishlistIcon=");
        sb.append(this.a);
        sb.append(", wishlistFilledIcon=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.a == h1Var.a && this.b == h1Var.b;
    }
}
