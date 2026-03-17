package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes4.dex */
public final class of {
    final int g;
    public final pq i;
    public final pq j;
    public static final pq c = pq.d(Global.COLON);
    public static final pq d = pq.d(Header.RESPONSE_STATUS_UTF8);
    public static final pq e = pq.d(Header.TARGET_METHOD_UTF8);
    public static final pq a = pq.d(Header.TARGET_PATH_UTF8);
    public static final pq b = pq.d(Header.TARGET_SCHEME_UTF8);
    public static final pq h = pq.d(Header.TARGET_AUTHORITY_UTF8);

    interface c {
    }

    public of(String str, String str2) {
        this(pq.d(str), pq.d(str2));
    }

    public of(pq pqVar, String str) {
        this(pqVar, pq.d(str));
    }

    public of(pq pqVar, pq pqVar2) {
        this.j = pqVar;
        this.i = pqVar2;
        this.g = pqVar.j() + 32 + pqVar2.j();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof of)) {
            return false;
        }
        of ofVar = (of) obj;
        return this.j.equals(ofVar.j) && this.i.equals(ofVar.i);
    }

    public final int hashCode() {
        return ((this.j.hashCode() + 527) * 31) + this.i.hashCode();
    }

    public final String toString() {
        return nh.c("%s: %s", this.j.e(), this.i.e());
    }
}
