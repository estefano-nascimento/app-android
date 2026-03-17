package com.facetec.sdk;

import com.facetec.sdk.om;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class or implements Closeable {
    private static final Logger e = Logger.getLogger(on.class.getName());
    private final pj a;
    private final pk b;
    int c;
    private final boolean d;
    private boolean f;
    private om.a h;

    or(pj pjVar, boolean z) {
        this.a = pjVar;
        this.d = z;
        pk pkVar = new pk();
        this.b = pkVar;
        this.h = new om.a(pkVar);
        this.c = 16384;
    }

    public final void d() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (this.d) {
                Logger logger = e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(nh.c(">> CONNECTION %s", on.e.a()));
                }
                this.a.c(on.e.i());
                this.a.flush();
            }
        }
    }

    public final void b() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            this.a.flush();
        }
    }

    public final void b(int i, og ogVar) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (ogVar.h == -1) {
                throw new IllegalArgumentException();
            }
            c(i, 4, (byte) 3, (byte) 0);
            this.a.h(ogVar.h);
            this.a.flush();
        }
    }

    public final void b(boolean z, int i, int i2) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            c(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.a.h(i);
            this.a.h(i2);
            this.a.flush();
        }
    }

    public final void b(int i, og ogVar, byte[] bArr) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (ogVar.h == -1) {
                throw on.c("errorCode.httpCode == -1", new Object[0]);
            }
            c(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.a.h(i);
            this.a.h(ogVar.h);
            if (bArr.length > 0) {
                this.a.c(bArr);
            }
            this.a.flush();
        }
    }

    public final void c(int i, long j) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw on.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            }
            c(i, 4, (byte) 8, (byte) 0);
            this.a.h((int) j);
            this.a.flush();
        }
    }

    private void c(int i, int i2, byte b, byte b2) throws IOException {
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(on.d(false, i, i2, b, b2));
        }
        int i3 = this.c;
        if (i2 > i3) {
            throw on.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw on.c("reserved bit set: %s", Integer.valueOf(i));
        }
        c(this.a, i2);
        this.a.g(b & 255);
        this.a.g(b2 & 255);
        this.a.h(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this) {
            this.f = true;
            this.a.close();
        }
    }

    private static void c(pj pjVar, int i) throws IOException {
        pjVar.g((i >>> 16) & 255);
        pjVar.g((i >>> 8) & 255);
        pjVar.g(i & 255);
    }

    public final void d(oq oqVar) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            int i = this.c;
            if ((oqVar.e & 32) != 0) {
                i = oqVar.b[5];
            }
            this.c = i;
            if (oqVar.d() != -1) {
                om.a aVar = this.h;
                int iD = oqVar.d();
                aVar.e = iD;
                int iMin = Math.min(iD, 16384);
                if (aVar.c != iMin) {
                    if (iMin < aVar.c) {
                        aVar.d = Math.min(aVar.d, iMin);
                    }
                    aVar.b = true;
                    aVar.c = iMin;
                    if (aVar.c < aVar.j) {
                        if (aVar.c == 0) {
                            aVar.d();
                        } else {
                            aVar.c(aVar.j - aVar.c);
                        }
                    }
                }
            }
            c(0, 0, (byte) 4, (byte) 1);
            this.a.flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(boolean r17, int r18, java.util.List<com.facetec.sdk.of> r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.or.d(boolean, int, java.util.List):void");
    }

    public final void a(boolean z, int i, pk pkVar, int i2) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            c(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
            if (i2 > 0) {
                this.a.c(pkVar, i2);
            }
        }
    }

    public final void c(oq oqVar) throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IOException("closed");
            }
            int i = 0;
            c(0, Integer.bitCount(oqVar.e) * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (oqVar.a(i)) {
                    this.a.j(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.a.h(oqVar.b(i));
                }
                i++;
            }
            this.a.flush();
        }
    }
}
