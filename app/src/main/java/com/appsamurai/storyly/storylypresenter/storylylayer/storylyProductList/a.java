package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import android.graphics.Color;
import com.appsamurai.storyly.data.h1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final Boolean k;
    public final String l;
    public final String m;
    public final h1 n;

    public a(int i, int i2, int i3, int i4, int i5, int i6, String str, boolean z, boolean z2, boolean z3, Boolean bool, String str2, String str3, h1 h1Var) {
        Intrinsics.checkNotNullParameter(str, "");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = str;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = bool;
        this.l = str2;
        this.m = str3;
        this.n = h1Var;
    }

    public /* synthetic */ a(int i, int i2, int i3, int i4, int i5, int i6, String str, boolean z, boolean z2, boolean z3, Boolean bool, String str2, String str3, h1 h1Var, int i7) {
        this((i7 & 1) != 0 ? Color.parseColor("#EEEEEE") : i, (i7 & 2) != 0 ? -1 : i2, (i7 & 4) != 0 ? -16777216 : i3, (i7 & 8) != 0 ? -16777216 : i4, (i7 & 16) == 0 ? i5 : -1, (i7 & 32) == 0 ? i6 : -16777216, (i7 & 64) != 0 ? "" : null, (i7 & 128) != 0 ? true : z, (i7 & 256) != 0 ? true : z2, (i7 & 512) == 0 ? z3 : true, (i7 & 1024) != 0 ? Boolean.FALSE : null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductListItemEntity(borderColor=");
        sb.append(this.a);
        sb.append(", bgColor=");
        sb.append(this.b);
        sb.append(", textColor=");
        sb.append(this.c);
        sb.append(", buttonBgColor=");
        sb.append(this.d);
        sb.append(", buttonTextColor=");
        sb.append(this.e);
        sb.append(", oldPriceColor=");
        sb.append(this.f);
        sb.append(", purchaseText=");
        sb.append(this.g);
        sb.append(", isPriceVisible=");
        sb.append(this.h);
        sb.append(", isOldPriceVisible=");
        sb.append(this.i);
        sb.append(", isTitleVisible=");
        sb.append(this.j);
        sb.append(", isWishlistVisible=");
        sb.append(this.k);
        sb.append(", wishlistRemovedMessage=");
        sb.append((Object) this.l);
        sb.append(", wishlistAddedMessage=");
        sb.append((Object) this.m);
        sb.append(", wishlistIcon=");
        sb.append(this.n);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final int hashCode() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int iHashCode = this.g.hashCode();
        boolean z = this.h;
        ?? r7 = z;
        if (z) {
            r7 = 1;
        }
        boolean z2 = this.i;
        ?? r9 = z2;
        if (z2) {
            r9 = 1;
        }
        boolean z3 = this.j;
        ?? r8 = z3 ? 1 : z3;
        Boolean bool = this.k;
        int iHashCode2 = bool == null ? 0 : bool.hashCode();
        String str = this.l;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.m;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        h1 h1Var = this.n;
        return (((((((((((((((((((((((((i * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + iHashCode) * 31) + r7) * 31) + r9) * 31) + r8) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (h1Var != null ? h1Var.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && Intrinsics.areEqual(this.g, aVar.g) && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && Intrinsics.areEqual(this.k, aVar.k) && Intrinsics.areEqual(this.l, aVar.l) && Intrinsics.areEqual(this.m, aVar.m) && Intrinsics.areEqual(this.n, aVar.n);
    }

    public a() {
        this(0, 0, 0, 0, 0, 0, null, false, false, false, null, null, null, null, 16383);
    }
}
