package com.facetec.sdk;

import com.facetec.sdk.mu;
import com.facetec.sdk.mw;
import com.facetec.sdk.mx;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class nt implements mu {
    private final mi c;

    public nt(mi miVar) {
        this.c = miVar;
    }

    @Override // com.facetec.sdk.mu
    public final mw e(mu.e eVar) throws IOException {
        boolean z;
        mx mxVarA = eVar.a();
        mx.a aVarE = mxVarA.e();
        my myVarB = mxVarA.b();
        if (myVarB != null) {
            mr mrVarC = myVarB.c();
            if (mrVarC != null) {
                aVarE.b("Content-Type", mrVarC.toString());
            }
            long jA = myVarB.a();
            if (jA != -1) {
                aVarE.b(HttpHeaders.CONTENT_LENGTH, Long.toString(jA));
                aVarE.d(HttpHeaders.TRANSFER_ENCODING);
            } else {
                aVarE.b(HttpHeaders.TRANSFER_ENCODING, "chunked");
                aVarE.d(HttpHeaders.CONTENT_LENGTH);
            }
        }
        if (mxVarA.d(HttpHeaders.HOST) == null) {
            aVarE.b(HttpHeaders.HOST, nh.e(mxVarA.c(), false));
        }
        if (mxVarA.d(HttpHeaders.CONNECTION) == null) {
            aVarE.b(HttpHeaders.CONNECTION, HttpHeaders.KEEP_ALIVE);
        }
        if (mxVarA.d(HttpHeaders.ACCEPT_ENCODING) == null && mxVarA.d(HttpHeaders.RANGE) == null) {
            aVarE.b(HttpHeaders.ACCEPT_ENCODING, "gzip");
            z = true;
        } else {
            z = false;
        }
        mi miVar = this.c;
        mxVarA.c();
        List<ml> listA = miVar.a();
        if (!listA.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listA.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                ml mlVar = listA.get(i);
                sb.append(mlVar.e);
                sb.append('=');
                sb.append(mlVar.d);
            }
            aVarE.b(HttpHeaders.COOKIE, sb.toString());
        }
        if (mxVarA.d(HttpHeaders.USER_AGENT) == null) {
            aVarE.b(HttpHeaders.USER_AGENT, ng.a());
        }
        mw mwVarE = eVar.e(aVarE.c());
        nz.a(this.c, mxVarA.c(), mwVarE.c());
        mw.c cVarC = mwVarE.g().c(mxVarA);
        if (z && "gzip".equalsIgnoreCase(mwVarE.b(HttpHeaders.CONTENT_ENCODING)) && nz.a(mwVarE)) {
            pv pvVar = new pv(mwVarE.b().b());
            cVarC.a(mwVarE.c().c().e(HttpHeaders.CONTENT_ENCODING).e(HttpHeaders.CONTENT_LENGTH).b());
            cVarC.d(new ob(mwVarE.b("Content-Type"), -1L, pt.d(pvVar)));
        }
        return cVarC.b();
    }
}
