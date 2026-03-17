package com.facetec.sdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
final class px implements pj {
    public static int a;
    public static int e;
    private boolean b;
    private qa c;
    private pk d = new pk();

    @Override // com.facetec.sdk.pj, com.facetec.sdk.pr
    public final pk c() {
        return this.d;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.b;
    }

    px(qa qaVar) {
        if (qaVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.c = qaVar;
    }

    @Override // com.facetec.sdk.qa
    public final void c(pk pkVar, long j) throws Throwable {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.c(pkVar, j);
        t();
    }

    @Override // com.facetec.sdk.pj
    public final pj b(pq pqVar) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.b(pqVar);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj c(String str) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.c(str);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj c(byte[] bArr) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.c(bArr);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj e(byte[] bArr, int i, int i2) throws Throwable {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.e(bArr, i, i2);
        return t();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.d.write(byteBuffer);
        t();
        return iWrite;
    }

    @Override // com.facetec.sdk.pj
    public final pj g(int i) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.g(i);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj j(int i) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.j(i);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj h(int i) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.h(i);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj l(long j) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.l(j);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj h(long j) throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        this.d.h(j);
        return t();
    }

    @Override // com.facetec.sdk.pj
    public final pj t() throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        long jA = this.d.a();
        if (jA > 0) {
            this.c.c(this.d, jA);
        }
        return this;
    }

    @Override // com.facetec.sdk.pj, com.facetec.sdk.qa, java.io.Flushable
    public final void flush() throws IOException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        if (this.d.b > 0) {
            qa qaVar = this.c;
            pk pkVar = this.d;
            qaVar.c(pkVar, pkVar.b);
        }
        this.c.flush();
    }

    @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.b) {
            return;
        }
        try {
            if (this.d.b > 0) {
                qa qaVar = this.c;
                pk pkVar = this.d;
                qaVar.c(pkVar, pkVar.b);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.c.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.b = true;
        if (th != null) {
            qd.a(th);
        }
    }

    @Override // com.facetec.sdk.qa
    public final qe d() {
        return this.c.d();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    public static int b() {
        int i = e;
        e = i + 1;
        if (i % 7675577 != 0) {
            return a;
        }
        int iNextInt = new Random().nextInt(276923876);
        a = iNextInt;
        return iNextInt;
    }
}
