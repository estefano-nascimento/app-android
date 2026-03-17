package com.facetec.sdk;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes4.dex */
public interface pj extends qa, WritableByteChannel {
    pj b(pq pqVar) throws IOException;

    pj c(String str) throws IOException;

    pj c(byte[] bArr) throws IOException;

    pk c();

    pj e(byte[] bArr, int i, int i2) throws IOException;

    @Override // com.facetec.sdk.qa, java.io.Flushable
    void flush() throws IOException;

    pj g(int i) throws IOException;

    pj h(int i) throws IOException;

    pj h(long j) throws IOException;

    pj j(int i) throws IOException;

    pj l(long j) throws IOException;

    pj t() throws IOException;
}
