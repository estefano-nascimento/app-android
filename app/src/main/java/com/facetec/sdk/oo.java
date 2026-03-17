package com.facetec.sdk;

import com.facetec.sdk.om;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UShort;

/* JADX INFO: loaded from: classes4.dex */
final class oo implements Closeable {
    static final Logger b = Logger.getLogger(on.class.getName());
    private final c a;
    final boolean c;
    private om.b d;
    final pr e;

    interface b {
        void a(int i, pq pqVar);

        void a(oq oqVar);

        void a(boolean z, int i, List<of> list);

        void b(boolean z, int i, pr prVar, int i2) throws IOException;

        void c(int i, long j);

        void c(int i, List<of> list) throws IOException;

        void d(int i, og ogVar);

        void d(boolean z, int i, int i2);
    }

    oo(pr prVar, boolean z) {
        this.e = prVar;
        this.c = z;
        c cVar = new c(prVar);
        this.a = cVar;
        this.d = new om.b(cVar);
    }

    public final boolean e(boolean z, b bVar) throws IOException {
        try {
            this.e.b(9L);
            int iD = d(this.e);
            if (iD < 0 || iD > 16384) {
                throw on.a("FRAME_SIZE_ERROR: %s", Integer.valueOf(iD));
            }
            byte bJ = this.e.j();
            if (z && bJ != 4) {
                throw on.a("Expected a SETTINGS frame but was %s", Byte.valueOf(bJ));
            }
            byte bJ2 = this.e.j();
            int iF = this.e.f() & Integer.MAX_VALUE;
            Logger logger = b;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(on.d(true, iF, iD, bJ, bJ2));
            }
            switch (bJ) {
                case 0:
                    if (iF == 0) {
                        throw on.a("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
                    }
                    boolean z2 = (bJ2 & 1) != 0;
                    if ((bJ2 & 32) != 0) {
                        throw on.a("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    short sJ = (bJ2 & 8) != 0 ? (short) (this.e.j() & 255) : (short) 0;
                    bVar.b(z2, iF, this.e, a(iD, bJ2, sJ));
                    this.e.g(sJ);
                    return true;
                case 1:
                    if (iF == 0) {
                        throw on.a("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z3 = (bJ2 & 1) != 0;
                    short sJ2 = (bJ2 & 8) != 0 ? (short) (this.e.j() & 255) : (short) 0;
                    if ((bJ2 & 32) != 0) {
                        d();
                        iD -= 5;
                    }
                    bVar.a(z3, iF, d(a(iD, bJ2, sJ2), sJ2, bJ2, iF));
                    return true;
                case 2:
                    if (iD != 5) {
                        throw on.a("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iD));
                    }
                    if (iF == 0) {
                        throw on.a("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    d();
                    return true;
                case 3:
                    if (iD != 4) {
                        throw on.a("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iD));
                    }
                    if (iF == 0) {
                        throw on.a("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iF2 = this.e.f();
                    og ogVarA = og.a(iF2);
                    if (ogVarA == null) {
                        throw on.a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iF2));
                    }
                    bVar.d(iF, ogVarA);
                    return true;
                case 4:
                    if (iF != 0) {
                        throw on.a("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bJ2 & 1) == 0) {
                        if (iD % 6 != 0) {
                            throw on.a("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iD));
                        }
                        oq oqVar = new oq();
                        for (int i = 0; i < iD; i += 6) {
                            int iG = this.e.g() & UShort.MAX_VALUE;
                            int iF3 = this.e.f();
                            if (iG == 2) {
                                if (iF3 != 0 && iF3 != 1) {
                                    throw on.a("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                }
                            } else if (iG == 3) {
                                iG = 4;
                            } else if (iG != 4) {
                                if (iG == 5 && (iF3 < 16384 || iF3 > 16777215)) {
                                    throw on.a("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iF3));
                                }
                            } else {
                                if (iF3 < 0) {
                                    throw on.a("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                                iG = 7;
                            }
                            oqVar.a(iG, iF3);
                        }
                        bVar.a(oqVar);
                    } else if (iD != 0) {
                        throw on.a("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    }
                    return true;
                case 5:
                    if (iF == 0) {
                        throw on.a("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sJ3 = (bJ2 & 8) != 0 ? (short) (this.e.j() & 255) : (short) 0;
                    bVar.c(this.e.f() & Integer.MAX_VALUE, d(a(iD - 4, bJ2, sJ3), sJ3, bJ2, iF));
                    return true;
                case 6:
                    if (iD != 8) {
                        throw on.a("TYPE_PING length != 8: %s", Integer.valueOf(iD));
                    }
                    if (iF != 0) {
                        throw on.a("TYPE_PING streamId != 0", new Object[0]);
                    }
                    bVar.d((bJ2 & 1) != 0, this.e.f(), this.e.f());
                    return true;
                case 7:
                    if (iD < 8) {
                        throw on.a("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iD));
                    }
                    if (iF != 0) {
                        throw on.a("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    int iF4 = this.e.f();
                    int iF5 = this.e.f();
                    int i2 = iD - 8;
                    if (og.a(iF5) == null) {
                        throw on.a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iF5));
                    }
                    pq pqVarA = pq.b;
                    if (i2 > 0) {
                        pqVarA = this.e.a(i2);
                    }
                    bVar.a(iF4, pqVarA);
                    return true;
                case 8:
                    if (iD != 4) {
                        throw on.a("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iD));
                    }
                    long jF = ((long) this.e.f()) & 2147483647L;
                    if (jF == 0) {
                        throw on.a("windowSizeIncrement was 0", Long.valueOf(jF));
                    }
                    bVar.c(iF, jF);
                    return true;
                default:
                    this.e.g(iD);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private List<of> d(int i, short s, byte b2, int i2) throws Throwable {
        c cVar = this.a;
        cVar.d = i;
        cVar.c = i;
        this.a.a = s;
        this.a.b = b2;
        this.a.e = i2;
        this.d.b();
        return this.d.d();
    }

    private void d() throws IOException {
        this.e.f();
        this.e.j();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.e.close();
    }

    static final class c implements pz {
        short a;
        byte b;
        int c;
        int d;
        int e;
        private final pr g;

        @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }

        c(pr prVar) {
            this.g = prVar;
        }

        @Override // com.facetec.sdk.pz
        public final long b(pk pkVar, long j) throws IOException {
            int i;
            int iF;
            do {
                int i2 = this.d;
                if (i2 == 0) {
                    this.g.g(this.a);
                    this.a = (short) 0;
                    if ((this.b & 4) != 0) {
                        return -1L;
                    }
                    i = this.e;
                    int iD = oo.d(this.g);
                    this.d = iD;
                    this.c = iD;
                    byte bJ = this.g.j();
                    this.b = this.g.j();
                    if (oo.b.isLoggable(Level.FINE)) {
                        oo.b.fine(on.d(true, this.e, this.c, bJ, this.b));
                    }
                    iF = this.g.f() & Integer.MAX_VALUE;
                    this.e = iF;
                    if (bJ != 9) {
                        throw on.a("%s != TYPE_CONTINUATION", Byte.valueOf(bJ));
                    }
                } else {
                    long jB = this.g.b(pkVar, Math.min(j, i2));
                    if (jB == -1) {
                        return -1L;
                    }
                    this.d = (int) (((long) this.d) - jB);
                    return jB;
                }
            } while (iF == i);
            throw on.a("TYPE_CONTINUATION streamId changed", new Object[0]);
        }

        @Override // com.facetec.sdk.pz
        public final qe d() {
            return this.g.d();
        }
    }

    static int d(pr prVar) throws IOException {
        return (prVar.j() & 255) | ((prVar.j() & 255) << 16) | ((prVar.j() & 255) << 8);
    }

    private static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw on.a("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
