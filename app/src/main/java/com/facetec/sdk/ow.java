package com.facetec.sdk;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface ow {
    void c(File file) throws IOException;

    static {
        new ow() { // from class: com.facetec.sdk.ow.3
            @Override // com.facetec.sdk.ow
            public final void c(File file) throws IOException {
                if (!file.delete() && file.exists()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(file)));
                }
            }
        };
    }
}
