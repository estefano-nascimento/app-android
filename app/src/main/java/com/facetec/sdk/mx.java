package com.facetec.sdk;

import com.facetec.sdk.mm;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mx {
    final mv a;
    final Map<Class<?>, Object> b;

    @Nullable
    final my c;
    final mm d;
    final String e;

    @Nullable
    private volatile mf h;

    public final String a() {
        return this.e;
    }

    @Nullable
    public final my b() {
        return this.c;
    }

    public final mv c() {
        return this.a;
    }

    public final mm d() {
        return this.d;
    }

    mx(a aVar) {
        this.a = aVar.b;
        this.e = aVar.d;
        this.d = aVar.e.b();
        this.c = aVar.c;
        this.b = nh.c(aVar.a);
    }

    @Nullable
    public final String d(String str) {
        return this.d.c(str);
    }

    public final a e() {
        return new a(this);
    }

    public final mf i() {
        mf mfVar = this.h;
        if (mfVar != null) {
            return mfVar;
        }
        mf mfVarD = mf.d(this.d);
        this.h = mfVarD;
        return mfVarD;
    }

    public final boolean g() {
        return this.a.a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.e);
        sb.append(", url=");
        sb.append(this.a);
        sb.append(", tags=");
        sb.append(this.b);
        sb.append('}');
        return sb.toString();
    }

    public static final class a {
        Map<Class<?>, Object> a;

        @Nullable
        mv b;

        @Nullable
        my c;
        String d;
        public mm.b e;

        public a() {
            this.a = Collections.emptyMap();
            this.d = "GET";
            this.e = new mm.b();
        }

        a(mx mxVar) {
            Map<Class<?>, Object> linkedHashMap;
            this.a = Collections.emptyMap();
            this.b = mxVar.a;
            this.d = mxVar.e;
            this.c = mxVar.c;
            if (mxVar.b.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(mxVar.b);
            }
            this.a = linkedHashMap;
            this.e = mxVar.d.c();
        }

        public final a b(mv mvVar) {
            if (mvVar == null) {
                throw new NullPointerException("url == null");
            }
            this.b = mvVar;
            return this;
        }

        public final a e(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                StringBuilder sb = new StringBuilder("http:");
                sb.append(str.substring(3));
                str = sb.toString();
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                StringBuilder sb2 = new StringBuilder("https:");
                sb2.append(str.substring(4));
                str = sb2.toString();
            }
            return b(mv.c(str));
        }

        public final a b(String str, String str2) {
            this.e.c(str, str2);
            return this;
        }

        public final a a(String str, String str2) {
            this.e.b(str, str2);
            return this;
        }

        public final a d(String str) {
            this.e.e(str);
            return this;
        }

        public final a a(my myVar) {
            return d("POST", myVar);
        }

        public final a d(String str, @Nullable my myVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (myVar != null && !nv.e(str)) {
                StringBuilder sb = new StringBuilder("method ");
                sb.append(str);
                sb.append(" must not have a request body.");
                throw new IllegalArgumentException(sb.toString());
            }
            if (myVar != null || !nv.d(str)) {
                this.d = str;
                this.c = myVar;
                return this;
            }
            StringBuilder sb2 = new StringBuilder("method ");
            sb2.append(str);
            sb2.append(" must have a request body.");
            throw new IllegalArgumentException(sb2.toString());
        }

        public final mx c() {
            if (this.b == null) {
                throw new IllegalStateException("url == null");
            }
            return new mx(this);
        }
    }
}
