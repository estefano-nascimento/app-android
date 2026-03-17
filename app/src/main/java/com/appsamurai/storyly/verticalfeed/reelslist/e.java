package com.appsamurai.storyly.verticalfeed.reelslist;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class e {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;
    public final o f;
    public final Drawable g;
    public final Drawable h;
    public final int i;
    public final int j;
    public final int k;
    public final boolean l;

    public e(int i, int i2, int i3, String str, int i4, o oVar, Drawable drawable, Drawable drawable2, int i5, int i6, int i7, boolean z) {
        Intrinsics.checkNotNullParameter(oVar, "");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
        this.f = oVar;
        this.g = drawable;
        this.h = drawable2;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelsCoverSettings(height=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.c);
        sb.append(", thematicIconLabel=");
        sb.append((Object) this.d);
        sb.append(", cornerRadius=");
        sb.append(this.e);
        sb.append(", text=");
        sb.append(this.f);
        sb.append(", impressionIcon=");
        sb.append(this.g);
        sb.append(", likeIcon=");
        sb.append(this.h);
        sb.append(", textColor=");
        sb.append(this.i);
        sb.append(", minImpressionCountToShowIcon=");
        sb.append(this.j);
        sb.append(", minLikeCountToShowIcon=");
        sb.append(this.k);
        sb.append(", typeIndicatorVisibility=");
        sb.append(this.l);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    public final int hashCode() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        String str = this.d;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i4 = this.e;
        int iHashCode2 = this.f.hashCode();
        Drawable drawable = this.g;
        int iHashCode3 = drawable == null ? 0 : drawable.hashCode();
        Drawable drawable2 = this.h;
        int iHashCode4 = drawable2 != null ? drawable2.hashCode() : 0;
        int i5 = this.i;
        int i6 = this.j;
        int i7 = this.k;
        boolean z = this.l;
        ?? r11 = z;
        if (z) {
            r11 = 1;
        }
        return (((((((((((((((((((((i * 31) + i2) * 31) + i3) * 31) + iHashCode) * 31) + i4) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + r11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c == eVar.c && Intrinsics.areEqual(this.d, eVar.d) && this.e == eVar.e && Intrinsics.areEqual(this.f, eVar.f) && Intrinsics.areEqual(this.g, eVar.g) && Intrinsics.areEqual(this.h, eVar.h) && this.i == eVar.i && this.j == eVar.j && this.k == eVar.k && this.l == eVar.l;
    }

    public final int a() {
        return this.e;
    }
}
