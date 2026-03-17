package com.facetec.sdk;

import java.io.Closeable;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class nf implements Closeable {
    public abstract pr b();

    public abstract long d();

    @Nullable
    public abstract mr e();

    public final String a() throws IOException {
        pr prVarB = b();
        try {
            mr mrVarE = e();
            return prVarB.d(nh.d(prVarB, mrVarE != null ? mrVarE.b(nh.a) : nh.a));
        } finally {
            nh.c(prVarB);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        nh.c(b());
    }
}
