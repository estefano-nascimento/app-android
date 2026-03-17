package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.mm;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mt extends my {
    private static final byte[] b;
    public static final mr d;
    public static final mr e = mr.e("multipart/mixed");
    private static final byte[] f;
    private static final byte[] h;
    private final pq g;
    private final mr i;
    private final mr j;
    private long l = -1;
    private final List<c> n;

    @Override // com.facetec.sdk.my
    public final mr c() {
        return this.i;
    }

    static {
        mr.e("multipart/alternative");
        mr.e("multipart/digest");
        mr.e("multipart/parallel");
        d = mr.e("multipart/form-data");
        b = new byte[]{58, 32};
        h = new byte[]{Ascii.CR, 10};
        f = new byte[]{45, 45};
    }

    public mt(pq pqVar, mr mrVar, List<c> list) {
        this.g = pqVar;
        this.j = mrVar;
        StringBuilder sb = new StringBuilder();
        sb.append(mrVar);
        sb.append("; boundary=");
        sb.append(pqVar.e());
        this.i = mr.e(sb.toString());
        this.n = nh.e(list);
    }

    @Override // com.facetec.sdk.my
    public final long a() throws IOException {
        long j = this.l;
        if (j != -1) {
            return j;
        }
        long jA = a(null, true);
        this.l = jA;
        return jA;
    }

    @Override // com.facetec.sdk.my
    public final void d(pj pjVar) throws IOException {
        a(pjVar, false);
    }

    private long a(@Nullable pj pjVar, boolean z) throws IOException {
        pj pjVar2;
        pk pkVar;
        if (z) {
            pkVar = new pk();
            pjVar2 = pkVar;
        } else {
            pjVar2 = pjVar;
            pkVar = null;
        }
        int size = this.n.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            c cVar = this.n.get(i);
            mm mmVar = cVar.b;
            my myVar = cVar.a;
            pjVar2.c(f);
            pjVar2.b(this.g);
            pjVar2.c(h);
            if (mmVar != null) {
                int iE = mmVar.e();
                for (int i2 = 0; i2 < iE; i2++) {
                    pjVar2.c(mmVar.a(i2)).c(b).c(mmVar.e(i2)).c(h);
                }
            }
            mr mrVarC = myVar.c();
            if (mrVarC != null) {
                pjVar2.c("Content-Type: ").c(mrVarC.toString()).c(h);
            }
            long jA = myVar.a();
            if (jA != -1) {
                pjVar2.c("Content-Length: ").l(jA).c(h);
            } else if (z) {
                pkVar.q();
                return -1L;
            }
            byte[] bArr = h;
            pjVar2.c(bArr);
            if (z) {
                j += jA;
            } else {
                myVar.d(pjVar2);
            }
            pjVar2.c(bArr);
        }
        byte[] bArr2 = f;
        pjVar2.c(bArr2);
        pjVar2.b(this.g);
        pjVar2.c(bArr2);
        pjVar2.c(h);
        if (!z) {
            return j;
        }
        long jE = j + pkVar.e();
        pkVar.q();
        return jE;
    }

    static StringBuilder b(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb;
    }

    public static final class c {
        public static int c;
        public static int d;
        final my a;

        @Nullable
        final mm b;

        private static c a(@Nullable mm mmVar, my myVar) {
            if (myVar == null) {
                throw new NullPointerException("body == null");
            }
            if (mmVar != null && mmVar.c("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (mmVar != null && mmVar.c(HttpHeaders.CONTENT_LENGTH) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new c(mmVar, myVar);
        }

        public static c d(String str, @Nullable String str2, my myVar) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            mt.b(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                mt.b(sb, str2);
            }
            return a(new mm.b().e(HttpHeaders.CONTENT_DISPOSITION, sb.toString()).b(), myVar);
        }

        private c(@Nullable mm mmVar, my myVar) {
            this.b = mmVar;
            this.a = myVar;
        }

        public static int d() {
            int i = d;
            d = i + 1;
            if (i % 7532049 != 0) {
                return c;
            }
            int iMyTid = Process.myTid();
            c = iMyTid;
            return iMyTid;
        }
    }

    public static final class d {
        public final pq a;
        public mr b;
        public final List<c> c;

        public d() {
            this(UUID.randomUUID().toString());
        }

        private d(String str) {
            this.b = mt.e;
            this.c = new ArrayList();
            this.a = pq.d(str);
        }

        public final d d(c cVar) {
            if (cVar == null) {
                throw new NullPointerException("part == null");
            }
            this.c.add(cVar);
            return this;
        }
    }
}
