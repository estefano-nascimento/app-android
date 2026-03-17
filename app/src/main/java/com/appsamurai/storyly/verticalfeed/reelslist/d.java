package com.appsamurai.storyly.verticalfeed.reelslist;

import com.appsamurai.storyly.StoryGroupListOrientation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class d {
    public final StoryGroupListOrientation a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public d(StoryGroupListOrientation storyGroupListOrientation, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(storyGroupListOrientation, "");
        this.a = storyGroupListOrientation;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelsBarSetting(orientation=");
        sb.append(this.a);
        sb.append(", sections=");
        sb.append(this.b);
        sb.append(", horizontalItemPadding=");
        sb.append(this.c);
        sb.append(", verticalItemPadding=");
        sb.append(this.d);
        sb.append(", marginTop=");
        sb.append(this.e);
        sb.append(", marginBottom=");
        sb.append(this.f);
        sb.append(", marginStart=");
        sb.append(this.g);
        sb.append(", marginEnd=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h;
    }

    public final int f() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.b == dVar.b && this.c == dVar.c && this.d == dVar.d && this.e == dVar.e && this.f == dVar.f && this.g == dVar.g && this.h == dVar.h;
    }

    public final StoryGroupListOrientation e() {
        return this.a;
    }

    public final int d() {
        return this.e;
    }

    public final int c() {
        return this.g;
    }

    public final int b() {
        return this.h;
    }

    public final int a() {
        return this.f;
    }
}
