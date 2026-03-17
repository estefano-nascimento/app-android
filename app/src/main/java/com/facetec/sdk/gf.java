package com.facetec.sdk;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class gf extends gu {
    private String a;
    private final List<es> d;
    private es e;
    private static final Writer c = new Writer() { // from class: com.facetec.sdk.gf.2
        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final ex b = new ex("closed");

    @Override // com.facetec.sdk.gu, java.io.Flushable
    public final void flush() throws IOException {
    }

    public gf() {
        super(c);
        this.d = new ArrayList();
        this.e = eq.b;
    }

    public final es c() {
        if (this.d.isEmpty()) {
            return this.e;
        }
        StringBuilder sb = new StringBuilder("Expected one JSON element but was ");
        sb.append(this.d);
        throw new IllegalStateException(sb.toString());
    }

    private es i() {
        return this.d.get(r0.size() - 1);
    }

    private void d(es esVar) {
        if (this.a != null) {
            if (!esVar.i() || j()) {
                ((ep) i()).b(this.a, esVar);
            }
            this.a = null;
            return;
        }
        if (this.d.isEmpty()) {
            this.e = esVar;
            return;
        }
        es esVarI = i();
        if (esVarI instanceof en) {
            ((en) esVarI).c(esVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.facetec.sdk.gu
    public final gu a() throws IOException {
        en enVar = new en();
        d(enVar);
        this.d.add(enVar);
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu b() throws IOException {
        if (this.d.isEmpty() || this.a != null) {
            throw new IllegalStateException();
        }
        if (i() instanceof en) {
            this.d.remove(r0.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.facetec.sdk.gu
    public final gu e() throws IOException {
        ep epVar = new ep();
        d(epVar);
        this.d.add(epVar);
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu d() throws IOException {
        if (this.d.isEmpty() || this.a != null) {
            throw new IllegalStateException();
        }
        if (i() instanceof ep) {
            this.d.remove(r0.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.facetec.sdk.gu
    public final gu c(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.d.isEmpty() || this.a != null) {
            throw new IllegalStateException();
        }
        if (!(i() instanceof ep)) {
            throw new IllegalStateException();
        }
        this.a = str;
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu d(String str) throws IOException {
        if (str == null) {
            return g();
        }
        d(new ex(str));
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu g() throws IOException {
        d(eq.b);
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu b(boolean z) throws IOException {
        d(new ex(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu d(Boolean bool) throws IOException {
        if (bool == null) {
            return g();
        }
        d(new ex(bool));
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu d(double d) throws IOException {
        if (!f() && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(d)));
        }
        d(new ex(Double.valueOf(d)));
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu e(long j) throws IOException {
        d(new ex(Long.valueOf(j)));
        return this;
    }

    @Override // com.facetec.sdk.gu
    public final gu e(Number number) throws IOException {
        if (number == null) {
            return g();
        }
        if (!f()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(number)));
            }
        }
        d(new ex(number));
        return this;
    }

    @Override // com.facetec.sdk.gu, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.d.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.d.add(b);
    }
}
