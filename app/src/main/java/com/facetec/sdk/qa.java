package com.facetec.sdk;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface qa extends Closeable, Flushable {
    void c(pk pkVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    qe d();

    void flush() throws IOException;
}
