package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class pu implements pz {
    private final Inflater a;
    private final pr b;
    private int c;
    private boolean e;

    pu(pr prVar, Inflater inflater) {
        if (prVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.b = prVar;
        this.a = inflater;
    }

    private void a() throws IOException {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.a.getRemaining();
        this.c -= remaining;
        this.b.g(remaining);
    }

    @Override // com.facetec.sdk.pz
    public final qe d() {
        return this.b.d();
    }

    @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.e) {
            return;
        }
        this.a.end();
        this.e = true;
        this.b.close();
    }

    @Override // com.facetec.sdk.pz
    public final long b(pk pkVar, long j) throws IOException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            if (this.a.needsInput()) {
                a();
                if (this.a.getRemaining() != 0) {
                    throw new IllegalStateException(Global.QUESTION);
                }
                if (this.b.b()) {
                    z = true;
                } else {
                    qc qcVar = this.b.c().c;
                    this.c = qcVar.a - qcVar.e;
                    this.a.setInput(qcVar.d, qcVar.e, this.c);
                    z = false;
                }
            } else {
                z = false;
            }
            try {
                qc qcVarC = pkVar.c(1);
                int iInflate = this.a.inflate(qcVarC.d, qcVarC.a, (int) Math.min(j, 8192 - qcVarC.a));
                if (iInflate > 0) {
                    qcVarC.a += iInflate;
                    long j2 = iInflate;
                    pkVar.b += j2;
                    return j2;
                }
                if (!this.a.finished() && !this.a.needsDictionary()) {
                }
                a();
                if (qcVarC.e != qcVarC.a) {
                    return -1L;
                }
                pkVar.c = qcVarC.e();
                py.b(qcVarC);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }
}
