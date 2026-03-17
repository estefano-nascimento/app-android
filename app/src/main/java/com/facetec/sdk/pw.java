package com.facetec.sdk;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
final class pw implements pr {
    private pk a = new pk();
    private pz c;
    private boolean e;

    @Override // com.facetec.sdk.pr
    public final pk c() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.e;
    }

    pw(pz pzVar) {
        if (pzVar == null) {
            throw new NullPointerException("source == null");
        }
        this.c = pzVar;
    }

    @Override // com.facetec.sdk.pz
    public final long b(pk pkVar, long j) throws IOException {
        if (pkVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.a.b(pkVar, Math.min(j, this.a.b));
    }

    @Override // com.facetec.sdk.pr
    public final boolean b() throws IOException {
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        return this.a.b() && this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.facetec.sdk.pr
    public final void b(long j) throws IOException {
        if (!c(j)) {
            throw new EOFException();
        }
    }

    private boolean c(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < j) {
            if (this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facetec.sdk.pr
    public final byte j() throws IOException {
        b(1L);
        return this.a.j();
    }

    @Override // com.facetec.sdk.pr
    public final pq a(long j) throws IOException {
        b(j);
        return this.a.a(j);
    }

    @Override // com.facetec.sdk.pr
    public final byte[] i(long j) throws IOException {
        b(j);
        return this.a.i(j);
    }

    @Override // com.facetec.sdk.pr
    public final void d(byte[] bArr) throws Throwable {
        try {
            b(bArr.length);
            this.a.d(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.a.b > 0) {
                pk pkVar = this.a;
                int iC = pkVar.c(bArr, i, (int) pkVar.b);
                if (iC == -1) {
                    throw new AssertionError();
                }
                i += iC;
            }
            throw e;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) throws IOException {
        if (this.a.b == 0 && this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // com.facetec.sdk.pr
    public final String d(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.e(this.c);
        return this.a.d(charset);
    }

    @Override // com.facetec.sdk.pr
    public final String m() throws IOException {
        return e(Long.MAX_VALUE);
    }

    @Override // com.facetec.sdk.pr
    public final String e(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jB = b((byte) 10, 0L, j2);
        if (jB != -1) {
            return this.a.c(jB);
        }
        if (j2 < Long.MAX_VALUE && c(j2) && this.a.d(j2 - 1) == 13 && c(1 + j2) && this.a.d(j2) == 10) {
            return this.a.c(j2);
        }
        pk pkVar = new pk();
        pk pkVar2 = this.a;
        pkVar2.b(pkVar, 0L, Math.min(32L, pkVar2.e()));
        StringBuilder sb = new StringBuilder("\\n not found: limit=");
        sb.append(Math.min(this.a.e(), j));
        sb.append(" content=");
        sb.append(pkVar.o().a());
        sb.append(Typography.ellipsis);
        throw new EOFException(sb.toString());
    }

    @Override // com.facetec.sdk.pr
    public final short g() throws IOException {
        b(2L);
        return this.a.g();
    }

    @Override // com.facetec.sdk.pr
    public final short i() throws IOException {
        b(2L);
        return this.a.i();
    }

    @Override // com.facetec.sdk.pr
    public final int f() throws IOException {
        b(4L);
        return this.a.f();
    }

    @Override // com.facetec.sdk.pr
    public final int h() throws IOException {
        b(4L);
        return this.a.h();
    }

    @Override // com.facetec.sdk.pr
    public final long l() throws IOException {
        byte bD;
        b(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!c(i2)) {
                break;
            }
            bD = this.a.d(i);
            if ((bD < 48 || bD > 57) && ((bD < 97 || bD > 102) && (bD < 65 || bD > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bD)));
        }
        return this.a.l();
    }

    @Override // com.facetec.sdk.pr
    public final void g(long j) throws IOException {
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.b == 0 && this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.e());
            this.a.g(jMin);
            j -= jMin;
        }
    }

    @Override // com.facetec.sdk.pr
    public final long p() throws IOException {
        return b((byte) 0, 0L, Long.MAX_VALUE);
    }

    private long b(byte b, long j, long j2) throws IOException {
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", 0L, Long.valueOf(j2)));
        }
        while (j < j2) {
            long jC = this.a.c(b, j, j2);
            if (jC != -1) {
                return jC;
            }
            long j3 = this.a.b;
            if (j3 >= j2 || this.c.b(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.facetec.sdk.pr
    public final boolean e(pq pqVar) throws IOException {
        int iJ = pqVar.j();
        if (this.e) {
            throw new IllegalStateException("closed");
        }
        if (iJ < 0 || pqVar.j() < iJ) {
            return false;
        }
        for (int i = 0; i < iJ; i++) {
            long j = i;
            if (!c(1 + j) || this.a.d(j) != pqVar.c(i)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.close();
        this.a.q();
    }

    @Override // com.facetec.sdk.pz
    public final qe d() {
        return this.c.d();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("buffer(");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
