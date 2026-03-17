package com.facetec.sdk;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class np implements Closeable, Flushable {
    private int a;
    private long b;
    private long c;
    private ow d;
    private pj e;
    private boolean f;
    private boolean g;
    private LinkedHashMap<String, c> h;
    private boolean i;
    private int j;
    private final Runnable k;
    private final Executor n;

    public final class a {
        boolean b;
        final c c;
        final /* synthetic */ np d;
    }

    final class c {
        final File[] a;
        final String b;
        boolean c;
        final File[] d;
        final long[] e;
        a g;
    }

    static {
        Pattern.compile("[a-z0-9_-]{1,120}");
    }

    private void b(a aVar) throws IOException {
        synchronized (this) {
            c cVar = aVar.c;
            if (cVar.g != aVar) {
                throw new IllegalStateException();
            }
            for (int i = 0; i < this.a; i++) {
                this.d.c(cVar.a[i]);
            }
            this.j++;
            cVar.g = null;
            if (cVar.c) {
                cVar.c = true;
                this.e.c("CLEAN").g(32);
                this.e.c(cVar.b);
                pj pjVar = this.e;
                for (long j : cVar.e) {
                    pjVar.g(32).l(j);
                }
                this.e.g(10);
            } else {
                this.h.remove(cVar.b);
                this.e.c("REMOVE").g(32);
                this.e.c(cVar.b);
                this.e.g(10);
            }
            this.e.flush();
            if (this.b > this.c || d()) {
                this.n.execute(this.k);
            }
        }
    }

    private boolean d() {
        int i = this.j;
        return i >= 2000 && i >= this.h.size();
    }

    private boolean e(c cVar) throws IOException {
        if (cVar.g != null) {
            a aVar = cVar.g;
            if (aVar.c.g == aVar) {
                for (int i = 0; i < aVar.d.a; i++) {
                    try {
                        aVar.d.d.c(aVar.c.a[i]);
                    } catch (IOException unused) {
                    }
                }
                aVar.c.g = null;
            }
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            this.d.c(cVar.d[i2]);
            this.b -= cVar.e[i2];
            cVar.e[i2] = 0;
        }
        this.j++;
        this.e.c("REMOVE").g(32).c(cVar.b).g(10);
        this.h.remove(cVar.b);
        if (d()) {
            this.n.execute(this.k);
        }
        return true;
    }

    private boolean c() {
        boolean z;
        synchronized (this) {
            z = this.i;
        }
        return z;
    }

    private void a() {
        synchronized (this) {
            if (c()) {
                throw new IllegalStateException("cache is closed");
            }
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        synchronized (this) {
            if (this.f) {
                a();
                e();
                this.e.flush();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this) {
            if (this.f && !this.i) {
                for (c cVar : (c[]) this.h.values().toArray(new c[this.h.size()])) {
                    if (cVar.g != null) {
                        a aVar = cVar.g;
                        synchronized (aVar.d) {
                            if (aVar.b) {
                                throw new IllegalStateException();
                            }
                            if (aVar.c.g == aVar) {
                                aVar.d.b(aVar);
                            }
                            aVar.b = true;
                        }
                    }
                }
                e();
                this.e.close();
                this.e = null;
                this.i = true;
                return;
            }
            this.i = true;
        }
    }

    private void e() throws IOException {
        while (this.b > this.c) {
            e(this.h.values().iterator().next());
        }
        this.g = false;
    }
}
