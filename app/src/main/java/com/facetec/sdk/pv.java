package com.facetec.sdk;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class pv implements pz {
    private final pr a;
    private final pu b;
    private final Inflater c;
    private int e = 0;
    private final CRC32 d = new CRC32();

    public pv(pz pzVar) {
        if (pzVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        pr prVarD = pt.d(pzVar);
        this.a = prVarD;
        this.b = new pu(prVarD, inflater);
    }

    @Override // com.facetec.sdk.pz
    public final qe d() {
        return this.a.d();
    }

    @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    private void e(pk pkVar, long j, long j2) {
        qc qcVar = pkVar.c;
        while (j >= qcVar.a - qcVar.e) {
            j -= (long) (qcVar.a - qcVar.e);
            qcVar = qcVar.j;
        }
        while (j2 > 0) {
            int i = (int) (((long) qcVar.e) + j);
            int iMin = (int) Math.min(qcVar.a - i, j2);
            this.d.update(qcVar.d, i, iMin);
            j2 -= (long) iMin;
            qcVar = qcVar.j;
            j = 0;
        }
    }

    private static void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    @Override // com.facetec.sdk.pz
    public final long b(pk pkVar, long j) throws IOException {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.e == 0) {
            this.a.b(10L);
            byte bD = this.a.c().d(3L);
            boolean z = ((bD >> 1) & 1) == 1;
            if (z) {
                e(this.a.c(), 0L, 10L);
            }
            a("ID1ID2", 8075, this.a.g());
            this.a.g(8L);
            if (((bD >> 2) & 1) == 1) {
                this.a.b(2L);
                if (z) {
                    e(this.a.c(), 0L, 2L);
                }
                long jI = this.a.c().i();
                this.a.b(jI);
                if (z) {
                    j2 = jI;
                    e(this.a.c(), 0L, jI);
                } else {
                    j2 = jI;
                }
                this.a.g(j2);
            }
            if (((bD >> 3) & 1) == 1) {
                long jP = this.a.p();
                if (jP == -1) {
                    throw new EOFException();
                }
                if (z) {
                    e(this.a.c(), 0L, jP + 1);
                }
                this.a.g(jP + 1);
            }
            if (((bD >> 4) & 1) == 1) {
                long jP2 = this.a.p();
                if (jP2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    e(this.a.c(), 0L, jP2 + 1);
                }
                this.a.g(jP2 + 1);
            }
            if (z) {
                a("FHCRC", this.a.i(), (short) this.d.getValue());
                this.d.reset();
            }
            this.e = 1;
        }
        if (this.e == 1) {
            long j3 = pkVar.b;
            long jB = this.b.b(pkVar, j);
            if (jB != -1) {
                e(pkVar, j3, jB);
                return jB;
            }
            this.e = 2;
        }
        if (this.e == 2) {
            a("CRC", this.a.h(), (int) this.d.getValue());
            a("ISIZE", this.a.h(), (int) this.c.getBytesWritten());
            this.e = 3;
            if (!this.a.b()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
