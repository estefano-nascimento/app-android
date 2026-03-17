package com.tencent.cloud.ai.network.okhttp3;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public enum q {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public final String WakelockPlusApi;

    q(String str) {
        this.WakelockPlusApi = str;
    }

    public static q IsEnabledMessageCompanion(String str) throws IOException {
        q qVar = HTTP_1_0;
        if (str.equals(qVar.WakelockPlusApi)) {
            return qVar;
        }
        q qVar2 = HTTP_1_1;
        if (str.equals(qVar2.WakelockPlusApi)) {
            return qVar2;
        }
        q qVar3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals(qVar3.WakelockPlusApi)) {
            return qVar3;
        }
        q qVar4 = HTTP_2;
        if (str.equals(qVar4.WakelockPlusApi)) {
            return qVar4;
        }
        q qVar5 = SPDY_3;
        if (str.equals(qVar5.WakelockPlusApi)) {
            return qVar5;
        }
        q qVar6 = QUIC;
        if (str.equals(qVar6.WakelockPlusApi)) {
            return qVar6;
        }
        StringBuilder sb = new StringBuilder("Unexpected protocol: ");
        sb.append(str);
        throw new IOException(sb.toString());
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.WakelockPlusApi;
    }
}
