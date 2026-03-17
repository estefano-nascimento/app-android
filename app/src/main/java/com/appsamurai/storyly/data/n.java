package com.appsamurai.storyly.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public n(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public /* synthetic */ n(String str, String str2, String str3, String str4, int i) {
        this(null, null, null, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GroupProductInformation(id=");
        sb.append((Object) this.a);
        sb.append(", productId=");
        sb.append((Object) this.b);
        sb.append(", productGroupId=");
        sb.append((Object) this.c);
        sb.append(", storyId=");
        sb.append((Object) this.d);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.c;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.d;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str4 != null ? str4.hashCode() : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.a, nVar.a) && Intrinsics.areEqual(this.b, nVar.b) && Intrinsics.areEqual(this.c, nVar.c) && Intrinsics.areEqual(this.d, nVar.d);
    }

    public n() {
        this(null, null, null, null, 15);
    }
}
