package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends fd implements ha {
    private gz a;
    private eo c;
    private gy d;

    public cj(eo eoVar, gz gzVar, gy gyVar) {
        this.c = eoVar;
        this.a = gzVar;
        this.d = gyVar;
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, Object obj) throws IOException {
        if (obj == null) {
            guVar.g();
        } else {
            this.d.b(guVar, obj == p.ID_SCAN_MATCH ? 5 : obj == p.FACE_SCAN ? 11 : obj == p.ID_SCAN_ONLY ? 0 : -1);
        }
    }

    @Override // com.facetec.sdk.fd
    public final Object b(gt gtVar) throws IOException {
        int iD = this.a.d(gtVar);
        if (iD == 0) {
            return p.ID_SCAN_MATCH;
        }
        if (iD == 2) {
            return p.FACE_SCAN;
        }
        if (iD != 10) {
            return null;
        }
        return p.ID_SCAN_ONLY;
    }
}
