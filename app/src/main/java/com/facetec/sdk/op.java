package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface op {
    public static final op d = new op() { // from class: com.facetec.sdk.op.5
        @Override // com.facetec.sdk.op
        public final boolean e(pr prVar, int i) throws IOException {
            prVar.g(i);
            return true;
        }
    };

    boolean e(pr prVar, int i) throws IOException;
}
