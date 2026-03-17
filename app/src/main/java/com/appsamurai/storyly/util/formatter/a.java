package com.appsamurai.storyly.util.formatter;

import com.fasterxml.jackson.core.JsonPointer;
import java.util.Set;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public a(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final String a() {
        String string;
        if (this.a > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(JsonPointer.SEPARATOR);
            string = sb.toString();
        } else {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(d.a(this.b));
        sb2.append(':');
        sb2.append(d.a(this.c));
        sb2.append(':');
        sb2.append(d.a(this.d));
        return sb2.toString();
    }

    public final long b(Set<? extends b> set) {
        Intrinsics.checkNotNullParameter(set, "");
        long j = this.c;
        if (set.contains(b.HOUR)) {
            return j;
        }
        long j2 = j + (this.b * 60);
        return set.contains(b.DAY) ? j2 : j2 + (this.a * 1440);
    }

    public final long a(Set<? extends b> set) {
        Intrinsics.checkNotNullParameter(set, "");
        long j = this.b;
        return set.contains(b.DAY) ? j : j + (this.a * 24);
    }

    public /* synthetic */ a(long j, long j2, long j3, long j4, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3, (i & 8) == 0 ? j4 : 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DateTimeField(day=");
        sb.append(this.a);
        sb.append(", hour=");
        sb.append(this.b);
        sb.append(", minute=");
        sb.append(this.c);
        sb.append(", second=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((UByte$$ExternalSyntheticBackport0.m(this.a) * 31) + UByte$$ExternalSyntheticBackport0.m(this.b)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.c)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
    }

    public a() {
        this(0L, 0L, 0L, 0L, 15);
    }
}
