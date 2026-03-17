package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public enum na {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    private final String g;

    @Override // java.lang.Enum
    public final String toString() {
        return this.g;
    }

    na(String str) {
        this.g = str;
    }

    public static na b(String str) throws IOException {
        na naVar = HTTP_1_0;
        if (str.equals(naVar.g)) {
            return naVar;
        }
        na naVar2 = HTTP_1_1;
        if (str.equals(naVar2.g)) {
            return naVar2;
        }
        na naVar3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(naVar3.g)) {
            return naVar3;
        }
        na naVar4 = HTTP_2;
        if (str.equals(naVar4.g)) {
            return naVar4;
        }
        if (str.equals(SPDY_3.g)) {
            return SPDY_3;
        }
        if (str.equals(QUIC.g)) {
            return QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(String.valueOf(str)));
    }
}
