package com.facetec.sdk;

import com.adobe.marketing.mobile.services.NetworkingConstants;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mp extends my {
    private static final mr b = mr.e(NetworkingConstants.HeaderValues.CONTENT_TYPE_URL_ENCODED);
    private final List<String> d;
    private final List<String> e;

    @Override // com.facetec.sdk.my
    public final mr c() {
        return b;
    }

    mp(List<String> list, List<String> list2) {
        this.e = nh.e(list);
        this.d = nh.e(list2);
    }

    @Override // com.facetec.sdk.my
    public final long a() {
        return a(null, true);
    }

    @Override // com.facetec.sdk.my
    public final void d(pj pjVar) throws IOException {
        a(pjVar, false);
    }

    private long a(@Nullable pj pjVar, boolean z) {
        pk pkVarC;
        if (z) {
            pkVarC = new pk();
        } else {
            pkVarC = pjVar.c();
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                pkVarC.g(38);
            }
            pkVarC.c(this.e.get(i));
            pkVarC.g(61);
            pkVarC.c(this.d.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jE = pkVarC.e();
        pkVarC.q();
        return jE;
    }

    public static final class a {
        private final List<String> a;
        private final List<String> c;
        private final Charset e;

        public a() {
            this((byte) 0);
        }

        private a(byte b) {
            this.a = new ArrayList();
            this.c = new ArrayList();
            this.e = null;
        }

        public final a a(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (str2 == null) {
                throw new NullPointerException("value == null");
            }
            this.a.add(mv.b(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", this.e));
            this.c.add(mv.b(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", this.e));
            return this;
        }

        public final mp c() {
            return new mp(this.a, this.c);
        }
    }
}
